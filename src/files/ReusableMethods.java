package files;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ReusableMethods {

    // For String response
    public static JsonPath rawToJson(String response){

        JsonPath js1 = new JsonPath(response);
        return js1;

    }

    // For Response object
    public static JsonPath rawToJson(Response response){

        JsonPath js1 = new JsonPath(response.asString());
        return js1;

    }
}