package com.example.ticketlogapi.mapper;

import com.example.ticketlogapi.dto.Ticket;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface TicketMapper {

    // ユーザーごとの馬券記録一覧を取得
    @Select("SELECT id, user_id, race_date, venue, race_no, bet_type, selection_memo, bet_amount, payout_amount, created_at " +
            "FROM tickets WHERE user_id = #{userId} ORDER BY race_date DESC, race_no DESC, id DESC")
    List<Ticket> findByUserId(Integer userId);

    // IDとユーザーIDを指定して1件取得
    @Select("SELECT id, user_id, race_date, venue, race_no, bet_type, selection_memo, bet_amount, payout_amount, created_at " +
            "FROM tickets WHERE id = #{id} AND user_id = #{userId}")
    Ticket findByIdAndUserId(Integer id, Integer userId);

    // 馬券記録を新規登録
    @Insert("INSERT INTO tickets (user_id, race_date, venue, race_no, bet_type, selection_memo, bet_amount, payout_amount) " +
            "VALUES (#{userId}, #{raceDate}, #{venue}, #{raceNo}, #{betType}, #{selectionMemo}, #{betAmount}, #{payoutAmount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Ticket ticket);

    // 馬券記録を更新
    @Update("UPDATE tickets SET race_date = #{raceDate}, venue = #{venue}, race_no = #{raceNo}, " +
            "bet_type = #{betType}, selection_memo = #{selectionMemo}, bet_amount = #{betAmount}, payout_amount = #{payoutAmount} " +
            "WHERE id = #{id} AND user_id = #{userId}")
    int update(Ticket ticket);

    // 馬券記録を削除
    @Delete("DELETE FROM tickets WHERE id = #{id} AND user_id = #{userId}")
    int delete(Integer id, Integer userId);
}
