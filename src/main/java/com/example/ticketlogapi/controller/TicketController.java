package com.example.ticketlogapi.controller;

import com.example.ticketlogapi.dto.Ticket;
import com.example.ticketlogapi.dto.TicketSummaryResponse;
import com.example.ticketlogapi.service.CustomUserDetails;
import com.example.ticketlogapi.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // JWT認証済みユーザーの記録を取得し、クエリ指定があれば開催場・券種で絞り込む
    @GetMapping
    public ResponseEntity<List<Ticket>> getMyTickets(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(required = false) String venue,
            @RequestParam(required = false) String betType
    ) {
        return ResponseEntity.ok(
                ticketService.findByUserIdWithFilter(userDetails.getId(), venue, betType)
        );
    }

    // ログインユーザーの収支・回収率を集計して返す（/{id}との競合を避けるため先に定義）
    @GetMapping("/summary")
    public ResponseEntity<TicketSummaryResponse> getSummary(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        return ResponseEntity.ok(ticketService.getSummaryByUserId(userDetails.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicket(
            @PathVariable Integer id,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        return ResponseEntity.ok(ticketService.findByIdAndUserId(id, userDetails.getId()));
    }

    @PostMapping
    public ResponseEntity<Ticket> createTicket(
            @RequestBody Ticket ticket,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Ticket created = ticketService.create(userDetails.getId(), ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(
            @PathVariable Integer id,
            @RequestBody Ticket ticket,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        return ResponseEntity.ok(ticketService.update(id, userDetails.getId(), ticket));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(
            @PathVariable Integer id,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        ticketService.delete(id, userDetails.getId());
        return ResponseEntity.noContent().build();
    }
}
