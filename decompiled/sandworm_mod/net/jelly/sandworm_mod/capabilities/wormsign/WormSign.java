/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package net.jelly.sandworm_mod.capabilities.wormsign;

import net.minecraft.nbt.CompoundTag;

public class WormSign {
    private int wormSign;
    private int lastJumpTime;
    private int thisJumpTime;
    private double multiplier = 1.0;
    private int playSignTimer = 0;
    private int stage = 0;
    private int stageTimer = 0;
    private int respawnTimer = 0;

    public int getWS() {
        return this.wormSign;
    }

    public void addWS(int add) {
        this.wormSign += add;
    }

    public void subWS(int sub) {
        this.wormSign = this.wormSign - sub > 0 ? (this.wormSign -= sub) : 0;
    }

    public void setWS(int ws) {
        this.wormSign = ws;
    }

    public void addMultiplier(double mult) {
        this.multiplier += mult;
        if (this.multiplier > 3.0) {
            this.multiplier = 3.0;
        }
        if (this.multiplier < 0.0) {
            this.multiplier = 0.0;
        }
        if (this.multiplier == Double.NaN) {
            this.multiplier = 0.0;
        }
    }

    public void setMultiplier(double mult) {
        this.multiplier = mult;
    }

    public double getMultiplier() {
        return this.multiplier;
    }

    public int getLastJumpTime() {
        return this.lastJumpTime;
    }

    public void setLastJumpTime(int val) {
        this.lastJumpTime = val;
    }

    public int getThisJumpTime() {
        return this.thisJumpTime;
    }

    public void addThisJumpTime(int add) {
        this.thisJumpTime += add;
    }

    public void setThisJumpTime(int val) {
        this.thisJumpTime = val;
    }

    public void decrementSignTimer() {
        if (this.playSignTimer > 0) {
            --this.playSignTimer;
        }
    }

    public void setSignTimer() {
        this.playSignTimer = 1100;
    }

    public int getSignTimer() {
        return this.playSignTimer;
    }

    public int getStage() {
        return this.stage;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }

    public void setStageTimer(int timer) {
        this.stageTimer = timer;
    }

    public void decrementStageTimer() {
        if (this.stageTimer > 0) {
            --this.stageTimer;
        }
    }

    public boolean canRespawn() {
        return this.respawnTimer <= 0;
    }

    public void setRespawnTimer(int respawnTimer) {
        this.respawnTimer = respawnTimer;
    }

    public void decrementRespawnTimer() {
        --this.respawnTimer;
    }

    public boolean dropStage() {
        return this.stageTimer <= 0;
    }

    public void saveNBTData(CompoundTag nbt) {
        nbt.putInt("worm_sign", this.wormSign);
    }

    public void loadNBTData(CompoundTag nbt) {
        this.wormSign = nbt.getInt("thirst");
    }
}

