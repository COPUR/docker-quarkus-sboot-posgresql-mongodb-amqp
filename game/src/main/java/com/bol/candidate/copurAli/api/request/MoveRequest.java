package com.bol.candidate.copurAli.api.request;

import com.bol.candidate.copurAli.data.enums.Turn;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.With;
import org.springframework.data.mongodb.core.mapping.MongoId;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
@Builder
@Getter
@Setter
@Schema
public class MoveRequest {
    @With
    @Schema(nullable = false,hidden = true)
    @MongoId
    private String id;

    @Schema(description = "related Game Id",nullable = false)
    private String gameId;
//    private String turnPlayer;
//    private Integer currentMoveIndex;
//    private Integer turnMoveIndex;


    @Schema(description ="FIRST~SECOND_PLAYER" )
    private Turn player;

    @Schema(maximum = "5", nullable = false, minimum ="0")
    private Integer moveCellIndex;


}
