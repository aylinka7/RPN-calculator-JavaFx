public class RPN {

  public double getResult(StringBuilder expression) {
    return evaluate(convert(expression));
  }

  private double evaluate(String expr) {
    CustomStack stack = new CustomStack();
    String[] parts = expr.trim().split("\\s+");
    for (String token : parts) {
      if (isOperator(token)) {
        double b = (double) stack.pop();
        double a = (double) stack.pop();
        stack.push(calculate(a, b, token));
      } else {
        stack.push(Double.parseDouble(token));
      }
    }
    return (double) stack.pop();
  }

  private double calculate(double a, double b, String op) {
    if (op.equals("+")) {
      return a + b;
    } else if (op.equals("-")) {
      return a - b;
    } else if (op.equals("*")) {
      return a * b;
    } else if (op.equals("/")) {
      if (b == 0.0) {
        throw new ArithmeticException("Нельзя делить на 0");
      }
      return a / b;
    } else {
      throw new IllegalArgumentException("Неизвестный оператор " + op);
    }
  }

  private String convert(StringBuilder expression) {
    StringBuilder rpn = new StringBuilder();
    CustomStack operators = new CustomStack();
    int i = 0;

    while (i < expression.length()) {
      char currentChar = expression.charAt(i);

      if (Character.isWhitespace(currentChar)) {
        i++;
        continue;
      }

      if (Character.isDigit(currentChar)) {
        i = processNumber(i, expression, rpn);
        continue;
      }

      if (isOperator(currentChar)) {
        processOperator(i, currentChar, operators, rpn, expression);

      } else if (currentChar == '(') {
        if (i == 1) {
          rpn.append("1").append(' ');
          operators.push('*');
        }
        operators.push(currentChar);
        // System.out.println(rpn);

      } else if (currentChar == ')') {
        processClosingParanthesis(operators, rpn);
      }

      i++;
    }
    setRemainingOperators(operators, rpn);
    System.out.println("Postfix expression: " + rpn.toString());
    return rpn.toString();
  }

  private int processNumber(int i, StringBuilder expression, StringBuilder rpn) {
    int n = expression.length();
    StringBuilder buf = new StringBuilder();
    boolean seenDot = false;
    boolean seenExp = false;

    while (i < n) {
      char ch = expression.charAt(i);

      if (Character.isDigit(ch)) {
        buf.append(ch);
        i++;
        continue;
      }

      if (ch == '.' && !seenDot && !seenExp) {
        seenDot = true;
        buf.append(ch);
        i++;
        continue;
      }

      if ((ch == 'E' || ch == 'e') && !seenExp) {
        seenExp = true;
        buf.append('E');
        i++;
        if (i < n) {
          char sign = expression.charAt(i);
          if (sign == '+' || sign == '-') {
            buf.append(sign);
            i++;
          }
        }

        while (i < n && Character.isDigit(expression.charAt(i))) {
          buf.append(expression.charAt(i));
          i++;
        }
        break;
      }
      break;
    }
    rpn.append(buf).append(' ');
    return i;
  }

  private void processOperator(int i, char currentChar, CustomStack operators, StringBuilder rpn, StringBuilder expression) {
    if (rpn.length() == 0 || !operators.isEmpty() && expression.charAt(i - 1) == '(' && currentChar == '-'){
      rpn.append(currentChar);
      return;
    }
    while (!operators.isEmpty() &&
    ((Character) operators.peek()) != '(' &&
    precedence(currentChar) <= precedence((Character) operators.peek())) {
      rpn.append((Character) operators.pop()).append(' ');
    }
    operators.push(currentChar);
  }

  private void processClosingParanthesis(CustomStack operators, StringBuilder rpn) {
    while (!operators.isEmpty() && ((Character) operators.peek()) != '(') {
      rpn.append((Character) operators.pop()).append(' ');
    }
    if (!operators.isEmpty() && ((Character) operators.peek()) == '(') operators.pop();
  }

  private void setRemainingOperators(CustomStack operators, StringBuilder rpn) {
    while (!operators.isEmpty()) {
      char op = (Character) operators.pop();
      if (op != '(' && op != ')') rpn.append(op).append(' ');
    }
  }

  private boolean isOperator(char c) { return c == '+' || c == '-' || c == '*' || c == '/'; }
  private boolean isOperator(String s) { return "+-*/".contains(s); }
  private int precedence(char c) { return (c == '+' || c == '-') ? 1 : 2; }
}
