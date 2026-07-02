package com.mascot.manager;

import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.mascot.model.RandomAction;
import com.mascot.state.MascotState;

@Service
public class RandomActionManager {

    private final List<RandomAction> actions = List.of(

    	// 元気な時
        new RandomAction(
                MascotState.HAPPY,
                "今日も頑張りましょう！"),

        // 通常時
        new RandomAction(
                MascotState.NORMAL,
                "何か面白いことないかな？"),

        // 話しかける時
        new RandomAction(
                MascotState.TALKING,
                "音楽でも聴きませんか？"),

        // 眠い時
        new RandomAction(
                MascotState.SLEEPING,
                "少し眠くなってきました…")
    );

    private final Random random = new Random();
    
    public RandomAction getRandomAction() {
    	
    	return actions.get(random.nextInt(actions.size()));
    }

}