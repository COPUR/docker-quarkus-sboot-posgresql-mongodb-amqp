package com.bol.candidate.copurAli.data.entity;

import com.bol.candidate.copurAli.data.enums.GameActivity;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Setter
@Getter
@Data
@AllArgsConstructor
@Builder
@Document(collection = "khala_game")
public class Game {
    @Id
    private String id;


    private String gameId;
    private Date startTime;
    private Date endTime;

    private String playerOneId;
    private String playerTwoId;
    private String winingPlayerId;

    private Integer gameActivity;
    private String boardStateId;

    public Game(){

        this.gameActivity= GameActivity.ACTIVE.ordinal();
    }

    public void joinPlayers(String playerOne,String playerTwo) {
        this.playerOneId=(playerOne);
        this.playerTwoId= (playerTwo);
        this.gameActivity=GameActivity.ACTIVE.ordinal();
        //IntStream.range(0, 1).mapToObj(i -> joinPlayers(playerOne,playerTwo)).collect(Collectors.toList());
    }

    public void completeGame() {
    this.gameActivity = GameActivity.COMPLETED.ordinal();
        this.winingPlayerId=playerOneId;
    }
    public void suspendGame(){
        this.gameActivity = GameActivity.SUSPENDED.ordinal();
    }
}