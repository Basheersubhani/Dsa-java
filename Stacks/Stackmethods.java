class Stack
{
    int size = 5;
    int stack[] = new int[size];
    int top = -1;
    void push(int data)
    {
        if (top == size - 1) {
            System.out.println("Overflow");
        } else {
            stack[++top] = data;
        }
    }
    int peak()
    {
        if (top == -1) {
            return -1;
        } else {
            return stack[top];
        }
    }
    boolean isempty()
    {
        if (top == -1) {
            return true;
        } else {
            return false;
        }
    }
     boolean isFull()
    {
        if(top==size-1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    void display()
    {
        if (top == -1) {
            System.out.println("Stackunderflow");
        } else {
            for (int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
            System.out.println(" ");
        }
    }
    int pop(int data)
    {
        int temp = -1;
        if (top == -1) {
            System.out.println("Underflow");
            return -1;
        } else {
            temp = stack[top];
            stack[top] = 0;
            top--;
        }
        return temp;
    }
    
}
public class Stackmethods {
    public static void main(String[] args) {
        Stack obj = new Stack();
        obj.push(10);
        obj.push(20);
        obj.push(30);
        obj.push(40);
        obj.push(50);
        obj.display();
        System.out.println("Deleted value is :"+obj.pop(50));
        obj.display();
        System.out.println(obj.peak());
        System.out.println(obj.isempty());
        System.out.println(obj.isFull());
    }
}
