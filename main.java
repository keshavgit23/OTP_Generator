import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import java.util.Random;
import java.util.Scanner;

public class OTP_Supplier {
    public static void main(String[] args){
        Supplier<String>otpSupplier=()->{
            Random random = new Random();
            int otp = 100 + random.nextInt(900);

            return String.valueOf(otp);
        };
       
        Map<Integer,String>otpMap=new HashMap<>();
        Scanner sc = new Scanner(System.in);
        for(int transactionID=1;transactionID<=4;transactionID++)
        {
            String otp = otpSupplier.get();
            otpMap.put(transactionID,otp);

            System.out.println("OTP for transaction:" + transactionID+" is "+otp);

            System.out.print("Enter OTP for transaction " + transactionID + ": ");
            String userInput = sc.nextLine();

            if(userInput.equals(otpMap.get(transactionID))){
                System.out.println("Transaction " + transactionID + " Successful!");
            } else {
                System.out.println("Invalid OTP for transaction " + transactionID);
            }

            System.out.println("---------------------------");
        }

        sc.close();

    }


}
