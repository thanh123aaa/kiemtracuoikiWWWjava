package com.example.ktrack.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "xeoto")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class XeOto {

    @Id
    @Column(name = "MAXE")
    private String maXe;

    @Column(name = "TENXE")
    private String tenXe;

    @Column(name = "GIABAN")
    private BigDecimal giaBan;

    @Column(name = "DUNGTICH")
    private float dungTich;

    @Column(name = "HINHANH")
    private String hinhAnh;

    // 🔥 QUAN TRỌNG
    @ManyToOne
    @JoinColumn(name = "MAHANG")
    private HangXe hangXe;
}