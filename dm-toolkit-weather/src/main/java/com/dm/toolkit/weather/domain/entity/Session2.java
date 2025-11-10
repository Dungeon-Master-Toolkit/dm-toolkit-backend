package com.dm.toolkit.weather.domain.entity;

import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.persistence.domain.entity.AbstractEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "session")
public class Session2 extends AbstractEntity {

    @ManyToOne
    private UserData userData;

    private String name;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "session_state_id")
    private SessionState sessionState;

}
