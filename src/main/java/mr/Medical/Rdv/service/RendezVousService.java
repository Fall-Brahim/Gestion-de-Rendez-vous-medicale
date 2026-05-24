package mr.Medical.Rdv.service;

import lombok.RequiredArgsConstructor;
import mr.Medical.Rdv.dto.rdv.RendezVousRequest;
import mr.Medical.Rdv.dto.rdv.RendezVousResponse;
import mr.Medical.Rdv.entity.RendezVous;
import mr.Medical.Rdv.entity.Role;
import mr.Medical.Rdv.entity.Statut;
import mr.Medical.Rdv.entity.User;
import mr.Medical.Rdv.repository.RendezVousRepository;
import mr.Medical.Rdv.repository.UserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RendezVousService {

    private final RendezVousRepository rendezVousRepository;
    private final UserRepository userRepository;

    public RendezVousResponse reserver(RendezVousRequest request, User patient) {
        User medecin = userRepository.findById(request.getMedecinId())
                .orElseThrow(() -> new IllegalArgumentException("Médecin introuvable"));

        if (medecin.getRole() != Role.MEDECIN) {
            throw new IllegalArgumentException("L'utilisateur ciblé n'est pas un médecin");
        }

        RendezVous rdv = RendezVous.builder()
                .patient(patient)
                .medecin(medecin)
                .dateHeure(request.getDateHeure())
                .motif(request.getMotif())
                .build();

        return toResponse(rendezVousRepository.save(rdv));
    }

    public List<RendezVousResponse> getMesRdv(User patient) {
        return rendezVousRepository.findByPatient(patient)
                .stream().map(this::toResponse).toList();
    }

    public List<RendezVousResponse> getRdvMedecin(User medecin) {
        return rendezVousRepository.findByMedecin(medecin)
                .stream().map(this::toResponse).toList();
    }

    public List<RendezVousResponse> getHistoriquePatient(User patient, Statut statut, String sort) {
        Sort order = Sort.by("asc".equalsIgnoreCase(sort) ? Sort.Direction.ASC : Sort.Direction.DESC, "dateHeure");
        List<RendezVous> rdvs = statut != null
                ? rendezVousRepository.findByPatientAndStatut(patient, statut, order)
                : rendezVousRepository.findByPatient(patient, order);
        return rdvs.stream().map(this::toResponse).toList();
    }

    public List<RendezVousResponse> getHistoriqueMedecin(User medecin, Statut statut, String sort) {
        Sort order = Sort.by("asc".equalsIgnoreCase(sort) ? Sort.Direction.ASC : Sort.Direction.DESC, "dateHeure");
        List<RendezVous> rdvs = statut != null
                ? rendezVousRepository.findByMedecinAndStatut(medecin, statut, order)
                : rendezVousRepository.findByMedecin(medecin, order);
        return rdvs.stream().map(this::toResponse).toList();
    }

    public RendezVousResponse annuler(Long id, User currentUser) {
        RendezVous rdv = getById(id);
        boolean isPatient = rdv.getPatient().getId().equals(currentUser.getId());
        boolean isMedecin = rdv.getMedecin().getId().equals(currentUser.getId());

        if (!isPatient && !isMedecin) {
            throw new AccessDeniedException("Vous n'êtes pas autorisé à annuler ce rendez-vous");
        }
        rdv.setStatut(Statut.ANNULE);
        return toResponse(rendezVousRepository.save(rdv));
    }

    public RendezVousResponse confirmer(Long id, User medecin) {
        RendezVous rdv = getById(id);
        if (!rdv.getMedecin().getId().equals(medecin.getId())) {
            throw new AccessDeniedException("Vous n'êtes pas le médecin de ce rendez-vous");
        }
        rdv.setStatut(Statut.CONFIRME);
        return toResponse(rendezVousRepository.save(rdv));
    }

    private RendezVous getById(Long id) {
        return rendezVousRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rendez-vous introuvable"));
    }

    private RendezVousResponse toResponse(RendezVous rdv) {
        return RendezVousResponse.builder()
                .id(rdv.getId())
                .patientId(rdv.getPatient().getId())
                .patientNom(rdv.getPatient().getNom())
                .patientPrenom(rdv.getPatient().getPrenom())
                .medecinId(rdv.getMedecin().getId())
                .medecinNom(rdv.getMedecin().getNom())
                .medecinPrenom(rdv.getMedecin().getPrenom())
                .dateHeure(rdv.getDateHeure())
                .motif(rdv.getMotif())
                .statut(rdv.getStatut())
                .build();
    }
}
