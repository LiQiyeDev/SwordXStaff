package com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.plan.Plan;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.PLANS)
public final class Plans {
    public static final Plan LINK_GOOGLE = Plan.of(Plan.tier(Goals.GOOGLE_LINKED));
    public static final Plan PROVE_GOOGLE_LINK = Plan.of(Plan.tier(Goals.GOOGLE_SIGNED_IN));

    private Plans() {
    }
}
