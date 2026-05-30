package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

    // --- Q1 Addition tests ---
    @Test
    public void testAddNormalValues() {
        Assert.assertEquals(7.0, MathQuestionService.q1Addition("3", "4"), 0);
    }

    @Test
    public void testAddFirstEmpty() {
        Assert.assertEquals(0.0, MathQuestionService.q1Addition("", "4"), 0);
    }

    @Test
    public void testAddSecondEmpty() {
        Assert.assertEquals(0.0, MathQuestionService.q1Addition("3", ""), 0);
    }

    @Test
    public void testAddBothEmpty() {
        Assert.assertEquals(0.0, MathQuestionService.q1Addition("", ""), 0);
    }

    @Test
    public void testAddNonNumeric() {
        Assert.assertEquals(0.0, MathQuestionService.q1Addition("abc", "4"), 0);
    }

    @Test
    public void testAddNegativeNumbers() {
        Assert.assertEquals(-1.0, MathQuestionService.q1Addition("-3", "2"), 0);
    }

    // --- Q2 Subtraction tests ---
    @Test
    public void testSubNormalValues() {
        Assert.assertEquals(5.0, MathQuestionService.q2Subtraction("9", "4"), 0);
    }

    @Test
    public void testSubFirstEmpty() {
        Assert.assertEquals(0.0, MathQuestionService.q2Subtraction("", "4"), 0);
    }

    @Test
    public void testSubNonNumeric() {
        Assert.assertEquals(0.0, MathQuestionService.q2Subtraction("abc", "4"), 0);
    }

    @Test
    public void testSubNegativeResult() {
        Assert.assertEquals(-2.0, MathQuestionService.q2Subtraction("3", "5"), 0);
    }

    // --- Q3 Multiplication tests ---
    @Test
    public void testMulNormalValues() {
        Assert.assertEquals(12.0, MathQuestionService.q3Multiplication("3", "4"), 0);
    }

    @Test
    public void testMulByZero() {
        Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("5", "0"), 0);
    }

    @Test
    public void testMulFirstEmpty() {
        Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("", "4"), 0);
    }

    @Test
    public void testMulNonNumeric() {
        Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("abc", "4"), 0);
    }
}