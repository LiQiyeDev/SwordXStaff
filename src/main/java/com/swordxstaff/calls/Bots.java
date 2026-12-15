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
     * com.github.LiQiyeDev:GoogleSignIn, pinned in the pom (v0.2.1).
     */
    public static final CalledBot BOTMAKER_GOOGLE_SIGN_IN = CalledBot.from("com.github.LiQiyeDev:GoogleSignIn:v0.2.1");
    /**
     * com.github.LiQiyeDev:GoogleChooseAccount, pinned in the pom (v0.1.1).
     */
    public static final CalledBot GOOGLE_CHOOSE_ACCOUNT = CalledBot
            .from("com.github.LiQiyeDev:GoogleChooseAccount:v0.1.1");

    private Bots() {
    }

    public static BotmakerGoogleSignIn botmakerGoogleSignIn() {
        return new BotmakerGoogleSignIn();
    }

    /**
     * A call of com.github.LiQiyeDev:GoogleSignIn:v0.2.1, with what its parameters let a caller set: written by BotMaker, never by hand.
     */
    public static final class BotmakerGoogleSignIn {
        private Call call = Calls.bot(BOTMAKER_GOOGLE_SIGN_IN);

        private BotmakerGoogleSignIn() {
        }

        public BotmakerGoogleSignIn account(com.botmaker.sdk.api.signin.GoogleAccount v) {
            call = call.set(new ParamKey(Coordinate.of("com.github.LiQiyeDev", "GoogleSignIn"), "ACCOUNT"), v);
            return this;
        }

        public CallResult run() {
            return call.run();
        }
    }

    public static GoogleChooseAccount googleChooseAccount() {
        return new GoogleChooseAccount();
    }

    /**
     * A call of com.github.LiQiyeDev:GoogleChooseAccount:v0.1.1, with what its parameters let a caller set: written by BotMaker, never by hand.
     */
    public static final class GoogleChooseAccount {
        private Call call = Calls.bot(GOOGLE_CHOOSE_ACCOUNT);

        private GoogleChooseAccount() {
        }

        public GoogleChooseAccount account(java.lang.String v) {
            call = call.set(new ParamKey(Coordinate.of("com.github.LiQiyeDev", "GoogleChooseAccount"), "ACCOUNT"), v);
            return this;
        }

        public CallResult run() {
            return call.run();
        }
    }
}