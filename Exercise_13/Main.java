package Exercise_13;
import java.io.FileInputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        FileInputStream fis = null;
        
        try{
            fis = new FileInputStream("test.txt");
            
            byte[] bucket = new byte[1024];
            int length = fis.read(bucket);
            String result = new String(bucket, 0, length);
            
            System.out.println("The data that Java retrieves from the hard drive and translates itself is: " + result);
        }catch(IOException e){
            System.out.println("The file reading failed. Reason: " + e.getMessage());
        }finally{
            try{
                if(fis != null){
                    fis.close();
                    System.out.println("The input stream is safely shut off.");
                }
            }catch(IOException e){
                e.printStackTrace();
            }
        }
    }
}
