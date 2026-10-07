package code;
import code.Pet;

public class Cat extends Pet {
    public Cat(String _name){
        super(_name, petType.CAT, 50, 60, 40,50, "source/cat.png");
    }

    public void Sleep(){
        this.energy+=20;
        this.mood+=10;
    }
    
    public void Shower(){
        this.energy-=5;
        this.hygiene+=25;
        this.mood+=5;
    }
}