package com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.plan.Goal;
import com.botmaker.sdk.api.plan.Need;
import com.swordxstaff.params.bot.Progress;
import com.botmaker.sdk.api.plan.Keep;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.GOALS)
public final class Goals {
    public static final Goal GOOGLE_LINKED = Goal.of(Need.equalTo(Progress::googleBound, "Account Bound"))
            .keeps(Keep.into(Progress::boundGameId, Progress::gameId));
    public static final Goal GOOGLE_SIGNED_IN = Goal.of(Need.when(Progress::gameId).sameAs(Progress::boundGameId));

    private Goals() {
    }
}
