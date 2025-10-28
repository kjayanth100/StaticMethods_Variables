public class CurrencyConvertor{
static double dollarRate=84.5;
public static void convertToINR(double usd){
System.out.println(usd*dollarRate);
}
public static void main(String[] args){
convertToINR(500);
convertToINR(1000);
convertToINR(2);
}
}