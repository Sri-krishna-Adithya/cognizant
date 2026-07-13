package week_1;
/*
1. Understanding Recursion

Recursion is a programming technique in which a method calls itself to solve a problem. A recursive function consists of:

Base Case: Stops the recursion.
Recursive Case: Calls itself with a smaller or simpler input.

Recursion simplifies problems that can be broken down into smaller subproblems.

2. Java Implementation

Assume the future value grows at a fixed rate each year.

Formula:

Future Value=Present Value×(1+Growth Rate)
n

Recursive relation:

FV(n)=FV(n−1)×(1+Growth Rate) */

class FinancialForecasting {

    // Recursive method to calculate future value
    static double futureValue(double presentValue, double growthRate, int years) {

        // Base Case
        if (years == 0)
            return presentValue;

        // Recursive Case
        return futureValue(presentValue, growthRate, years - 1) * (1 + growthRate);
    }

    public static void main(String[] args) {

        double presentValue = 10000;
        double growthRate = 0.10;   // 10%
        int years = 5;

        double result = futureValue(presentValue, growthRate, years);

        System.out.printf("Future Value after %d years = %.2f", years, result);
    }
}