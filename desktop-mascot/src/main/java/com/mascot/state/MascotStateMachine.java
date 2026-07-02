package com.mascot.state;

import com.mascot.manager.MovementManager;
import com.mascot.view.MascotView;

//FSM()

public class MascotStateMachine {

    private MascotState state = MascotState.NORMAL;

    private final MascotView view;
    private final MovementManager movementManager;

    public MascotStateMachine(MascotView view,
                              MovementManager movementManager) {
        this.view = view;
        this.movementManager = movementManager;
    }

    public void changeState(MascotState newState) {
    	
    	System.out.println(
    	        "STATE : " + state + " -> " + newState
    	    );

        if (this.state == newState) return;

        this.state = newState;

        // 表情
        applyViewState();

        // 動き（ここが主役）
        movementManager.applyState(state);
    }

    private void applyViewState() {

        switch (state) {
            case NORMAL -> view.setNormalFace();
            case HAPPY -> view.setHappyFace();
            case TALKING -> view.setTalkingFace();
            case SLEEPING -> view.setSleepFace();
            case INPUTTING -> view.setInputtingFace();
            case THINKING -> view.setThinkingFace();
            case SAD -> view.setSadFace();
            case SEARCHING -> view.setSearchingFace();
            case TEACH -> view.setTeachFace();
            case COOLDOWN -> view.setCooldownFace();
        }
    }
    
    public MascotState getState() {
    	return state;
    }
}