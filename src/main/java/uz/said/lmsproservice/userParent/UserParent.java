package uz.said.lmsproservice.userParent;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.said.lmsproservice.common.auditable.TimedAuditable;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.userParent.constants.Member;

import java.io.Serial;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user_parents")
public class UserParent extends TimedAuditable {
    @Serial
    private static final long serialVersionUID = 2559776748028378988L;
    private static final String seqName = "seq_user_parent_id";


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = seqName)
    @SequenceGenerator(name = seqName, sequenceName = seqName, allocationSize = 1)
    private Long id;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", updatable = false , insertable = false)
    private User student;

    @Column(name = "student_id")
    private Long studentId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", updatable = false , insertable = false)
    private User parent;

    @Column(name = "member")
    @Enumerated(EnumType.STRING)
    private Member member;

    @Column(name = "parent_id")
    private Long parentId;

    @Builder.Default
    @Column(name = "is_active")
    private boolean active = true;
}
