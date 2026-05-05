package com.example.ktrack.Service;

import com.example.ktrack.Entity.XeOto;
import com.example.ktrack.Repository.XeOtoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XeOtoService {
    private final XeOtoRepository repo;

    public XeOtoService(XeOtoRepository repo) {
        this.repo = repo;
    }

    // hện thị danh sách xe

    public List <XeOto> getAll(){
        return repo.findAll();
    }

    // Hiện thị chi tiết xe
    public XeOto getById(String id){
        return repo.findById(id).orElse(null);
    }
    // Tìm kiếm theo tên
    public List<XeOto> search(String keyword){
        return repo.findByTenXeContainingIgnoreCase(keyword);
    }
    //Lọc theo hãng xe
    public List<XeOto> fillterByHang(String maHang){
        return repo.findByHangXe_MaHang(maHang);
    }

    public  void save (XeOto xe){
        repo.save(xe);
    }
    public void delete(String id) {
        repo.deleteById(id);
    }
}
