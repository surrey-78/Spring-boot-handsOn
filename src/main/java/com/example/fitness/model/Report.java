package com.example.fitness.model;

public class Report {
    private int caloriesBurned;
    private int exercisesCompleted;
    private String progressComparison;

    public Report() {
    }

    public Report(int caloriesBurned, int exercisesCompleted, String progressComparison) {
        this.caloriesBurned = caloriesBurned;
        this.exercisesCompleted = exercisesCompleted;
        this.progressComparison = progressComparison;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public int getExercisesCompleted() {
        return exercisesCompleted;
    }

    public void setExercisesCompleted(int exercisesCompleted) {
        this.exercisesCompleted = exercisesCompleted;
    }

    public String getProgressComparison() {
        return progressComparison;
    }

    public void setProgressComparison(String progressComparison) {
        this.progressComparison = progressComparison;
    }

    @Override
    public String toString() {
        return "Report{" +
                "caloriesBurned=" + caloriesBurned +
                ", exercisesCompleted=" + exercisesCompleted +
                ", progressComparison='" + progressComparison + '\'' +
                '}';
    }
}
