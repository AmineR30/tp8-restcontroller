package ma.rest.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MsBanqueApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getComptesReturnsJsonAndXml() {
        HttpHeaders jsonHeaders = new HttpHeaders();
        jsonHeaders.setAccept(List.of(MediaType.APPLICATION_JSON));
        ResponseEntity<String> jsonResp = restTemplate.exchange(
                "/banque/comptes", HttpMethod.GET, new HttpEntity<>(jsonHeaders), String.class);
        assertThat(jsonResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(jsonResp.getBody()).contains("EPARGNE").contains("COURANT");

        HttpHeaders xmlHeaders = new HttpHeaders();
        xmlHeaders.setAccept(List.of(MediaType.APPLICATION_XML));
        ResponseEntity<String> xmlResp = restTemplate.exchange(
                "/banque/comptes", HttpMethod.GET, new HttpEntity<>(xmlHeaders), String.class);
        assertThat(xmlResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(xmlResp.getBody()).contains("<List>").contains("<type>");
    }

    @Test
    void swaggerOpenApiEndpointWorks() {
        ResponseEntity<String> resp = restTemplate.getForEntity("/v3/api-docs", String.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody()).contains("/banque/comptes");
    }
}

