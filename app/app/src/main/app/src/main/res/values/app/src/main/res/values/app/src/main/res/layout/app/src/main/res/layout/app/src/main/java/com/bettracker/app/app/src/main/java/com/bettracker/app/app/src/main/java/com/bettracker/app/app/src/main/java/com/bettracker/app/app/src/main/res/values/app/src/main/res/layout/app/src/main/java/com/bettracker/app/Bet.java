package com.bettracker.app;

public class Bet {

    private String id;
    private String sportType;
    private String league;
    private String team1;
    private String team2;
    private String selectedOutcome;
    private double odds;
    private double amount;
    private String status; // "pending", "win", "loss"
    private String date;

    public Bet(String id, String sportType, String league, String team1,
               String team2, String selectedOutcome, double odds,
               double amount, String status, String date) {
        this.id = id;
        this.sportType = sportType;
        this.league = league;
        this.team1 = team1;
        this.team2 = team2;
        this.selectedOutcome = selectedOutcome;
        this.odds = odds;
        this.amount = amount;
        this.status = status;
        this.date = date;
    }

    public String getId() { return id; }
    public String getSportType() { return sportType; }
    public String getLeague() { return league; }
    public String getTeam1() { return team1; }
    public String getTeam2() { return team2; }
    public String getSelectedOutcome() { return selectedOutcome; }
    public double getOdds() { return odds; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getDate() { return date; }

    public void setStatus(String status) { this.status = status; }

    public double getPotentialWin() {
        return amount * odds;
    }

    public double getProfit() {
        if ("win".equals(status)) {
            return (amount * odds) - amount;
        } else if ("loss".equals(status)) {
            return -amount;
        }
        return 0;
    }
}
