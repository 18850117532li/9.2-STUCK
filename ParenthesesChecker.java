import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ParenthesesChecker {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            // 左括号入栈
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            // 右括号匹配
            else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (!isMatch(top, c)) return false;
            }
        }
        // 最终栈必须为空
        return stack.isEmpty();
    }

    private static boolean isMatch(char left, char right) {
        return (left == '(' && right == ')') ||
               (left == '[' && right == ']') ||
               (left == '{' && right == '}');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter parentheses string: ");
        String input = sc.nextLine();

        if (isValid(input)) {
            System.out.println("✅ Valid parentheses!");
        } else {
            System.out.println("❌ Invalid parentheses!");
        }
        sc.close();
    }
}