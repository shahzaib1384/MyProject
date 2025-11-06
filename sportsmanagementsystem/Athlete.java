
package com.mycompany.sportsmanagementsystem;

class Athlete {
    private String name;
    private int age;
    private int playerNumber;

  
    private String position;
    private String game;
    
      public Athlete() {
    }
      
    public Athlete(String name, int age, int playerNumber, String position, String game) {
        this.name = name;
        this.age = age;
        this.playerNumber = playerNumber;
        this.position = position;
        this.game = game;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPlayerNumber(int playerNumber) {
        this.playerNumber = playerNumber;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    public String getPosition() {
        return position;
    }

    public String getGame() {
        return game;
    }
}
