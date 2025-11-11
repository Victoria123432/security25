package edu.vikadem.security25.item;

import lombok.*;

/*
@author admin
@security25
@class Item
@since 30.09.2025 - 23.17

*/
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Professor {
    private String id;
    private String name;
    private String description;


    public Professor(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Professor professor)) return false;

        return getId().equals(professor.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}
