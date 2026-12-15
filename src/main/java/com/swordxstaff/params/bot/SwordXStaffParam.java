package com.swordxstaff.params.bot;

import com.botmaker.bot.params.Param;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * The id of each of the bot's own parameters: one constant per parameter, kept when its method is
 * renamed. Its values on this computer are stored by this id.
 */
@Param.Marker
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface SwordXStaffParam {
    Id value();

    enum Id {
        GOLD, REG, FEZ, GEMS, ENERGY, ROLLA, ACCOUNT, GAME_ID, GOOGLE_BOUND, BOUND_GAME_ID
    }
}
