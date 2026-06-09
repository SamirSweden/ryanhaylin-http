import com.ryanhaylin.http.RyanHaylin;

public class Main  {
    public static void main(String[] args)  {
     String API_URL = "https://jsonplaceholder.typicode.com/users";

        try{

            String resp = new RyanHaylin()
                    .url(API_URL)
                    .method("GET")
                    .send();
            System.out.println(resp);

        }catch (Exception e){
            System.out.println("Request error " + e.getMessage());
        }

    }
}