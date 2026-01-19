package com.example.linebot.replier;

import com.linecorp.bot.messaging.model.Message;
import com.linecorp.bot.messaging.model.TextMessage;
import com.linecorp.bot.messaging.model.ImageMessage;

import java.net.URI;

public class Play {
    private Garapon garapon = null;

    public Message start() {
        if (garapon != null){
            return new TextMessage("既に開始されています");
        }
        garapon = new Garapon();
        return new TextMessage("ガラポン開始！\n「回す」と送ってね！");
    }

    public Message spin() {
        if (garapon == null){
            return new TextMessage("ガラポンは開始されていません");
        }
        try {
            Ball result = garapon.getBall();
            if (result.getColor().equals("白")) {
                return new ImageMessage(
                        URI.create("http://localhost:8080/images/white.gif"),
                        URI.create("http://localhost:8080/images/white.gif")
                );
            }
            return new TextMessage("ガラポンの結果は　" + result.getColor() + "　です！");
        } catch (IndexOutOfBoundsException e){
            return new TextMessage("もうボールがありません。\n「終了」と送ってください");
        }
    }

    public Message end() {
        garapon = null;
        return new TextMessage("ガラポン終了");
    }
}
