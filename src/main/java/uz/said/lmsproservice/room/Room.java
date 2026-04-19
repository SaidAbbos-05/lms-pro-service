package uz.said.lmsproservice.room;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.said.lmsproservice.common.auditable.Auditable;

import java.io.Serial;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "rooms")
public class Room extends Auditable {
    @Serial
    private static final long serialVersionUID = -4064155946096177562L;
    private static final String seqName = "seq_room_id";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = seqName)
    @SequenceGenerator(name = seqName, sequenceName = seqName, allocationSize = 1)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "number")
    private Long number;

    @Column(name = "description")
    private String description;

    @Column(name = "enabled")
    private Boolean enabled;

}
