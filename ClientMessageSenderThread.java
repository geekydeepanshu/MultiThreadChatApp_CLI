import java.util.Scanner;
import java.util.ArrayList;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.time.Instant;
import java.net.SocketException;

class ClientMessageSenderThread extends Thread{

	Socket clientSocket;
	DataOutputStream dataOutputStream;
	Scanner scanner;
	String clientMessage="";
	String clientName;
	final static byte ESCAPE = (byte)31;

	ClientMessageSenderThread(Socket clientSocket, String clientName) throws Exception
	{
		this.clientSocket = clientSocket;
		this.clientName = clientName;
		dataOutputStream = new DataOutputStream(clientSocket.getOutputStream());
		scanner = new Scanner(System.in);
	}

	public void run()
	{
		String clientPayload;
		while(!clientSocket.isClosed()){
			clientMessage = scanner.nextLine();
			try{
				clientPayload = String.format("%s@%s@%d@",clientName,clientMessage,this.currentTimeInstance());
				dataOutputStream.writeUTF(clientPayload);
				dataOutputStream.flush();
				if(clientMessage.compareTo("exit")==0){
					dataOutputStream.close();
					clientSocket.close();
					// TODO: flow should be like inner object terminates outer object.
				}
			}
			catch(SocketException e){
				System.exit(0);
			}
			catch(Exception e){
				e.printStackTrace();
				throw new RuntimeException(e);
			}					
		}

	}

	public long currentTimeInstance(){
		return Instant.now().toEpochMilli();
	}

}	