package com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Group;
import com.botmaker.sdk.api.screens.GroupSetup;
import com.botmaker.sdk.api.screens.Button;
import com.swordxstaff.params.bot.Progress;
import java.util.List;
import com.botmaker.sdk.api.screens.Look;
import com.botmaker.sdk.api.screens.State;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.GROUPS)
public final class Groups {
    public static final class NavBar extends Group {
        public final Button home = Button.of(Pictures.NAV_HOME).free().tried();
        public final Button portal = Button.of(Pictures.NAV_PORTAL).free();
        public final Button character = Button.of(Pictures.NAV_CHARACTER).free();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Nav bar");
        }
    }

    public static final NavBar NAV_BAR = new NavBar();

    public static final class ConfirmDialog extends Group {
        public final Button cancel = Button.of(Pictures.RESET_CONFIRM_CANCEL).free().tried();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Confirm dialog").back(Groups.CONFIRM_DIALOG.cancel);
        }
    }

    public static final ConfirmDialog CONFIRM_DIALOG = new ConfirmDialog();

    public static final class Back extends Group {
        public final Button close = Button.of(Pictures.EXPLORATION_BACK).free();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Back").back(Groups.BACK.close);
        }
    }

    public static final Back BACK = new Back();

    public static final class TopBar extends Group {
        public final Button avatar = Button.beside(Pictures.TOP_POWER_ICON, -2.66, -1.35).free();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Top bar");
        }
    }

    public static final TopBar TOP_BAR = new TopBar();

    public static final class IslandHud extends Group {
        public final Button packageIcon = Button.of(Pictures.STAGE_PACKAGE).free();
        public final Button questTracker = Button.of(Pictures.STAGE_QUEST_TRACKER).free();
        public final Button downloadReward = Button.of(Pictures.STAGE_DOWNLOAD_REWARD).free().occasional();
        public final Button energy = Button.of(Pictures.ENERGY_ICON).free();
        public final Button rolla = Button.of(Pictures.ROLLA_ICON).free();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Island HUD");
        }
    }

    public static final IslandHud ISLAND_HUD = new IslandHud();

    public static final class StorageTabs extends Group {
        public final Button storageTabGear = Button.of(Pictures.STORAGE_TAB_GEAR)
                .looks(List.of(Look.of(Pictures.STORAGE_TAB_GEAR_SELECTED, State.SELECTED))).free();
        public final Button storageTabGem = Button.of(Pictures.STORAGE_TAB_GEM)
                .looks(List.of(Look.of(Pictures.STORAGE_TAB_GEM_SELECTED, State.SELECTED)))
                .unlike(List.of(Pictures.STORAGE_TAB_POT)).free();
        public final Button storageTabPot = Button.of(Pictures.STORAGE_TAB_POT)
                .looks(List.of(Look.of(Pictures.STORAGE_TAB_POT_SELECTED, State.SELECTED)))
                .unlike(List.of(Pictures.STORAGE_TAB_GEM)).free();
        public final Button storageTypeFilter = Button.of(Pictures.STORAGE_TYPE_FILTER).free();
        public final Button storageTabBagIdle = Button.of(Pictures.STORAGE_TAB_BAG_IDLE)
                .unlike(List.of(Pictures.STORAGE_TAB_GEM, Pictures.STORAGE_TAB_POT)).free();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Storage tabs");
        }
    }

    public static final StorageTabs STORAGE_TABS = new StorageTabs();

    public static final class ItemPopup extends Group {
        public final Button destinyFruitSourceCommission = Button.of(Pictures.DESTINY_FRUIT_SOURCE_COMMISSION).free()
                .locked(Pictures.DESTINY_FRUIT_SOURCE_LOCK);
        public final Button itemSourceShop = Button.of(Pictures.ITEM_SOURCE_SHOP).free()
                .locked(Pictures.DESTINY_FRUIT_SOURCE_LOCK);

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Item popup");
        }
    }

    public static final ItemPopup ITEM_POPUP = new ItemPopup();

    public static final class ExplorationTabs extends Group {
        public final Button explorationExploreTab = Button.of(Pictures.EXPLORATION_EXPLORE_TAB).free();
        public final Button destinyProgressTab = Button.of(Pictures.DESTINY_PROGRESS_TAB).free().tried();
        public final Button explorationExploreTabSelected = Button.of(Pictures.EXPLORATION_EXPLORE_TAB_SELECTED).free();
        public final Button explorationProgressTab = Button.of(Pictures.EXPLORATION_PROGRESS_TAB).free().tried();
        public final Button worldChestGoalChest = Button.of(Pictures.WORLD_CHEST_GOAL_CHEST).free().info().tried();
        public final Button worldChestGoalReward = Button.of(Pictures.WORLD_CHEST_GOAL_REWARD).free().info();

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("Exploration tabs");
        }
    }

    public static final ExplorationTabs EXPLORATION_TABS = new ExplorationTabs();

    public static final class ChatBar extends Group {
        public final Button chatClose = Button.of(Pictures.CHAT_CLOSE).free();
        public final Button chatEmoji = Button.of(Pictures.CHAT_EMOJI).never("posts to the public chat");
        public final Button chatPlus = Button.of(Pictures.CHAT_PLUS).never("posts to the public chat");
        public final Button chatSend = Button.of(Pictures.CHAT_SEND).never("posts to the public chat");
        public final Button chatMessageField = Button.of(Pictures.CHAT_MESSAGE_FIELD).never("posts to the public chat");
        public final Button chatTabPrivate = Button.of(Pictures.CHAT_TAB_PRIVATE).free();
        public final Button chatTabServer = Button.of(Pictures.CHAT_TAB_SERVER).free();
        public final Button chatTabPrivateSelected = Button.of(Pictures.CHAT_TAB_PRIVATE_SELECTED);
        public final Button chatTabServerSelected = Button.of(Pictures.CHAT_TAB_SERVER_SELECTED);

        @Override
        public GroupSetup setup() {
            return GroupSetup.named("CHAT_BAR").back(Groups.CHAT_BAR.chatClose);
        }
    }

    public static final ChatBar CHAT_BAR = new ChatBar();

    private Groups() {
    }
}
