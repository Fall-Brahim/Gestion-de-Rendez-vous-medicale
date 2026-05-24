package mr.Medical.Rdv.dto.admin;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import mr.Medical.Rdv.entity.Statut;

@Getter
@Setter
public class StatutUpdateRequest {

    @NotNull(message = "Le statut est obligatoire")
    private Statut statut;
}
