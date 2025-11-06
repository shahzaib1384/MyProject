
package com.mycompany.sportsmanagementsystem;

import java.util.ArrayList;


class Team {
    String teamName;
    String teamID;
    
    private ArrayList<Athlete> players;

    public Team(String teamName, String teamID) {
        this.teamName = teamName;
        this.teamID = teamID;
        this.players = new ArrayList<>();
    }

      public Team() {
        this.players = new ArrayList<>();
    }

    public void addPlayer(Athlete player) {
        players.add(player);
    }

    public void removePlayer(Athlete player) {
        players.remove(player);
    }

    public String getTeamName() {
        return teamName;
    }

    public String getTeamID() {
        return teamID;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public void setTeamID(String teamID) {
        this.teamID = teamID;
    }

    public ArrayList<Athlete> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Athlete> players) {
    if (this.players == null) {
        this.players = new ArrayList<>();
    }
    this.players.addAll(players);
}

    
    public String getPlayersAsString() {
        StringBuilder playerString = new StringBuilder();
        for (Athlete player : players) {
            playerString.append(player.getName()).append(", ");
        }
        if (playerString.length() > 2) {
            playerString.setLength(playerString.length() - 2);
        }
        return playerString.toString();
    }
}

