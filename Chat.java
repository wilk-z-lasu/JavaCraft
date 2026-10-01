import java.io.*;
import java.math.BigInteger;
import java.net.*;
import java.util.*;

public class Chat {

    //My first values
    // static BigInteger x1 = new BigInteger("122986291");//has to be prime, you can check if number is prime by typing: factor [number] in terminal on Linux(Mac in my case)
    // static BigInteger x2 = new BigInteger("128961229");//has to be prime, you can check if number is prime by typing: factor [number] in terminal on Linux(Mac in my case)
    // static BigInteger N = x1.multiply(x2);
    // static BigInteger phi = (x1.subtract(BigInteger.ONE)).multiply(x2.subtract(BigInteger.ONE));
    // static BigInteger e = new BigInteger("51329");//public key, has to be coprime with phi, but i just choose a small prime number for simplicity, you can check if number is prime by typing: factor [number] in terminal on Linux(Mac in my case)
    // static BigInteger d = e.modInverse(phi);//public key, this was suprinsingly easy, why did I design a way to get it using Fermat's little theorem????

    //New values for larger possible message
    static BigInteger x1 = new BigInteger("6908783834630751131822155870165697816971509985140284780276782159034143321735101771663042658820545124272432092023773059645773758932753572860897672816479719");//has to be prime, you can check if number is prime by typing: factor [number] in terminal on Linux(Mac in my case)
    static BigInteger x2 = new BigInteger("12695438389475040766195768683771355920712322494539006247014812556637283909024070386953697355669376112435370368066393073175888949657148759828479112522352253");//has to be prime, you can check if number is prime by typing: factor [number] in terminal on Linux(Mac in my case)
    static BigInteger N = x1.multiply(x2);
    static BigInteger phi = (x1.subtract(BigInteger.ONE)).multiply(x2.subtract(BigInteger.ONE));
    static BigInteger e = new BigInteger("65537");//public key, its public so i chosen widely used one
    static BigInteger d = e.modInverse(phi);//public key, this was suprinsingly easy, why did I design a way to get it using Fermat's little theorem????

    public static void main() {
        try {
            chatSession();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    public static boolean isRightFormat(String x)
    {
        // System.out.println("Checking format of: "+x);
        if(x.length()<3) return false;
        if(x.charAt(0)!='@') return false;
        char firstLetter = x.charAt(1);
        if((firstLetter<'a' || firstLetter>'z') && (firstLetter<'A' || firstLetter>'Z')) return false;
        boolean hasColon=false;
        for(int i=2;i+2<x.length();i++)//no empty message and no empty username
        {
            if(!hasColon && x.charAt(i)==' ') return false;
            if(x.charAt(i)==':') 
            {
                hasColon=true;
                if(x.charAt(i+1)!=' ') return false;
            }
            if(hasColon) break;
        }
        if(!hasColon) return false;
        else return true;
    }
    public static String getUserMessage(String m)
    {
        for(int i=0;i+4<m.length();++i)
            if(m.charAt(i)=='>' && m.charAt(i+1)=='>' && m.charAt(i+2)=='>')
                return m.substring(i+4);
        return "no message";
    }
    public static BigInteger textToInt(String x)
    {
        BigInteger ans = new BigInteger("0");
        for(int i=0;i<x.length();++i)
        {
            ans = ans.multiply(BigInteger.valueOf(256));
            ans = ans.add(BigInteger.valueOf(x.charAt(i)));
        }
        return ans;
    }
    public static String intToString(BigInteger x)
    {
        String ans="";
        while(x.compareTo(BigInteger.ZERO)>0)
        {
            ans = (char)(x.mod(BigInteger.valueOf(256)).intValue()) + ans;
            x = x.divide(BigInteger.valueOf(256));
        }
        return ans;
    }
    public static BigInteger encryptMessage(BigInteger x)
    {
        return x.modPow(e, N);//again so easy
    }
    public static BigInteger decryptMessage(BigInteger x)
    {
        return x.modPow(d, N);//again so easy
    }

    public static void chatSession() {
        // A chat session starts by connecting to the server's TCP/IP socket.
        // We also create a new Scanner, to receive chat messages from the local user
        // in order to forward them to the server.
        //
        // By allocating these resources in a "try" statement, we ensure they
        // are released when control exits this procedure. See
        // https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html
        //
        try (
            final var socket = new Socket("chat.bcs1110.svc.leastfixedpoint.nl", 5999);
        ) {
            final var inputFromUser = new Scanner(System.in);
            // If control reaches here, the socket exists and is connected. We
            // extract an *input stream*, for reading messages from the server, and
            // an *output stream*, for sending messages to the server.
            final var inputFromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            final var output = new PrintWriter(socket.getOutputStream());

            // Our chat system follows a very simple *communication protocol*.
            // https://en.wikipedia.org/wiki/Communication_protocol
            //
            // The first step in the protocol is for a connecting client to send
            // a "password" to access the server. It's not a big secret - it just
            // keeps opportunistic passers-by (e.g. AI crawler bots) out.
            output.println("F4EF9A36-5FCD-4D27-8A0A-FC7C77D3DBB2");
            output.flush();
            // Q. Why is this ^ `flush()` statement necessary?
            //    See https://stackoverflow.com/questions/2340106/what-is-the-purpose-of-flush-in-java-streams

            // After the password, the protocol proceeds *asynchronously*. The server
            // sends stuff to us when it has anything for us, and we send stuff to it
            // when we have anything to say. These can happen at any time. But in Java,
            // things happen one after the other! There's no notion of asynchronous
            // event! We *could* introduce threads or some other construct for representing
            // concurrent activity. (See https://en.wikipedia.org/wiki/Concurrency_(computer_science))
            //
            // But to keep it simple, THIS client program chooses to proceed in alternating
            // stages:
            //
            // 1 - "ping" the server, and print output we get back until we see the response to
            //     our "ping", indicating that there's nothing more to show just at the minute;
            // 2 - then, wait for input from the user.
            // 3 - send the message the user typed to the server, and loop back to the
            //     beginning again.
            //
            // We take special care not to send an empty line because that's what the protocol
            // uses to mean "ping"!
            //
            while (true) {
                // 1. Ping the server.
                output.println("");
                output.flush(); // Don't forget to actually send the output through!

                // 1(b). Collect responses until we see the one that specifically indicates
                // that the server has received and processed our "ping".
                while (true) {
                    var fromServer = inputFromServer.readLine();
                    if (fromServer == null) continue; // We get null if the server disconnects. //Mateusz's change 

                    if (fromServer.equals("+")) {
                        // Aha! The response to our ping! We're done with this round: move
                        // on to step 2.
                        break;
                    }

                    // Some other message from the server: just print it.
                    fromServer = getUserMessage(fromServer);
                    boolean isNumber = fromServer.length() > 0;
                    for(int i=0; i<fromServer.length(); i++)
                    {
                        if(fromServer.charAt(i) < '0' || fromServer.charAt(i) > '9')
                            isNumber = false;
                    }
                    if(!isNumber)
                    {
                        // System.out.println("Server response isn't a number");
                        continue;
                    }

                    // System.out.println("Message from server[encrypted]: " + fromServer);
                    fromServer = intToString(decryptMessage(new BigInteger(fromServer)));
                    // System.out.println("Message from server[decrypted]: " + textToInt(fromServer));
                    if(!fromServer.isEmpty() && isRightFormat(fromServer))
                        System.out.println(fromServer);
                    else
                        System.out.println("Wrong message format received from server");
                }

                // 2. Collect a line of input from the user.
                var messageToSend = inputFromUser.nextLine();
                if (messageToSend.equalsIgnoreCase("exit")) 
                    break;
                if (!messageToSend.equals("")) {
                    // 3. If it WASN'T a blank line, send it: it will be interpreted as
                    // a chat message.
                    if(isRightFormat(messageToSend))
                    {
                        // System.out.println("Message sent to server[before encription]: " + messageToSend);
                        messageToSend = encryptMessage(textToInt(messageToSend)).toString();
                        // System.out.println("Message sent to server[encrypted]: " + messageToSend);
                        output.println(messageToSend);
                        output.flush(); // Mateusz's code
                    }
                    else
                        System.out.println("Message is not in the right format. Please use @username: message");

                    // Q. What would happen if we DIDN'T take care not to send empty lines?
                    //    Hint: what does our code do if it sees two "ping" responses ("+" lines) in a row?
                }

                // 3(b). Loop back to step 1.
            }
        } catch (Throwable t) {
            // We are being very lazy here and not handling errors properly.
            // In a real program, we would want to handle errors relating to network
            // failure differently from errors relating to, say, errors we made in our
            // own program being signalled, or errors relating to collecting input from
            // the user.
            t.printStackTrace();
        }
    }
}
