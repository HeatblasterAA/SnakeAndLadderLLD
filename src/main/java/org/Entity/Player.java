package org.Entity;

public class Player {
    private String id;
    private int currentPoistion;

    public Player(String id, int currentPoistion){
        this.id = id;
        this.currentPoistion = currentPoistion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCurrentPoistion() {
        return currentPoistion;
    }

    public void setCurrentPoistion(int currentPoistion) {
        this.currentPoistion = currentPoistion;
    }

}
