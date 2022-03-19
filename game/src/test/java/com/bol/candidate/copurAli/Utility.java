package com.bol.candidate.copurAli;

import com.bol.candidate.copurAli.data.entity.BoardState;
import com.bol.candidate.copurAli.data.entity.Cell;
import com.bol.candidate.copurAli.data.enums.Turn;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Utility {
  public static BoardState createState(Turn turn) {
    if (turn.equals(Turn.FIRST_PLAYER)) return new BoardState();
    else {
      BoardState state = new BoardState();
      state.setTurn(Turn.SECOND_PLAYER);
      return state;
    }
  }

  public static Cell zeroCell() {
    return new Cell().withGetPieces(0);
  }

  public static BoardState win() {
    BoardState state = createState(Turn.FIRST_PLAYER);
    state.setWinnerFound(true);
    return state;
  }

  public static BoardState notZeroState(Turn turn) {
    BoardState state = createState(turn);
    for (int i = 0; i < 5; i++) {
      state.getFirstPlayerRow().getCells().get(i).setGetPieces(0);
    }
    return state;
  }

  public static BoardState zeroCellState(Turn turn, int zeroCell) {
    BoardState state = createState(turn);

    if (turn.equals(Turn.SECOND_PLAYER)) {
      state.getSecondPlayerRow().getCells().get(zeroCell - 1).setGetPieces(1);
      state.getSecondPlayerRow().getCells().get(zeroCell).setGetPieces(0);
    } else {
      state.getFirstPlayerRow().getCells().get(zeroCell - 1).setGetPieces(1);
      state.getFirstPlayerRow().getCells().get(zeroCell).setGetPieces(0);
    }

    return state;
  }
}