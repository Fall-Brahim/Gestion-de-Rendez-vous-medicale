package mr.Medical.Rdv.dto.rdv;

import lombok.Builder;
import lombok.Getter;
import mr.Medical.Rdv.entity.Statut;

import java.time.LocalDateTime;

@Getter
@Builder
public class RendezVousResponse {

    private Long id;
    private Long patientId;
    private String patientNom;
    private String patientPrenom;
    private Long medecinId;
    private String medecinNom;
    private String medecinPrenom;
    private LocalDateTime dateHeure;
    private String motif;
    private Statut statut;
}
