package Revision.MementoPattern;

public class Originator {
    private float health;
    private int power;

    public void fill(float health, int power){
        this.health += health;
        this.power += power;
    }

    public Momento save(){
        return new Momento(health, power);
    }

    public void restore(Momento momento){
        this.health = momento.getHealth();
        this.power = momento.getPower();
    }

    public float getHealth(){
        return this.health;
    }

    public int getPower(){
        return this.power;
    }

}
