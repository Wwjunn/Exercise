package Exercise_12;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        FileOutputStream fos = null;
        
        try{
            fos = new FileOutputStream("test.txt");
            
            String message = "Hello Java IO";
            byte[] bytes = message.getBytes();
            
            fos.write(bytes);          
            
            System.out.println("The data has been successfully soldered into the hard drive!");
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }finally{
            try{
                if(fos != null){
                    fos.close();
                    System.out.println("The output stream shut off safely");
                }
            }catch(IOException e){
                e.printStackTrace();
            }
        }
    }
}
