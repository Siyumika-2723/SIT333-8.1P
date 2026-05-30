package web.service;

public class MathQuestionService {

    /**
     * Calculate Q1 result (Addition).
     */
    public static double q1Addition(String number1, String number2) {
        if (number1 == null || number1.isEmpty() || 
            number2 == null || number2.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.valueOf(number1) + Double.valueOf(number2);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * Calculate Q2 result (Subtraction).
     */
    public static double q2Subtraction(String number1, String number2) {
        if (number1 == null || number1.isEmpty() || 
            number2 == null || number2.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.valueOf(number1) - Double.valueOf(number2);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * Calculate Q3 result (Multiplication).
     */
    public static double q3Multiplication(String number1, String number2) {
        if (number1 == null || number1.isEmpty() || 
            number2 == null || number2.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.valueOf(number1) * Double.valueOf(number2);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}