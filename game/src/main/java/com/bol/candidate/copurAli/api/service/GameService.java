package com.bol.candidate.copurAli.api.service;

import com.bol.candidate.copurAli.api.request.GameRequest;
import com.bol.candidate.copurAli.data.entity.BoardState;
import com.bol.candidate.copurAli.data.entity.Game;
import com.bol.candidate.copurAli.data.enums.GameActivity;
import com.bol.candidate.copurAli.data.repo.GameRepository;
import com.bol.candidate.copurAli.exception.GameNotFoundException;
import com.bol.candidate.copurAli.utility.Randomizer;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.projection.SpelAwareProxyProjectionFactory;
import org.springframework.stereotype.Service;

import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class GameService {

    private GameRepository gameRepository;

   // @Autowired
    public GameService(GameRepository gameRepository) {
    this.gameRepository=gameRepository;
    }

        public Game createNewGame(@NotNull GameRequest gameRequest) {
        Game game = Game.builder().playerOneId(gameRequest.getPlayerOneId()).playerTwoId(gameRequest.getPlayerTwoId()).startTime(new Date()).gameId(Randomizer.random()).build();
        BoardState bs = new BoardState();
                game.setGameId(bs.getId());
        gameRepository.save(game);
        return game;
    }
    @NonNull
    private SpelAwareProxyProjectionFactory projectionFactory;

    @Autowired
    public GameService(SpelAwareProxyProjectionFactory projectionFactory) {
        this.projectionFactory = projectionFactory;
    }


    public Game joinGame(String playerId,String gameId) {
        Game game = gameRepository.findById(gameId).orElseThrow(()->new GameNotFoundException());
        joinGame(playerId,gameId);
        gameRepository.save(game);

        return game;
    }


    public List<Game> getActiveGames() {
        return gameRepository.findGameByGameActivity(GameActivity.ACTIVE.ordinal());
    }
    public Game getGame(String id) {
        return gameRepository.findById(id).orElseThrow(()->new GameNotFoundException());
    }

    public Game addBoardState(String stateId, String gameId) {
       Game game= gameRepository.findByGameId(gameId);
       game.setBoardStateId(stateId);
       gameRepository.save(game);

    return game;
    }
}
