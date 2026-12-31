package com.bol.candidate.owner.data.info;

import java.util.Date;

public interface GameInfo {
    String getId();

    String getGameId();

    Date getStartTime();

    Date getEndTime();

    String getPlayerOneId();

    String getPlayerTwoId();

    String getWiningPlayerId();

    Integer getGameActivity();

    String getBoardStateId();
}
