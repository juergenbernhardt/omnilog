package de.jbernhardt.omnilog.hub.entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "widget")
@Getter
@Setter
@NoArgsConstructor
public class WidgetEntity {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Lob
    private String payload;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "widget")
    private List<PartEntity> parts = new ArrayList<>();
}
