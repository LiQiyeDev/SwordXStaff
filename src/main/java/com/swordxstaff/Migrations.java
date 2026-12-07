package com.swordxstaff;

import com.botmaker.sdk.api.screens.Button;
import com.botmaker.sdk.api.screens.TextField;
import com.botmaker.plugin.api.meta.Migrate;
import com.botmaker.plugin.api.meta.Refactor;
import com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk.Pictures;

/**
 * How this bot moves off the API its plugins changed (Review ▸ Migrate…).
 * <p>Each @Migrate method names one old method, constructor, field or type by its own signature, and its
 * body is what each use becomes. BotMaker reads it and never runs it; the bot never calls it. Delete a
 * method, or this class, once nothing uses its old element.
 */
public final class Migrations {
    private Migrations() {
    }

    @Migrate(Button.class)
    static TextField clearing(@Migrate.Self Button self) {
        return TextField.of(Pictures.SERVERS_SEARCH).tried().clearing();
    }

    @Migrate(Button.class)
    static TextField submitting(@Migrate.Self Button self) {
        return TextField.of(Pictures.NAME_FIELD).tried().submitting();
    }
}
