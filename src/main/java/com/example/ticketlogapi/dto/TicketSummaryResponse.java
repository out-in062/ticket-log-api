package com.example.ticketlogapi.dto;

// 収支集計APIのレスポンス用DTO
public class TicketSummaryResponse {

    private int count;
    private long totalBet;
    private long totalPayout;
    private long profit;
    private double recoveryRate;

    // 集計結果をまとめて初期化するためのコンストラクタ
    public TicketSummaryResponse(
            int count,
            long totalBet,
            long totalPayout,
            long profit,
            double recoveryRate) {
        this.count = count;
        this.totalBet = totalBet;
        this.totalPayout = totalPayout;
        this.profit = profit;
        this.recoveryRate = recoveryRate;
    }

    public int getCount() {
        return count;
    }

    public long getTotalBet() {
        return totalBet;
    }

    public long getTotalPayout() {
        return totalPayout;
    }

    public long getProfit() {
        return profit;
    }

    public double getRecoveryRate() {
        return recoveryRate;
    }
}
