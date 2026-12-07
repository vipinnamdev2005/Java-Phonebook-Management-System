import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.util.Map;
import java.util.HashMap;
import java.io.IOException;
import java.util.Scanner;

public class phone4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contect = new HashMap<>();
        while (true) {
            System.out.print("Enter name = ");
            String name = sc.nextLine();
            if (name.equals("exit")) {
                break;
            }
            System.out.print(" Enter number = ");
            String number = sc.nextLine();
            contect.put(name, number);
        }
        try {

            File phone = new File("test.txt");
            if (phone.createNewFile()) {
                System.out.println(" file created");
            } else {
                System.out.println(" File always");
            }

            FileWriter writer = new FileWriter("test.txt", true);

            for (Map.Entry<String, String> entry : contect.entrySet()) {
                writer.write("Name :" + entry.getKey() + " -->" + " number :" + entry.getValue() + "\n");

            }
            writer.close();
            System.out.println(" data save succesfully");

        } catch (Exception e) {
            System.out.println(" erroe");
        }
        try{

        File vipin = new File("test.txt");
        Scanner vv = new Scanner(vipin);
        System.out.println("Enter searching number");
        String searchName= sc.nextLine();
        boolean found=false;
        while (vv.hasNextLine()) {
            String data = vv.nextLine();
            if(data.contains("Name :"+searchName+ " -->")){
               String number= data.substring(data.indexOf("number :")+8);
                System.out.println("number :" + number);
                found = true;
               
            }
        } 
        if(!found){
            System.out.println("not found number");
        }
            // System.out.println(data);
        // }
        vv.close();
        sc.close();
    }catch(Exception e){
        System.out.println("error");
    }

    }

}
