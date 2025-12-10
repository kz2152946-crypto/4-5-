package org.misis.tp.ikn.laba4.scoreboard.proxy;

import org.misis.tp.ikn.laba4.scoreboard.PlayerProfile;
import org.misis.tp.ikn.laba4.scoreboard.PlayerProfileDBRepository;
import org.misis.tp.ikn.laba4.scoreboard.PlayerProfileRepository;

import java.util.HashMap;
import java.util.Map;

// Кеширующая прокси — один поход в базу при первом чтении,
// потом чтение из кеша. Запись — write-through.
public class PlayerProfileCacheRepository implements PlayerProfileRepository {

    // Кеш: имя игрока -> профиль
    private final Map<String, PlayerProfile> cachedProfiles;

    // ВАЖНО: без final, чтобы тест мог подменить поле через рефлексию
    private PlayerProfileDBRepository database;

    public PlayerProfileCacheRepository() {
        this.cachedProfiles = new HashMap<>();
        this.database = new PlayerProfileDBRepository();
    }

    @Override
    public PlayerProfile getProfile(String name) {
        // Если нет в кеше — читаем из БД и кладём в кеш
        if (!cachedProfiles.containsKey(name)) {
            PlayerProfile profileFromDb = database.getProfile(name);
            cachedProfiles.put(name, profileFromDb);
        }

        // Возвращаем кешированный профиль
        return cachedProfiles.get(name);
    }

    @Override
    public void updateHighScore(String name, int score) {
        // Всегда обновляем БД (write-through)
        database.updateHighScore(name, score);

        // Если профиль есть в кеше — обновляем кеш
        PlayerProfile cached = cachedProfiles.get(name);
        if (cached != null) {
            cached.setScore(score);
        }
    }
}

