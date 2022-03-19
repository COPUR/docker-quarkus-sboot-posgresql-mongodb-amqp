package com.bol.candidate.copurAli.api.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter@Setter
@Builder
public class GameResponse {
    @JsonProperty("gameId")
    private String gameId;

}
