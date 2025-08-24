import java.util.Scanner;
import java.net.Socket;

class MultiThreadedClient{
	Socket socket;
	String clientName;

	MultiThreadedClient() throws Exception
	{
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter your Name: ");
		clientName = scanner.nextLine();
		if(clientName.isEmpty())
			throw new RuntimeException("The name field cannot be empty. Please provide a valid name...");

		System.out.println("\n");
		socket = new Socket("localhost",8000);
		Thread clientMessageSenderThread = new ClientMessageSenderThread(socket,clientName);
		Thread clientMessageRecieverThread = new ClientMessageRecieverThread(socket);
		clientMessageSenderThread.start();
		clientMessageRecieverThread.start();

	}

	public void exitOnConnectionClose(){
		while(true){
			if(socket.isClosed())
				System.exit(0);
			try{
				Thread.sleep(1000);
			}
			catch(Exception e){
				throw new RuntimeException(e);
			}
		}
	}
	public static void main(String[] args) throws Exception
	{
		MultiThreadedClient client = new MultiThreadedClient();
		client.exitOnConnectionClose();

	}
}