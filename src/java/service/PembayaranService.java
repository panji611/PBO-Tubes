/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author Panji
 */
import java.util.List;
import model.Pembayaran;
import dao.PembayaranDAO;

public class PembayaranService {
    
    private PembayaranDAO pembayaranDAO = new PembayaranDAO();
    
    public boolean createPembayaran(Pembayaran p) {
        return pembayaranDAO.create(p);
    }
    
    public List<Pembayaran> getAllPembayaran() {
        return pembayaranDAO.getAll();
    }
    
    public Pembayaran findByTransaksi(Long transaksiId) {
        return pembayaranDAO.findByTransaksi(transaksiId);
    }
    
    public boolean konfirmasiPembayaran(Long id) {
        return pembayaranDAO.konfirmasi(id);
    }
    
    public int getTotalPembayaran() {
        return pembayaranDAO.getAll().size();
    }
}
