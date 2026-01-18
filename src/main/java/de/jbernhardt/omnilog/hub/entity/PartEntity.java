package de.jbernhardt.omnilog.hub.entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "part")
@Getter
@Setter
@NoArgsConstructor
public class PartEntity {

    @Id
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "widget_id")
    private WidgetEntity widget;

    @ManyToOne(optional = false)
    @JoinColumn(name = "body_id")
    private BodyEntity body;

    @Column(name = "sort_order")
    private int sortOrder;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "part", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @OrderBy("sort_order ASC")
    private List<LogEntryEntity> logEntries = new ArrayList<>();
}
