//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(8);
        stack.push(1);
        System.out.println();
        stack.printList();
        System.out.println();
        System.out.println("Min value is: " + stack.getMin());
        System.out.println();
        stack.pop();
        stack.printList();
        System.out.println();
        System.out.println("Min value is: " + stack.getMin());




    }
}