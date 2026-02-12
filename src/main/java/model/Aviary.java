package model;

import animals.Animal;

import java.util.HashMap;
import java.util.Map;

public class Aviary<T extends Animal> {
    private Size size;
    private Map<String, T> aviaryMap = new HashMap<>();

    public Aviary(Size size) {
        this.size = size;
    }

    public void addAnimal(T animal) {
        if (animal.getSize() != size) {
            throw new WrongSizeException("Размер "+ animal.getName() + " отличается от размера вольера");
        }
        aviaryMap.put(animal.getName(), animal);
    }

    public T getAnimal(String name) {
        return aviaryMap.get(name);
    }

    public boolean removeAnimal(String name) {
        return aviaryMap.remove(name) != null;
    }
}