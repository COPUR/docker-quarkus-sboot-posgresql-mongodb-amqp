package com.bol.candidate.copurAli.data.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.With;
import org.springframework.data.annotation.Id;


@Data
@With

@AllArgsConstructor
@NoArgsConstructor
@Schema
public class Player {

    @Id
    private String email;

    protected String firstname;
    protected String lastname;
    protected String winningGames;
}

