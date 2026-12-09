package com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.Launcher;
import com.botmaker.sdk.api.bot.Run;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.geometry.Size;
import java.util.List;
import com.botmaker.sdk.api.screens.Shades;
import com.botmaker.sdk.api.screens.Shade;
import com.botmaker.sdk.api.screens.State;
import com.botmaker.sdk.api.bot.GameVm;
import com.botmaker.sdk.api.bot.ReferenceVersion;
import com.botmaker.sdk.api.bot.Renderer;
import com.botmaker.sdk.api.bot.GameVersion;
import com.botmaker.sdk.api.bot.GameUpdates;
import com.botmaker.sdk.api.plan.Plan;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
public final class Sdk {
    @SdkValue(SdkValue.Id.LAUNCH_TARGETS)
    public static List<Launcher> launchTargets() {
        return List.of(Launcher.of("emu-app:com.zjcs.android.us"));
    }

    @SdkValue(SdkValue.Id.RUN)
    public static Run run() {
        return Run.NONE;
    }

    @SdkValue(SdkValue.Id.SCREEN)
    public static Size screen() {
        return new Size(1080, 1920);
    }

    @SdkValue(SdkValue.Id.SHADES)
    public static Shades shades() {
        return Shades
                .of(
                        new Shade(Shade.Kind.BRIGHT, new Shade.Channels(1.98, 1.99, 2.0),
                                new Shade.Channels(0.02, 0.02, 0.02),
                                0.08, Shade.Cause.GAME, State.SELECTED, new Shade.Geometry(0, 1.0, 1.0, 0, 0)),
                        new Shade(Shade.Kind.BRIGHT, new Shade.Channels(1.89, 1.88, 1.89),
                                new Shade.Channels(0.05, 0.05, 0.05),
                                0.08, Shade.Cause.GAME, States.Blocks.LOADOUT_1, new Shade.Geometry(0, 1.0, 1.0, 0, 0)),
                        Shade.relit(Screens.HOME));
    }

    @SdkValue(SdkValue.Id.VM)
    public static GameVm vm() {
        return GameVm.of("");
    }

    @SdkValue(SdkValue.Id.GUARD_WORDS)
    public static List<String> guardWords() {
        return List.of();
    }

    @SdkValue(SdkValue.Id.REFERENCE_DEVICE)
    public static ReferenceVersion referenceDevice() {
        return ReferenceVersion.ANDROID_34_V1;
    }

    @SdkValue(SdkValue.Id.RENDERER)
    public static Renderer renderer() {
        return Renderer.FAST;
    }

    @SdkValue(SdkValue.Id.MAPPED_ON)
    public static List<GameVersion> mappedOn() {
        return List.of(GameVersion.of("com.zjcs.android.us", 156959L, "1.0.0"));
    }

    @SdkValue(SdkValue.Id.GAME_UPDATES)
    public static GameUpdates gameUpdates() {
        return GameUpdates.FOLLOWS_LATEST;
    }

    @SdkValue(SdkValue.Id.SETUP_PLAN)
    public static Plan setupPlan() {
        return Plan.NONE;
    }

    @SdkValue(SdkValue.Id.KEEPS_STATE)
    public static Boolean keepsState() {
        return true;
    }

    private Sdk() {
    }
}
