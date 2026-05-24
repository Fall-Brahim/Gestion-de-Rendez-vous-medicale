package mr.Medical.Rdv.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mr.Medical.Rdv.dto.rdv.RendezVousRequest;
import mr.Medical.Rdv.dto.rdv.RendezVousResponse;
import mr.Medical.Rdv.entity.Statut;
import mr.Medical.Rdv.entity.User;
import mr.Medical.Rdv.service.RendezVousService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rdv")
@RequiredArgsConstructor
public class RendezVousController {

    private final RendezVousService rendezVousService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_PATIENT')")
    public ResponseEntity<RendezVousResponse> reserver(
            @Valid @RequestBody RendezVousRequest request,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.reserver(request, currentUser));
    }

    @GetMapping("/mes-rdv")
    @PreAuthorize("hasAuthority('ROLE_PATIENT')")
    public ResponseEntity<List<RendezVousResponse>> getMesRdv(
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.getMesRdv(currentUser));
    }

    @GetMapping("/medecin")
    @PreAuthorize("hasAuthority('ROLE_MEDECIN')")
    public ResponseEntity<List<RendezVousResponse>> getRdvMedecin(
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.getRdvMedecin(currentUser));
    }

    @GetMapping("/historique")
    @PreAuthorize("hasAuthority('ROLE_PATIENT')")
    public ResponseEntity<List<RendezVousResponse>> getHistoriquePatient(
            @RequestParam(required = false) Statut statut,
            @RequestParam(defaultValue = "desc") String sort,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.getHistoriquePatient(currentUser, statut, sort));
    }

    @GetMapping("/medecin/historique")
    @PreAuthorize("hasAuthority('ROLE_MEDECIN')")
    public ResponseEntity<List<RendezVousResponse>> getHistoriqueMedecin(
            @RequestParam(required = false) Statut statut,
            @RequestParam(defaultValue = "desc") String sort,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.getHistoriqueMedecin(currentUser, statut, sort));
    }

    @PutMapping("/{id}/annuler")
    public ResponseEntity<RendezVousResponse> annuler(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.annuler(id, currentUser));
    }

    @PutMapping("/{id}/confirmer")
    @PreAuthorize("hasAuthority('ROLE_MEDECIN')")
    public ResponseEntity<RendezVousResponse> confirmer(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(rendezVousService.confirmer(id, currentUser));
    }
}
