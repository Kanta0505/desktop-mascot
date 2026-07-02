package com.mascot.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.mascot.entity.TodayMessage;
import com.mascot.model.InformationResult;
import com.mascot.state.MascotState;

@Service
public class InformationService {

    private final Map<String, InformationResult> informations = new HashMap<>();

    private final DailyMessageService dailyMessageService;
    private final WeatherService weatherService;

    public InformationService(DailyMessageService dailyMessageService,
    						  WeatherService weatherService) {
    	
        this.dailyMessageService = dailyMessageService;
        this.weatherService = weatherService;

        /*
        informations.put(
                "天気",
                new InformationResult("「天気」は開発中です", MascotState.TALKING)
        );
        */

        informations.put(
                "ニュース",
                new InformationResult("「ニュース」は開発中です", MascotState.TALKING)
        );

        informations.put(
                "RSS",
                new InformationResult("「RSS」は開発中です", MascotState.TALKING)
        );

        informations.put(
                "Google検索",
                new InformationResult("「Google検索」は開発中です", MascotState.TALKING)
        );
    }

    public InformationResult getInformation(String menu) {

        if ("今日の一言".equals(menu)) {

            TodayMessage message = dailyMessageService.getTodayMessage();

            return new InformationResult(
                    message.getMessage(),
                    MascotState.TALKING
            );
        }
        
        if ("天気".equals(menu)) {
        	
        	return new InformationResult(
        			weatherService.getWeather("東京"),
        			MascotState.TEACH
        	);
        }

        return informations.getOrDefault(
                menu,
                new InformationResult("その情報はありません。", MascotState.NORMAL)
        );
    }
}