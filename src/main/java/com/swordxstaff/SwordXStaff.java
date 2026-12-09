package com.swordxstaff;

import com.botmaker.sdk.api.bot.Bot;
import com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk.Sdk;
import com.botmaker.bot.calls.Calls;
import com.swordxstaff.calls.Bots;

/**
 * Sword x Staff, played by its plan: the run walks the screen map to the actions that serve the plan's goals.
 * Which plan runs is the plan parameter, set in the Runner.
 */
public class SwordXStaff {

    public static void main(String[] args) {
        Calls.call(Bots.BOTMAKER_GOOGLE_SIGN_IN);
        Bot.run(Sdk.class);
    }
}
