package com.swordxstaff.params.bot;

import com.botmaker.bot.params.Param;
import com.botmaker.bot.params.Facts;

/** What the bot keeps between runs. */
@Param
@Facts
public class Progress {

    @Param.Kept(at = "2026-11-05T20:56:56.345Z")
    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.GOLD)
    public int gold() {
        return 100;
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.REG)
    public String reg() {
        return "";
    }

    @SwordXStaffParam(SwordXStaffParam.Id.FEZ)
    public String fez() {
        return "";
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.GEMS)
    public int gems() {
        return 0;
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.ENERGY)
    public String energy() {
        return "";
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.ROLLA)
    public String rolla() {
        return "";
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.GAME_ID)
    public String gameId() {
        return "";
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.GOOGLE_BOUND)
    public String googleBound() {
        return "";
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @SwordXStaffParam(SwordXStaffParam.Id.BOUND_GAME_ID)
    public String boundGameId() {
        return "";
    }
}
