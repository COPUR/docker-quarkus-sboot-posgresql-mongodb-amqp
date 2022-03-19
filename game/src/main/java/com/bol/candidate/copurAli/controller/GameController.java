package com.bol.candidate.copurAli.controller;

import com.bol.candidate.copurAli.api.request.GameRequest;
import com.bol.candidate.copurAli.api.request.GameResponse;
import com.bol.candidate.copurAli.api.service.GameService;
import com.bol.candidate.copurAli.data.entity.Game;
import com.bol.candidate.copurAli.exception.GameNotFoundException;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.projection.SpelAwareProxyProjectionFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@OpenAPIDefinition(
        info = @Info(
                title = "Khala Game API",
                version = "0.1"
        ) )
@Tag(name = "game", description = "Khala Game API v0.1")
@RequestMapping(path = "/v1/game", produces = MediaType.APPLICATION_JSON_VALUE)
public class GameController {

    @NonNull
    private GameService gameService;

    @NonNull
    private SpelAwareProxyProjectionFactory projectionFactory;

    @Autowired
    public GameController(SpelAwareProxyProjectionFactory projectionFactory) {
        this.projectionFactory = projectionFactory;
    }

   /* To-Do List Active Games with pagination

   / @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @RequestMapping(value = "/v1/gameList")
    public Page<?> listActiveGames(Pageable pageable) {

        return gameService.getActiveGames(pageable).
                map(game -> projectionFactory.createProjection(GameInfo.class, GameInfo).;
    }
 */



    // GET /game/Game/
    @RequestMapping(method= RequestMethod.GET)
    public Game getGames(@PathVariable String gameId) throws GameNotFoundException {
        return gameService.getGame(gameId);
    }


    @RequestMapping(method=RequestMethod.POST)
    public GameResponse newGame(@RequestBody final GameRequest gameRequest) {//throws GameNotFoundException, com.bol.candidate.copur.exceptions.GameNotFoundException {
       //log.info("Creating a new game, user1" + gameRequest.getPlayerOneId() + "," + gameRequest.getPlayerTwoId());
        Game newGame=gameService.createNewGame(gameRequest);


        return GameResponse.builder().gameId(newGame.getGameId()).build() ;

    }



}
