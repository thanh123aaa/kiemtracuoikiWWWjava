package com.example.ktrack.Repository;

import com.example.ktrack.Entity.HangXe;
import com.example.ktrack.Entity.XeOto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface XeOtoRepository extends JpaRepository<XeOto,String> {
    List<XeOto> findByTenXeContainingIgnoreCase(String keyword);
    // lọc theo hãng
    List<XeOto> findByHangXe_MaHang(String maHang);
}
