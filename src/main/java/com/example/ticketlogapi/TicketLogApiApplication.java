package com.example.ticketlogapi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// アプリ全体の自動設定とコンポーネントスキャンを有効化する
@SpringBootApplication
@MapperScan("com.example.ticketlogapi.mapper")
public class TicketLogApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketLogApiApplication.class, args);
    }
}

