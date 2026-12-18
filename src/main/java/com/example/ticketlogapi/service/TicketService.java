package com.example.ticketlogapi.service;

import com.example.ticketlogapi.dto.Ticket;
import com.example.ticketlogapi.dto.TicketSummaryResponse;
import com.example.ticketlogapi.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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

    // 開催場・券種の指定がある場合のみ条件に一致する馬券記録へ絞り込む
    public List<Ticket> findByUserIdWithFilter(Integer userId, String venue, String betType) {
        List<Ticket> tickets = ticketRepository.findByUserId(userId);
        List<Ticket> filtered = new ArrayList<>();

        for (Ticket ticket : tickets) {
            if (venue != null && !venue.isBlank() && !venue.equals(ticket.getVenue())) {
                continue;
            }
            if (betType != null && !betType.isBlank() && !betType.equals(ticket.getBetType())) {
                continue;
            }
            filtered.add(ticket);
        }

        return filtered;
    }

    public Ticket findByIdAndUserId(Integer id, Integer userId) {
        return ticketRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found: " + id));
    }

    // ユーザーの馬券記録から総購入額・総払戻額・収支・回収率を集計してDTOで返す
    public TicketSummaryResponse getSummaryByUserId(Integer userId) {
        List<Ticket> tickets = ticketRepository.findByUserId(userId);

        long totalBet = 0;
        long totalPayout = 0;
        for (Ticket ticket : tickets) {
            if (ticket.getBetAmount() != null) {
                totalBet += ticket.getBetAmount();
            }
            if (ticket.getPayoutAmount() != null) {
                totalPayout += ticket.getPayoutAmount();
            }
        }

        // 購入額が0のときはゼロ除算を避けて回収率を0.0にする
        long profit = totalPayout - totalBet;
        double recoveryRate = totalBet > 0 ? ((double) totalPayout / totalBet) * 100.0 : 0.0;
        double roundedRate = Math.round(recoveryRate * 10.0) / 10.0;

        return new TicketSummaryResponse(
                tickets.size(),
                totalBet,
                totalPayout,
                profit,
                roundedRate
        );
    }

    @Transactional
    public Ticket create(Integer userId, Ticket ticket) {
        ticket.setUserId(userId);
        ticketRepository.insert(ticket);
        return ticket;
    }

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
