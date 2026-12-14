package Revision.MementoPattern;

public class Momento {
    private float health;
    private int power;

    public Momento(float health, int power){
        this.health = health;
        this.power = power;
    }

    public float getHealth(){
        return this.health;
    }

    public int getPower(){
        return this.power;
    }

}
