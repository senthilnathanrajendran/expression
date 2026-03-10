package org.example;

import java.util.ArrayList;
import java.util.List;

public class ExpressionParser {

    public int calculate(String expression) {

        validate(expression);

        expression = evaluateParentheses(expression);

        var elements = expression.split("\\s+");

        var numbers = new ArrayList<Integer>();
        var operators = new ArrayList<String>();

        try {
            numbers.add(Integer.parseInt(elements[0]));
            parseExpression(elements, numbers, operators);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number in expression");
        }
        return applyAdditionAndSubtraction(numbers, operators);
    }

    private void validate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        validateParentheses(expression);

        validateExpression(expression);
    }

    private void validateParentheses(String expression) {
        int count = 0;
        for (var c : expression.toCharArray()) {
            if (c == '(') {
                count++;
            } else if (c == ')') {
                count--;
            }
            if (count < 0) {
                throw new IllegalArgumentException("Missing opening parenthesis");
            }
        }
        if (count != 0) {
            throw new IllegalArgumentException("Missing closing parenthesis");
        }
    }

    private void validateExpression(String expression) {
        var elements = expression.replaceAll("[()]", "").trim().split("\\s+");
        if (elements.length % 2 == 0) {
            throw new IllegalArgumentException("Invalid expression");
        }
    }

    private String evaluateParentheses(String expression) {
        while (expression.contains("(")) {

            var closingIndex = expression.indexOf(')');
            var openingIndex = expression.lastIndexOf('(', closingIndex);

            var inner = expression.substring(openingIndex + 1, closingIndex).trim();
            var result = calculate(inner);

            expression = replaceWithResult(expression, openingIndex, closingIndex, result);
        }
        return expression;
    }

    private String replaceWithResult(String expression, int openingIndex, int closingIndex, int result) {
        var before = expression.substring(0, openingIndex);
        var after = expression.substring(closingIndex + 1);
        var newExpression = before + " " + result + " " + after;
        return newExpression.trim().replaceAll(" +", " ");
    }

    private void parseExpression(String[] elements, List<Integer> numbers, List<String> operators) {
        for (var i = 1; i < elements.length; i += 2) {
            var operator = elements[i];
            var right = Integer.parseInt(elements[i + 1]);

            validateOperator(operator);

            if (isMultiplicationOrDivision(operator)) {
                applyMultiplicationOrDivision(numbers, operator, right);
            } else {
                numbers.add(right);
                operators.add(operator);
            }
        }
    }

    private void validateOperator(String operator) {
        if (!operator.equals("+") && !operator.equals("-") && !operator.equals("*") && !operator.equals("/")) {
            throw new IllegalArgumentException("Invalid operator " + operator);
        }
    }

    private boolean isMultiplicationOrDivision(String operator) {
        return operator.equals("*") || operator.equals("/");
    }

    private void applyMultiplicationOrDivision(List<Integer> numbers, String operator, int right) {
        var left = numbers.removeLast();
        var result = evaluate(left, operator, right);
        numbers.add(result);
    }

    private int applyAdditionAndSubtraction(List<Integer> numbers, List<String> operators) {
        var result = numbers.getFirst();
        for (var i = 0; i < operators.size(); i++) {
            var operator = operators.get(i);
            var right = numbers.get(i + 1);
            result = evaluate(result, operator, right);
        }
        return result;
    }

    private int evaluate(int left, String operator, int right) {
        if (operator.equals("/") && right == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return switch (operator) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            case "/" -> left / right;
            default -> throw new IllegalStateException("Invalid operator " + operator);
        };
    }
}
