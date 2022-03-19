package com.bol.candidate.copurAli.data.entity;

import com.bol.candidate.copurAli.data.enums.Turn;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@Document(collection = "khala_boardstate")
public class BoardState {
@Schema
 @Id
  private String id;

private Row firstPlayerRow;

private Row secondPlayerRow;
@Schema
  private Turn turn;
@Schema
private boolean isWinnerFound;

  public BoardState() {
    this.firstPlayerRow = new Row();
    this.secondPlayerRow = new Row();
    this.turn = Turn.FIRST_PLAYER;
  }

  public void turnNext() {
    if (this.turn.equals(Turn.FIRST_PLAYER)) {
      this.turn = Turn.SECOND_PLAYER;
    } else {
      this.turn = Turn.FIRST_PLAYER;
    }
  }

  public void completeGame() {
    this.firstPlayerRow.zeroSum();
    this.secondPlayerRow.zeroSum();
    this.isWinnerFound = true;
  }

    public boolean isZeroRow() {
        return firstPlayerRow.isSetCellsZero() || secondPlayerRow.isSetCellsZero();
    }

}