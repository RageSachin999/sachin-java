import java.util.*;

class ParenthesesCheck {
    char arr[];
    int top;
    int max;

    ParenthesesCheck(int size) {
        arr = new char[size];
        max = size;
        top = -1;
    }

    void push(char ch) {
        if (top == max - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = ch;
    }

    char pop() {
        if (top == -1) {
            return '\0';
        }
        return arr[top--];
    }

    char peek() {
        if (top == -1) {
            return '\0';
        }
        return arr[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }

    boolean checkBalanced(String exp) {
        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                push(ch);
            } 
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (isEmpty()) {
                    return false;
                }

                if (!isMatching(peek(), ch)) {
                    return false;
                }

                pop();
            }
        }

        return isEmpty();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an expression: ");
        String exp = sc.nextLine();

        ParenthesesCheck s = new ParenthesesCheck(exp.length());

        if (s.checkBalanced(exp)) {
            System.out.println("Parentheses are well-balanced.");
        } else {
            System.out.println("Parentheses are not well-balanced.");
        }

        sc.close();
    }
}