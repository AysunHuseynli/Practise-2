import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input1 = new Scanner(System.in);
        System.out.println("a daxil edin:");
        int a  = input1.nextInt();
        Scanner input2 = new Scanner(System.in);
        System.out.println("b daxil edin:");
        int b = input2.nextInt();
        Scanner input3 = new Scanner(System.in);
        System.out.println("c daxil edin:");
        int c = input3.nextInt();

        int diskriminant = b*b - 4*a*c;
        if(diskriminant<0){
            System.out.println("Diskriminant menfi oldugu ucun koku yoxdur");
        }
        if(diskriminant>0){
            double x1= (-b-Math.sqrt(diskriminant))/2*a;
            double x2 = (-b+Math.sqrt(diskriminant))/2*a;
            System.out.println("x1="+x1);
            System.out.println("x2="+x2);

        }
        if(diskriminant==0){
            double x3 = (-b+Math.sqrt(diskriminant))/2*a;
            System.out.println("2 beraber koku var: x1,x2="+x3);
        }

    }
}