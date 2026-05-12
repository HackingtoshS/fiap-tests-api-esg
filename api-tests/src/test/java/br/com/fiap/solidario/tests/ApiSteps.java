package br.com.fiap.solidario.tests;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.io.IOException;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiSteps {
    private static Response response;

    @BeforeAll
    public static void beforeAll() throws IOException {
        TestServer.start();
        RestAssured.baseURI = TestServer.baseUrl();
    }

    @AfterAll
    public static void afterAll() throws IOException {
        TestServer.stop();
    }

    @Dado("que a API mock do Solidar IO está disponível")
    public void queAApiMockDoSolidarIoEstaDisponivel() {
        Response healthResponse = RestAssured.given()
                .accept(ContentType.JSON)
                .when()
                .get("/api/health");
        assertThat(healthResponse.statusCode(), equalTo(200));
        assertThat(healthResponse.jsonPath().getString("status"), equalTo("UP"));
    }

    @Quando("realizo uma requisição GET para {string}")
    public void realizoUmaRequisicaoGetPara(String endpoint) {
        response = RestAssured.given()
                .accept(ContentType.JSON)
                .when()
                .get(endpoint);
    }

    @Quando("realizo uma requisição POST para {string} com o corpo:")
    public void realizoUmaRequisicaoPostParaComOCorpo(String endpoint, String body) {
        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(body)
                .when()
                .post(endpoint);
    }

    @Então("o status code deve ser {int}")
    public void oStatusCodeDeveSer(Integer expectedStatusCode) {
        assertThat(response.statusCode(), equalTo(expectedStatusCode));
    }

    @Então("a resposta deve respeitar o schema {string}")
    public void aRespostaDeveRespeitarOSchema(String schemaFile) {
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/" + schemaFile));
    }

    @Então("o corpo da resposta deve conter o campo {string} com valor {string}")
    public void oCorpoDaRespostaDeveConterOCampoComValor(String field, String expectedValue) {
        assertThat(response.jsonPath().getString(field), equalTo(expectedValue));
    }

    @Então("o corpo da resposta deve conter o campo {string}")
    public void oCorpoDaRespostaDeveConterOCampo(String field) {
        assertThat(response.jsonPath().get(field), notNullValue());
    }
}
