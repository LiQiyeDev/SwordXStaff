package com.swordxstaff;

import com.botmaker.sdk.api.time.Wait;
import com.botmaker.bot.calls.Calls;
import com.swordxstaff.calls.Bots;

public class Test {

    public static void ezf() {
        Wait.seconds(0);
        for (String item : new String[0]) {
            switch (item) {
            case "":
                System.out.println("");
                break;
            default:
                System.out.println("");
                break;
            }
        }
    }

    public static void signInGoogle() {
        Calls.call(Bots.BOTMAKER_GOOGLE_SIGN_IN);
    }
}
