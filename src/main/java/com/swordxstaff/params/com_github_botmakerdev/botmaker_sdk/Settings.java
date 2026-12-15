package com.swordxstaff.params.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.bot.params.Param;
import com.botmaker.sdk.api.bot.BotSettings;
import com.botmaker.sdk.api.bot.SdkValue;
import java.time.Duration;

/**
 * Parameters of com.github.BotMakerDev:botmaker-sdk for this bot, each one method, whole: its name, its type and,
 * as what it returns, its value on this computer. This file is never versioned; its starting copy
 * is, and <i>Make this the starting value</i> is what changes that.
 */
@Param
public class Settings {
    @Param.Shown(description = "Pause after a picture is found, in ms: long enough for the game's animation to settle")
    @SdkValue(SdkValue.Id.FOUND_DELAY)
    public int foundDelay() {
        return 500;
    }

    @Param.Shown(description = "Pause after a picture is not found, in ms: how fast the bot looks again")
    @SdkValue(SdkValue.Id.NOT_FOUND_DELAY)
    public int notFoundDelay() {
        return 200;
    }

    @Param.Shown(description = "Click a random point of what was found rather than its centre")
    @SdkValue(SdkValue.Id.RANDOM_CLICKS)
    public boolean randomClicks() {
        return true;
    }

    @Param.Shown(description = "How sure a match has to be, from 0 to 1: lower finds more, and finds wrong things more")
    @SdkValue(SdkValue.Id.CONFIDENCE)
    public double confidence() {
        return 0.8;
    }

    @Param.Shown(description = "How far a picture must beat its look-alike, from 0 to 1")
    @SdkValue(SdkValue.Id.COMPARE_MARGIN)
    public double compareMargin() {
        return 0.05;
    }

    @Param.Shown(description = "Rounds a repeated look runs before the bot counts as stuck")
    @SdkValue(SdkValue.Id.MAX_ROUNDS)
    public int maxRounds() {
        return 50;
    }

    @Param.Shown(description = "How long, in ms, the bot waits for a press to show before it acts again")
    @SdkValue(SdkValue.Id.PATIENCE)
    public int patience() {
        return 3000;
    }

    @Param.Shown(description = "How long, in ms, the screen may stay still while the bot acts before the game counts as frozen")
    @SdkValue(SdkValue.Id.FROZEN_AFTER)
    public int frozenAfter() {
        return 60000;
    }

    @Param.Shown(description = "How long a run may act with no progress before it goes home or restarts the game")
    @SdkValue(SdkValue.Id.STUCK_AFTER)
    public Duration stuckAfter() {
        return Duration.ofMillis(600000L);
    }

    @Param.Shown(description = "Game restarts allowed in a while before the bot stops instead")
    @SdkValue(SdkValue.Id.RESTART_CAP)
    public int restartCap() {
        return 5;
    }

    @Param.Shown(description = "The while the game restarts are counted over")
    @SdkValue(SdkValue.Id.RESTARTS_WITHIN)
    public Duration restartsWithin() {
        return Duration.ofMillis(1800000L);
    }

    @Param.Shown(description = "Where the game runs: a private display, a game VM, or your desktop")
    @SdkValue(SdkValue.Id.GAME_RUNS_IN)
    public BotSettings.Where gameRunsIn() {
        return BotSettings.Where.PRIVATE_DISPLAY;
    }

    @Param.Shown(description = "On your desktop, drive the real mouse and keyboard: for a game that ignores sent clicks")
    @SdkValue(SdkValue.Id.TAKE_OVER)
    public boolean takeOver() {
        return false;
    }

    @Param.Shown(description = "Which private display hosts the game")
    @SdkValue(SdkValue.Id.DISPLAY_BACKEND)
    public BotSettings.DisplayBackend displayBackend() {
        return BotSettings.DisplayBackend.AUTO;
    }

    @Param.Shown(description = "Which Linux backend drives the real mouse and keyboard")
    @SdkValue(SdkValue.Id.INPUT_BACKEND)
    public BotSettings.InputBackend inputBackend() {
        return BotSettings.InputBackend.AUTO;
    }
}
