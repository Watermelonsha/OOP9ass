package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Drones {
    int id;
    String name;
    String color;
    double speed;
    int weight;

    public Drones() {
    }

    public Drones(String name, String color, double speed, int weight) {
        this.name = name;
        this.color = color;
        this.speed = speed;
        this.weight = weight;
        System.out.println("Drone created");
    }

    @JsonIgnore
    public String getValues() {
        return "Drone " + name + " color: " + color + " speed: " + speed + " weight: " + weight;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
}