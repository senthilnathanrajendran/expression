package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class ExpressionParser {

    public int calculate(String expression) {
        validate(expression);
        expression = evaluateParentheses(expression);
        expression = evaluateMultiplicationAndDivision(expression);
        return evaluateAdditionAndSubtraction(expression);
    }

    private void validate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        validateParentheses(expression);
        validateExpression(expression);
    }

    private void validateParentheses(String expression) {
        var count = 0;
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

    private String evaluateMultiplicationAndDivision(String expression) {
        var elements = new ArrayList<>(List.of(expression.split("\\s+")));
        while (true) {
            var index = IntStream.iterate(1, i -> i < elements.size(), i -> i + 2)
                    .filter(i -> elements.get(i).equals("*") || elements.get(i).equals("/"))
                    .findFirst()
                    .orElse(-1);
            if (index == -1) {
                break;
            }
            var left = Integer.parseInt(elements.get(index - 1));
            var operator = elements.get(index);
            var right = Integer.parseInt(elements.get(index + 1));
            var result = evaluate(left, operator, right);
            elements.subList(index - 1, index + 2).clear();
            elements.add(index - 1, String.valueOf(result));
        }
        return String.join(" ", elements);
    }

    private int evaluateAdditionAndSubtraction(String expression) {
        var elements = expression.split("\\s+");
        var result = Integer.parseInt(elements[0]);
        for (var i = 1; i < elements.length; i += 2) {
            var operator = elements[i];
            var right = Integer.parseInt(elements[i + 1]);
            validateOperator(operator);
            result = evaluate(result, operator, right);
        }
        return result;
    }


    private void validateOperator(String operator) {
        if (!operator.equals("+") && !operator.equals("-") && !operator.equals("*") && !operator.equals("/")) {
            throw new IllegalArgumentException("Invalid operator " + operator);
        }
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
