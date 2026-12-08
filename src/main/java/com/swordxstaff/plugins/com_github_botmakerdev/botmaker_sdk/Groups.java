package com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Group;
import com.botmaker.sdk.api.screens.GroupSetup;
import com.botmaker.sdk.api.screens.Button;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.GROUPS)
public final class Groups {
    public static final class NavBar extends Group {
        public final Button home = Button.of(Pictures.NAV_HOME).tried();
        public final Button portal = Button.of(Pictures.NAV_PORTAL);
        public final Button character = Button.of(Pictures.NAV_CHARACTER);

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Nav bar");
        }
    }

    public static final NavBar NAV_BAR = new NavBar();

    public static final class NoticeFrame extends Group {
        public final Button close = Button.of(Pictures.NOTICE_BACK).free();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Notice frame").back(Groups.NOTICE_FRAME.close);
        }
    }

    public static final NoticeFrame NOTICE_FRAME = new NoticeFrame();

    public static final class UpgradeFrame extends Group {
        public final Button close = Button.of(Pictures.UPGRADE_BACK).tried();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Upgrade frame").back(Groups.UPGRADE_FRAME.close);
        }
    }

    public static final UpgradeFrame UPGRADE_FRAME = new UpgradeFrame();

    public static final class ConfirmDialog extends Group {
        public final Button cancel = Button.of(Pictures.RESET_CONFIRM_CANCEL).tried();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Confirm dialog").back(Groups.CONFIRM_DIALOG.cancel);
        }
    }

    public static final ConfirmDialog CONFIRM_DIALOG = new ConfirmDialog();

    public static final class Back extends Group {
        public final Button close = Button.of(Pictures.EXPLORATION_BACK);

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Back").back(Groups.BACK.close);
        }
    }

    public static final Back BACK = new Back();

    private Groups() {
    }
}
