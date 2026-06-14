import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PetStoreTest {

    @Test
    public void checkAddPetWithEmptyBody(){
        given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .body("")
                .log().all()
        .when()
                .post("/pet")
        .then()
                .log().all()
                .statusCode(405)
                .body("code", equalTo(405))
                .body("type", equalTo("unknown"))
                .body("message", equalTo("no data"));
    }
    @Test
    public void checkCRUD(){

        //CREATE
     long id =   given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .body("{\n" +
                        "    \"category\": {\n" +
                        "    \"id\": 0,\n" +
                        "    \"name\": \"Tomas\"\n" +
                        "  },\n" +
                        "  \"name\": \"cat\",\n" +
                        "  \"photoUrls\": [\n" +
                        "    \"www.avito.ru\"\n" +
                        "  ],\n" +
                        "  \"tags\": [\n" +
                        "    {\n" +
                        "      \"id\": 0,\n" +
                        "      \"name\": \"street\"\n" +
                        "    }\n" +
                        "  ],\n" +
                        "  \"status\": \"available\"\n" +
                        "}")
                .log().all()
                .when()
                .post("/pet")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .path("id");

//READ
        given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .pathParam("id", id)
                .log().all()
                .when()
                .get("/pet/{id}")
                .then()
                .log().all()
                .statusCode(200);

//DELETE
        given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .pathParam("id", id)
                .log().all()
                .when()
                .delete("/pet/{id}")
                .then()
                .log().all()
                .statusCode(200);
    }
}