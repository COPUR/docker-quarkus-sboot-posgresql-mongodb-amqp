package com.bol.candidate.copurAli.data.repo;

import com.bol.candidate.copurAli.data.entity.BoardState;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardStateRepository extends MongoRepository<BoardState, String> {
}
