public class PostfixEvaluator {

    public static int evaluate(String expression) {
        MyStack stack = new MyStack(100);

        String[] tokens = expression.split(" ");

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") ||
                    token.equals("*") || token.equals("/")) {
                int b = stack.pop();
                int a = stack.pop();
                int result = 0;

                if (token.equals("+")) {
                    result = a + b;
                } else if (token.equals("-")) {
                    result = a - b;
                } else if (token.equals("*")) {
                    result = a * b;
                } else if (token.equals("/")) {
                    result = a / b;
                }

                stack.push(result);
            }
            else {
                int num = Integer.parseInt(token);
                stack.push(num);
            }
        }

        return stack.pop();
    }

    public static void main(String[] arguments) {
        String expr1 = "5 3 +";
        System.out.println(expr1 + " = " + evaluate(expr1));

        String expr2 = "5 3 + 2 *";
        System.out.println(expr2 + " = " + evaluate(expr2));

        String expr3 = "10 2 /";
        System.out.println(expr3 + " = " + evaluate(expr3));

        String expr4 = "4 5 + 7 2 - *";
        System.out.println(expr4 + " = " + evaluate(expr4));
    }
}
