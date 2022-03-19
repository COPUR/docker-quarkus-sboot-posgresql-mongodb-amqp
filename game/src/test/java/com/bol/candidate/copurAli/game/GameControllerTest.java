package com.bol.candidate.copurAli.game;

import com.bol.candidate.copurAli.api.request.GameRequest;
import com.bol.candidate.copurAli.api.request.GameResponse;
import com.bol.candidate.copurAli.api.request.MoveRequest;
import com.bol.candidate.copurAli.data.enums.Turn;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.flapdoodle.embed.mongo.spring.autoconfigure.EmbeddedMongoAutoConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.web.client.RestTemplate;

import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.net.URI;
import java.net.URISyntaxException;



@EnableAutoConfiguration(exclude = EmbeddedMongoAutoConfiguration.class)
@Slf4j
@ActiveProfiles("test")
@DataMongoTest
//@ExtendWith(SpringExtension.class)
@DisplayName("GameControllerTest Integration Test")
//@SpringBootTest(webEnvironment= SpringBootTest.WebEnvironment.RANDOM_PORT)

public class GameControllerTest
    {
        @Autowired
        EmbeddedMongoAutoConfiguration embeddedMongoAutoConfiguration;

        @LocalServerPort
        int randomServerPort;



        private static String gameID;


        @Test
        public void testAddGameSuccess() throws URISyntaxException
        {
            RestTemplate restTemplate = new RestTemplate();

            final String baseUrl = "http://localhost:"+randomServerPort+"/v1/game/";
            URI uri = new URI(baseUrl);
            GameRequest gameRequest = new GameRequest("William", "Henry");

            HttpHeaders headers = new HttpHeaders();
            headers.set("X-COM-PERSIST", "true");
            ObjectMapper mapper = new ObjectMapper();
            HttpEntity<GameRequest> request = new HttpEntity<>(gameRequest, headers);

            ResponseEntity<String> result = restTemplate.postForEntity(uri, request, String.class);
            try {
              String resultString = result.getBody();
                assert resultString != null;
                Reader reader = new StringReader(resultString);

                GameResponse gameResponse= mapper.readValue(reader, GameResponse.class);
                   gameID=gameResponse.getGameId();

            } catch (IOException e) {
                e.printStackTrace();
            }


            //Verify request succeed
            Assertions.assertEquals(200, result.getStatusCodeValue());

        }
        private ObjectMapper createObjectMapper() {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

            return objectMapper;
        }
        private MappingJackson2HttpMessageConverter createMappingJacksonHttpMessageConverter() {

            MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
            converter.setObjectMapper(createObjectMapper());
            return converter;
        }

        //public RestTemplate createRestTemplate() {

            //RestTemplate restTemplate = new RestTemplate();
            //restTemplate.getMessageConverters().add(0, createMappingJacksonHttpMessageConverter());
        //}
      /*  @Test
        public void testAddGameMissingHeader() throws URISyntaxException
        {
            RestTemplate restTemplate = new RestTemplate();
            final String baseUrl = "http://localhost:"+randomServerPort+"/v1/game";
            URI uri = new URI(baseUrl);
            GameRequest gameRequest = new GameRequest("William", "Henry");
            HttpHeaders headers = new HttpHeaders();

            HttpEntity<GameRequest> request = new HttpEntity<>(gameRequest, headers);

            try
            {
                restTemplate.postForEntity(uri, request, String.class);
                Assertions.fail();
            }
            catch(HttpClientErrorException ex)
            {
                //Verify bad request and missing header
                Assertions.assertEquals(400, ex.getRawStatusCode());
                Assertions.assertEquals(true, ex.getResponseBodyAsString().contains("Missing request header"));
            }
        }

     /*   @Test
        public void testGetGameListSuccessWithHeaders() throws URISyntaxException
        {
            RestTemplate restTemplate = new RestTemplate();

            final String baseUrl = "http://localhost:"+randomServerPort+"/v1/game/";
            URI uri = new URI(baseUrl);

            HttpHeaders headers = new HttpHeaders();
            headers.set("X-COM-LOCATION", "USA");

            HttpEntity<GameRequest> requestEntity = new HttpEntity<>(null, headers);

            try
            {
                restTemplate.exchange(uri, HttpMethod.GET, requestEntity, String.class);
                Assertions.fail();
            }
            catch(HttpClientErrorException ex)
            {
                //Verify bad request and missing header
                Assertions.assertEquals(400, ex.getRawStatusCode());
                Assertions.assertEquals(true, ex.getResponseBodyAsString().contains("Missing request header"));
            }
        }
   */
            @ParameterizedTest(name = "gameId", autoCloseArguments = true)
            @ValueSource(strings = {"", "  "})
            public  void testAddMove(String gameId , Turn turnPlayer) throws URISyntaxException{
                RestTemplate restTemplate = new RestTemplate();

                final String baseUrl = "http://localhost:"+randomServerPort+"/games/";
                URI uri = new URI(baseUrl);
                @NotNull Turn Player = Turn.FIRST_PLAYER;
                MoveRequest moveRequest =  MoveRequest.builder().gameId(gameId).moveCellIndex(3).player(Player).build();


                HttpHeaders headers = new HttpHeaders();
                headers.set("X-COM-PERSIST", "true");

                HttpEntity<MoveRequest> request = new HttpEntity<>(moveRequest, headers);

                ResponseEntity<String> result = restTemplate.postForEntity(uri, request, String.class);

                //Verify request succeed
                Assertions.assertEquals(201, result.getStatusCodeValue());
            }

     @ParameterizedTest(name = "gameId", autoCloseArguments = true)
     @ValueSource(strings = {"", "  "})
        public  void testAddInitialMove(String gameId) throws URISyntaxException{
            RestTemplate restTemplate = new RestTemplate();

            final String baseUrl = "http://localhost:"+randomServerPort+"/games/";
            URI uri = new URI(baseUrl);
         @NotNull Turn Player = Turn.FIRST_PLAYER;
             MoveRequest moveRequest =  MoveRequest.builder().gameId(gameId).moveCellIndex(3).player(Player).build();


            HttpHeaders headers = new HttpHeaders();
            headers.set("X-COM-PERSIST", "true");

            HttpEntity<MoveRequest> request = new HttpEntity<>(moveRequest, headers);

            ResponseEntity<String> result = restTemplate.postForEntity(uri, request, String.class);

            //Verify request succeed
            Assertions.assertEquals(201, result.getStatusCodeValue());
        }
}
