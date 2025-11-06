package com.diamond.diamondapi.web.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * Data transfer object used for creating and updating {@code Gemstone} entities.
 *
 * <p>
 * Using a DTO decouples the API layer from the JPA entity and allows us to
 * fine‑tune validation rules separately from the persistence model. The
 * constraints mirror those defined on the entity to provide early feedback
 * when clients send invalid payloads.
 * </p>
 *
 * @param nome         the gemstone name (required, max 120 characters)
 * @param cor          the gemstone color (required, max 20 characters)
 * @param pureza       the clarity grade (required, max 20 characters)
 * @param corte        the cut grade (required, max 40 characters)
 * @param quilate      the weight in carats (required, positive, 3 integer digits, 2 fraction digits)
 * @param preco        the price (required, positive, 10 integer digits, 2 fraction digits)
 * @param certificacao certification information (optional, max 80 characters)
 * @param disponivel   availability flag (optional)
 */
public record GemstoneDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 120, message = "Nome deve ter no máximo 120 caracteres")
        String nome,

        @NotBlank(message = "A cor é obrigatória")
        @Size(max = 20, message = "Cor deve ter no máximo 20 caracteres")
        String cor,

        @NotBlank(message = "A pureza é obrigatória")
        @Size(max = 20, message = "Pureza deve ter no máximo 20 caracteres")
        String pureza,

        @NotBlank(message = "O corte é obrigatório")
        @Size(max = 40, message = "Corte deve ter no máximo 40 caracteres")
        String corte,

        @NotNull(message = "Quilate é obrigatório")
        @Positive(message = "Quilate deve ser positivo")
        @Digits(integer = 3, fraction = 2, message = "Quilate com no máximo 3 dígitos e 2 casas decimais")
        BigDecimal quilate,

        @NotNull(message = "Preço é obrigatório")
        @Positive(message = "Preço deve ser positivo")
        @Digits(integer = 10, fraction = 2, message = "Preço com no máximo 10 dígitos e 2 casas decimais")
        BigDecimal preco,

        @Size(max = 80, message = "Certificação deve ter no máximo 80 caracteres")
        String certificacao,

        Boolean disponivel
)
{
}