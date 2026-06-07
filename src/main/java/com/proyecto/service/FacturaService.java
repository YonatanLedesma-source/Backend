package com.proyecto.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.model.Factura;
import com.proyecto.repository.FacturaRepository;

@Service
public class FacturaService {
    @Autowired
    private FacturaRepository facturaRepository;

    /* Para obtener todas las facturas */
    public List<Factura> listarFacturas(){
        return facturaRepository.findAll();
    }

    /* Para obtener una factura por Id */
    public Optional<Factura> obtenerPorId(Long id){
        return facturaRepository.findById(id);
    }

    /* Para obtener una factura por numero */
    public Optional<Factura> obtenerPorNumero(String numero) {
    return facturaRepository.findByNumero(numero);
    }

    /* Para crear una nueva Factura */
    public Factura crearFactura(Factura factura){
        return facturaRepository.save(factura);
    }

    /* Para guardar una Factura */
    public Factura guardarFactura(Factura factura){
        return facturaRepository.save(factura);
    }

    /* Para eliminar una factura */
    public void eliminarFactura(Long id){
        facturaRepository.deleteById(id);
    }

    /* Para actualizar una factura existente */
    public Factura actualizarFactura(Factura factura){
        return facturaRepository.save(factura);
    }
}