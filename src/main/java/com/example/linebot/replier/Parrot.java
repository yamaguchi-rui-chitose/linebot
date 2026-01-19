package com.example.linebot.replier;

import com.linecorp.bot.messaging.model.Message;
import com.linecorp.bot.messaging.model.TextMessage;

public class Parrot {
    private String text;

    public Parrot(String text) {
        this.text = text;
    }

    //LineBotの返信メッセージを作る
    public Message reply() {
        return new TextMessage(text + " (おうむ返し）");
    }
}
