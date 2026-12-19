package com.bettracker.app;

public class Event {

    private String league;
    private String time;
    private String team1;
    private String team2;
    private double odds1;
    private double oddsX;
    private double odds2;
    private String sportType;

    public Event(String league, String time, String team1, String team2,
                 double odds1, double oddsX, double odds2, String sportType) {
        this.league = league;
        this.time = time;
        this.team1 = team1;
        this.team2 = team2;
        this.odds1 = odds1;
        this.oddsX = oddsX;
        this.odds2 = odds2;
        this.sportType = sportType;
    }

    public String getLeague() { return league; }
    public String getTime() { return time; }
    public String getTeam1() { return team1; }
    public String getTeam2() { return team2; }
    public double getOdds1() { return odds1; }
    public double getOddsX() { return oddsX; }
    public double getOdds2() { return odds2; }
    public String getSportType() { return sportType; }
}
