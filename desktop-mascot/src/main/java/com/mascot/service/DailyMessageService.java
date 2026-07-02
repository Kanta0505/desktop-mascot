package com.mascot.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.mascot.entity.DailyMessage;
import com.mascot.entity.TodayMessage;
import com.mascot.repository.DailyMessageRepository;
import com.mascot.repository.TodayMessageRepository;

@Service
public class DailyMessageService {

    private final DailyMessageRepository dailyMessageRepository;
    private final TodayMessageRepository todayMessageRepository;

    public DailyMessageService(
            DailyMessageRepository dailyMessageRepository,
            TodayMessageRepository todayMessageRepository) {

        this.dailyMessageRepository = dailyMessageRepository;
        this.todayMessageRepository = todayMessageRepository;
    }

    public TodayMessage getTodayMessage() {

        LocalDate today = LocalDate.now();

        DailyMessage daily = dailyMessageRepository
                .findByTargetDate(today)
                .orElseGet(() -> createTodayMessage(today));

        return todayMessageRepository
                .findById(daily.getMessageId())
                .orElseThrow(() ->
                new IllegalStateException("「今日の一言」が見つかりません。")
            );
    }
    
    private DailyMessage createTodayMessage(LocalDate today) {
    	
    	TodayMessage random = todayMessageRepository.findRandomMessage();
    	
    	if (random == null) {
    		throw new IllegalStateException("「今日の一言」が設定されていません");
    	}
    	
    	DailyMessage daily = new DailyMessage();
    	daily.setTargetDate(today);
    	daily.setMessageId(random.getId());
    	
    	return dailyMessageRepository.save(daily);
    }
    
}