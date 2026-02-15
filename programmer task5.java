import java.util.Scanner;

public class programmer {
      int id;
      String name;
      String lang;
      int probsol;

     programmer(int id,String name,String lang,int sol){
         this.id=id;
         this.name=name;
         this.lang=lang;
         this.probsol=sol;


     }



    void updateProbSol(int addProb){
         probsol += addProb;

     }

     public void display(){
         System.out.println("programmer id is "+id);
         System.out.println("programmer name is "+name);
         System.out.println("preffered programming language is "+lang);
         System.out.println("no of solved problems is"+probsol);


     }

     public static void main(String []args){
         Scanner sc= new Scanner(System.in);

         System.out.println("input data");
         System.out.println("enter id");
         int id=sc.nextInt();
         sc.nextLine();

         System.out.println("enter name");
         String name=sc.nextLine();

         System.out.println("enter preffered language");
         String lang=sc.nextLine();

         System.out.println("enter no of problems solved");
         int sol=sc.nextInt();
         sc.nextLine();


         programmer p1=new programmer(id ,name,lang,sol);
         p1.display();


         System.out.println("enter addition no of problems solved");
         int addProb=sc.nextInt();

         p1.updateProbSol(addProb);

         System.out.println("details after updating no of problems solved");


         p1.display();







     }

}
