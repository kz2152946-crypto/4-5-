package org.misis.tp.ikn.laba4;

public class ThiefEquipmentChest implements EquipmentChest {

    @Override
    public Weapon getWeapon() {
        return new Bow();
    }

    @Override
    public Armor getArmor() {
        return new LightArmor();
    }

}