package com.ori.orproject.Model;

public class Card {

    // זיהוי ותצוגה
    private int unitIndex;          // האינדקס של הדמות (0 עד 8) לסנכרון מול User
    private String name;            // שם לתצוגה (למשל "אביר")
    private int cardImageResId;     // מזהה תמונת הקלף בחנות
    private int gameSpriteResId;    // מזהה תמונת הדמות בשדה הקרב

    // מצב התקדמות של השחקן עבור קלף זה
    private boolean isUnlocked;
    private int level;

    // נתוני בסיס (ערכים עבור רמה 1)
    private int baseHp;
    private int baseAttack;
    private double moveSpeed;
    private boolean isRanged;       // true = יורה מרחוק, false = תוקף מקרוב
    private double attackRange;     // טווח פגיעה בפיקסלים
    private double attackCooldown;  // זמן המתנה בשניות בין התקפות

    // עלות בקרב
    private int deployCost;         // עלות הצבה מתוך תקציב השלב

    // בנאי ליצירת קלף חדש
    public Card(int unitIndex, String name, int cardImageResId, int gameSpriteResId,
                int baseHp, int baseAttack, double moveSpeed, boolean isRanged,
                double attackRange, double attackCooldown, int deployCost) {
        this.unitIndex = unitIndex;
        this.name = name;
        this.cardImageResId = cardImageResId;
        this.gameSpriteResId = gameSpriteResId;
        this.baseHp = baseHp;
        this.baseAttack = baseAttack;
        this.moveSpeed = moveSpeed;
        this.isRanged = isRanged;
        this.attackRange = attackRange;
        this.attackCooldown = attackCooldown;
        this.deployCost = deployCost;

        // ערכי ברירת מחדל לפני סנכרון מול המשתמש
        this.isUnlocked = false;
        this.level = 1;
    }

    // --- חישוב נתונים דינמיים לפי רמת השדרוג ---

    // בכל רמה החיים עולים ב-15% ביחס לבסיס
    public int getCurrentHp() {
        return (int) Math.round(baseHp * (1 + (level - 1) * 0.15));
    }

    // בכל רמה כוח ההתקפה עולה ב-15% ביחס לבסיס
    public int getCurrentAttack() {
        return (int) Math.round(baseAttack * (1 + (level - 1) * 0.15));
    }


    // --- סנכרון מול נתוני המשתמש (User) ---

    public void syncWithUser(User user) {
        if (user != null) {
            this.isUnlocked = user.isUnitUnlocked(this.unitIndex);
            int userUnitLevel = user.getUnitLevel(this.unitIndex);
            this.level = (userUnitLevel > 0) ? userUnitLevel : 1;
        }
    }

    public void upgrade() {
        if (!isUnlocked) {
            isUnlocked = true;
            level = 1;
        } else {
            level++;
        }
    }

    // --- Getters & Setters ---

    public int getUnitIndex() { return unitIndex; }
    public void setUnitIndex(int unitIndex) { this.unitIndex = unitIndex; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCardImageResId() { return cardImageResId; }
    public void setCardImageResId(int cardImageResId) { this.cardImageResId = cardImageResId; }

    public int getGameSpriteResId() { return gameSpriteResId; }
    public void setGameSpriteResId(int gameSpriteResId) { this.gameSpriteResId = gameSpriteResId; }

    public boolean isUnlocked() { return isUnlocked; }
    public void setUnlocked(boolean unlocked) { isUnlocked = unlocked; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getBaseHp() { return baseHp; }
    public void setBaseHp(int baseHp) { this.baseHp = baseHp; }

    public int getBaseAttack() { return baseAttack; }
    public void setBaseAttack(int baseAttack) { this.baseAttack = baseAttack; }

    public double getMoveSpeed() { return moveSpeed; }
    public void setMoveSpeed(double moveSpeed) { this.moveSpeed = moveSpeed; }

    public boolean isRanged() { return isRanged; }
    public void setRanged(boolean ranged) { isRanged = ranged; }

    public double getAttackRange() { return attackRange; }
    public void setAttackRange(double attackRange) { this.attackRange = attackRange; }

    public double getAttackCooldown() { return attackCooldown; }
    public void setAttackCooldown(double attackCooldown) { this.attackCooldown = attackCooldown; }

    public int getDeployCost() { return deployCost; }
    public void setDeployCost(int deployCost) { this.deployCost = deployCost; }
}
