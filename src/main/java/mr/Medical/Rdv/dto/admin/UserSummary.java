package mr.Medical.Rdv.dto.admin;

import lombok.Builder;
import lombok.Getter;
import mr.Medical.Rdv.entity.Role;

@Getter
@Builder
public class UserSummary {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
}
