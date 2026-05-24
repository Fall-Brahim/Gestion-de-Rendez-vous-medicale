package mr.Medical.Rdv.dto.rdv;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RendezVousRequest {

    @NotNull(message = "L'identifiant du médecin est obligatoire")
    private Long medecinId;

    @NotNull(message = "La date et l'heure sont obligatoires")
    @Future(message = "La date doit être dans le futur")
    private LocalDateTime dateHeure;

    @NotBlank(message = "Le motif est obligatoire")
    private String motif;
}
