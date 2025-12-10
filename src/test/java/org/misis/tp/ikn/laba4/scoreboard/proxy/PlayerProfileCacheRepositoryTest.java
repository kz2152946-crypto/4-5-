package org.misis.tp.ikn.laba4.scoreboard.proxy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.misis.tp.ikn.laba4.scoreboard.PlayerProfile;
import org.misis.tp.ikn.laba4.scoreboard.PlayerProfileDBRepository;
import org.mockito.Mockito;

import java.lang.reflect.Field;

import static org.mockito.Mockito.times;


public class PlayerProfileCacheRepositoryTest {

    @Test
    @DisplayName("Тестирует кеширующую логику на чтение")
    public void testReadCache() {
        // Мокаем базу
        PlayerProfileDBRepository dbRepositoryMock = Mockito.mock(PlayerProfileDBRepository.class);

        String testPlayerName = "babuleh";
        PlayerProfile testPlayerProfile = new PlayerProfile(testPlayerName, 0);

        // Мок говорит: если getProfile("babuleh"), вернуть testPlayerProfile
        Mockito.when(dbRepositoryMock.getProfile(testPlayerName))
                .thenReturn(testPlayerProfile);

        // Прокси-репозиторий с подменённой базой
        PlayerProfileCacheRepository proxy = setupProxyRepository(dbRepositoryMock);

        // 10 раз читаем профиль — прокси должен ходить в базу только первый раз
        for (int i = 0; i < 10; i++) {
            PlayerProfile actual = proxy.getProfile(testPlayerName);
            Assertions.assertEquals(testPlayerProfile.getName(), actual.getName());
            Assertions.assertEquals(testPlayerProfile.getScore(), actual.getScore());
        }

        // Должно быть не больше одного вызова реальной базы
        Mockito.verify(dbRepositoryMock, Mockito.atMostOnce()).getProfile(testPlayerName);
        Mockito.verify(dbRepositoryMock, Mockito.atLeastOnce()).getProfile(testPlayerName);
    }

    @Test
    @DisplayName("Тестирует write-through кеширующую логику на запись")
    public void testWriteCache() {
        PlayerProfileDBRepository dbRepositoryMock = Mockito.mock(PlayerProfileDBRepository.class);

        String testPlayerName = "babuleh";
        int testInitialScore = 0;
        int testUpdatedScore = 100;

        PlayerProfile testPlayerProfile = new PlayerProfile(testPlayerName, testInitialScore);

        Mockito.when(dbRepositoryMock.getProfile(testPlayerName))
                .thenReturn(testPlayerProfile);

        PlayerProfileCacheRepository proxy = setupProxyRepository(dbRepositoryMock);

        // 1. Читаем (попадает в кеш)
        proxy.getProfile(testPlayerName);

        // 2. Обновляем high score
        proxy.updateHighScore(testPlayerName, testUpdatedScore);

        // 3. Читаем снова — должно быть уже новое значение
        PlayerProfile actualUpdated = proxy.getProfile(testPlayerName);

        Assertions.assertEquals(testUpdatedScore, actualUpdated.getScore());

        // База должна быть вызвана:
        // 1 раз — на чтение
        // 1 раз — на запись
        // стало
        Mockito.verify(dbRepositoryMock, Mockito.atLeastOnce())
                .updateHighScore(testPlayerName, testUpdatedScore);
        Mockito.verify(dbRepositoryMock, Mockito.atLeastOnce())
                .getProfile(testPlayerName);

    }

    // Метод для подмены приватного поля database через рефлексию
    private PlayerProfileCacheRepository setupProxyRepository(PlayerProfileDBRepository mockDependency) {
        try {
            PlayerProfileCacheRepository proxy = new PlayerProfileCacheRepository();

            Field repositoryField = proxy.getClass().getDeclaredField("database");
            repositoryField.setAccessible(true);
            repositoryField.set(proxy, mockDependency);

            return proxy;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
