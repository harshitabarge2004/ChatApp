
package chatapp;

import java.net.*;
import java.io.*;

public class Client {
     Socket s;
       BufferedReader in; //for reading 
       PrintWriter out; //for writing
    public Client(){
        try{
            System.out.println("Sending the request");
             s = new Socket("127.0.0.1", 7777);
             System.out.println("Connection done!!!");
             
             in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             out = new PrintWriter(s.getOutputStream());
             read();
             write();
        }
      catch(Exception e){
          e.printStackTrace();
      }
    }
    public void read(){
        Runnable r1=()->{
         try{
             while(true){
                 String msg = in.readLine();
                if(msg.equals("exit")){
                    System.out.println("The chat ended by server");
                    break;
                }
                 System.out.println("Server: "+msg);
                 
             }
             
         }catch(Exception e){
             e.printStackTrace();
         }
        };
        new Thread(r1).start();
    }
    
    public void write(){
         Runnable r2=()->{
          try{
              while(true){
         BufferedReader cmsg = new BufferedReader(new InputStreamReader(System.in));/*System.in for taking raw 
         byte input from keyword and InputStreamReader convert the raw byte stream into readable data         
         */
             String content = cmsg.readLine();
             out.println(content);
             out.flush();
        }
            }catch(Exception e){
       e.printStackTrace();
    }
    
    
};
new Thread(r2).start();
}
        
    public static void main(String[] args){
        System.out.println("This is Client.....");
        new Client();
       }
}
