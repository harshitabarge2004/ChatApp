package chatapp;
import java.net.*;
import java.io.*;
public final class Server {
     ServerSocket sr;
       Socket s;
       BufferedReader in; //for reading 
       PrintWriter out; //for writing
   public Server(){
     
       try
       {
           sr = new ServerSocket(7777);
           System.out.println("Server is waiting for client ");
           s = sr.accept(); // accept the request from client and give the socket object
             System.out.println("Connection done ");
           
             in = new BufferedReader(new InputStreamReader(s.getInputStream())); /*
             InputStreamReader convert the raw byte stream into readable data
             */
             out = new PrintWriter(s.getOutputStream());
           
             read();
             
             write();
       }catch(Exception e){
           e.printStackTrace();
       }
     

   }
   public void read() {
    Runnable r1 = () -> {
        try {
            String msg;
            while ((msg = in.readLine()) != null) {
                if (msg.equals("exit")) {
                    System.out.println("Chat ended from client side.");
                    break;
                }
                System.out.println("Client: " + msg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    };

    new Thread(r1).start();  // <-- Don’t forget this line
}


   
public void write(){
Runnable r2 = ()->{
    try{
        while(true){
         BufferedReader smsg = new BufferedReader(new InputStreamReader(System.in));/*System.in for taking raw 
         byte input from keyword and InputStreamReader convert the raw byte stream into readable data         
         */
             String content = smsg.readLine();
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
       System.out.println("This is server ... about to start ");
       new Server();
       
   }
    
}
