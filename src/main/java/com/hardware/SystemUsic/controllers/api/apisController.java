package com.hardware.SystemUsic.controllers.api;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.hardware.SystemUsic.models.entity.Cargo;
import com.hardware.SystemUsic.models.entity.Unidad;
import com.hardware.SystemUsic.models.service.ICargoService;
import com.hardware.SystemUsic.models.service.IUnidadService;

import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/api")
public class apisController {
    @Autowired
    private ICargoService cargoService; 

    @Autowired
    private IUnidadService unidadService;

    @PostMapping("/add_cargo")
    @ResponseBody 
    public Map<String, Object> registroCargo(
            @RequestParam("cargo") String nombreCargo) {
        
        Map<String, Object> response = new HashMap<>();
        
        String cargoMayuscula = nombreCargo.toUpperCase();
        
        Cargo cargoEncontrado = cargoService.findByCargo(cargoMayuscula);
        
        if (cargoEncontrado != null) {
            response.put("id_cargo", cargoEncontrado.getId_cargo());
            response.put("cargo", cargoEncontrado.getCargo());
            response.put("existe", true);
        } else {

            Cargo nuevoCargo = new Cargo();
            nuevoCargo.setCargo(cargoMayuscula);
            nuevoCargo.setEstado("A");  
            cargoService.save(nuevoCargo);
            
            response.put("id_cargo", nuevoCargo.getId_cargo());
            response.put("cargo", nuevoCargo.getCargo());
            response.put("existe", false);
        }
        
        return response;
    }
    
    @PostMapping("/add_unidad")
    @ResponseBody
    public Map<String, Object> registroUnidad(
            @RequestParam("unidad") String nombreUnidad) {
        
        Unidad nuevaUnidad = new Unidad();
        nuevaUnidad.setUnidad(nombreUnidad.toUpperCase());
        nuevaUnidad.setEstado("A");
        unidadService.save(nuevaUnidad);
        
        Map<String, Object> response = new HashMap<>();
        response.put("id_unidad", nuevaUnidad.getId_unidad());
        response.put("unidad", nuevaUnidad.getUnidad());
        
        return response;
    }
    
}
