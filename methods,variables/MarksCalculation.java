public class MarksCalculation{
static int sub1=85;
static int sub2=90;
static int sub3=80;
public static int totalMarks(){
int total=sub1+sub2+sub3;
return total;
}
public static int averageMarks(){
int average=totalMarks()/3;
return average;

}
public static void main(String[] args){
System.out.println(totalMarks());
System.out.println(averageMarks());
}
}