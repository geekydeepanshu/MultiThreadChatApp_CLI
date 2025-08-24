import java.util.ArrayList;
import java.net.Socket;
import java.net.ServerSocket;

class MultiThreadedServer{
	ServerSocket serverSocket;
	ArrayList<Socket> serverSocketPool;

	MultiThreadedServer() throws Exception
	{
		serverSocket = new ServerSocket(8000);
		serverSocketPool = new ArrayList<Socket>();

	}

	public static void main(String[] args) throws Exception
	{
		MultiThreadedServer multiThreadedServer =  new MultiThreadedServer();
		System.out.println("Server started succesfully!");
		multiThreadedServer.listenConnection();
	}


	public void listenConnection(){
			while(true){
				try{
					Socket socket = serverSocket.accept();
					serverSocketPool.add(socket);
					Thread serverSocketThread =  new ServerSocketThread(socket,serverSocketPool);
					serverSocketThread.start();
					System.out.println("client connected! ");
				}
				catch(Exception e)
				{
					e.printStackTrace();
					throw new RuntimeException(e);
				}	
		}
	}

}