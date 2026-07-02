package com.mascot.scheduler;

import java.time.LocalDate;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.mascot.entity.DailyMessage;
import com.mascot.entity.TodayMessage;
import com.mascot.repository.DailyMessageRepository;
import com.mascot.repository.TodayMessageRepository;

@Component
public class DailyMessageScheduler {

    private final DailyMessageRepository dailyMessageRepository;
    private final TodayMessageRepository todayMessageRepository;

    public DailyMessageScheduler(
            DailyMessageRepository dailyMessageRepository,
            TodayMessageRepository todayMessageRepository) {

        this.dailyMessageRepository = dailyMessageRepository;
        this.todayMessageRepository = todayMessageRepository;
    }

    @Scheduled(cron = "0 0 0 * * *") //毎日0時
    public void updateDailyMessage() {

        LocalDate today = LocalDate.now();

        // すでに存在するならスキップ（重複防止）
        if (dailyMessageRepository.findByTargetDate(today).isPresent()) {
            return;
        }

        // ランダム取得
        TodayMessage random =
                todayMessageRepository.findRandomMessage();

        if (random == null) {
            System.out.println("TodayMessageが存在しません");
            return;
        }

        // 新規作成
        DailyMessage daily = new DailyMessage();
        daily.setTargetDate(today);
        daily.setMessageId(random.getId());

        dailyMessageRepository.save(daily);

        System.out.println("「今日の一言」を更新しました: " + today);
    }
  
}