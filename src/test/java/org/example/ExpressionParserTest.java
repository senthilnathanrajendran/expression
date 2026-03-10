package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpressionParserTest {

    @Test
    void testCalculateWithValidExpressions() {
        var expressionParser = new ExpressionParser();
        assertEquals(5, expressionParser.calculate("2 + 3"));
        assertEquals(7, expressionParser.calculate("3 * 2 + 1"));
        assertEquals(0, expressionParser.calculate("3 * -2 + 6"));
        assertEquals(5, expressionParser.calculate("10 - 5"));
        assertEquals(5, expressionParser.calculate("20 / 4"));
        assertEquals(-2, expressionParser.calculate("-5 + 3"));
        assertEquals(15, expressionParser.calculate("10 - -5"));
        assertEquals(12, expressionParser.calculate("-3 * -4"));
        assertEquals(-5, expressionParser.calculate("-20 / 4"));
        assertEquals(14, expressionParser.calculate("2 + 3 * 4"));
        assertEquals(2, expressionParser.calculate("10 / 2 - 3"));
        assertEquals(-22, expressionParser.calculate("-10 + 5 * -2 - 8 / 4"));
        assertEquals(5, expressionParser.calculate("100 / 10 / 2"));
        assertEquals(24, expressionParser.calculate("2 * 3 * 4"));
        assertEquals(14, expressionParser.calculate("( 2 + 3 ) * 2 + 4"));
        assertEquals(20, expressionParser.calculate("2 * ( 3 + 7 )"));
        assertEquals(11, expressionParser.calculate("( 2 + 3 ) + ( 4 - 2 ) * 3"));
    }

    @Test
    void testCalculateWithInvalidParentheses() {
        var expressionParser = new ExpressionParser();
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("( 2 + 3"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("2 + 3 )"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("( ( 2 + 3 )"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("( 2 + 3 ) )"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("( )"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("( 2 + ( 3 * 4 )"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("2 + 3 ) * ( 4"));
    }

    @Test
    void testCalculateWithInvalidExpressions() {
        var expressionParser = new ExpressionParser();
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate(""));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("   "));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate(null));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("2 3"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("2 + 3 +"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("* 2 + 3"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("2 & 3"));
        assertThrows(IllegalArgumentException.class, () -> expressionParser.calculate("2 + abc"));
        assertThrows(ArithmeticException.class, () -> expressionParser.calculate("10 / 0"));
        assertThrows(ArithmeticException.class, () -> expressionParser.calculate("5 + 10 / 0"));
    }
}
