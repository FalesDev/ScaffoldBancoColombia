package co.com.pragma.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigInteger;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private BigInteger id;
    private String name;
    private String lastname;
    private Integer age;
    private Integer idType;
    @Column(unique = true)
    private Long idNumber;
}
