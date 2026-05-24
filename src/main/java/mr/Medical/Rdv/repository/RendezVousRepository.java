package mr.Medical.Rdv.repository;

import mr.Medical.Rdv.entity.RendezVous;
import mr.Medical.Rdv.entity.Statut;
import mr.Medical.Rdv.entity.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    List<RendezVous> findByPatient(User patient);

    List<RendezVous> findByMedecin(User medecin);

    List<RendezVous> findByPatient(User patient, Sort sort);

    List<RendezVous> findByPatientAndStatut(User patient, Statut statut, Sort sort);

    List<RendezVous> findByMedecin(User medecin, Sort sort);

    List<RendezVous> findByMedecinAndStatut(User medecin, Statut statut, Sort sort);
}
