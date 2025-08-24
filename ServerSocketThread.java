import java.util.ArrayList;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.StringTokenizer;

class ServerSocketThread extends Thread{

	Socket socket;
	DataInputStream dataInputStream;
	DataOutputStream dataOutputStream;
	DataOutputStream dataOutputStreamServerSocket;
	ArrayList<Socket> serverSocketPool;
	String clientPayload;
	static String unitSeprator = "@";

	ServerSocketThread(Socket socket, ArrayList<Socket> serverSocketPool) throws Exception
	{
		this.socket = socket;
		this.serverSocketPool = serverSocketPool;
		dataInputStream = new DataInputStream(socket.getInputStream());
		dataOutputStream = new DataOutputStream(socket.getOutputStream());
	}


	public void run()
	{
		boolean isConnectionAlive = true;  // not clear
		while(isConnectionAlive){
			try{
				clientPayload = dataInputStream.readUTF();
				if(parseClientMessage().compareTo("exit")==0)
				{
				
					serverSocketPool.remove(socket);
					socket.close();
					isConnectionAlive = false;
					continue;
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
				throw new RuntimeException(e);
			}		

			for(Socket serverSocket:serverSocketPool){

				if(serverSocket.equals(this.socket))
					continue;
				
				try{
					dataOutputStreamServerSocket = new DataOutputStream(serverSocket.getOutputStream());
					dataOutputStreamServerSocket.writeUTF(clientPayload);
					dataOutputStreamServerSocket.flush();
				}
				catch(Exception e)
				{
					e.printStackTrace();
					throw new RuntimeException(e);
				}
			}
		}
			
	}


	public String parseClientMessage() throws Exception
	{
			StringTokenizer stringTokenizer = new StringTokenizer(clientPayload,unitSeprator);
			stringTokenizer.nextToken();
			return stringTokenizer.nextToken();
	}

}

