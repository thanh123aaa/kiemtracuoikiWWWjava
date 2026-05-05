package com.example.ktrack.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "hangxe")
@Data
public class HangXe {

    @Id
    @Column(name = "MAHANG")
    private String maHang;

    @Column(name = "TENHANG")
    private String tenHang;

    @Column(name = "QUOCGIA")
    private String quocGia;

    @Column(name = "DAIDIEN")
    private String daiDien;
}
