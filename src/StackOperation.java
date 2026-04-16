
import java.util.Scanner;


public class StackOperation {
    int top=-1;
    String []items=new String[5];
    Scanner sc=new Scanner(System.in);
        Scanner se=new Scanner(System.in);

    public static void main(String[] args)
    {
        StackOperation a=new StackOperation();
        a.menu();
    }
    void menu()

{

boolean result=true;

do{

System.out.println("choose any one.");

System.out.println("1.push");

System.out.println("2.pop");

System.out.println("3.peek");

System.out.println("4.exit");

int chosen=sc.nextInt();

if(chosen==1)

{

System.out.print("enter the Item :");

String name=se.nextLine();

push(name);

}

else if(chosen==2)

{

pop();

}

else if(chosen==3)

{

peek();

}

else

{

System.out.println("exitttt");

result=false;

}

}while(result);
        
}
    void push(String itemname)

{

if(top==3)

{

System.out.println("full");

}

else

{

top++;

items[top]=itemname;

}

}

void pop()

{

if(top==-1)

{

System.out.println("empty");

}

else

{

System.out.println(items[top]+" is deletd");

top--;

}

}
void peek()

{

for (int i = top; i >=0; i--) {

System.out.println(items[i]);

}

}
}

