
package com.mycompany.sportsmanagementsystem;

import java.util.Random;

public class Match{
    private String matchNumber;
    private String Date;
    private String Stadium;
    private Team team1;
    private Team team2;
    private String teamResult;

    public Match(String matchNumber, String Date, String Stadium, Team team1, Team team2, String teamResult) {
        this.matchNumber = matchNumber;
        this.Date = Date;
        this.Stadium = Stadium;
        this.team1 = team1;
        this.team2 = team2;
        this.teamResult = teamResult;
    }

    public Match() {
    }

    public String getMatchNumber() {
        return matchNumber;
    }

    public String getDate() {
        return Date;
    }

    public String getStadium() {
        return Stadium;
    }

    public Team getTeam1() {
        return team1;
    }

    public Team getTeam2() {
        return team2;
    }

    public String getTeamResult() {
        return teamResult;
    }

    public void setMatchNumber(String matchNumber) {
        this.matchNumber = matchNumber;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public void setStadium(String Stadium) {
        this.Stadium = Stadium;
    }

    public void setTeam1(Team team1) {
        this.team1 = team1;
    }

    public void setTeam2(Team team2) {
        this.team2 = team2;
    }

    public void setTeamResult(String teamResult) {
        this.teamResult = teamResult;
    }
  
   
}



