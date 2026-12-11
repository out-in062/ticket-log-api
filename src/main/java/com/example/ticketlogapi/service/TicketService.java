package com.example.ticketlogapi.service;

import com.example.ticketlogapi.dto.Ticket;
import com.example.ticketlogapi.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<Ticket> findByUserId(Integer userId) {
        return ticketRepository.findByUserId(userId);
    }

    // ログインユーザーの所有データか確認しつつ1件取得し、なければ例外を投げる
    public Ticket findByIdAndUserId(Integer id, Integer userId) {
        return ticketRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found: " + id));
    }

    @Transactional
    public Ticket create(Integer userId, Ticket ticket) {
        ticket.setUserId(userId);
        ticketRepository.insert(ticket);
        return ticket;
    }

    // 更新・削除時もuserIdをセットまたは指定して他人のデータを触れないようにする
    @Transactional
    public Ticket update(Integer id, Integer userId, Ticket ticket) {
        findByIdAndUserId(id, userId);
        ticket.setId(id);
        ticket.setUserId(userId);
        ticketRepository.update(ticket);
        return ticket;
    }

    @Transactional
    public void delete(Integer id, Integer userId) {
        findByIdAndUserId(id, userId);
        ticketRepository.delete(id, userId);
    }
}
