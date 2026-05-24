package mr.Medical.Rdv.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mr.Medical.Rdv.dto.admin.StatsResponse;
import mr.Medical.Rdv.dto.admin.StatutUpdateRequest;
import mr.Medical.Rdv.dto.admin.UserSummary;
import mr.Medical.Rdv.dto.rdv.RendezVousResponse;
import mr.Medical.Rdv.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<List<UserSummary>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/rdv")
    public ResponseEntity<List<RendezVousResponse>> getAllRdv() {
        return ResponseEntity.ok(adminService.getAllRdv());
    }

    @GetMapping("/rdv/stats")
    public ResponseEntity<StatsResponse> getStats() {
        return ResponseEntity.ok(adminService.getStats());
    }

    @PutMapping("/rdv/{id}/statut")
    public ResponseEntity<RendezVousResponse> updateStatut(
            @PathVariable Long id,
            @Valid @RequestBody StatutUpdateRequest request) {
        return ResponseEntity.ok(adminService.updateStatut(id, request.getStatut()));
    }
}
