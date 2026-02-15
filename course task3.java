import java.util.Scanner;

public class course {
      private String courseCode;
    private  String courseName;
    private int creditHrs;

    public course() {

    }
    public course(String code,String name,int hrs) {
        this.courseCode = code ;
        this.courseName = name ;
        this.creditHrs = hrs ;
    }

    void details(){


        System.out.println("course code is"+courseCode);
        System.out.println("course name is"+courseName);
        System.out.println("course credit hours are"+creditHrs);
        System.out.println("\n");


    }




    public static void main(String []args)
    {
        Scanner sc= new Scanner(System.in);


      System.out.println("enter course1 details");

        System.out.println("\nenter course code");
       String code1=sc.nextLine();
        System.out.println("\nenter course name");
          String name1=sc.nextLine();
        System.out.println("\nenter course credit hrs");
          int hr1=sc.nextInt();
          sc.nextLine();
        course c1=new course(code1,name1,hr1);



        System.out.println("enter course2 details");

        System.out.println("enter course code");
        String code2=sc.nextLine();
        System.out.println("enter course name");
        String name2=sc.nextLine();
        System.out.println("enter course credit hrs");
        int hr2=sc.nextInt();
        sc.nextLine();
        course c2=new course(code2,name2,hr2);

        c1.details();
       c2.details();


    }
}
