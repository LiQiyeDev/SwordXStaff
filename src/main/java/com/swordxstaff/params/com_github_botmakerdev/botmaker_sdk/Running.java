package com.swordxstaff.params.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.bot.params.Param;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.plan.Plan;

/**
 * Parameters of com.github.BotMakerDev:botmaker-sdk for this bot, each one method, whole: its name, its type and,
 * as what it returns, its value on this computer. This file is never versioned; its starting copy
 * is, and <i>Make this the starting value</i> is what changes that.
 */
@Param
public class Running {

    @Param.Shown(description = "What the bot runs: one of its plans")
    @SdkValue(SdkValue.Id.PLAN)
    public Plan plan() {
        return Plan.NONE;
    }
}
