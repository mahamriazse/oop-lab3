import java.util.Scanner;

public class mobile {
    String brandname;
    String modal;
    double price;

    mobile(){

    }
    mobile(String brandname,String modal,double price){
        this.brandname=brandname;
        this.modal=modal;
        this.price=price;


    }
    public void display(){
        System.out.println("brandname is "+brandname);
        System.out.println("modal is "+modal);
        System.out.println("price is "+price);


    }
    public void main(String[] args){
        Scanner sc=new Scanner(System.in);
        mobile m1 =new mobile();


        System.out.println("enter mobile brandname");
          String b= sc.nextLine();

          System.out.println("enter mobile modal");
         String m=sc.nextLine();

         System.out.println("enter mobile price");
         double p=sc.nextInt();


        mobile m2=new mobile(b,m,p);
        System.out.println("default values set by constructor ");

        m1.display();
       System.out.println("entered data ");
        m2.display();


    }
}
