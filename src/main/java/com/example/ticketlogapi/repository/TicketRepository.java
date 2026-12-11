package com.example.ticketlogapi.repository;

import com.example.ticketlogapi.dto.Ticket;
import com.example.ticketlogapi.mapper.TicketMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TicketRepository {

    private final TicketMapper ticketMapper;

    public TicketRepository(TicketMapper ticketMapper) {
        this.ticketMapper = ticketMapper;
    }

    // TicketMapperのメソッド名に合わせてユーザーID単位でデータ取得・操作を行う
    public List<Ticket> findByUserId(Integer userId) {
        return ticketMapper.findByUserId(userId);
    }

    public Optional<Ticket> findByIdAndUserId(Integer id, Integer userId) {
        return Optional.ofNullable(ticketMapper.findByIdAndUserId(id, userId));
    }

    public int insert(Ticket ticket) {
        return ticketMapper.insert(ticket);
    }

    public int update(Ticket ticket) {
        return ticketMapper.update(ticket);
    }

    public int delete(Integer id, Integer userId) {
        return ticketMapper.delete(id, userId);
    }
}
