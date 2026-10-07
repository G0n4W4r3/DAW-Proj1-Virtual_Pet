package code;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;

public class PetGame {
    public enum Action {
        NONE, SLEEP, PLAY, EAT, CLEAN, ATTACK
    }

    private static final Map<String, Function<String, Pet>> PET_REGISTRY = new HashMap<>();

    static {
        PET_REGISTRY.put("DOG", Dog::new);
        PET_REGISTRY.put("CAT", Cat::new);
    }

    private final Pet pet;
    private Action lastAction = Action.NONE;

    private final LocalDateTime birthTime;
    private LocalDateTime deathTime;

    public PetGame(String typeId, String name) {
        Function<String, Pet> factory = PET_REGISTRY.getOrDefault(typeId.toUpperCase(), Dog::new);
        this.pet = factory.apply(name);
        this.birthTime = LocalDateTime.now();
        initStats();
    }

    private void initStats() {
        Random random = new Random();
        pet.energy = random.nextInt(21) + 40;
        pet.hygiene = random.nextInt(21) + 40;
        pet.mood = random.nextInt(21) + 40;
        pet.weight = random.nextInt(21) + 40;
    }

    public void applyPassiveDecay() {
        int dEnergy = 2, dHygiene = 2, dMood = 2, dWeight = 1;

        switch (lastAction) {
            case EAT -> { dEnergy = 1; dWeight = 0; }
            case SLEEP -> { dEnergy = 0; dMood = 3; }
            case PLAY -> { dEnergy = 3; dMood = 1; }
            case CLEAN -> { dHygiene = 0; }
            case ATTACK -> { dEnergy = 3; dMood = 3; }
            case NONE -> {}
        }

        pet.energy -= dEnergy;
        pet.hygiene -= dHygiene;
        pet.mood -= dMood;
        pet.weight -= dWeight;

        if (!isAlive() && deathTime == null) {
            deathTime = LocalDateTime.now();
        }
    }

    public boolean isAlive() {
        boolean alive = check(pet.energy) && check(pet.hygiene) && check(pet.mood) && check(pet.weight);
        if (!alive && deathTime == null) {
            deathTime = LocalDateTime.now();
        }
        return alive;
    }

    private boolean check(int val) {
        return val > 0 && val < 100;
    }

    public void sleep() {
        pet.Sleep();
        lastAction = Action.SLEEP;
    }

    public void play() {
        pet.Play();
        lastAction = Action.PLAY;
    }

    public void eat() {
        pet.Eat();
        lastAction = Action.EAT;
    }

    public void clean() {
        pet.Shower();
        lastAction = Action.CLEAN;
    }

    public boolean attack(int attacks) {
        pet.Fight(attacks);
        lastAction = Action.ATTACK;

        boolean won = new Random().nextBoolean();
        if (won) {
            pet.energy = Math.min(90, pet.energy + attacks * 10);
            pet.hygiene = Math.min(90, pet.hygiene + attacks * 10);
            pet.mood = Math.min(90, pet.mood + attacks * 10);
            pet.weight = Math.min(90, pet.weight + attacks * 5);
        }
        return won;
    }

    public String getRipMessage(String template) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String bStr = birthTime.format(fmt);
        String dStr = (deathTime != null ? deathTime : LocalDateTime.now()).format(fmt);
        return String.format(template, bStr, dStr);
    }

    public String getName() { return pet.name; }
    public String getTypeName() { return pet.getClass().getSimpleName(); }
    public String getImagePath() { return pet.imagePath; }
    public int getEnergy() { return pet.energy; }
    public int getHygiene() { return pet.hygiene; }
    public int getMood() { return pet.mood; }
    public int getWeight() { return pet.weight; }
}