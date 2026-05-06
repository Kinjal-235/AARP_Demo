package AARP_Package;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.MalformedURLException;
//import javax.net.ssl.HttpsURLConnection;
public class verifystatus {

	  private String errorMessage;
	    private int status;
	    private String url2Test;
	    String response = "";

	    public verifystatus(String url) {
	        url2Test = url;
	    }
	    public String getMessage() {
	        return errorMessage;
	    }

	    public int getStatus() {
	        return status;
	    }

	    public int testHttpConn() throws IOException {
	        String response = "";
	        try
	        {
	            URL url = new URL(url2Test);
	            HttpURLConnection httpConn = (HttpURLConnection) url.openConnection();
	            httpConn.connect();
	            response =httpConn.getResponseMessage();
	            status = httpConn.getResponseCode();
	            httpConn.disconnect();

	        }

	        catch(MalformedURLException e)

	        {errorMessage = e.toString();
	            System.out.println(e.toString());
	        }
	        return status;
	    }

}
