package com.bol.candidate.copurAli.data.repo;

import com.bol.candidate.copurAli.api.model.info.CellInfo;
import com.bol.candidate.copurAli.data.entity.Player;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PlayerRepository extends MongoRepository<Player, String> {
    List<CellInfo> getPits();
    CellInfo isZero();
}