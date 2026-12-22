package POC;

import java.util.Scanner;

public class HumanManagementSystem {

    Scanner sc = new Scanner(System.in);

    // Employee details
    int Employee_ID;
    String Employee_Name;
    int Age;
    String Qualification;
    double Percentage;
    int Experience;
    int Backlogs;
    int Rating;

    // Salary details
    double BasicSalary;
    double HRA;
    double DA;
    double OtherAllowance;
    double Bonus;
    double GrossSalary;

    // Attendance details
    int Attendance;
    int Time;

    // Other details
    int DisciplinaryIssues;
    String Skill;
    double BonusPercentage;

    // 1. Employee Registration
    void EmployeeRegistration() {

        System.out.println("\n===== EMPLOYEE REGISTRATION =====");

        System.out.println("ENTER EMPLOYEE ID");
        Employee_ID = sc.nextInt();

        System.out.println("ENTER EMPLOYEE NAME");
        sc.nextLine();
        Employee_Name = sc.nextLine();

        System.out.println("ENTER AGE");
        Age = sc.nextInt();

        System.out.println("ENTER QUALIFICATION");
        Qualification = sc.next();

        System.out.println("ENTER PERCENTAGE");
        Percentage = sc.nextDouble();

        System.out.println("ENTER EXPERIENCE");
        Experience = sc.nextInt();

        System.out.println("ENTER BACKLOGS");
        Backlogs = sc.nextInt();

        System.out.println("ENTER RATING");
        Rating = sc.nextInt();

        System.out.println("Employee Registration Completed");
    }

    // 2. Employee Eligibility
    void EmployeeEligibility() {

        System.out.println("\n===== EMPLOYEE ELIGIBILITY =====");

        if (Age >= 18 && Age <= 35) {

            if (Qualification.equalsIgnoreCase("BTech") ||
                Qualification.equalsIgnoreCase("MCA")) {

                if (Percentage >= 60) {

                    if (Backlogs == 0) {
                        System.out.println("Eligible for Job");
                    }
                    else {
                        System.out.println("Backlogs not allowed");
                    }
                }
                else {
                    System.out.println("Percentage not sufficient");
                }
            }
            else {
                System.out.println("Qualification not eligible");
            }
        }
        else {
            System.out.println("Age not eligible");
        }
    }

    // 3. Salary Calculation
    void SalaryCalculation() {

        System.out.println("\n===== SALARY CALCULATION =====");

        System.out.println("ENTER BASIC SALARY");
        BasicSalary = sc.nextDouble();

        System.out.println("ENTER DA");
        DA = sc.nextDouble();

        System.out.println("ENTER OTHER ALLOWANCE");
        OtherAllowance = sc.nextDouble();

        if (BasicSalary < 20000) {
            HRA = BasicSalary * 10 / 100;
        }
        else if (BasicSalary <= 40000) {
            HRA = BasicSalary * 15 / 100;
        }
        else {
            HRA = BasicSalary * 20 / 100;
        }

        System.out.println("HRA = " + HRA);

        System.out.println("DA = " + DA);

        System.out.println("Other Allowance = " + OtherAllowance);

        GrossSalary = BasicSalary + HRA + DA + OtherAllowance;

        System.out.println("Gross Salary = " + GrossSalary);
    }

    // 4. Bonus Calculation
    void BonusCalculation() {

        System.out.println("\n===== BONUS CALCULATION =====");

        if (Experience < 0) {
            System.out.println("Invalid Experience");
            BonusPercentage = 0;
        }
        else if (Experience < 1) {
            System.out.println("No Bonus");
            BonusPercentage = 0;
        }
        else if (Experience <= 3) {
            BonusPercentage = 5;
        }
        else if (Experience <= 6) {
            BonusPercentage = 10;
        }
        else {
            BonusPercentage = 15;
        }

        Bonus = BasicSalary * BonusPercentage / 100;

        System.out.println("Bonus Percentage = " + BonusPercentage);
        System.out.println("Bonus Amount = " + Bonus);

        GrossSalary = GrossSalary + Bonus;

        System.out.println("Gross Salary Including Bonus = " + GrossSalary);
    }

    // 5. Performance Evaluation
    void PerformanceEvaluation() {

        System.out.println("\n===== PERFORMANCE EVALUATION =====");

        if (Rating == 5) {
            System.out.println("Excellent");
        }
        else if (Rating == 4) {
            System.out.println("Very Good");
        }
        else if (Rating == 3) {
            System.out.println("Good");
        }
        else if (Rating == 2) {
            System.out.println("Average");
        }
        else if (Rating == 1) {
            System.out.println("Poor");
        }
        else {
            System.out.println("Invalid Rating");
        }
    }

    // 6. Leave Approval
    void LeaveApproval() {

        System.out.println("\n===== LEAVE MANAGEMENT =====");

        System.out.println("ENTER AVAILABLE LEAVES");
        int AvailableLeaves = sc.nextInt();

        System.out.println("ENTER REQUESTED LEAVE DAYS");
        int LeaveDays = sc.nextInt();

        System.out.println("MANAGER APPROVAL (yes/no)");
        String ManagerApproval = sc.next();

        if (LeaveDays > 0) {

            if (LeaveDays <= AvailableLeaves) {

                if (ManagerApproval.equalsIgnoreCase("yes")) {

                    System.out.println("Leave Approved");

                    AvailableLeaves -= LeaveDays;

                    System.out.println("Remaining Leaves = " + AvailableLeaves);
                }
                else {
                    System.out.println("Manager Rejected Leave");
                }
            }
            else {
                System.out.println("Insufficient Leave Balance");
            }
        }
        else {
            System.out.println("Invalid Leave Days");
        }
    }

    // 7. Attendance Management
    void AttendanceManagement() {

        System.out.println("\n===== ATTENDANCE MANAGEMENT =====");

        System.out.println("ENTER ATTENDANCE PERCENTAGE");
        Attendance = sc.nextInt();

        System.out.println("ENTER CHECK-IN TIME (HHMM)");
        Time = sc.nextInt();

        if (Attendance >= 0 && Attendance <= 100) {

            if (Attendance >= 90) {
                System.out.println("Excellent Attendance");
            }
            else if (Attendance >= 75) {
                System.out.println("Good Attendance");
            }
            else if (Attendance >= 60) {
                System.out.println("Average Attendance");
            }
            else {
                System.out.println("Poor Attendance");
            }
        }
        else {
            System.out.println("Invalid Attendance Percentage");
        }

        if (Time >= 0 && Time <= 2359 &&
            Time % 100 < 60 && Time / 100 < 24) {

            if (Time < 930) {
                System.out.println("On Time");
            }
            else if (Time == 930) {
                System.out.println("Check-in at 9:30 AM");
            }
            else {
                System.out.println("Late");
            }
        }
        else {
            System.out.println("Invalid Check-in Time");
        }
    }

    // 8. Employee Promotion
    void EmployeePromotion() {

        System.out.println("\n===== EMPLOYEE PROMOTION =====");

        System.out.println("ENTER DISCIPLINARY ISSUES");
        DisciplinaryIssues = sc.nextInt();

        if (Experience >= 3) {

            if (Rating >= 4) {

                if (DisciplinaryIssues == 0) {

                    if (Attendance >= 90) {

                        System.out.println("Eligible for Promotion");

                    }
                    else {
                        System.out.println("Attendance is insufficient");
                    }
                }
                else {
                    System.out.println("Disciplinary issues found");
                }
            }
            else {
                System.out.println("Performance is insufficient");
            }
        }
        else {
            System.out.println("Experience is insufficient");
        }
    }

    // 9. Department Allocation
    void DepartmentAllocation() {

        System.out.println("\n===== DEPARTMENT ALLOCATION =====");

        System.out.println("ENTER YOUR SKILL");
        Skill = sc.next();

        if (Skill.equalsIgnoreCase("Java")) {
            System.out.println("Department: Development");
        }
        else if (Skill.equalsIgnoreCase("SQL")) {
            System.out.println("Department: Database");
        }
        else if (Skill.equalsIgnoreCase("Testing")) {
            System.out.println("Department: Quality Assurance");
        }
        else if (Skill.equalsIgnoreCase("Communication")) {
            System.out.println("Department: HR");
        }
        else if (Skill.equalsIgnoreCase("Networking")) {
            System.out.println("Department: IT Support");
        }
        else {
            System.out.println("Department: Unassigned");
        }
    }

    // 10. Employee Report
    void EmployeeReport() {

        System.out.println("\n========== EMPLOYEE REPORT ==========");

        System.out.println("Employee ID       : " + Employee_ID);
        System.out.println("Employee Name     : " + Employee_Name);
        System.out.println("Age               : " + Age);
        System.out.println("Qualification     : " + Qualification);
        System.out.println("Percentage        : " + Percentage);
        System.out.println("Experience        : " + Experience);
        System.out.println("Backlogs          : " + Backlogs);
        System.out.println("Rating            : " + Rating);

        System.out.println("------------------------------------");

        System.out.println("Basic Salary      : " + BasicSalary);
        System.out.println("HRA               : " + HRA);
        System.out.println("DA                : " + DA);
        System.out.println("Other Allowance   : " + OtherAllowance);
        System.out.println("Bonus             : " + Bonus);
        System.out.println("Gross Salary      : " + GrossSalary);

        System.out.println("------------------------------------");

        System.out.println("Attendance        : " + Attendance + "%");
        System.out.println("Disciplinary Issues: " + DisciplinaryIssues);
        System.out.println("Skill             : " + Skill);

        System.out.println("====================================");
    }

    // Main Method
    public static void main(String[] args) {

        HumanManagementSystem h = new HumanManagementSystem();

        h.EmployeeRegistration();

        h.EmployeeEligibility();

        h.SalaryCalculation();

        h.BonusCalculation();

        h.PerformanceEvaluation();

        h.LeaveApproval();

        h.AttendanceManagement();

        h.EmployeePromotion();

        h.DepartmentAllocation();

        h.EmployeeReport();

        h.sc.close();
    }
}
