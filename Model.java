public class Model {
  private final Viewer viewer;
  private final RPN rpn;

  private StringBuilder fullExpression;
  private StringBuilder current;

  private String lastOperator;
  private String lastOperand;
  private boolean lastWasEquals;
  private int openPerenthesis;

  public Model(Viewer viewer) {
    this.viewer = viewer;
    rpn = new RPN();
    current = new StringBuilder();
    fullExpression = new StringBuilder();
  }

  public void doAction(String text) {
    if (lastWasEquals) {
      if (text.equals("+") || text.equals("-") || text.equals("*") || text.equals("/")) {
        fullExpression.setLength(0);
        fullExpression.append(current);
        current.setLength(0);
        lastWasEquals = false;
      } else if (!text.equals("=")) {
        fullExpression.setLength(0);
        current.setLength(0);
        lastWasEquals = false;
      }
    }

    if (fullExpression.toString().equals("Ошибка") || fullExpression.toString().equals("Нельзя делить на 0")) {
      current.setLength(0);
      fullExpression.setLength(0);
    }

    if (text.equals("0") || text.equals("1") || text.equals("2") ||
        text.equals("3") || text.equals("4") || text.equals("5") ||
        text.equals("6") || text.equals("7") || text.equals("8") ||
        text.equals("9")) {
      if (lastWasEquals) {
        current.setLength(0);
        fullExpression.setLength(0);
        lastWasEquals = false;
      }
      if (0 < fullExpression.length() && fullExpression.charAt(fullExpression.length() - 1) == ')') {
        fullExpression.append('*');
      }
      if (current.length() == 0) {
        current.append(text);
      } else if (current.toString().equals("0")) {
        if (!text.equals("0")) {
          current.setLength(0);
          current.append(text);
        }
      } else if (current.charAt(0) == '0' && current.indexOf(".") == -1) {
        current.setLength(0);
        current.append(text);
      } else {
        current.append(text);
      }
    } else if (text.equals(",")) {
      if (lastWasEquals) {
        current.setLength(0);
        fullExpression.setLength(0);
        lastWasEquals = false;
      }

      if (current.length() == 0 && 0 < fullExpression.length()) {
        char lastChar = fullExpression.charAt(fullExpression.length() - 1);
        if (Character.isDigit(lastChar)) {
          current.append(lastChar);
          fullExpression.deleteCharAt(fullExpression.length() - 1);
        }
      }

      if (current.indexOf(".") == -1) {
        if (current.length() == 0) {
          current.append("0.");
        } else {
          current.append('.');
        }
      }
    } else if (text.equals("+") || text.equals("-") ||
               text.equals("*") || text.equals("/")) {
      lastWasEquals = false;
      if (0 < current.length()) {
        if (current.charAt(current.length() - 1) == '-') {
            current.setLength(0);
            fullExpression.setLength(0);
        } else {
          fullExpression.append(current).append(text);
          current.setLength(0);
        }
      } else if (0 < fullExpression.length() && isOperator(fullExpression.charAt(fullExpression.length() - 1))) {
            if (2 <= fullExpression.length() && fullExpression.charAt(fullExpression.length() - 2) == '(') {
              fullExpression.deleteCharAt(fullExpression.length() - 1);
            } else if (fullExpression.length() - 1 == 0) {
              fullExpression.setLength(0);
            } else fullExpression.setCharAt(fullExpression.length() - 1, text.charAt(0));
      } else if (0 < fullExpression.length()) {
        fullExpression.append(text);
      } else if (text.equals("-")) {
        current.append("-");
      }
    } else if (text.equals("(")) {
      lastWasEquals = false;
      openPerenthesis++;
      if (0 < current.length() || (0 < fullExpression.length() &&
          (Character.isDigit(fullExpression.charAt(fullExpression.length() - 1)) ||
           fullExpression.charAt(fullExpression.length() - 1) == ')'))) {
        if (current.length() == 1 && current.charAt(0) == '-') {
          fullExpression.append(current).append("(");
          current.setLength(0);
        } else {
          fullExpression.append(current).append("*");
          current.setLength(0);
          fullExpression.append("(");
        }
      } else {
        fullExpression.append("(");
      }
    } else if (text.equals(")")) {
      lastWasEquals = false;
      if (0 < openPerenthesis) {
        if (0 < current.length() || (0 < fullExpression.length() &&
            fullExpression.charAt(fullExpression.length() - 1) == ')')) {
          if (0 < current.length()) {
            fullExpression.append(current);
            current.setLength(0);
          }
          fullExpression.append(text);
          openPerenthesis--;
        }
      }
    } else if (text.equals("<=")) {
      lastWasEquals = false;
      if (0 < current.length()) {
        if (current.charAt(current.length() - 1) == ')') {
          openPerenthesis++;
        } else if (current.charAt(current.length() - 1) == '(') {
          openPerenthesis--;
        }
        current.deleteCharAt(current.length() - 1);
      } else if (0 < fullExpression.length()) {
        if (fullExpression.charAt(fullExpression.length() - 1) == ')') {
          openPerenthesis++;
        } else if (fullExpression.charAt(fullExpression.length() - 1) == '(') {
          openPerenthesis--;
        }
        fullExpression.deleteCharAt(fullExpression.length() - 1);
      }
    } else if (text.equals("C")) {
      fullExpression.setLength(0);
      current.setLength(0);
      lastOperator = "";
      lastOperand = "";
      lastWasEquals = false;
      openPerenthesis = 0;
    } else if (text.equals("=")) {
      if (fullExpression.length() == 0 && (current.length() == 0 || current.toString().equals("0"))) {
        viewer.update("", "0");
        return;
      }

      if (current.toString().equals("Нельзя делить на 0") || current.toString().equals("Ошибка")) {
        lastWasEquals = false;
        openPerenthesis = 0;
        fullExpression.setLength(0);
        current.setLength(0);
        return;
      }

      if (current.length() == 0 &&
          0 < fullExpression.length() &&
          isOperator(fullExpression.charAt(fullExpression.length() - 1))) {
        fullExpression.deleteCharAt(fullExpression.length() - 1);
      }

      String currentResultAsString = current.toString();

      if (lastWasEquals && 0 < lastOperator.length() && 0 < lastOperand.length()) {
        fullExpression.setLength(0);
        fullExpression.append(currentResultAsString);
        if (lastOperator.equals("+") && lastOperand.startsWith("-")) {
          fullExpression.append(lastOperand);
        } else {
          fullExpression.append(lastOperator).append(lastOperand);
        }
      }  else if(!fullExpression.toString().equals(current.toString())) {
        fullExpression.append(current);
        String expression = fullExpression.toString();
        int openParenthesisCount = 0;
        int lastOperatorIndex = -1;
        for (int i = expression.length() - 1; 0 <= i; i--) {
          char c = expression.charAt(i);
          if (c == ')') {
            openParenthesisCount++;
          } else if (c == '(') {
            openParenthesisCount--;
          } else if (isOperator(c) && openParenthesisCount == 0) {
            lastOperatorIndex = i;
            break;
          }
        }

        if (lastOperatorIndex != -1) {
          lastOperator = String.valueOf(expression.charAt(lastOperatorIndex));
          String initialLastOperand = expression.substring(lastOperatorIndex + 1);
          lastOperand = initialLastOperand;
        } else {
          lastOperator = "";
          lastOperand = "";
        }
      } else {
        return;
      }
      int openCount = 0;
      for (int i = 0; i < fullExpression.length(); i++) {
        if (fullExpression.charAt(i) == '(') {
          openCount++;
        } else if (fullExpression.charAt(i) == ')') {
          openCount--;
        }
      }
      while (0 < openCount) {
        fullExpression.append(')');
        openCount--;
      }

      try {
        String expressionForCalc = fullExpression.toString().replace(',', '.');
        double result = rpn.getResult(new StringBuilder(expressionForCalc));

        if (!lastWasEquals && 0 < lastOperator.length() && 0 < lastOperand.length()) {
          if (lastOperand.startsWith("(") && lastOperand.endsWith(")")) {
            StringBuilder operandExpr = new StringBuilder(lastOperand);
            double operandResult = rpn.getResult(operandExpr);
            lastOperand = formatResult(operandResult);
          }
        }
        current.setLength(0);
        current.append(formatResult(result));
        lastWasEquals = true;
      } catch (ArithmeticException e) {
        current.setLength(0);
        current.append("Нельзя делить на 0");
        lastWasEquals = true;
      } catch (Exception e) {
        current.setLength(0);
        current.append("Ошибка");
        lastWasEquals = true;
      }
      openPerenthesis = 0;
    }

    String displayFull;
    String displayCurrent;

    if (lastWasEquals) {
      displayFull = fullExpression.toString().replace('.', ',');
    } else {
      String currentLine = current.toString();
      if (currentLine.equals("Нельзя делить на 0") || currentLine.equals("Ошибка")) {
        displayFull = fullExpression.toString().replace('.', ',');
      } else {
        displayFull = fullExpression.toString().replace('.', ',') + currentLine.replace('.', ',');
      }
    }
    displayFull = displayFull.replace('.', ',');

    displayCurrent = current.length() == 0 ? "0" : current.toString().replace('.', ',');

    viewer.update(displayFull, displayCurrent);
  }

  private String formatResult(double value) {
    value = Math.round(value * 1e10) / 1e10;
    if (value == (long) value) {
      System.out.println("Result: " + String.valueOf((long) value));
      System.out.println("___");
      return String.valueOf((long) value);
    } else {
      String result = String.valueOf(value);
      if (result.contains(".")) {
        result = result.replaceAll("0+$", "").replaceAll("\\.$", "");
      }
      System.out.println("Result: " + result);
      System.out.println("___");
      return result;
    }
  }

  private boolean isOperator(char c) {
    return c == '+' || c == '-' || c == '*' || c == '/';
  }
}
