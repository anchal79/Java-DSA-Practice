import java.util.*;                 // whwnever scanner obect
public class JavaBasics {
    public static void main(String args[]) {
        
        Scanner sc=new Scanner(System.in);  // scanner obj

        System.out.println("enter a:");
        int a=sc.nextInt();

        System.out.println("enter b:");
        int b=sc.nextInt();

        System.out.println("enter operator:");
        char operator=sc.next().charAt(0);           //.chatAt(0) is for char input ...sirf pehle ka hota toh woh string input leta 
    

        switch(operator){
            case '+': System.out.println(a+b);
                    break;
            case'-': System.out.println(a-b);
                    break;
            case'*':System.out.println(a*b);
                    break;
            case'/': System.out.println(a/b);
                    break;
            case'%': System.out.println(a%b);
                    break;    
            default: System.out.println("wrong operatr");
                    break;   }
        


    }


}
//boilerplate code
