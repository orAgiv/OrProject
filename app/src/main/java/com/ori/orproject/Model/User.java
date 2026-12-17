package com.ori.orproject.Model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String username;
    private String email;
    private String password;
    private int shopCoins;
    private int startingBudgetLevel;
    private List<Boolean> unlockedUnits;
    private List<Integer> unitLevels;

    //  בנאי ריק
    public User() {
        this.unlockedUnits = new ArrayList<>();
        this.unitLevels = new ArrayList<>();
    }

    //  בנאי ליצירת משתמש חדש
    public User(String id, String username, String email,String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.shopCoins = 100;
        this.startingBudgetLevel = 1;

        this.unlockedUnits = new ArrayList<>();
        this.unitLevels = new ArrayList<>();

        //שמירה של פתיחת דמות אחת מתוך ה9
        for (int i = 0; i < 9; i++) {
            if (i == 0) {
                this.unlockedUnits.add(true);
                this.unitLevels.add(1);
            } else {
                this.unlockedUnits.add(false);
                this.unitLevels.add(0);
            }
        }
    }

    //ניהול של המטבעות של החנות
    public void addShopCoins(int amount) {
        if (amount > 0) {
            this.shopCoins += amount;
        }
    }

    public boolean spendShopCoins(int amount) {
        if (amount > 0 && this.shopCoins >= amount) {
            this.shopCoins -= amount;
            return true;
        }
        return false;
    }

    // ניהול תקציב התחלתי לקרב
    public int getStartingBudget(int baseBudget) {
        return baseBudget + ((startingBudgetLevel - 1) * 300);
    }

    public void upgradeStartingBudget() {
        this.startingBudgetLevel++;
    }






    // ניהול 9 הדמויות לפי אינדקס (0 עד 8)
    public boolean isUnitUnlocked(int unitIndex) {
        if (unitIndex >= 0 && unitIndex < unlockedUnits.size()) {
            return unlockedUnits.get(unitIndex);
        }
        return false;
    }

    public int getUnitLevel(int unitIndex) {
        if (unitIndex >= 0 && unitIndex < unitLevels.size()) {
            return unitLevels.get(unitIndex);
        }
        return 0;
    }

    public void unlockOrUpgradeUnit(int unitIndex) {
        if (unitIndex >= 0 && unitIndex < unlockedUnits.size()) {
            if (!unlockedUnits.get(unitIndex)) {
                unlockedUnits.set(unitIndex, true);
                unitLevels.set(unitIndex, 1);
            } else {
                int currentLevel = unitLevels.get(unitIndex);
                unitLevels.set(unitIndex, currentLevel + 1);
            }
        }
    }




























































    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getShopCoins() {
        return shopCoins;
    }

    public int getStartingBudgetLevel() {
        return startingBudgetLevel;
    }

    public List<Boolean> getUnlockedUnits() {
        return unlockedUnits;
    }

    public List<Integer> getUnitLevels() {
        return unitLevels;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setShopCoins(int shopCoins) {
        this.shopCoins = shopCoins;
    }

    public void setStartingBudgetLevel(int startingBudgetLevel) {
        this.startingBudgetLevel = startingBudgetLevel;
    }

    public void setUnlockedUnits(List<Boolean> unlockedUnits) {
        this.unlockedUnits = unlockedUnits;
    }

    public void setUnitLevels(List<Integer> unitLevels) {
        this.unitLevels = unitLevels;
    }

}
