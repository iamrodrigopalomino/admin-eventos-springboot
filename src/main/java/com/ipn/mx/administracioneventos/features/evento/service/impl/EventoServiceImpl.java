package com.ipn.mx.administracioneventos.features.evento.service.impl;

import com.ipn.mx.administracioneventos.core.domain.Evento;
import com.ipn.mx.administracioneventos.features.evento.repository.EventoRepository;
import com.ipn.mx.administracioneventos.features.evento.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.util.List;

@Service
public class EventoServiceImpl implements EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Evento> findAll() {
        return List.of();
    }

    @Override
    @Transactional(readOnly = true)
    public Evento findById(Long id) {
        return null;
    }

    @Override
    @Transactional
    public Evento save(Evento evento) {
        return null;
    }

    @Override
    @Transactional
    public void delete(Long id) {
    }

    @Override
    @Transactional(readOnly = true)
    public ByteArrayInputStream reportePDF(List<Evento> listaEventos) {
        // Este método les toca a ustedes utilizando iTextPDF
        return null;
    }
}