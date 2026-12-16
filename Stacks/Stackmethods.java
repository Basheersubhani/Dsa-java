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
    void display()
    {
        if(top==-1)
        {
            System.out.println("Stackunderflow");
        }
        else
        {
            for(int i=top;i>=0;i--)
            {
                System.out.println(stack[i] + " ");
            }
            System.out.println(" ");
        }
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
    }
}
