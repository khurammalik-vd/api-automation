package files;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.io.File;

import static io.restassured.RestAssured.given;

public class BugTest {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://rahulshettyacademy-team.atlassian.net/";

        // Create Jira Issue
        String createIssueResponse = given()
                .header("Authorization", "Basic YOUR_TOKEN")
                .body("{\n" +
                        "    \"fields\": {\n" +
                        "       \"project\": {\n" +
                        "          \"key\": \"SCRUM\"\n" +
                        "       },\n" +
                        "       \"summary\": \"Website items are not working- automation Rest Assured\",\n" +
                        "       \"issuetype\": {\n" +
                        "          \"name\": \"Bug\"\n" +
                        "       }\n" +
                        "   }\n" +
                        "}")
                .log().all()
                .when()
                .post("rest/api/3/issue")
                .then()
                .log().all()
                .assertThat().statusCode(201)
                .extract().response().asString();

        JsonPath js = new JsonPath(createIssueResponse);
        String issueId = js.getString("id");

        System.out.println("Issue ID: " + issueId);

        // Add attachment
        given()
                .header("X-Atlassian-Token", "no-check")
                .header("Authorization", "Basic YOUR_TOKEN")
                .pathParam("key", issueId)
                .multiPart("file", new File("/Users/khuramshazad/Downloads/sample.jpg"))
                .log().all()
                .when()
                .post("rest/api/3/issue/{key}/attachments")
                .then()
                .log().all()
                .assertThat().statusCode(200);

    }
}