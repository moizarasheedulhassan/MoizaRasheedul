public class Firstcode{
    public static void main (String args[]){
      System.out.println("First Java Code");
   //ADDRESS OF VARIABLE
      FirstcodeDemo s1=new FirstcodeDemo();
      System.out.println(s1);
   //AREA FINDING
      System.out.println(s1.Area);
  //GRADES CALCULATION
      int marks=88;
      if (marks>90)
      System.out.println("Grade=A");
      else if(marks>80)
      System.out.println("Grade=B");
      else if(marks>70)
      System.out.println("Grade=C");
      else if(marks>60)
      System.out.println("Grade=D");
      else
      System.out.println("Grade=E");
   //TABLE PRINTING
      int m=5;
      for(int i=1;i<=10;i++){
        System.out.println(m+" * "+i+" = "+m*i);}

     }
}