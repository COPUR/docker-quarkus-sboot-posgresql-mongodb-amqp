package com.bol.candidate.copurAli.data.repo;


import com.bol.candidate.copurAli.data.entity.Game;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends MongoRepository<Game,String> {

    List<Game> findGameByGameActivity(Integer gameActivity);
   Game findByGameId(String gameId);








}
