package com.example.linebot.replier;

import java.util.*;

public class Garapon {
    private final List<Ball> balls;

    public Garapon() {
        balls = new ArrayList<>();

        for (int i = 0; i < 1; i++) {
            balls.add(new Ball("白"));
        }

        for (int i = 0; i < 1; i++) {
            balls.add(new Ball("黄"));
        }

        for (int i = 0; i < 1; i++) {
            balls.add(new Ball("赤"));
        }
    }

    public Ball getBall() {
        Collections.shuffle(balls);
        return balls.remove(0);
    }
}
