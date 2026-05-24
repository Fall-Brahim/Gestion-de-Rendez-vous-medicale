package mr.Medical.Rdv.dto.admin;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StatsResponse {
    private long totalUsers;
    private long totalPatients;
    private long totalMedecins;
    private long totalRdv;
    private long rdvEnAttente;
    private long rdvConfirmes;
    private long rdvAnnules;
}
