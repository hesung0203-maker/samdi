package com.example.samdiclass1.item;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
@Table(name = "items")
class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // 아이템 이름

    private String type; // 아이템 유형 (칼, 도끼 등...)

    @Setter // 수정이 될 수 있음
    private int attackPower; // 공격력

    @Setter
    private int durability;

    @Setter
    private int enhanceLevel; // 강화 레벨
}