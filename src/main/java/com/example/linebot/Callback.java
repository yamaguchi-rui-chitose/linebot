package com.example.linebot;

import com.example.linebot.replier.*;
import com.linecorp.bot.messaging.model.Message;
import com.linecorp.bot.messaging.model.TextMessage;
import com.linecorp.bot.spring.boot.handler.annotation.EventMapping;
import com.linecorp.bot.spring.boot.handler.annotation.LineMessageHandler;
import com.linecorp.bot.webhook.model.MessageContent;
import com.linecorp.bot.webhook.model.MessageEvent;
import com.linecorp.bot.webhook.model.TextMessageContent;

@LineMessageHandler
public class Callback {
    // 文章で話しかけられたとき（テキストメッセージのイベント）に対応する
    @EventMapping
    public Message handleMessage(MessageEvent event) {
        MessageContent mc = event.message();
        try {
            switch (mc) {
                case TextMessageContent tmc:
                    // MessageContent が文字列のメッセージ（TextMessageContent)だったとき、tmc = mc にする
                    // その上で、送信された文字列を textに入れる
                    String text = tmc.text();
                    Message replyMessage = buildReply(text);
                    return replyMessage;
                default:
                    // それ以外のメッセージだったとき
                    throw new RuntimeException("対応していないメッセージ");
            }
        } catch (Exception e) {
            return new TextMessage("テキスト以外は対応していません");
        }
    }

    Play garapon = new Play();
    public Message buildReply(String text) {
        switch (text) {
            // 送信された文字列の内容で、返答するメッセージのクラスを選んでインスタンス化し、返答メッセージを作る
            // 初期設定では、どんな文字を送ってもおうむ返しをする
            case "おみくじ":
                Omikuji omikuji = new Omikuji();
                return omikuji.reply();
            case "こんにちは":
                Greet greet = new Greet();
                return greet.reply();
            case "ガラポン":
                return garapon.start();
            case "回す":
                return garapon.spin();
            case "終了":
                return garapon.end();
            default:
                Parrot parrot = new Parrot(text);
                return parrot.reply();
        }
    }
}
