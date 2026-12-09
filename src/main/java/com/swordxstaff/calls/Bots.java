package com.swordxstaff.calls;

import com.botmaker.bot.Coordinate;
import com.botmaker.bot.calls.Call;
import com.botmaker.bot.calls.CallResult;
import com.botmaker.bot.calls.CalledBot;
import com.botmaker.bot.calls.Calls;
import com.botmaker.bot.params.ParamKey;

/**
 * The bots this bot calls, one per link in its pom: written by BotMaker before each compile, never by hand.
 */
public final class Bots {
    /**
     * com.github.BotMakerDev:botmaker-google-sign-in, pinned in the pom (0.1.0-SNAPSHOT).
     */
    public static final CalledBot BOTMAKER_GOOGLE_SIGN_IN = CalledBot
            .from("com.github.BotMakerDev:botmaker-google-sign-in:0.1.0-SNAPSHOT");

    private Bots() {
    }

    public static BotmakerGoogleSignIn botmakerGoogleSignIn() {
        return new BotmakerGoogleSignIn();
    }

    /**
     * A call of com.github.BotMakerDev:botmaker-google-sign-in:0.1.0-SNAPSHOT, with what its parameters let a caller set: written by BotMaker, never by hand.
     */
    public static final class BotmakerGoogleSignIn {
        private Call call = Calls.bot(BOTMAKER_GOOGLE_SIGN_IN);

        private BotmakerGoogleSignIn() {
        }

        public BotmakerGoogleSignIn account(com.botmaker.sdk.api.signin.GoogleAccount v) {
            call = call.set(new ParamKey(Coordinate.of("com.github.BotMakerDev", "botmaker-google-sign-in"), "ACCOUNT"),
                    v);
            return this;
        }

        public CallResult run() {
            return call.run();
        }
    }
}