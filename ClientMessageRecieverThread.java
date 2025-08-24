import java.util.ArrayList;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.StringTokenizer;
import java.time.ZonedDateTime;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.net.SocketException;

class ClientMessageRecieverThread extends Thread{

	Socket clientSocket;
	DataInputStream dataInputStream;
	String serverResponse;
	static String unitSeprator = "@";
	

	
	ClientMessageRecieverThread(Socket clientSocket) throws Exception
	{
		this.clientSocket = clientSocket;
		dataInputStream = new DataInputStream(clientSocket.getInputStream());

	}

	public void run() 
	{
		while(!clientSocket.isClosed()){
			try{
				serverResponse = dataInputStream.readUTF();
				displayMessage();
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

	public String millisToHourAndMin(long milliseconds) {

    	ZonedDateTime messageTimeStamp = Instant.ofEpochMilli(milliseconds).atZone(ZoneId.systemDefault());
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
    	// return String.format("%d : %d",messageTimeStamp.getHour(),messageTimeStamp.getMinute());
    	return messageTimeStamp.format(formatter);
	}

	public void displayMessage() throws Exception
	{
		StringTokenizer stringTokenizer =  new StringTokenizer(serverResponse, unitSeprator,false);
		if(stringTokenizer.countTokens()==3){
			String messageClientName = stringTokenizer.nextToken();
			String messageText = stringTokenizer.nextToken();
			Long messageTimestamps = Long.valueOf(stringTokenizer.nextToken());	
			System.out.println(messageClientName+" @ "+millisToHourAndMin(messageTimestamps)+" ~ "+messageText);
		}
		else{
			System.out.println("Number of client message tokens are: "+stringTokenizer.countTokens());
		}
		
		
	}

	public String parseMessage() throws Exception
	{
			StringTokenizer stringTokenizer = new StringTokenizer(serverResponse,unitSeprator);
			stringTokenizer.nextToken();
			return stringTokenizer.nextToken();
	}

}