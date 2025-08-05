import java.util.*;

public class HDFCTrainingApp
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Employee details
        System.out.println("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Employee ID: ");
        String empIdStr = sc.nextLine();

        System.out.println("Enter Employee Department: ");
        String dept = sc.nextLine();

        boolean valid = EmployeeUtils.validateID(empIdStr);
        int empId = valid?Integer.parseInt(empIdStr):0;

        Employee emp = new Employee(empId, name, dept);
        emp.showDetails();
        System.out.println("Valid ID: " + valid);


        // Training Module
        TrainingModule tm =  new TrainingModule("Java Basics", 10);
        emp.module = tm;
        tm.showModule();

        //Bonus Calculation
        System.out.println("Bonus (base 5000): " + emp.calculateBonus(5000));
        System.out.println("Bonus (base 5000, rating 5): " + emp.calculateBonus(5000, 5));

        //String analysis

        StringAnalyzer sa = new StringAnalyzer();
        sa.reverseSentence("Welcome to HDFC Life");
        sa.compareStrings("HDFC", "hdfc");

        // 1D Array
        int[] scores = {78 ,90, 67 ,82 ,85};
        int sum = 0,max= scores[0], min= scores[0];
        for(int s: scores)
        {
            sum += s;
            if(s > max)max = s;
            if(s < min)min = s;
        }
        double avg = (double)sum/scores.length;
        System.out.println("Scores:" + Arrays.toString(scores).replaceAll("[\\[\\],]", ""));
        System.out.println("Average:" + avg+ "|Max: " + max + "|Min:" + min);


        // 2D Multiplication Table
        System.out.println("Multiplication Table");
        for(int i = 1; i<= 3; i++)
        {
            for(int j = 1; j<=3; j++)
            {
                System.out.print(i*j + "");

            }
            System.out.println();
        }


        int sumargs =0;
        for(String arg: args)
        {
            sumargs += Integer.parseInt(arg);
        }
        System.out.println("Sum from args: " + sumargs);

    }
}
