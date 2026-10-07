package code;
import code.Pet;

public class Dog extends Pet {
    public Dog(String _name){
        super(_name, petType.DOG, 50, 40, 60, 50, "source/dog.png");
    }

    public void Sleep(){
        this.energy+=25;
        this.mood+=10;
    }
    
    public void Shower(){
        this.energy-=10;
        this.hygiene+=25;
        this.mood-=15;
    }
}
