import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ApiTestingExercise {

    @BeforeAll
    static void setUp(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test @Order(1) @Tag("positiv")
    @DisplayName("GET /posts")
    void getAllPosts(){
        given()
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", greaterThan(50))
                .body("[51].id", equalTo(52))
                .body("[61].userId",equalTo(7))
                .body("[88].title", not(emptyOrNullString()));
    }

    @Test @Order(2) @Tag("positiv")
    @DisplayName("GET /posts/1")
    void getByID(){
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()",not(greaterThan(5)))
                .body("userId", equalTo(1))
                .body("id", equalTo(1))
                .body("title", not(emptyOrNullString()))
                .body("body", not(emptyOrNullString()));
    }

    @Test @Order(3) @Tag("positiv")
    @DisplayName("GET /posts/1/comments")
    void getCommentsPosts(){
        given()
                .when()
                .get("/posts/1/comments")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", greaterThan(0))
                .body("[3].id", equalTo(4))
                .body("[3].email", containsString("@"));
    }

@Test @Order(4) @Tag("positiv")
@DisplayName("GET /comments?postId=1")
    void getComments(){
        given()
                .queryParam("postId",1)
                .when()
                .get("/comments")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()",greaterThan(0))
                .body("postId", everyItem(equalTo(1)))
                .body("email", everyItem(containsString("@")));
    }

@Test @Order(5) @Tag("positiv")
@DisplayName("POST")
void createPost(){
        String body = """
                {
                "title": "foooo",
                "body": "barman",
                "userId": 1
                }
                """;
        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body("id",equalTo(101))
                .body("title",equalTo("foooo"))
                .body("body",equalTo("barman"))
                .body("userId",equalTo(1));
}

@Test @Order(6) @Tag("positiv")
@DisplayName("PUT")
    void createPut(){
        String body = """
                {
                "id": 1,
                "title": "new title",
                "body": "new body",
                "userId": 1
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("title",equalTo("new title"))
                .body("body", equalTo("new body"))
                .body("userId", equalTo(1));
}

@Test @Order(7) @Tag("positiv")
@DisplayName("PATCH")
    void createPatch(){
        String patch = """
                {
                "body": "Patched body"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(patch)
                .when()
                .patch("/posts/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("body", equalTo("Patched body"));
}

@Test @Order(8) @Tag("positiv")
@DisplayName("DELETE")
    void createDel(){
        given()
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
}

@Test @Order(9) @Tag("negativ")
@DisplayName("Neg GET /posts")
    void createWrongPosts(){
        given()
                .when()
                .get("/postsSsSs")
                .then()
                .statusCode(404)
                .contentType(ContentType.JSON);

}


}
