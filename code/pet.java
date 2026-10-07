package code;

enum petType{
    DOG,
    CAT
}

public class Pet {
    protected String name;
    protected petType type;
    protected int energy;
    protected int hygiene;
    protected int mood;
    protected int weight;
    protected String imagePath;
    
    public Pet(String _name, petType _type, int _energy, int _hygiene, int _mood, int _weight, String _imagePath){
        this.name = _name;
        this.type = _type;
        this.energy = _energy;
        this.hygiene = _hygiene;
        this.mood = _mood;
        this.weight = _weight;
        this.imagePath = _imagePath;
    }

    public void Sleep(){}

    public void Shower(){}

    public void Play(){
        this.energy-=20;
        this.mood+=20;
        this.weight-=10;
    }

    public void Eat(){
        this.energy+=10;
        this.hygiene-=15;
        this.weight+=10;
    }

    public void Fight(int _attacks){
        for(int attempts = 0; attempts < _attacks; attempts++){
            this.energy-=3;
            this.hygiene-=3;
            this.mood-=3;
        }
    }
}
