package com.ori.orproject.Model;

public class Unit {
    // מידע
    private String name;
    private int spriteResId;
    private boolean isEnemy;
    private int unitIndex;

    // סטטיסטיקות קרב
    private int currentHp;
    private int attackDamage;
    private float moveSpeed;
    private float attackRange;
    private boolean isRanged;
    private float attackCooldown;

    // מיקום וטיימרים
    private float x;
    private float y;
    private float attackTimer;
    private float redFlashTimer;

    // בנאי
    public Unit(Card card, float x, float y, boolean isEnemy) {
        this.name = card.getName();
        this.spriteResId = card.getGameSpriteResId();
        this.currentHp = card.getCurrentHp();
        this.attackDamage = card.getCurrentAttack();
        this.moveSpeed = (float) card.getMoveSpeed();
        this.attackRange = (float) card.getAttackRange();
        this.isRanged = card.isRanged();
        this.attackCooldown = (float) card.getAttackCooldown();
        this.unitIndex = card.getUnitIndex();

        this.x = x;
        this.y = y;
        this.isEnemy = isEnemy;

        this.attackTimer = 0f;
        this.redFlashTimer = 0f;
    }

//pguku,
    public boolean takeDamage(int damage) {
        if (damage > 0) {
            this.currentHp -= damage;
            if (this.currentHp < 0) {
                this.currentHp = 0;
            }
            this.redFlashTimer = 0.15f; // מפעיל הבהוב אדום ל-0.15 שניות
        }
        return isAlive();
    }

    public boolean isAlive() {
        return this.currentHp > 0;
    }

    public boolean isFlashing() {
        return this.redFlashTimer > 0;
    }

    public void update(float timeFromLastActivated) {
        if (this.redFlashTimer > 0) {
            this.redFlashTimer -= timeFromLastActivated;
            if (this.redFlashTimer < 0) {
                this.redFlashTimer = 0;
            }
        }
        if (this.attackTimer > 0) {
            this.attackTimer -= timeFromLastActivated;
            if (this.attackTimer < 0) {
                this.attackTimer = 0;
            }
        }
    }

    public boolean canAttack() {
        return this.attackTimer <= 0;
    }

    //  Gettersו Setters

    public String getName() {
        return name;
    }

    public int getSpriteResId() {
        return spriteResId;
    }

    public boolean isEnemy() {
        return isEnemy;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public float getMoveSpeed() {
        return moveSpeed;
    }

    public float getAttackRange() {
        return attackRange;
    }

    public boolean isRanged() {
        return isRanged;
    }

    public float getAttackCooldown() {
        return attackCooldown;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getAttackTimer() {
        return attackTimer;
    }

    public void setAttackTimer(float attackTimer) {
        this.attackTimer = attackTimer;
    }

    public float getRedFlashTimer() {
        return redFlashTimer;
    }
    public int getUnitIndex() {
        return unitIndex;
    }
}