package com.swordxstaff.params.bot;

import com.botmaker.bot.params.Param;
import com.botmaker.plugin.api.meta.Refactor;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * starting value. A user's own values are kept outside the bot.
 */
@Param
public class Google {

    @Refactor("the value this gives back no longer fits its new type and was replaced with com.botmaker.sdk.api.signin.GoogleAccount.of(\"\").")
    @SwordXStaffParam(SwordXStaffParam.Id.ACCOUNT)
    public com.botmaker.sdk.api.signin.GoogleAccount account() {
        return com.botmaker.sdk.api.signin.GoogleAccount.of("");
    }
}
