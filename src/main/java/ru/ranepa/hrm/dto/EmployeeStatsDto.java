package ru.ranepa.hrm.dto;

public class EmployeeStatsDto {
    private double averageSalary;
    private EmployeeResponseDto topEarner;

    public EmployeeStatsDto() {}

    public EmployeeStatsDto(double averageSalary, EmployeeResponseDto topEarner) {
        this.averageSalary = averageSalary;
        this.topEarner = topEarner;
    }

    public double getAverageSalary() { return averageSalary; }
    public void setAverageSalary(double averageSalary) { this.averageSalary = averageSalary; }

    public EmployeeResponseDto getTopEarner() { return topEarner; }
    public void setTopEarner(EmployeeResponseDto topEarner) { this.topEarner = topEarner; }
}