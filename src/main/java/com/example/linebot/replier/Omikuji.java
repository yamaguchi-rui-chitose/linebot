package com.example.linebot.replier;

import com.linecorp.bot.messaging.model.ImageMessage;
import com.linecorp.bot.messaging.model.Message;

import java.net.URI;
import java.util.Random;

public class Omikuji {
    public Message reply() {
        int ranNum = new Random().nextInt(3);
        String uriString = "";
        switch (ranNum) {
            case 2:
                //大吉（画像出典：いらすとや）
                uriString = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEimpKtspceL47HWV8CIjCG83OLzaXss2VrjPQt65pfItad0LzQVB13lABAZ8zvViixYeemTkX9O3F2W9vfmDrv2u00nRzGmVD4OIj81oM6zOk84edl8Loj2BvpLIkT4TgWCiPJr4YMSzQZE/s400/omikuji_daikichi.png";
                break;
            case 1:
                // 吉（画像出典：いらすとや）
                uriString = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEgablBON0p3T-N_SO2UoPe8MSmCLzGEUlntQIbe1CNzzzapUDo8bky9O4MQqvj_B0wygWh0mgFVlH6WTM-ovapykZUPabAHWT73KfAnViUAaUSBMdEveRAzJRVaAiMbA8ZxyoKCujlj9iqx/s400/omikuji_kichi.png";
                break;
            case 0:
            default:
                // 小吉（画像出典：いらすとや）
                uriString = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhhjqxIjcS2_4hGG8FLlhHSDe1pnMU-XeAXEGWUy10y8Nj-Ohhuchx2ZqxYmPcW2FexxQAdbPyVbJvyCqnAbJ9_DGY7nN3WK0-P0Rz8UlfeouDwdfqgjlx0cBtwXWrTLe7zY8JUGciZcia8/s400/omikuji_syoukichi.png";
        }
        URI uri = URI.create(uriString);
        return new ImageMessage(uri, uri);
    }
}
