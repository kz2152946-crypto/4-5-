package org.misis.tp.ikn.laba4;

import org.misis.tp.ikn.laba3.Location;
import org.misis.tp.ikn.laba3.Enemy;
import org.misis.tp.ikn.laba3.CharacterClass;
import org.misis.tp.ikn.laba3.Weapon;
import org.misis.tp.ikn.laba4.adapter.WeaponToEnemyAdapter;
import org.misis.tp.ikn.laba4.facade.WeaponEquipmentFacade;

import java.util.Random;

// в проклятом особняке в качестве врага выступает случайное зачарованное оружие
// при этом для получения оружия используется паттерн фасад,
// а для работы с оружием как с врагом - паттерн адаптер
public class HauntedManor extends Location {

    private final WeaponEquipmentFacade weaponEquipmentFacade;

    public HauntedManor() {
        int random = new Random().nextInt(CharacterClass.values().length);
        CharacterClass randomClass = CharacterClass.values()[random];
        this.weaponEquipmentFacade = new WeaponEquipmentFacade(randomClass);
    }

    @Override
    public Enemy spawnEnemy() {
        Weapon weapon = weaponEquipmentFacade.getWeapon();
        //noinspection UnnecessaryLocalVariable
        Enemy enchantedWeapon = new WeaponToEnemyAdapter(weapon);
        return enchantedWeapon;
    }

    @Override
    protected String getLocationName() {
        return "проклятый особняк";
    }

}