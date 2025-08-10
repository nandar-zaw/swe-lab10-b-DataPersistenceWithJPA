package edu.miu.cs.cs425.studentmgmt.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "transcript")
public class Transcript {
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String degreeTitle;

    @OneToOne(mappedBy = "primaryTranscript")
    private Student student;

    public Transcript(Long id, String degreeTitle) {
        this.id = id;
        this.degreeTitle = degreeTitle;
    }
}
