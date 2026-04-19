package it.tn.mat.catalogo.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PaperellaForm {
    @NotEmpty
    @Size(max = 50)
    private String nome;

    @NotEmpty
    @Size(max = 50)
    private String produttore;

    @NotNull
    private Categoria categoria;

    @Min(1888)
    @Max(2100)
    private int anno;
}
