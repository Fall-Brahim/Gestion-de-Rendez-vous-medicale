package mr.Medical.Rdv.service;

import lombok.RequiredArgsConstructor;
import mr.Medical.Rdv.dto.admin.StatsResponse;
import mr.Medical.Rdv.dto.admin.UserSummary;
import mr.Medical.Rdv.dto.rdv.RendezVousResponse;
import mr.Medical.Rdv.entity.RendezVous;
import mr.Medical.Rdv.entity.Role;
import mr.Medical.Rdv.entity.Statut;
import mr.Medical.Rdv.entity.User;
import mr.Medical.Rdv.repository.RendezVousRepository;
import mr.Medical.Rdv.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final RendezVousRepository rendezVousRepository;

    public List<UserSummary> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toUserSummary)
                .toList();
    }

    public List<RendezVousResponse> getAllRdv() {
        return rendezVousRepository.findAll().stream()
                .map(this::toRdvResponse)
                .toList();
    }

    public StatsResponse getStats() {
        List<User> users = userRepository.findAll();
        List<RendezVous> rdvs = rendezVousRepository.findAll();

        return StatsResponse.builder()
                .totalUsers(users.size())
                .totalPatients(users.stream().filter(u -> u.getRole() == Role.PATIENT).count())
                .totalMedecins(users.stream().filter(u -> u.getRole() == Role.MEDECIN).count())
                .totalRdv(rdvs.size())
                .rdvEnAttente(rdvs.stream().filter(r -> r.getStatut() == Statut.EN_ATTENTE).count())
                .rdvConfirmes(rdvs.stream().filter(r -> r.getStatut() == Statut.CONFIRME).count())
                .rdvAnnules(rdvs.stream().filter(r -> r.getStatut() == Statut.ANNULE).count())
                .build();
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));
        userRepository.delete(user);
    }

    public RendezVousResponse updateStatut(Long id, Statut statut) {
        RendezVous rdv = rendezVousRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rendez-vous introuvable"));
        rdv.setStatut(statut);
        return toRdvResponse(rendezVousRepository.save(rdv));
    }

    private UserSummary toUserSummary(User user) {
        return UserSummary.builder()
                .id(user.getId())
                .nom(user.getNom())
                .prenom(user.getPrenom())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

    private RendezVousResponse toRdvResponse(RendezVous rdv) {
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
