package com.example.demo.servicio;

import com.example.demo.modelo.Archivo;
import com.example.demo.repositorio.ArchivoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ArchivoServicio {

    private final ArchivoRepositorio archivoRepositorio;

    @Autowired
    public ArchivoServicio(ArchivoRepositorio archivoRepositorio) {
        this.archivoRepositorio = archivoRepositorio;
    }

    public Archivo crearArchivo(Archivo archivo) {
        return archivoRepositorio.save(archivo);
    }

    public Optional<Archivo> obtenerArchivoPorId(UUID id) {
        return archivoRepositorio.findById(id);
    }

    public List<Archivo> obtenerTodosLosArchivos() {
        return archivoRepositorio.findAll();
    }

    public Archivo actualizarArchivo(UUID id, Archivo detallesArchivo) {
        Archivo archivo = archivoRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Archivo no encontrado"));
        // Corregido para usar los getters correctos de la entidad Archivo
        archivo.setNombreOriginal(detallesArchivo.getNombreOriginal());
        archivo.setTipoMime(detallesArchivo.getTipoMime());
        archivo.setUrlArchivo(detallesArchivo.getUrlArchivo());
        return archivoRepositorio.save(archivo);
    }

    public void eliminarArchivo(UUID id) {
        archivoRepositorio.deleteById(id);
    }
}
