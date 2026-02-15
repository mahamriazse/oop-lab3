import java.util.Scanner;
public class computer {
         int id;
         String pType;
         int ramSize;
         String opSys;

         public computer(){

         }
        public computer(int no,String p,int ram,String s){
            this.id=no;
            this.pType=p;
            this.ramSize=ram;
            this.opSys=s;


        }
         void display(){
             System.out.println("system id is "+id);
             System.out.println("proccesor type is "+pType);
             System.out.println("ram size is "+ramSize+"gb");
             System.out.println("operating system is "+opSys);
             System.out.println("\n");

         }
         public static void main(String[] args){
             Scanner sc= new Scanner(System.in);

            System.out.println("enter comp1 details");

            System.out.println("enter system id");
             int no1=sc.nextInt();
             sc.nextLine();
             System.out.println("enter processor type");
             String p1=sc.nextLine();
             System.out.println("enter ram size");
             int ram1=sc.nextInt();
             sc.nextLine();
             System.out.println("enter operating system");
             String s1=sc.nextLine();

             computer c1=new computer(no1,p1,ram1,s1);

             System.out.println("enter comp2 details");

             System.out.println("enter system id");
             int no2=sc.nextInt();
             sc.nextLine();
             System.out.println("enter processor type");
             String p2=sc.nextLine();
             System.out.println("enter ram size");
             int ram2=sc.nextInt();
             sc.nextLine();
             System.out.println("enter operating system");
             String s2=sc.nextLine();

             computer c2=new computer(no2,p2,ram2,s2);
             c1.display();
             c2.display();




         }
}
