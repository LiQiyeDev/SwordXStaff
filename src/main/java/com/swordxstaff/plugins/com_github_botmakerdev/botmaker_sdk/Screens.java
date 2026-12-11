package com.swordxstaff.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import java.util.List;
import com.botmaker.sdk.api.screens.Button;
import java.time.Duration;
import com.botmaker.sdk.api.screens.Reached;
import com.botmaker.sdk.api.screens.Way;
import com.botmaker.sdk.api.geometry.Point;
import com.botmaker.sdk.api.screens.Hotkey;
import com.botmaker.sdk.api.input.Key;
import com.botmaker.sdk.api.screens.Pick;
import com.botmaker.sdk.api.screens.Order;
import com.botmaker.sdk.api.screens.Look;
import com.botmaker.sdk.api.screens.State;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Readout;
import com.swordxstaff.params.bot.Progress;
import com.botmaker.sdk.api.screens.Area;
import com.botmaker.sdk.api.screens.TextField;
import com.botmaker.sdk.api.screens.Scrolling;
import com.botmaker.sdk.api.screens.Scroll;
import com.botmaker.sdk.api.screens.Axes;
import com.botmaker.sdk.api.screens.Inside;
import com.botmaker.sdk.api.screens.Do;
import com.swordxstaff.calls.Bots;
import com.botmaker.sdk.api.plan.Need;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {
    public static final class Consent extends Screen {
        public final Mark consentTitleText = Mark.of(Pictures.CONSENT_TITLE_TEXT);
        public final Button consentUserAgreement = Button.of(Pictures.CONSENT_USER_AGREEMENT).free();
        public final Button consentPrivacyPolicy = Button.of(Pictures.CONSENT_PRIVACY_POLICY).free();
        public final Button consentCancel = Button.of(Pictures.CONSENT_CANCEL).never("Declines the agreement and quits the game");
        public final Button consentConfirm = Button.of(Pictures.CONSENT_CONFIRM).free();

        @Override
        public Setup setup() {
            return Setup.named("Consent").setupOnly().shot("screens/CONSENT.png").start();
        }
    }

    public static final Consent CONSENT = new Consent();

    public static final class TutorialDialogue extends Screen {
        public final Button dialoguePanel = Button.of(Pictures.DIALOGUE_PANEL).free();
        public final Button dialogueNextArrow = Button.of(Pictures.DIALOGUE_NEXT_ARROW).free();
        public final Mark dialogueNameTag = Mark.of(Pictures.DIALOGUE_NAME_TAG);
        @Override
        public Setup setup() {
            return Setup
                    .named("Tutorial dialogue")
                    .back(Screens.TUTORIAL_DIALOGUE.dialoguePanel)
                    .popup()
                    .notes("""
                            A speech box over the scene: name tag, one or two lines of text, a bobbing arrow at the bottom centre. Marker: dialogue_panel at 60,1730 (900x110); the arrow bobs and matches only at 0.91. Its text types in letter by letter, so describe right after a tap reads garbage: wait for it.
                            One tap at 540,1780 moves to the next line, or closes the box on the last one. Seen over the Prologue battle (Reina "The final showdown again. Let's do this."; Akane "Ugh, not again... We lost..."; "Lord Goddess, please help us!"), over black after Character name (Reina "This world faces a grave crisis. We need your strength.", "Come to Aethyris. Only then can we save...") and over Aethyris arrival (Akane's lines, and a reply choice).\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/TUTORIAL_DIALOGUE.png");
        }
    }

    public static final TutorialDialogue TUTORIAL_DIALOGUE = new TutorialDialogue();

    public static final class PrivacyPolicy extends Screen {
        public final Button policyBackArrow = Button.of(Pictures.POLICY_BACK_ARROW).free();
        public final Mark privacyPolicyHeader = Mark.of(Pictures.PRIVACY_POLICY_HEADER);

        @Override
        public Setup setup() {
            return Setup
                    .named("Privacy Policy")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.CONSENT.consentPrivacyPolicy)))
                    .back(Screens.PRIVACY_POLICY.policyBackArrow)
                    .notes("""
                            Legal page, no bot work. The back arrow (top left) returns to its opener (Menu user center, or Consent on a first start).
                            Its body scrolls legal text only; nothing in it to press.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/PRIVACY_POLICY.png")
                    .takes(Duration.ofMillis(3400L))
                    .from(Screens.MENU_USER_CENTER.ucPrivacyPolicy);
        }
    }

    public static final PrivacyPolicy PRIVACY_POLICY = new PrivacyPolicy();

    public static final class UserAgreement extends Screen {
        public final Button policyBackArrow = Button.of(Pictures.POLICY_BACK_ARROW).free();
        public final Mark userAgreementHeader = Mark.of(Pictures.USER_AGREEMENT_HEADER);

        @Override
        public Setup setup() {
            return Setup
                    .named("User Agreement")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.CONSENT.consentUserAgreement)))
                    .back(Screens.USER_AGREEMENT.policyBackArrow)
                    .notes("""
                            Legal page, no bot work. The back arrow (top left) returns to its opener (Menu user center, or Consent on a first start); the first tap on the link after returning from a page may do nothing.
                            Its body scrolls legal text only; nothing in it to press.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/USER_AGREEMENT.png")
                    .takes(Duration.ofMillis(2000L))
                    .from(Screens.MENU_USER_CENTER.ucUserAgreement);
        }
    }

    public static final UserAgreement USER_AGREEMENT = new UserAgreement();

    public static final class StartupLoading extends Screen {
        public final Mark startupUsrelandLabel = Mark.of(Pictures.STARTUP_USRELAND_LABEL);
        public final Mark consentTitleText = Mark.of(Pictures.CONSENT_TITLE_TEXT).absent();
        @Override
        public Setup setup() {
            return Setup
                    .named("Startup loading")
                    .allCut()
                    .loads(Duration.ofMillis(600000L))
                    .notes("""
                            A loading band: wallpaper, "Initializing resources..." and a progress bar; no input of its own.
                            Title (or Game updated) follows it on its own; nothing to press while it loads.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/LOADING_PATCH.png")
                    .from(Screens.CONSENT.consentConfirm);
        }
    }

    public static final StartupLoading STARTUP_LOADING = new StartupLoading();

    public static final class Notice extends Screen {
        public final Button noticeTabSystem = Button.of(Pictures.NOTICE_TAB_SYSTEM).free().tried();
        public final Button noticeTabNews = Button.of(Pictures.NOTICE_TAB_NEWS).free().tried();
        public final Button noticeHideToday = Button.of(Pictures.NOTICE_HIDE_TODAY).free().tried();
        public final Button noticeItem1 = Button.of(Pictures.NOTICE_ITEM_1).free().occasional().tried();
        public final Button noticeItem2 = Button.of(Pictures.NOTICE_ITEM_2).free().occasional().tried();
        public final Button noticeItem3 = Button.of(Pictures.NOTICE_ITEM_3).free().occasional().tried();
        public final Button noticeItem4 = Button.of(Pictures.NOTICE_ITEM_4).free().occasional().tried();
        public final Button noticeTabNotice = Button.of(Pictures.NOTICE_TAB_NOTICE).free().tried();
        public final Mark noticeTitle = Mark.of(Pictures.NOTICE_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Notice")
                    .notes(
                            "Opens by itself after startup loading. Only news: no rewards, no bot work. Tabs Notice, System, News; each lists changing articles, so items come and go. Don't show again today hides it for the day. News holds outside links (Discord, X, Facebook, YouTube), not clicked.")
                    .popup()
                    .reached(Reached.SURVEYED)
                    .shot("screens/NOTICE.png")
                    .has(List.of(Groups.BACK));
        }
    }

    public static final Notice NOTICE = new Notice();

    public static final class Title extends Screen {
        public final Button titleTapToPlay = Button.of(Pictures.TITLE_TAP_TO_PLAY).free();
        public final Button titleServers = Button.of(Pictures.TITLE_SERVERS).free();
        public final Button titleSettings = Button.of(Pictures.TITLE_SETTINGS).free();
        public final Button titleFollowUs = Button.of(Pictures.TITLE_FOLLOW_US).free();
        public final Button titleCustomerService = Button.of(Pictures.TITLE_CUSTOMER_SERVICE).free();
        public final Button titleNotice = Button.of(Pictures.TITLE_NOTICE).free().tried();
        public final Button titleUserCenter = Button.of(Pictures.TITLE_USER_CENTER).marking().free();
        public final Button titleSubmitLogs = Button
                .of(Pictures.TITLE_SUBMIT_LOGS)
                .never("Sends logs to the game's maker; no bot use");
        public final Button titleRepairClient = Button
                .of(Pictures.TITLE_REPAIR_CLIENT)
                .never("Can re-download the game's files; only for a broken install");
        public final Hotkey keyEsc = Hotkey.of(Key.ESCAPE).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Title")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.CONSENT.consentConfirm)))
                    .notes("""
                            The game's title: Tap to Play enters (Scene loading); a column of round buttons on the right: Servers (the current server's name beside it), Settings, Follow Us, Customer Service, Notice, User Center, Repair Client, Submit Logs.
                            Repair Client and Submit Logs are never pressed by the bot. Esc asks to quit.
                            Spends nothing, earns nothing.\
                            """)
                    .reached(Reached.SURVEYED)
                    .ready()
                    .shot("screens/TITLE.png")
                    .takes(Duration.ofMillis(8700L))
                    .after(Screens.STARTUP_LOADING);
        }
    }

    public static final Title TITLE = new Title();

    public static final class Servers extends Screen {
        public final Button serversRowSelected = Button.of(Pictures.SERVERS_ROW_SELECTED).free();
        public final Button serversRowOther = Button
                .of(Pictures.SERVERS_ROW_OTHER)
                .never(
                        "Picking another server moves the account to a new start; the run stays on the one the game chose");
        public final Button serversTabAvailable = Button.of(Pictures.SERVERS_TAB_AVAILABLE).free().tried();
        public final Button serversTabCharacters = Button.of(Pictures.SERVERS_TAB_CHARACTERS).free().tried();
        public final TextField serversSearch = TextField.of(Pictures.SERVERS_SEARCH).clearing().free().submitting().tried().types(Texts.CLOUDWOLD);
        public final Button serversSearchGo = Button.of(Pictures.SERVERS_SEARCH_GO).free().tried();
        public final Mark serversTitle = Mark.of(Pictures.SERVERS_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Servers")
                    .back(Screens.SERVERS.serversRowSelected)
                    .notes("""
                            Two tabs: Character List (this account's character on Cloudwold, Lv. 1, tagged Recent) and Available (every server by name with a status dot, a search box and its magnifier below).
                            Dots: green Rcmd, orange Crowded, red Full, grey Maintenance.
                            Tapping the highlighted server closes the list and returns to Title. The account plays on Cloudwold, the game's default; never pick another.
                            Search: serversSearch types "Cloudwold" (clears, submits), serversSearchGo filters the Available list to that one row, shown selected.
                            Typing opens Android's keyboard over the bottom half; Enter closes it.
                            The mouse wheel does not scroll the Available list (30 notches moved it 2 px); more rows sit under the sixth.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List.of("Available list: scrolling it needs a drag, the wheel does nothing"))
                    .shot("screens/SERVERS.png")
                    .from(Screens.TITLE.titleServers);
        }
    }

    public static final Servers SERVERS = new Servers();

    public static final class Settings extends Screen {
        public final Button settingsTabSound = Button.of(Pictures.SETTINGS_TAB_SOUND).free().tried();
        public final Button settingsTabOther = Button.of(Pictures.SETTINGS_TAB_OTHER).free().tried();
        public final Button settingsTextLanguage = Button
                .of(Pictures.SETTINGS_TEXT_LANGUAGE)
                .never("Stays English: the bot reads the game's words");
        public final Button settingsToggleServerChannel = Button
                .of(Pictures.SETTINGS_TOGGLE_SERVER_CHANNEL)
                .never("Only hides chat channels on Home; no bot use, left as the game sets it");
        public final Button settingsTabGame = Button.of(Pictures.SETTINGS_TAB_GAME).free().tried();
        public final Button settingsTabGraphics = Button.of(Pictures.SETTINGS_TAB_GRAPHICS).free().occasional().tried();
        public final Mark settingsTitle = Mark.of(Pictures.SETTINGS_TITLE);
        public final Button settingsOutside = Button.beside(Pictures.SETTINGS_TITLE, 0.0, 24.5).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Settings")
                    .alsoFrom(List
                            .of(Way.of(Screens.STAGE_PACKAGE.menuSettings), Way.of(Screens.CHAT.chatSettings),
                                    Way.of(Screens.PRIVATE_CHAT.chatSettingsPrivate)))
                    .back(Screens.SETTINGS.settingsOutside)
                    .notes("""
                            Opened from Title's Settings (tabs Game, Sound, Other) or, in game, from Stage's menu (tabs Game, Graphics, Sound, Other).
                            Game: text and voice language (English), chat channels shown on Home.
                            Graphics (in game only): Quality Low/Med./High/Ultra, Frame Rate 30/60, Visible Players Few/Med./Many, Bloom Off/Low/Med./High.
                            Every picture was cut at Quality Med., Frame Rate 60, Visible Players Few, Bloom Off (2026-11-02): Quality and Bloom change how everything is drawn, Visible Players how many other heroes cover the map. Keep them so; the bot changes none of them.
                            Sound: Master, Music, Sound, Voice Over sliders, all 100%.
                            Other: Vibration, Network Boost, Auto-Download Resources (Off, Wi-Fi Only, Cellular Data & Wi-Fi).
                            The game's own language setting is here, separate from Android's.\
                            """)
                    .owes(List.of("graphics options: not cut; never changed by the bot"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/SETTINGS.png")
                    .takes(Duration.ofMillis(4700L))
                    .from(Screens.TITLE.titleSettings);
        }
    }

    public static final Settings SETTINGS = new Settings();

    public static final class OfficialCommunity extends Screen {
        public final Button communityDiscord = Button
                .of(Pictures.COMMUNITY_DISCORD)
                .never("Outside link, leaves the game");
        public final Button communityFacebook = Button
                .of(Pictures.COMMUNITY_FACEBOOK)
                .never("Outside link, leaves the game");
        public final Button communityX = Button.of(Pictures.COMMUNITY_X).never("Outside link, leaves the game");
        public final Mark communityTitle = Mark.of(Pictures.COMMUNITY_TITLE);
        public final Button communityOutside = Button.beside(Pictures.COMMUNITY_TITLE, 0.0, 16.5).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Official Community")
                    .allCut()
                    .back(Screens.OFFICIAL_COMMUNITY.communityOutside)
                    .notes("""
                            Opened from Title. Links to the game's community pages; nothing to collect.
                            No close button: a tap outside the panel closes it (communityOutside).
                            Discord, Facebook and X leave the game: never pressed.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/OFFICIAL_COMMUNITY.png")
                    .from(Screens.TITLE.titleFollowUs);
        }
    }

    public static final OfficialCommunity OFFICIAL_COMMUNITY = new OfficialCommunity();

    public static final class CustomerService extends Screen {
        public final Button supportBack = Button.of(Pictures.SUPPORT_BACK).free();
        public final Mark supportHeaderLogo = Mark.of(Pictures.SUPPORT_HEADER_LOGO);

        @Override
        public Setup setup() {
            return Setup
                    .named("Customer Service")
                    .allCut()
                    .alsoFrom(List
                            .of(Way.of(Screens.MENU_USER_CENTER.ucHelpCenter),
                                    Way.of(Screens.USER_CENTER.ucContactSupportIcon)))
                    .back(Screens.CUSTOMER_SERVICE.supportBack)
                    .notes("""
                            Live chat with the game's support, full screen with Android's keyboard up. The bot never types or sends here.
                            Only input the bot uses: the back arrow (supportBack).\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/CUSTOMER_SERVICE.png")
                    .takes(Duration.ofMillis(1800L))
                    .from(Screens.TITLE.titleCustomerService);
        }
    }

    public static final CustomerService CUSTOMER_SERVICE = new CustomerService();

    public static final class UserCenter extends Screen {
        public final Button userCenterClose = Button.of(Pictures.USER_CENTER_CLOSE).free();
        public final Mark ucPageHeader = Mark.of(Pictures.UC_PAGE_HEADER);
        public final Button ucLinkAccountIcon = Button.of(Pictures.UC_LINK_ACCOUNT_ICON).free();
        public final Mark ucPageLogo = Mark.of(Pictures.UC_PAGE_LOGO);
        public final Button ucContactSupportIcon = Button.of(Pictures.UC_CONTACT_SUPPORT_ICON).free();
        public final Button ucTermsIcon = Button.of(Pictures.UC_TERMS_ICON).free().leaving();
        public final Button ucCookiesIcon = Button.of(Pictures.UC_COOKIES_ICON).free().leaving();
        public final Button ucUnlinkIcon = Button.of(Pictures.UC_UNLINK_ICON).never("Changes the account's login; the user's call");
        public final Button ucDeleteAccountIcon = Button.of(Pictures.UC_DELETE_ACCOUNT_ICON).never("Deletes the account for good; the user's call");
        public final Button ucSubscriptionEmailIcon = Button.of(Pictures.UC_SUBSCRIPTION_EMAIL_ICON).free();
        public final Button ucSwitchButton = Button.of(Pictures.UC_SWITCH_BUTTON).free();
        public final Readout gameId = Readout.text(Area.of(Pictures.UC_PAGE_LOGO, -0.643, 2.185, 2.286, 0.338)).into(Progress::gameId);

        @Override
        public Setup setup() {
            return Setup
                    .named("User Center")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.MENU_USER_CENTER.ucAccountCenter)))
                    .back(Screens.USER_CENTER.userCenterClose)
                    .notes("""
                            The account's page, a native Android view: Guest or the bound account, its ID (read as Progress.gameId), version, and rows Link Account, Contact Support, Terms and Conditions, Manage Cookies, Unlink, Delete Account, Subscription Email; a Switch button below them (scroll down a little to see it; the rows move up about 140 px).
                            Mapped by pictures: the header "User Center" and the big logo are its marker; each row by its icon.
                            Contact Support opens the support chat (Customer Service). Terms and Conditions and Manage Cookies raise Consent's agreement dialog (Cancel, Confirm) over this page; Escape closes it without choosing. Subscription Email opens Email Subscription Center (a web form the bot never fills).
                            Link Account opens Link Account, whose Google row links the game account to Google (plan LINK_GOOGLE, then GoogleChooseAccount picks the account). Switch opens Switch Reminder, whose Confirm opens Switch Account, whose "Sign in with Google" signs in (plan PROVE_GOOGLE_LINK).
                            Those presses are never for a run exploring alone; a plan presses them when it serves its goal, the user's choice by plan(). Unlink and Delete Account are never pressed.
                            Once linked, the game ID is kept in Progress.boundGameId; a Google row that later reads unbound waits for the user, never links again.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/USER_CENTER.png")
                    .takes(Duration.ofMillis(2300L))
                    .from(Screens.TITLE.titleUserCenter);
        }
    }

    public static final UserCenter USER_CENTER = new UserCenter();

    public static final class SceneLoading extends Screen {
        public final Button sceneLoadingText = Button.of(Pictures.SCENE_LOADING_TEXT).free();
        public final Mark islandLoadingPattern = Mark.of(Pictures.ISLAND_LOADING_PATTERN);

        @Override
        public Setup setup() {
            return Setup
                    .named("Scene loading")
                    .alsoFrom(List.of(Way.of(Screens.WORLD.worldIslandOriginisle), Way.onItsOwn(Screens.LOGGING_IN)))
                    .notes("Shown after Logging in... while the first scene loads: a dark wallpaper of monster silhouettes, a running chibi and \"Loading...\" whose letters bounce. No inputs. The marker is the word Loading as cut; it bounces, so a run may miss it.")
                    .owes(List.of("marker: the word bounces; a still part of the wallpaper wasn't cut in time"))
                    .shot("screens/SCENE_LOADING.png")
                    .from(Screens.TITLE.titleTapToPlay);
        }
    }

    public static final SceneLoading SCENE_LOADING = new SceneLoading();

    public static final class LoggingIn extends Screen {
        public final Mark loggingInText = Mark.of(Pictures.LOGGING_IN_TEXT);

        @Override
        public Setup setup() {
            return Setup
                    .named("Logging in")
                    .allCut()
                    .loads(Duration.ofMillis(60000L))
                    .notes(
                            "\"Logging in...\" in a dark band over Title, after Tap to Play. No inputs: it leaves by itself to Scene loading within a few seconds.")
                    .reached(Reached.SURVEYED)
                    .shot("screens/LOGGING_IN.png");
        }
    }

    public static final LoggingIn LOGGING_IN = new LoggingIn();

    public static final class PrologueBattle extends Screen {
        public final Mark prologueTurnPortrait = Mark.of(Pictures.PROLOGUE_TURN_PORTRAIT);

        @Override
        public Setup setup() {
            return Setup
                    .named("Prologue battle")
                    .notes("""
                            The first scene after Tap to Play (Logging in..., then Loading..., then this): a scripted boss battle. Reina and Akane face a tentacled boss, Chaos Tyrant.
                            Seen in order: Reina's dialogue; one tap at 540,1780; the fight played on its own (HUD "Round 1/25", turn-order bar with portraits at the top, boss HP bar showing x98, flame slash effects); then Akane's dialogue "Ugh, not again... We lost...". Akane is shown crying in the bottom left.
                            No HUD button was found or tapped yet: during the fight nothing was tried.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List.of("every input of the battle HUD (none found yet)", "what follows the second dialogue"))
                    .shot("screens/PROLOGUE_BATTLE.png")
                    .from(Screens.SCENE_LOADING.sceneLoadingText);
        }
    }

    public static final PrologueBattle PROLOGUE_BATTLE = new PrologueBattle();

    public static final class PrologueNarration extends Screen {
        public final Button dialoguePanel = Button.of(Pictures.DIALOGUE_PANEL).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Prologue narration")
                    .notes(
                            "A dark scene of a long-haired winged figure with a quote shown in grey: \"Until / an adventurer appears, / rekindling\" (cut at that point). Seen once after the second Tutorial dialogue line \"Lord Goddess, please help us!\" was tapped and Scene loading passed. No tap was made on it: it moved on to Select body type by itself.")
                    .reached(Reached.SURVEYED)
                    .owes(List
                            .of("marker — the screen changed before it could be cut, a run may need a wait",
                                    "what a tap does here (it advanced alone)"))
                    .from(Screens.TUTORIAL_DIALOGUE.dialoguePanel);
        }
    }

    public static final PrologueNarration PROLOGUE_NARRATION = new PrologueNarration();

    public static final class SelectBodyType extends Screen {
        public final Button bodyTypeNext = Button.of(Pictures.BODY_TYPE_NEXT).free();
        public final Button bodyTypeA = Button.of(Pictures.BODY_TYPE_A).free().tried();
        public final Button bodyTypeB = Button.of(Pictures.BODY_TYPE_B).free().tried();
        public final Mark bodyTypeTitle = Mark.of(Pictures.BODY_TYPE_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Select body type")
                    .notes("""
                            Character creation, first step: "Select Body Type" at the top, two large figures (a short-haired one on the left, a long-haired one on the right) and, below, two head icons and a black Next bar.
                            The picked figure is lit with a yellow outline and its head icon is in colour; the other is greyed. Opens with the left one picked.
                            Tapping the right head icon (825,1665) picks the right figure; tapping the left one (290,1665) picks the left again. Both stay on the screen, nothing is left. Not tapped: Next.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List.of("Next (leaves, not tried yet)"))
                    .shot("screens/SELECT_BODY_TYPE.png")
                    .from(Screens.PROLOGUE_NARRATION.dialoguePanel);
        }
    }

    public static final SelectBodyType SELECT_BODY_TYPE = new SelectBodyType();

    public static final class CharacterCustomization extends Screen {
        public final Button customizationNext = Button.of(Pictures.CUSTOMIZATION_NEXT).free();
        public final Button customizationTabHair = Button.of(Pictures.CUSTOMIZATION_TAB_HAIR).free().tried();
        public final Button customizationTabFace = Button.of(Pictures.CUSTOMIZATION_TAB_FACE).free().tried();
        public final Button customizationTabTrait = Button.of(Pictures.CUSTOMIZATION_TAB_TRAIT).free().tried();
        public final Button customizationShuffle = Button.of(Pictures.CUSTOMIZATION_SHUFFLE).free().tried();
        public final Button customizationReset = Button.of(Pictures.CUSTOMIZATION_RESET).free();
        public final Mark customizationHeader = Mark.of(Pictures.CUSTOMIZATION_HEADER);

        @Override
        public Setup setup() {
            return Setup
                    .named("Character customization")
                    .notes("""
                            Character creation, second step, after Next on Select body type. "Customization" at the top, the character running on a meadow, an outfit strip (Visage Try-On), four tabs General / Hair / Face / Trait, a back arrow and a black Next bar at the bottom.
                            Opens on General (Skin Tone swatches). Tapping Hair shows Hairstyle / Hair Color; Face shows Eyebrows / Eyes / Pupil Color / Lips / Makeup; Trait shows a grid of options. The screen stays the same, only the panel changes.
                            Shuffle (round arrows, right side) changed the character's hair and skin at once. Reset (circle arrows below it) opens Reset confirm.
                            Not tried: Next, the back arrow, the swatches, the outfit icons.
                            The notice_back and dialogue_next_arrow pictures also score as found on this screen: they clash with the bottom bar.\
                            """)
                    .owes(List.of("Next (leaves)", "the back arrow (untried)", "swatches and outfit try-on icons"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/CHARACTER_CUSTOMIZATION.png")
                    .takes(Duration.ofMillis(10800L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.SELECT_BODY_TYPE.bodyTypeNext);
        }
    }

    public static final CharacterCustomization CHARACTER_CUSTOMIZATION = new CharacterCustomization();

    public static final class ResetConfirm extends Screen {
        public final Button resetConfirmOk = Button.of(Pictures.RESET_CONFIRM_OK).never("resets the look the user chose").tried();
        public final Mark resetConfirmText = Mark.of(Pictures.RESET_CONFIRM_TEXT);

        @Override
        public Setup setup() {
            return Setup
                    .named("Reset confirm")
                    .back(Groups.CONFIRM_DIALOG.cancel)
                    .notes("""
                            A "Confirm" box: "Reset your character customization?" with Cancel and OK. Opened by the reset icon on Character customization.
                            Cancel closed it and kept the look. OK closed it too: the screen below came back (the look was not checked to have changed).\
                            """)
                    .popup()
                    .reached(Reached.TRIED)
                    .shot("screens/RESET_CONFIRM.png")
                    .has(List.of(Groups.CONFIRM_DIALOG))
                    .from(Screens.CHARACTER_CUSTOMIZATION.customizationReset);
        }
    }

    public static final ResetConfirm RESET_CONFIRM = new ResetConfirm();

    public static final class CharacterName extends Screen {
        public final TextField nameField = TextField.of(Pictures.NAME_FIELD).free().submitting().tried().types(Texts.BOTMAKER);
        public final Button nameLetsGo = Button.of(Pictures.NAME_LETS_GO).free().leaving();
        public final Mark nameTitle = Mark.of(Pictures.NAME_TITLE);
        @Override
        public Setup setup() {
            return Setup
                    .named("Character name")
                    .notes("""
                            Character creation, last step seen: "Character Name" at the top, the character on a meadow, a text field "Enter your name" with a 0/16 count, a back arrow and a yellow LET'S GO! bar.
                            Tapping the field opens Android's keyboard (the frame shrinks to about 1006 px tall; the field becomes a white bar above the keys) and hides LET'S GO!. The game's key tool typed lowercase and mangled "BotMaker" (shift taps landed wrong); text sent by adb "input text BotMaker" was typed correctly. Enter closed the keyboard and the name showed in the game's field.
                            The back arrow looks like customization_back and both are found here.
                            Pressing LET'S GO! commits the name on the account (name BotMaker, chosen by the user).\
                            """)
                    .owes(List.of("LET'S GO! (leaves, about to be pressed)", "the back arrow (untried)"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/CHARACTER_NAME.png")
                    .takes(Duration.ofMillis(18200L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.CHARACTER_CUSTOMIZATION.customizationNext);
        }
    }

    public static final CharacterName CHARACTER_NAME = new CharacterName();

    public static final class AethyrisArrival extends Screen {
        @Override
        public Setup setup() {
            return Setup
                    .named("Aethyris arrival")
                    .notes("""
                            The first scene of the world after naming the character: a meadow with a large cherry tree, a cat-eared girl, a crate with a bobbing "Open" label and a red ! badge, a white-haired character lying on the grass. The scene moves by itself (the crate view was gone seconds later) and Akane's dialogue ("Hey, you're awake! I'm Akane, your trusty guide! Nice to meet ya!") covers it.
                            Before it: Reina's dialogue "This world faces a grave crisis. We need your strength." and "Come to Aethyris. Only then can we save..." over black.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List
                            .of("marker — the scene moves on by itself before a still part can be cut",
                                    "the crate (Open) not tried"))
                    .from(Screens.TUTORIAL_DIALOGUE.dialoguePanel);
        }
    }

    public static final AethyrisArrival AETHYRIS_ARRIVAL = new AethyrisArrival();

    public static final class DialogueChoice extends Screen {
        public final Button choiceStaff = Button.of(Pictures.CHOICE_STAFF).free();
        public final Button choiceSword = Button
                .of(Pictures.CHOICE_SWORD)
                .never("picks the Sword class, once per account; this account chose Staff");
        public final Mark upgradeLevelArrow = Mark.of(Pictures.UPGRADE_LEVEL_ARROW).absent();
        public final Mark choiceBar = Mark.of(Pictures.CHOICE_BAR);

        @Override
        public Setup setup() {
            return Setup
                    .named("Dialogue choice")
                    .back(Screens.DIALOGUE_CHOICE.choiceStaff)
                    .popup()
                    .notes("""
                            A reply bar over the dialogue: an arrow, one line "I'm here to save the world...", a star at the right. Seen once, over Akane's "Hey, you're awake!" in Aethyris. Only one reply was offered.
                            Tapping it (540,1480) sent the reply: the bar went and Akane answered "Whoa! The Goddess made the perfect pick, and that's exactly why I'm here, too!".\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/DIALOGUE_CHOICE.png")
                    .from(Screens.TUTORIAL_DIALOGUE.dialoguePanel);
        }
    }

    public static final DialogueChoice DIALOGUE_CHOICE = new DialogueChoice();

    public static final class CartBlueprint extends Screen {
        public final Button cartBlueprintCard = Button.of(Pictures.CART_BLUEPRINT_CARD).marking().free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Cart blueprint")
                    .notes("""
                            Tutorial: after Akane's chores line, the island shows the Cart's blueprint card with "Open" over it.
                            The red ! badge on the card is skipped by the marker.
                            Tapping the card opens Unlock cart.\
                            """)
                    .reached(Reached.TRIED)
                    .shot("screens/CART_BLUEPRINT.png")
                    .from(Screens.TUTORIAL_DIALOGUE.dialogueNextArrow);
        }
    }

    public static final CartBlueprint CART_BLUEPRINT = new CartBlueprint();

    public static final class UnlockFurniture extends Screen {
        public final Button unlockButton = Button.of(Pictures.UNLOCK_BUTTON).marking().free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Unlock furniture")
                    .alsoFrom(List.of(Way.of(Screens.HOUSE.housePackageCard)))
                    .notes("""
                            Cart (Resources): holds all AFK resources.
                            Unlock is free in the tutorial; its glowing frame pulses, so the picture is the pill's inside.
                            Unlock opens Feature unlocked.\
                            """)
                    .reached(Reached.TRIED)
                    .shot("screens/UNLOCK_CART.png")
                    .from(Screens.CART_BLUEPRINT.cartBlueprintCard);
        }
    }

    public static final UnlockFurniture UNLOCK_FURNITURE = new UnlockFurniture();

    public static final class FeatureUnlocked extends Screen {
        public final Button tapToContinue = Button.of(Pictures.TAP_TO_CONTINUE).free().tried();
        public final Mark unlockedTitle = Mark.of(Pictures.UNLOCKED_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Feature unlocked")
                    .notes("""
                            Shown after any feature is unlocked (first: Cart); the item in the middle changes, the UNLOCKED title stays.
                            Tap to Continue closes it; in the tutorial Akane's dialogue follows.\
                            """)
                    .reached(Reached.TRIED)
                    .takes(Duration.ofMillis(7200L))
                    .shot("screens/CART_UNLOCKED.png")
                    .from(Screens.UNLOCK_FURNITURE.unlockButton);
        }
    }

    public static final FeatureUnlocked FEATURE_UNLOCKED = new FeatureUnlocked();

    public static final class Island extends Screen {
        public final Button islandCartButton = Button.of(Pictures.ISLAND_CART_BUTTON).marking().free();

        @Override
        public Setup setup() {
            return Setup.named("Island").shot("screens/ISLAND.png").from(Screens.TUTORIAL_DIALOGUE.dialogueNextArrow);
        }
    }

    public static final Island ISLAND = new Island();

    public static final class Cart extends Screen {
        public final Button cartRowUnlock = Button.of(Pictures.CART_ROW_UNLOCK).never("spends wood and stone; the plan decides").tried().repeated();
        public final Button cartClaimAll = Button.of(Pictures.CART_CLAIM_ALL).free();
        public final Button cartRowUpgrade = Button.of(Pictures.CART_ROW_UPGRADE).never("spends wood and stone; the plan decides").repeated();
        public final Button cartoutside = Button.beside(Pictures.CART_CLAIM_ALL, 0.0, 2.8).free();
        public final Mark cartHeaderPicture = Mark.of(Pictures.CART_HEADER_PICTURE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Cart")
                    .alsoFrom(List.of(Way.of(Screens.ROLLA_INFO.itemSourceGo)))
                    .back(Screens.CART.cartoutside)
                    .notes("""
                            Cart: AFK resources pile up here. Rows: Rolla (+1000/h at Lv.1), Wood and Stone (+50/h each); Raw Ore and Battle Essence unlock at Lv. 3.
                            Tutorial: each row is unlocked free with its Unlock button, then Claim All gives what piled up (You received).
                            Each unlocked row has an upgrade arrow, opening Furniture upgrade.
                            No close button: a tap below the panel closes it (cartOutside); Back does nothing.
                            The tutorial dims all but the highlighted button, so pictures cut then score low after it.\
                            """)
                    .reached(Reached.TRIED)
                    .shot("screens/CART.png")
                    .takes(Duration.ofMillis(5900L))
                    .from(Screens.ISLAND.islandCartButton);
        }
    }

    public static final Cart CART = new Cart();

    public static final class YouReceived extends Screen {
        public final Button youReceivedTitle = Button.of(Pictures.YOU_RECEIVED_TITLE).marking().free();

        @Override
        public Setup setup() {
            return Setup.named("You received").back(Screens.YOU_RECEIVED.youReceivedTitle).notes("""
                    Shows what was just claimed (Cart's Claim All: Rolla, Stone, Wood). A tap on it closes it.
                    It opens a few seconds after the claim.\
                    """)
                    .popup()
                    .reached(Reached.TRIED)
                    .shot("screens/YOU_RECEIVED.png")
                    .takes(Duration.ofMillis(6700L))
                    .from(Screens.CART.cartClaimAll);
        }
    }

    public static final YouReceived YOU_RECEIVED = new YouReceived();

    public static final class FurnitureUpgrade extends Screen {
        public final Button upgradeTabWood = Button.of(Pictures.UPGRADE_TAB_WOOD).free().tried();
        public final Button upgradeTabStone = Button.of(Pictures.UPGRADE_TAB_STONE).free().tried();
        public final Mark upgradeLevelArrow = Mark.of(Pictures.UPGRADE_LEVEL_ARROW);

        @Override
        public Setup setup() {
            return Setup
                    .named("Furniture upgrade")
                    .notes("""
                            Upgrades one Cart row: tabs Rolla, Wood, Stone along the top; shows the yield and reserve at this level and the next, and the upgrade cost (Wood, Stone, Rolla).
                            Lv.1 to Lv.2 needs Blessing Lv. 2 first.
                            The Rolla tab's coin shines, so it has no picture; it is the tab shown first from the Rolla row.
                            upgrade_back also matches notice_back, name_back and customization_back (same black pill).\
                            """)
                    .owes(List.of("upgrade_tab_rolla: the coin shines, so no still picture yet"))
                    .reached(Reached.TRIED)
                    .shot("screens/FURNITURE_UPGRADE.png")
                    .has(List.of(Groups.BACK))
                    .from(Screens.CART.cartRowUpgrade);
        }
    }

    public static final FurnitureUpgrade FURNITURE_UPGRADE = new FurnitureUpgrade();

    public static final class House extends Screen {
        public final Button housePackageCard = Button.of(Pictures.HOUSE_PACKAGE_CARD).unlike(List.of(Pictures.CART_BLUEPRINT_CARD)).free();
        public final Button houseStorageChest = Button.of(Pictures.HOUSE_STORAGE_CHEST).free();
        public final Mark houseArchWindow = Mark.of(Pictures.HOUSE_ARCH_WINDOW);
        public final Mark navHomeSelected = Mark.of(Pictures.NAV_HOME_SELECTED).absent();
        @Override
        public Setup setup() {
            return Setup.named("House").shot("screens/HOUSE.png").from(Screens.TUTORIAL_DIALOGUE.dialogueNextArrow);
        }
    }

    public static final House HOUSE = new House();

    public static final class StorageChest extends Screen {
        public final Mark itemTitle = Mark.of(Pictures.ITEM_TITLE);
        public final Mark storageTabBag = Mark.of(Pictures.STORAGE_TAB_BAG);
        @Override
        public Setup setup() {
            return Setup
                    .named("Storage chest")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.HOME.houseStorageChest)))
                    .backTo(Screens.HOME)
                    .notes("""
                            The bag ("Item"): materials the AFK Cart gathered and loot (2026-12-09: Wood 1.15K, Stone 1.15K, a red crystal 60, a dark ore 27, a purple orb 8). Currencies along the top: Rolla and two others.
                            Bottom bar (Groups.STORAGE_TABS): Back, then four tabs bag (Item), gear (Gear), gem (Gem), pot (Dish); the selected one is a yellow pill. Each tab is its own tab screen.
                            The Type pill opens a Sort dropdown in place (Type, Quality, Obtained Time); it only reorders the grid, no bot work; a second tap closes it.
                            Marker: item_title + storage_tab_bag (the yellow bag pill); cut by day, undimmed.
                            Tutorial: opened from the House's storage chest; it dims all but Back.\
                            """)
                    .reached(Reached.TRIED)
                    .shot("screens/STORAGE_CHEST.png")
                    .takes(Duration.ofMillis(12100L))
                    .has(List.of(Groups.BACK, Groups.STORAGE_TABS))
                    .from(Screens.HOUSE.houseStorageChest);
        }
    }

    public static final StorageChest STORAGE_CHEST = new StorageChest();

    public static final class Character extends Screen {
        public final Button charSkillIcon = Button.of(Pictures.CHAR_SKILL_ICON).free();
        public final Mark charClassIcon = Mark.of(Pictures.CHAR_CLASS_ICON);
        public final Button slotWeapon = Button.beside(Pictures.CHAR_SKILL_ICON, -5.64, -9.46).free();
        public final Button slotRightTop = Button.beside(Pictures.CHAR_SKILL_ICON, 8.61, -10.66).free();
        public final Button slotRightMiddle = Button.beside(Pictures.CHAR_SKILL_ICON, 9.36, -6.96).free();
        public final Button slotRightBottom = Button.beside(Pictures.CHAR_SKILL_ICON, 8.61, -3.21).free();
        public final Button charClassIcon2 = Button.of(Pictures.CHAR_CLASS_ICON).free().tried();
        public final Button charRankButton = Button.of(Pictures.CHAR_RANK_BUTTON).free();
        public final Button charStatsBar = Button.of(Pictures.CHAR_STATS_BAR).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Character")
                    .notes("""
                            The character: class emblem (No Class at first), gear slots around the hero (left: weapon; right: three more), a locked slot under the weapon.
                            Skill and Class buttons under the hero; level, rank and stats (ATK, DEF, HP, SPD) below.
                            Opened from the bottom bar's first tab (the hero's face).
                            Class (char_class_icon, also the marker) only says "Ascend to Warrior/Mage to unlock" until the hero ascends.
                            No Rank opens Rank Advancement; the Stats bar opens Character stats.
                            Tutorial: equip the Novice Staff from the left slot (ATK 60 to 84, SPD 48 to 55), then Skill.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/CHARACTER.png")
                    .takes(Duration.ofMillis(7600L))
                    .has(List.of(Groups.NAV_BAR, Groups.TOP_BAR))
                    .from(Groups.NAV_BAR.character);
        }
    }

    public static final Character CHARACTER = new Character();

    public static final class ReplaceGear extends Screen {
        public final Button gearNoviceStaff = Button.of(Pictures.GEAR_NOVICE_STAFF).free().occasional();
        public final Mark replaceGearTitle = Mark.of(Pictures.REPLACE_GEAR_TITLE);
        public final Button replaceGearOutside = Button.beside(Pictures.REPLACE_GEAR_TITLE, 0.0, 22.2).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Replace gear")
                    .alsoFrom(List
                            .of(Way.of(Screens.CHARACTER.slotRightMiddle),
                                    Way.of(Screens.CHARACTER.slotRightBottom)))
                    .back(Screens.REPLACE_GEAR.replaceGearOutside)
                    .notes("""
                            Lists the gear that fits the slot pressed on Character; a tap on an item opens Gear details.
                            First item: Novice Staff (Common, power 81, Level 3), given for picking Staff.\
                            """)
                    .reached(Reached.TRIED)
                    .takes(Duration.ofMillis(5100L))
                    .shot("screens/EQUIP_WEAPON.png")
                    .from(Screens.CHARACTER.slotRightTop);
        }
    }

    public static final ReplaceGear REPLACE_GEAR = new ReplaceGear();

    public static final class GearDetails extends Screen {
        public final Button gearLock = Button.of(Pictures.GEAR_LOCK).looks(List.of(Look.of(Pictures.GEAR_LOCKED, State.SELECTED))).free().tried();
        public final Button gearEquip = Button.of(Pictures.GEAR_EQUIP).leaving().never("changes the hero's gear; the plan decides");
        public final Button gearReplace = Button.of(Pictures.GEAR_REPLACE).free().occasional().tried();
        public final Button gearEnhance = Button.of(Pictures.GEAR_ENHANCE).free().occasional();
        public final Mark gearShare = Mark.of(Pictures.GEAR_SHARE);
        public final Button gearDetailsOutside = Button.beside(Pictures.GEAR_SHARE, -7.25, 37.3).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Gear details")
                    .alsoFrom(List.of(Way.of(Screens.CHARACTER.slotWeapon)))
                    .back(Screens.GEAR_DETAILS.gearDetailsOutside)
                    .notes("""
                            One piece of gear: rarity, power, level, stats; Equip puts it on and goes back to Character.
                            Share and lock icons at the top right; the lock toggles the gear's lock (gear_lock / gear_locked), nothing else changes.
                            Replace (shown for worn gear) opens Replace gear for the slot; it is not a way back.\
                            """)
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(10700L))
                    .shot("screens/GEAR_DETAILS.png")
                    .from(Screens.REPLACE_GEAR.gearNoviceStaff);
        }
    }

    public static final GearDetails GEAR_DETAILS = new GearDetails();

    public static final class Skills extends Screen {
        public final Button skillsLoadoutPrev = Button.of(Pictures.SKILLS_LOADOUT_PREV).free().tried();
        public final Button skillsLoadoutNext = Button.of(Pictures.SKILLS_LOADOUT_NEXT).free().tried();
        public final Button skillsWaterShot = Button.of(Pictures.SKILLS_WATER_SHOT).free();
        public final Mark skillsLoadoutPencil = Mark.of(Pictures.SKILLS_LOADOUT_PENCIL);
        public final Button enhanceTabGoals = Button.of(Pictures.ENHANCE_TAB_GOALS).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Skills")
                    .notes("""
                            Skill loadout: eight skill slots around the hero (four each side), loadout pages with arrows and a pencil to rename.
                            Tabs Technique, Charm, Shard, an All box; the bottom bar has Skill and Goals.
                            A technique pressed opens Technique details; its Equip asks for a slot, then fills it.
                            Tutorial: Water Shot (the Staff's first technique) goes in the top-left slot.\
                            """)
                    .owes(List
                            .of(
                                    "inputs — loadout arrows, Charm and Shard tabs, All, Goals: untried while the tutorial leads"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/SKILLS.png")
                    .takes(Duration.ofMillis(7900L))
                    .has(List.of(Groups.BACK, Groups.TOP_BAR))
                    .from(Screens.CHARACTER.charSkillIcon);
        }
    }

    public static final Skills SKILLS = new Skills();

    public static final class TechniqueDetails extends Screen {
        public final Button techniqueEquip = Button.of(Pictures.TECHNIQUE_EQUIP).never("changes the loadout; the plan decides");
        public final Mark techniquePin = Mark.of(Pictures.TECHNIQUE_PIN);

        @Override
        public Setup setup() {
            return Setup
                    .named("Technique details")
                    .back(Screens.TECHNIQUE_DETAILS.techniqueEquip)
                    .notes("""
                            One technique: rarity, type (Water Shot: Rare, Single-Hit DMG, 43.6%+3 DMG to 1 enemy within 4 grids), its range grid and source.
                            Equip, then a slot on Skills; Enhance levels it up (not tried).
                            Its share icon also matches Gear details' header; the pin icon tells them apart.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List.of("technique_enhance — its frame moved when cut; cut and try after the tutorial"))
                    .takes(Duration.ofMillis(5500L))
                    .shot("screens/TECHNIQUE_DETAILS.png")
                    .from(Screens.SKILLS.skillsWaterShot);
        }
    }

    public static final TechniqueDetails TECHNIQUE_DETAILS = new TechniqueDetails();

    public static final class World extends Screen {
        public final Button worldIslandOriginisle = Button.of(Pictures.WORLD_ISLAND_ORIGINISLE).free();
        public final Button worldChest = Button.of(Pictures.WORLD_CHEST).free();
        public final Mark worldTabSelected = Mark.of(Pictures.WORLD_TAB_SELECTED);
        public final Button worldAppleIcon = Button.of(Pictures.WORLD_APPLE_ICON).free();
        @Override
        public Setup setup() {
            return Setup
                    .named("World")
                    .notes("""
                            The world map, the Nav bar's portal tab: a sea with Originisle in the middle ("03 Originisle, Ahead of 33.1% of Players" on 2026-12-09).
                            The island card opens Scene loading, then Stage (Originisle I).
                            Top bar: avatar, power; top right: Destiny Fruit (apple, opens its item popup) and energy.
                            Bottom left: the world chest icon (World chest).
                            Other islands show at the edges, under cloud: not yet open on this account.\
                            """)
                    .owes(List
                            .of("other islands (top right, left edge) and panning the sea map: untried; drag needed",
                                    "energy (top right) here: likely Stamina info, as Island HUD's; Island HUD is not on World",
                                    "nav bar's locked middle icons: Home's navLockedLeft/Right, not a group's"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/NAV_PORTAL.png")
                    .takes(Duration.ofMillis(8600L))
                    .has(List.of(Groups.NAV_BAR, Groups.TOP_BAR))
                    .from(Groups.NAV_BAR.portal);
        }
    }

    public static final World WORLD = new World();

    public static final class Stage extends Screen {
        public final Button stageBoar = Button.of(Pictures.STAGE_BOAR).free();
        public final Button stageOreNode = Button.of(Pictures.STAGE_ORE_NODE).free().occasional().tried();
        public final Button stageWoodNode = Button.of(Pictures.STAGE_WOOD_NODE).free().occasional().tried();
        public final Button stagePlantMonster = Button.of(Pictures.STAGE_PLANT_MONSTER).free().leaving().occasional();
        public final Button stageBoarIdle = Button.of(Pictures.STAGE_BOAR_IDLE).free().occasional();
        public final Button stageBoarCheck = Button.of(Pictures.STAGE_BOAR_CHECK).free().occasional();
        public final Button stagePlantIdle = Button.of(Pictures.STAGE_PLANT_IDLE).free().occasional();
        public final Mark stageQuestIcon = Mark.of(Pictures.STAGE_QUEST_ICON);
        public final Mark navHomeSelected = Mark.of(Pictures.NAV_HOME_SELECTED).absent();
        @Override
        public Setup setup() {
            return Setup
                    .named("Stage")
                    .backTo(Screens.HOME)
                    .notes("""
                            The island stage (Originisle I), reached from World's island card through Scene loading.
                            Stage is a window on a big tile map. A tap on a visible ground cell walks the hero there.
                            The game finds the path itself, round trees and rocks: checked from (27, 17) to (23, 21) round the tree clumps.
                            The camera does not follow the walk. A swipe on the ground pans it.
                            The minimap's label (about 860,399 and 877,434) says the map and the hero's cell: "Originisle I (25, 19)".
                            One cell is about 150 px across and 170 px down; x grows to the right, y grows upward.
                            Quest panel bottom left: "The First Battles", Originisle I Battle Wins 1/2. Its icon opens the quest's details; it does not walk there.
                            Resource nodes (ore, wood log) show on the map; a tap on one did nothing seen in the tutorial.
                            A chat strip sits above the back button.\
                            """)
                    .owes(List
                            .of("minimap — its inside moves with the hero; needs a spot or a still part of its ring",
                                    "chat strip — only text; not cut",
                                    "quest claim gift — the tutorial's highlight pulses over it; cut it after the tutorial",
                                    "stage_quest_tracker — same icon as the marker stage_quest_icon; keep one",
                                    "stage_plant_monster — monsters animate; cut from leaves, weak; needs a still part or several looks"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/STAGE.png")
                    .has(List.of(Groups.BACK, Groups.TOP_BAR, Groups.ISLAND_HUD))
                    .after(Screens.SCENE_LOADING);
        }
    }

    public static final Stage STAGE = new Stage();

    public static final class Battle extends Screen {
        public final Button battleStart = Button.of(Pictures.BATTLE_START).free().leaving();
        public final Button battleLock = Button.of(Pictures.BATTLE_LOCK).free().tried();
        public final Button battleLoadoutSwap = Button.of(Pictures.BATTLE_LOADOUT_SWAP).free();
        public final Button battleCamera = Button.of(Pictures.BATTLE_CAMERA).marking().free().tried();
        @Override
        public Setup setup() {
            return Setup
                    .named("Battle")
                    .notes("""
                            The pre-fight view, reached by tapping an enemy on Stage (through the loading wallpaper).
                            Shows Round 0/15, the enemy above, the hero below, Start Battle, the camera and lock buttons, and Loadout 1 with its skill slots.
                            Start Battle plays the fight by itself: Start Battle and the loadout label go, the round counter runs (Round 1/15).
                            A won fight returns to Stage in about 5 s with no result screen.
                            The camera button changes the view in place; the lock button showed no change.
                            The loadout swap opens Skill Loadout (4 loadouts, Edit, OK). Edit opens the loadout editor, where Escape is refused: "Cannot return while in battle".\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/BATTLE.png")
                    .takes(Duration.ofMillis(4500L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.STAGE.stageBoar);
        }
    }

    public static final Battle BATTLE = new Battle();

    public static final class StageQuestTracker extends Screen {
        public final Button questClaimButton = Button.of(Pictures.QUEST_CLAIM_BUTTON).free().tried();
        public final Mark questGoalLabel = Mark.of(Pictures.QUEST_GOAL_LABEL);
        public final Button questTrackerGo = Button.of(Pictures.QUEST_TRACKER_GO).free();
        public final Button questTrackerOutside = Button.beside(Pictures.QUEST_TRACKER_GO, 0.0, 5.0).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Stage quest tracker")
                    .back(Screens.STAGE_QUEST_TRACKER.questTrackerOutside)
                    .shot("screens/STAGE_QUEST_TRACKER.png")
                    .takes(Duration.ofMillis(4200L))
                    .from(Groups.ISLAND_HUD.questTracker);
        }
    }

    public static final StageQuestTracker STAGE_QUEST_TRACKER = new StageQuestTracker();

    public static final class BattleLoadoutSwap extends Screen {
        public final Button loadoutEdit = Button.of(Pictures.LOADOUT_EDIT).free();
        public final Button loadoutOk = Button.of(Pictures.LOADOUT_OK).free();
        public final Mark loadoutRadioEmpty = Mark.of(Pictures.LOADOUT_RADIO_EMPTY);

        @Override
        public Setup setup() {
            return Setup
                    .named("Battle loadout swap")
                    .back(Screens.BATTLE_LOADOUT_SWAP.loadoutOk)
                    .takes(Duration.ofMillis(5900L))
                    .shot("screens/BATTLE_LOADOUT_SWAP.png")
                    .from(Screens.BATTLE.battleLoadoutSwap);
        }
    }

    public static final BattleLoadoutSwap BATTLE_LOADOUT_SWAP = new BattleLoadoutSwap();

    public static final class LoadoutEdit extends Screen {
        public final Button loadoutEditCharmTab = Button.of(Pictures.LOADOUT_EDIT_CHARM_TAB).free().tried();
        public final Button loadoutEditTechniqueTab = Button.of(Pictures.LOADOUT_EDIT_TECHNIQUE_TAB).free();
        public final Button loadoutEditEmptySlot = Button.of(Pictures.LOADOUT_EDIT_EMPTY_SLOT).free().tried();
        public final Mark loadoutEditHeader = Mark.of(Pictures.LOADOUT_EDIT_HEADER);

        @Override
        public Setup setup() {
            return Setup
                    .named("Loadout edit")
                    .owes(List
                            .of(
                                    "loadoutEditTechniqueTab — untried: Battle needs a roaming monster on Stage, none in view on 2026-11-03"))
                    .shot("screens/LOADOUT_EDIT.png")
                    .takes(Duration.ofMillis(4800L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.BATTLE_LOADOUT_SWAP.loadoutEdit);
        }
    }

    public static final LoadoutEdit LOADOUT_EDIT = new LoadoutEdit();

    public static final class QuitConfirm extends Screen {
        public final Button resetConfirmOk = Button.of(Pictures.RESET_CONFIRM_OK).never("quits the game");
        public final Mark quitGameQuestion = Mark.of(Pictures.QUIT_GAME_QUESTION);

        @Override
        public Setup setup() {
            return Setup
                    .named("Quit confirm")
                    .back(Groups.CONFIRM_DIALOG.cancel)
                    .popup()
                    .shot("screens/QUIT_CONFIRM.png")
                    .has(List.of(Groups.CONFIRM_DIALOG))
                    .from(Screens.TITLE.keyEsc);
        }
    }

    public static final QuitConfirm QUIT_CONFIRM = new QuitConfirm();

    public static final class TopAvatar extends Screen {
        public final Button profilePowerSearch = Button.of(Pictures.PROFILE_POWER_SEARCH).info();
        public final Button profileStatsSearch = Button.of(Pictures.PROFILE_STATS_SEARCH).free();
        public final Button profileDish = Button.of(Pictures.PROFILE_DISH).free();
        public final Button profileQuickHeal = Button.of(Pictures.PROFILE_QUICK_HEAL).never("Spends a healing item; the user's call");
        public final Mark profilePlayerIdLabel = Mark.of(Pictures.PROFILE_PLAYER_ID_LABEL);
        public final Button profileOutside = Button.beside(Pictures.PROFILE_PLAYER_ID_LABEL, -1.0, 31.0).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Top avatar")
                    .back(Screens.TOP_AVATAR.profileOutside)
                    .notes("""
                            The player's profile, opened by the avatar at the top left of Stage or Home: power, class, player ID, rank, server (Cloudwold), stats, equipped gear, techniques and charms, HP bar.
                            The avatar is personalized: it is a spot (topAvatarSpot) anchored on top_power_icon, never a picture.
                            No settings here: no graphics, sound or language option.
                            No close button: a tap below the panel closes it (profileOutside).
                            The power magnifier opens Character Power; the stats magnifier opens Character stats; the dish opens Dish.
                            Quick Heal spends a healing item: never pressed.\
                            """)
                    .owes(List
                            .of(
                                    "gear, technique and charm slots, like thumb, player ID copy: spots anchored on a stable picture (their content changes), never pictures"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/TOP_AVATAR.png")
                    .takes(Duration.ofMillis(8400L))
                    .from(Groups.TOP_BAR.avatar);
        }
    }

    public static final TopAvatar TOP_AVATAR = new TopAvatar();

    public static final class ProfilePowerSearch extends Screen {
        public final Mark powerBreakdownTitle = Mark.of(Pictures.POWER_BREAKDOWN_TITLE);
        public final Button powerRowExpand = Button.of(Pictures.POWER_ROW_EXPAND).free().tried().repeated();
        public final Button powerOutside = Button.beside(Pictures.POWER_BREAKDOWN_TITLE, 0.0, 30.2).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Profile power search")
                    .back(Screens.PROFILE_POWER_SEARCH.powerOutside)
                    .notes("""
                            Character Power popup from Top avatar's power magnifier: total power, then rows Character, Gear, Skill, Companion Power Bonus.
                            Each row's chevron (power_row_expand, one per row) unfolds its parts in place: Character shows Level, Rank, Class Trait.
                            No close button: a tap below the panel closes it (powerOutside).\
                            """)
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(2500L))
                    .shot("screens/PROFILE_POWER_SEARCH.png")
                    .from(Screens.TOP_AVATAR.profilePowerSearch);
        }
    }

    public static final ProfilePowerSearch PROFILE_POWER_SEARCH = new ProfilePowerSearch();

    public static final class StagePackage extends Screen {
        public final Button menuQuest = Button.of(Pictures.MENU_QUEST).free();
        public final Button menuPhoto = Button.of(Pictures.MENU_PHOTO).free();
        public final Button menuUserCenter = Button.of(Pictures.MENU_USER_CENTER).free();
        public final Button menuSettings = Button.of(Pictures.MENU_SETTINGS).free();
        public final Button menuNotice = Button.of(Pictures.MENU_NOTICE).free().tried();
        public final Mark menuServerTimeLabel = Mark.of(Pictures.MENU_SERVER_TIME_LABEL);

        @Override
        public Setup setup() {
            return Setup
                    .named("Stage package")
                    .shot("screens/STAGE_PACKAGE.png")
                    .takes(Duration.ofMillis(6600L))
                    .has(List.of(Groups.BACK))
                    .from(Groups.ISLAND_HUD.packageIcon);
        }
    }

    public static final StagePackage STAGE_PACKAGE = new StagePackage();

    public static final class MenuQuest extends Screen {
        public final Button questGo = Button.of(Pictures.QUEST_GO).free();
        public final Button questTabAchievement = Button.of(Pictures.QUEST_TAB_ACHIEVEMENT).free();
        public final Mark guidanceQuestTitle = Mark.of(Pictures.GUIDANCE_QUEST_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Menu quest")
                    .notes("""
                            Guidance Quest: the quest list, opened by Quest on Stage's menu. Tabs Quest and Achievement at the bottom, back arrow at the bottom left.
                            Main Quest: Wild Isle Trek I (the one tracked on Stage, reward 30), then Warrior's Equipment (50), Combat Beginner (15), Polish Up (10 + 80), Skill Honing (1K), each with Go >> on the right.
                            Go >> appears once per quest row (4 copies here); each likely walks to that quest's place.\
                            """)
                    .owes(List
                            .of("quest_go: one per row, each leads elsewhere; try one",
                                    "quest_tab_achievement: untried"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/MENU_QUEST.png")
                    .takes(Duration.ofMillis(7100L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.STAGE_PACKAGE.menuQuest);
        }
    }

    public static final MenuQuest MENU_QUEST = new MenuQuest();

    public static final class MenuPhoto extends Screen {
        public final Button photoZoomIn = Button.of(Pictures.PHOTO_ZOOM_IN).free().tried();
        public final Button photoZoomOut = Button.of(Pictures.PHOTO_ZOOM_OUT).free().tried();
        public final Mark photoShutter = Mark.of(Pictures.PHOTO_SHUTTER);

        @Override
        public Setup setup() {
            return Setup
                    .named("Menu photo")
                    .shot("screens/MENU_PHOTO.png")
                    .takes(Duration.ofMillis(4300L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.STAGE_PACKAGE.menuPhoto);
        }
    }

    public static final MenuPhoto MENU_PHOTO = new MenuPhoto();

    public static final class MenuUserCenter extends Screen {
        public final Button ucAccountCenter = Button.of(Pictures.UC_ACCOUNT_CENTER).free();
        public final Button ucHelpCenter = Button.of(Pictures.UC_HELP_CENTER).free().info();
        public final Button ucSubmitLogs = Button.of(Pictures.UC_SUBMIT_LOGS).never("Sends logs to the game's maker; no bot use");
        public final Button ucPrivacyPolicy = Button.of(Pictures.UC_PRIVACY_POLICY).free().info();
        public final Button ucUserAgreement = Button.of(Pictures.UC_USER_AGREEMENT).free().info();
        public final Button ucSelfService = Button.of(Pictures.UC_SELF_SERVICE).free().info();
        public final Button ucGiftCode = Button.of(Pictures.UC_GIFT_CODE).free();
        public final Mark userCenterTitle = Mark.of(Pictures.USER_CENTER_TITLE);
        public final Button userCenterOutside = Button.beside(Pictures.USER_CENTER_TITLE, 0.0, 17.7).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Menu user center")
                    .allCut()
                    .back(Screens.MENU_USER_CENTER.userCenterOutside)
                    .notes("""
                            A panel of account and support links, opened from the in-game menu. A tap outside the panel closes it.
                            Account Center (User Center), Help Center (Customer Service), Privacy Policy, User Agreement, Self-Service Query: info only. Gift Code redeems a code. Submit Logs never pressed.
                            Spends nothing, earns nothing by itself.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/MENU_USER_CENTER.png")
                    .takes(Duration.ofMillis(3400L))
                    .from(Screens.STAGE_PACKAGE.menuUserCenter);
        }
    }

    public static final MenuUserCenter MENU_USER_CENTER = new MenuUserCenter();

    public static final class Achievement extends Screen {
        public final Button questTabQuest = Button.of(Pictures.QUEST_TAB_QUEST).free().leaving();
        public final Button achievementCard = Button.of(Pictures.ACHIEVEMENT_CARD).free();
        public final Mark achievementTitle = Mark.of(Pictures.ACHIEVEMENT_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Achievement")
                    .shot("screens/ACHIEVEMENT.png")
                    .takes(Duration.ofMillis(4200L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.MENU_QUEST.questTabAchievement);
        }
    }

    public static final Achievement ACHIEVEMENT = new Achievement();

    public static final class ReturnHomeConfirm extends Screen {
        public final Button resetConfirmOk = Button.of(Pictures.RESET_CONFIRM_OK).free().leaving();
        public final Mark returnHomeText = Mark.of(Pictures.RETURN_HOME_TEXT);

        @Override
        public Setup setup() {
            return Setup
                    .named("Return home confirm")
                    .back(Groups.CONFIRM_DIALOG.cancel)
                    .shot("screens/QUEST_GO.png")
                    .takes(Duration.ofMillis(4300L))
                    .has(List.of(Groups.CONFIRM_DIALOG))
                    .from(Screens.MENU_QUEST.questGo);
        }
    }

    public static final ReturnHomeConfirm RETURN_HOME_CONFIRM = new ReturnHomeConfirm();

    public static final class CharacterStats extends Screen {
        public final Button statsTabDetails = Button.of(Pictures.STATS_TAB_DETAILS).free().tried();
        public final Mark characterStatsTitle = Mark.of(Pictures.CHARACTER_STATS_TITLE);
        public final Button statsTabGeneralOff = Button.of(Pictures.STATS_TAB_GENERAL_OFF).looks(List.of(Look.of(Pictures.STATS_TAB_GENERAL, State.SELECTED)))
                .free().tried();
        public final Button detailsCharacterStats = Button.of(Pictures.DETAILS_CHARACTER_STATS).free().tried();
        public final Button detailsGearStats = Button.of(Pictures.DETAILS_GEAR_STATS).free().tried();
        public final Button statsOutside = Button.beside(Pictures.CHARACTER_STATS_TITLE, 0.0, 27.0).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Character stats")
                    .alsoFrom(List.of(Way.of(Screens.CHARACTER.charStatsBar)))
                    .back(Screens.CHARACTER_STATS.statsOutside)
                    .notes("""
                            Stats panel from Character's stats bar: General tab and details for character and gear stats.
                            No close button: a tap outside the panel closes it (statsOutside).\
                            """)
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(4100L))
                    .shot("screens/CHARACTER_STATS.png")
                    .from(Screens.TOP_AVATAR.profileStatsSearch);
        }
    }

    public static final CharacterStats CHARACTER_STATS = new CharacterStats();

    public static final class Home extends Screen {
        public final Button navLockedLeft = Button.of(Pictures.NAV_LOCKED_LEFT).free().locked(Pictures.NAV_LOCKED_LEFT);
        public final Button navLockedRight = Button.of(Pictures.NAV_LOCKED_RIGHT).free().locked(Pictures.NAV_LOCKED_RIGHT);
        public final Button homeSideIcon = Button.of(Pictures.HOME_SIDE_ICON).free().occasional().tried();
        public final Mark navHomeSelected = Mark.of(Pictures.NAV_HOME_SELECTED);
        public final Readout gems = Readout.text(Area.of(Pictures.GEM_ICON, 1.125, 0.071, 2.0, 0.905)).into(Progress::gems)
                .staleAfter(Duration.ofMillis(3600000L));
        public final Readout energy = Readout.text(Area.of(Pictures.ENERGY_ICON, 1.053, 0.114, 3.684, 0.864)).into(Progress::energy)
                .staleAfter(Duration.ofMillis(600000L));
        public final Readout rolla = Readout.text(Area.of(Pictures.ROLLA_ICON, 1.184, 0.0, 2.263, 1.0)).into(Progress::rolla)
                .staleAfter(Duration.ofMillis(3600000L));
        public final Button homeGate = Button.of(Pictures.HOME_GATE).free().tried();
        public final Button houseStorageChest = Button.of(Pictures.HOUSE_STORAGE_CHEST).free();
        public final Button housePackageCard = Button.of(Pictures.HOUSE_PACKAGE_CARD).free().locked(Pictures.HOUSE_CARD_UNLOCKS_LV3);
        public final Scrolling island = Scrolling
                .of(Area.ofFrame(0.0, 0.123, 1.0, 0.826),
                        Scroll.drag(Order.WEST, 360, Duration.ofMillis(400L)).most(30))
                .axes(Axes.HORIZONTAL).views("screens/HOME@island").columns(8).tried()
                .places(List.of(Inside.of(Pictures.HOME_GATE, 0.35, 0.68, 0.14, 0.06).column(5).row(0),
                        Inside.of(Pictures.HOUSE_STORAGE_CHEST, 0.28, 0.7, 0.13, 0.06).column(6).row(0),
                        Inside.of(Pictures.HOME_TREASURE_CART, 0.72, 0.68, 0.25, 0.09).column(2).row(0),
                        Inside.of(Pictures.HOUSE_PACKAGE_CARD, 0.33, 0.45, 0.34, 0.04).column(6).row(0)));
        public final Button homeTreasureCart = Button.of(Pictures.HOME_TREASURE_CART).free().occasional().tried();
        public final Button homeChat2 = Button.beside(Pictures.NAV_HOME_SELECTED, -2.8, -2.15).free();
        @Override
        public Setup setup() {
            return Setup
                    .named("Home")
                    .selected(Groups.NAV_BAR.home)
                    .allCut()
                    .notes("""
                            The player's house on their island; the nav bar's middle button. Night and day re-light it (relit-home shade; views picked by the picture model).
                            The island pans sideways in 8 views (island area). Inputs: Storage chest, the package card (locked: Unlocks at Lv. 3), the gate, the treasure cart and the side icon (both come and go).
                            Chat strip above the nav bar: pressing a line's [Server] tag opens Chat (homeChat2). An underlined <name> in a line opens Travel confirm instead, so never press the middle of the strip.
                            The wall clock's face shows the time of day (moon at night); pressing it does nothing. The hero on the balcony is not an input.
                            Nav bar's 2nd and 4th buttons are locked on this account.\
                            """)
                    .shot("screens/HOME.png")
                    .takes(Duration.ofMillis(4900L))
                    .has(List.of(Groups.NAV_BAR, Groups.TOP_BAR, Groups.ISLAND_HUD))
                    .from(Groups.NAV_BAR.home);
        }
    }

    public static final Home HOME = new Home();

    public static final class Enhance extends Screen {
        public final Button enhanceDo = Button.of(Pictures.ENHANCE_DO).never("spends enhancement materials; the plan decides").tried();
        public final Button enhanceResonance = Button.of(Pictures.ENHANCE_RESONANCE).free();
        public final Button enhanceTabGoals = Button.of(Pictures.ENHANCE_TAB_GOALS).free();
        public final Mark enhanceGearTitle = Mark.of(Pictures.ENHANCE_GEAR_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Enhance")
                    .shot("screens/ENHANCE.png")
                    .takes(Duration.ofMillis(7100L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.GEAR_DETAILS.gearEnhance);
        }
    }

    public static final Enhance ENHANCE = new Enhance();

    public static final class EnhancementGoals extends Screen {
        public final Button goalIncomplete = Button.of(Pictures.GOAL_INCOMPLETE).free().tried();
        public final Button enhanceTabEnhance = Button.of(Pictures.ENHANCE_TAB_ENHANCE).free().leaving();
        public final Mark enhancementGoalsTitle = Mark.of(Pictures.ENHANCEMENT_GOALS_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Enhancement goals")
                    .shot("screens/GOALS.png")
                    .takes(Duration.ofMillis(2700L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.ENHANCE.enhanceTabGoals);
        }
    }

    public static final EnhancementGoals ENHANCEMENT_GOALS = new EnhancementGoals();

    public static final class Resonance extends Screen {
        public final Button resonanceStatistics = Button.of(Pictures.RESONANCE_STATISTICS).free();
        public final Button resonanceRowIcon = Button.of(Pictures.RESONANCE_ROW_ICON).free().tried();
        public final Mark gearResonanceTitle = Mark.of(Pictures.GEAR_RESONANCE_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Resonance")
                    .shot("screens/RESONANCE.png")
                    .takes(Duration.ofMillis(2700L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.ENHANCE.enhanceResonance);
        }
    }

    public static final Resonance RESONANCE = new Resonance();

    public static final class SkillGoals extends Screen {
        public final Button skillGoalsTabQuality = Button.of(Pictures.SKILL_GOALS_TAB_QUALITY)
                .looks(List.of(Look.of(Pictures.SKILL_GOALS_QUALITY_SELECTED, State.SELECTED))).free().tried();
        public final Button goalsTabSkill = Button.of(Pictures.GOALS_TAB_SKILL).marking().free();
        public final Button skillGoalsLevel = Button.of(Pictures.SKILL_GOALS_LEVEL).looks(List.of(Look.of(Pictures.SKILL_GOALS_TAB_LEVEL, State.SELECTED)))
                .free().tried();

        @Override
        public Setup setup() {
            return Setup
                    .named("Skill Goals")
                    .back(Screens.SKILL_GOALS.goalsTabSkill)
                    .notes("""
                            Skill goals with rewards, opened by Goals on Skills' bottom bar; Skill goes back.
                            Two tabs: Level ("Skill Goals", Battle Essence Used 0/500 to 0/13.1K) and Quality ("Quality Goals", Skill Quality Pts 10/200 to 10/1K).
                            Each row has a reward chest, a reward icon and a greyed Incomplete button; a met goal likely lights it to claim (not seen yet).
                            The title changes with the tab, so the marker is the bottom bar's unselected Skill pill.
                            An Android "Ask Gemini" overlay once covered the right of the tabs; the first tap closed it instead of switching.\
                            """)
                    .reached(Reached.TRIED)
                    .owes(List.of("claim look of the goal button: only greyed Incomplete seen"))
                    .takes(Duration.ofMillis(3800L))
                    .shot("screens/SKILL_GOALS.png")
                    .from(Screens.SKILLS.enhanceTabGoals);
        }
    }

    public static final SkillGoals SKILL_GOALS = new SkillGoals();

    public static final class ResourceDownload extends Screen {
        public final Mark resourceDownloadTitle = Mark.of(Pictures.RESOURCE_DOWNLOAD_TITLE);
        public final Button resourceDownloadClaim = Button.of(Pictures.RESOURCE_DOWNLOAD_CLAIM).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Resource download")
                    .back(Screens.RESOURCE_DOWNLOAD.resourceDownloadClaim)
                    .shot("screens/STAGE_DOWNLOAD_REWARD.png")
                    .takes(Duration.ofMillis(3700L))
                    .from(Groups.ISLAND_HUD.downloadReward);
        }
    }

    public static final ResourceDownload RESOURCE_DOWNLOAD = new ResourceDownload();

    public static final class SelfServiceQuery extends Screen {
        public final Mark selfServiceTitle = Mark.of(Pictures.SELF_SERVICE_TITLE);
        public final Button selfServiceClose = Button.of(Pictures.SELF_SERVICE_CLOSE).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Self-service query")
                    .back(Screens.SELF_SERVICE_QUERY.selfServiceClose)
                    .notes("""
                            A web page of the account's logs: player ID, time zone, and rows Item Log, Login Log, Timed Pack Log, Top-Up/Purchase History, plus Instructions. Read only; no bot work.
                            The X at the top left closes it back to the User Center menu.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List.of("log rows and Instructions: not cut, read only"))
                    .takes(Duration.ofMillis(3500L))
                    .shot("screens/UC_SELF_SERVICE.png")
                    .from(Screens.MENU_USER_CENTER.ucSelfService);
        }
    }

    public static final SelfServiceQuery SELF_SERVICE_QUERY = new SelfServiceQuery();

    public static final class GiftCode extends Screen {
        public final Mark giftCodeTitle = Mark.of(Pictures.GIFT_CODE_TITLE);
        public final Button giftCodeField = Button.of(Pictures.GIFT_CODE_FIELD).never("Needs a gift code the game hands out; none known, the user's call");
        public final Button giftCodeOk = Button.of(Pictures.GIFT_CODE_OK).unlike(List.of(Pictures.RESET_CONFIRM_OK))
                .never("Redeems the code typed; none known, the user's call");

        @Override
        public Setup setup() {
            return Setup
                    .named("Gift code")
                    .allCut()
                    .back(Groups.CONFIRM_DIALOG.cancel)
                    .notes("""
                            A dialog over Menu user center: a field for a gift code, Cancel and OK. Redeeming needs a code the game hands out; the bot types none (the user's call).
                            Cancel closes it. Its OK is the confirm dialogs' yellow OK at another place (gift_code_ok, unlike reset_confirm_ok).\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/UC_GIFT_CODE.png")
                    .takes(Duration.ofMillis(2600L))
                    .has(List.of(Groups.CONFIRM_DIALOG))
                    .from(Screens.MENU_USER_CENTER.ucGiftCode);
        }
    }

    public static final GiftCode GIFT_CODE = new GiftCode();

    public static final class WorldChest extends Screen {
        public final Mark explorationGoalsTitle = Mark.of(Pictures.EXPLORATION_GOALS_TITLE);
        public final Button worldChestGoalRewardScroll = Button.of(Pictures.WORLD_CHEST_GOAL_REWARD_SCROLL).free().info();
        public final Button goalIncomplete = Button.of(Pictures.GOAL_INCOMPLETE).free().tried();

        @Override
        public Setup setup() {
            return Setup
                    .named("World chest")
                    .selected(Groups.EXPLORATION_TABS.explorationProgressTab)
                    .allCut()
                    .back(Groups.BACK.close)
                    .notes("""
                            Exploration Goals, from World's chest icon; tabs Progress (this) and Explore (Destiny exploration).
                            Five goal rows, no scroll: Originisle Exploration 3/100 (reward Iron Hammer x5), Verdantglade Exploration 0/5, 0/10, 0/15, 0/20 (reward Auroral Badge x2 each), on 2026-12-09.
                            Each row's button reads Incomplete, greyed, until its goal is met; pressing it does nothing. The chest icon does nothing; the reward icon opens Item info.
                            Earns: the rewards above, once an island's exploration reaches each mark. Work badge: not seen yet.\
                            """)
                    .owes(List.of("claim look of a met goal's button: only greyed Incomplete seen"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/WORLD_CHEST.png")
                    .takes(Duration.ofMillis(3800L))
                    .has(List.of(Groups.BACK, Groups.EXPLORATION_TABS))
                    .from(Screens.WORLD.worldChest);
        }
    }

    public static final WorldChest WORLD_CHEST = new WorldChest();

    public static final class DestinyExploration extends Screen {
        public final Mark destinyExplorationTitle = Mark.of(Pictures.DESTINY_EXPLORATION_TITLE);
        public final Button destinyProgressTab = Button.of(Pictures.DESTINY_PROGRESS_TAB).free().leaving();
        @Override
        public Setup setup() {
            return Setup
                    .named("Destiny exploration")
                    .selected(Groups.EXPLORATION_TABS.explorationExploreTabSelected)
                    .allCut()
                    .back(Groups.BACK.close)
                    .notes("""
                            Destiny Exploration Goals: World chest's Explore tab (Groups.EXPLORATION_TABS, selected look tells it).
                            Five goal rows, no scroll: Destiny Explorations 0/20, 0/40, 0/60, 0/80, 0/100 on 2026-12-09; rewards Iron Hammer x3, a pickaxe x3, a glove x3, a blade x3, a red fruit x1.
                            Destiny explorations are the World map's apple pickups (Destiny Fruit).
                            Row parts are World chest's (chest icon does nothing, reward icon opens Item info, Incomplete greyed until met).\
                            """)
                    .owes(List.of("claim look of a met goal's button: only greyed Incomplete seen"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/DESTINY_EXPLORATION.png")
                    .tab()
                    .has(List.of(Groups.BACK, Groups.EXPLORATION_TABS))
                    .from(Groups.EXPLORATION_TABS.explorationExploreTab);
        }
    }

    public static final DestinyExploration DESTINY_EXPLORATION = new DestinyExploration();

    public static final class RankAdvancement extends Screen {
        public final Mark rankAdvancementTitle = Mark.of(Pictures.RANK_ADVANCEMENT_TITLE);
        public final Button rankTabGoals = Button.of(Pictures.RANK_TAB_GOALS).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Rank Advancement")
                    .notes("""
                            Rank up: No Rank to Apprentice I, base stats before and after, material cost (an ore 0/2, Rolla 1.18K/600).
                            Locked until max level: "Reach Max Level to Unlock Next Rank".
                            Bottom bar: back arrow, Rank, Goals (opens Rank Goals).\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/CHAR_RANK_BUTTON.png")
                    .takes(Duration.ofMillis(6100L))
                    .has(List.of(Groups.BACK))
                    .from(Screens.CHARACTER.charRankButton);
        }
    }

    public static final RankAdvancement RANK_ADVANCEMENT = new RankAdvancement();

    public static final class RankGoals extends Screen {
        public final Mark rankGoalsTabRank = Mark.of(Pictures.RANK_GOALS_TAB_RANK);
        public final Button rankGoalsTabPower = Button.of(Pictures.RANK_GOALS_TAB_POWER).free().tried();
        public final Button rankGoalsTabRank2 = Button.of(Pictures.RANK_GOALS_TAB_RANK).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Rank Goals")
                    .back(Screens.RANK_GOALS.rankGoalsTabRank2)
                    .notes("""
                            Level Goals (Character Level 1/12 to 1/20) and Power Goals tabs, each row a chest, a reward and a greyed Incomplete button.
                            The Rank pill goes back to Rank Advancement.\
                            """)
                    .reached(Reached.SURVEYED)
                    .owes(List.of("claim look of a met goal: only greyed Incomplete seen"))
                    .takes(Duration.ofMillis(3200L))
                    .shot("screens/RANK_TAB_GOALS.png")
                    .from(Screens.RANK_ADVANCEMENT.rankTabGoals);
        }
    }

    public static final RankGoals RANK_GOALS = new RankGoals();

    public static final class Dish extends Screen {
        public final Mark dishTitle = Mark.of(Pictures.DISH_TITLE);
        public final Button dishTypeFilter = Button.of(Pictures.DISH_TYPE_FILTER).free().tried();
        public final Button dishAutoSelect = Button.of(Pictures.DISH_AUTO_SELECT).free().tried();
        public final Button dishUse = Button.of(Pictures.DISH_USE).never("eats food items; the plan decides").tried();
        public final Button dishOutside = Button.beside(Pictures.DISH_TITLE, 0.0, 25.0).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Dish")
                    .back(Screens.DISH.dishOutside)
                    .notes("""
                            Dish picker: a type filter, Auto Select and Use.
                            No close button: a tap outside the panel closes it (dishOutside).\
                            """)
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(5500L))
                    .shot("screens/PROFILE_DISH.png")
                    .from(Screens.TOP_AVATAR.profileDish);
        }
    }

    public static final Dish DISH = new Dish();

    public static final class TravelConfirm extends Screen {
        public final Mark travelConfirmText = Mark.of(Pictures.TRAVEL_CONFIRM_TEXT);
        public final Button resetConfirmOk = Button.of(Pictures.RESET_CONFIRM_OK).free().leaving();

        @Override
        public Setup setup() {
            return Setup
                    .named("Travel confirm")
                    .back(Groups.CONFIRM_DIALOG.cancel)
                    .notes("""
                            "Travel to <place>?" confirm, opened by the quest tracker's Go.
                            OK leaves for Scene loading and the destination; Cancel goes back.\
                            """)
                    .owes(List
                            .of("travel_confirm_text — holds part of the destination name (Ori); recut to \"Travel to\" only"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/QUEST_TRACKER_GO.png")
                    .takes(Duration.ofMillis(3600L))
                    .has(List.of(Groups.CONFIRM_DIALOG))
                    .from(Screens.STAGE_QUEST_TRACKER.questTrackerGo);
        }
    }

    public static final TravelConfirm TRAVEL_CONFIRM = new TravelConfirm();

    public static final class VisageDetails extends Screen {
        public final Mark visageBodyTypesLabel = Mark.of(Pictures.VISAGE_BODY_TYPES_LABEL);
        public final Button visageOutside = Button.beside(Pictures.VISAGE_BODY_TYPES_LABEL, 0.0, 15.0).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Visage details")
                    .back(Screens.VISAGE_DETAILS.visageOutside)
                    .notes("""
                            One visage's details from an Achievement card: body types and what unlocks it.
                            No buttons; a tap outside the panel closes it (visageOutside).\
                            """)
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(5600L))
                    .shot("screens/ACHIEVEMENT_CARD.png")
                    .from(Screens.ACHIEVEMENT.achievementCard);
        }
    }

    public static final VisageDetails VISAGE_DETAILS = new VisageDetails();

    public static final class ResonanceStatistics extends Screen {
        public final Mark resonanceBoostTitle = Mark.of(Pictures.RESONANCE_BOOST_TITLE);
        public final Button resonanceBoostOutside = Button.beside(Pictures.RESONANCE_BOOST_TITLE, 0.0, 31.0).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Resonance statistics")
                    .back(Screens.RESONANCE_STATISTICS.resonanceBoostOutside)
                    .notes("""
                            Resonance Boost popup, opened by Resonance's Resonance Statistics.
                            Lists the active resonance boosts; "No resonance activated" until gear reaches the first goal.
                            No close button: a tap below the panel closes it (resonanceBoostOutside).\
                            """)
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(5900L))
                    .shot("screens/RESONANCE_STATISTICS.png")
                    .from(Screens.RESONANCE.resonanceStatistics);
        }
    }

    public static final ResonanceStatistics RESONANCE_STATISTICS = new ResonanceStatistics();

    public static final class RollaInfo extends Screen {
        public final Mark rollaInfoCoin = Mark.of(Pictures.ROLLA_INFO_COIN);
        public final Button itemSourceGo = Button.of(Pictures.ITEM_SOURCE_GO).free();
        public final Button rollaInfoOutside = Button.beside(Pictures.ROLLA_INFO_COIN, 0.0, 5.0).free();
        public final Button itemSourceGildedDepths = Button.of(Pictures.ITEM_SOURCE_GILDED_DEPTHS).free().locked(Pictures.DESTINY_FRUIT_SOURCE_LOCK);
        public final Button itemSourceGoldMining = Button.of(Pictures.ITEM_SOURCE_GOLD_MINING).free().locked(Pictures.DESTINY_FRUIT_SOURCE_LOCK);
        public final Button itemSourceShopRollaInfo = Button.of(Pictures.ITEM_SOURCE_SHOP_ROLLA_INFO).free().locked(Pictures.DESTINY_FRUIT_SOURCE_LOCK);
        public final Button destinyFruitSourceCommissionRollaInfo = Button.of(Pictures.DESTINY_FRUIT_SOURCE_COMMISSION_ROLLA_INFO).free().locked(Pictures.DESTINY_FRUIT_SOURCE_LOCK);

        @Override
        public Setup setup() {
            return Setup
                    .named("Rolla info")
                    .allCut()
                    .back(Screens.ROLLA_INFO.rollaInfoOutside)
                    .notes("""
                            Rolla (currency) popup from the Island HUD's rolla: Owned 23.2K on 2026-12-09.
                            Spent on gear enhance, ascension, and shop purchases.
                            Sources: Home AFK Yield (open, its Go leads to Cart); Shop Purchase, Realm: Gilded Depths, Commission, Verdantglade Gold Mining locked (padlock).
                            The Item info popup for Rolla; source rows sit lower or higher with the description, so this screen keeps its own copies.
                            No close button: a tap below the panel (rollaInfoOutside) closes it.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/ROLLA_ICON.png")
                    .takes(Duration.ofMillis(6400L))
                    .from(Groups.ISLAND_HUD.rolla);
        }
    }

    public static final RollaInfo ROLLA_INFO = new RollaInfo();

    public static final class StaminaInfo extends Screen {
        public final Mark staminaInfoBolt = Mark.of(Pictures.STAMINA_INFO_BOLT);
        public final Button staminaInfoOutside = Button.beside(Pictures.STAMINA_INFO_BOLT, 0.0, 5.0).free();
        public final Mark itemInfoOwned = Mark.of(Pictures.ITEM_INFO_OWNED);

        @Override
        public Setup setup() {
            return Setup
                    .named("Stamina info")
                    .allCut()
                    .back(Screens.STAMINA_INFO.staminaInfoOutside)
                    .notes("""
                            Stamina popup from the Island HUD's energy: Owned (187/1.2K on 2026-12-09).
                            Stamina is spent in Terrain Quest's Blessed Lands to mine ores and defeat monsters.
                            Restores 5 per hour; passive recovery stops at 300; holds up to 1,200.
                            No close button: a tap below the panel closes it (staminaInfoOutside), back to the screen it opened over.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/ENERGY_ICON.png")
                    .takes(Duration.ofMillis(8100L))
                    .from(Groups.ISLAND_HUD.energy);
        }
    }

    public static final StaminaInfo STAMINA_INFO = new StaminaInfo();

    public static final class GameUpdated extends Screen {
        public final Mark gameUpdatedText = Mark.of(Pictures.GAME_UPDATED_TEXT);
        public final Button gameUpdatedOk = Button.of(Pictures.GAME_UPDATED_OK).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Game updated")
                    .back(Screens.GAME_UPDATED.gameUpdatedOk)
                    .popup()
                    .setupOnly()
                    .shot("screens/GAME_UPDATED.png")
                    .after(Screens.STARTUP_LOADING);
        }
    }

    public static final GameUpdated GAME_UPDATED = new GameUpdated();

    public static final class StorageGear extends Screen {
        public final Mark storageGearTitle = Mark.of(Pictures.STORAGE_GEAR_TITLE);
        public final Mark storageTabGem = Mark.of(Pictures.STORAGE_TAB_GEM);
        @Override
        public Setup setup() {
            return Setup
                    .named("Storage gear")
                    .allCut()
                    .back(Groups.STORAGE_TABS.storageTabBagIdle)
                    .notes("""
                            Storage chest's Gear tab: spare gear (2026-12-09: one sword, +4). Same bar and Type sort as the bag.
                            Marker: storage_gear_title + its yellow pill; the title alone also passes on Gem (0.89) and Resonance.\
                            """)
                    .reached(Reached.TRIED)
                    .shot("screens/STORAGE_TAB_GEAR.png")
                    .tab()
                    .takes(Duration.ofMillis(4800L))
                    .has(List.of(Groups.STORAGE_TABS))
                    .from(Groups.STORAGE_TABS.storageTabGear);
        }
    }

    public static final StorageGear STORAGE_GEAR = new StorageGear();

    public static final class StorageGem extends Screen {
        public final Mark storageGemTitle = Mark.of(Pictures.STORAGE_GEM_TITLE);
        public final Mark storageTabGear = Mark.of(Pictures.STORAGE_TAB_GEAR);

        @Override
        public Setup setup() {
            return Setup
                    .named("Storage gem")
                    .allCut()
                    .notes("""
                            Storage chest's Gem tab: empty on 2026-12-09. Same bar and Type sort as the bag (Storage tabs group).
                            Marker: storage_gem_title + its yellow pill + the idle gear tab icon; the titles of Gear and Gem score 0.89 on each other, and Gear's is told by the idle gem icon.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/STORAGE_GEM.png")
                    .tab()
                    .has(List.of(Groups.STORAGE_TABS))
                    .from(Groups.STORAGE_TABS.storageTabGem);
        }
    }

    public static final StorageGem STORAGE_GEM = new StorageGem();

    public static final class StorageDish extends Screen {
        public final Mark storageDishTitle = Mark.of(Pictures.STORAGE_DISH_TITLE);
        public final Mark storageTabPotSelected = Mark.of(Pictures.STORAGE_TAB_POT_SELECTED);
        public final Button storageTypeFilter = Button.of(Pictures.STORAGE_TYPE_FILTER).free().tried();

        @Override
        public Setup setup() {
            return Setup
                    .named("Storage dish")
                    .allCut()
                    .notes(
                            "Storage chest's Dish tab (pot icon): empty on 2026-12-09; dishes are what Top avatar's Dish picker uses. Same bar and Type sort as the bag.")
                    .reached(Reached.TRIED)
                    .shot("screens/STORAGE_POT.png")
                    .tab()
                    .takes(Duration.ofMillis(8300L))
                    .has(List.of(Groups.STORAGE_TABS))
                    .from(Groups.STORAGE_TABS.storageTabPot);
        }
    }

    public static final StorageDish STORAGE_DISH = new StorageDish();

    public static final class DestinyFruit extends Screen {
        public final Mark destinyFruitApple = Mark.of(Pictures.DESTINY_FRUIT_APPLE);
        public final Button destinyFruitOutside = Button.beside(Pictures.DESTINY_FRUIT_APPLE, -1.09, 5.2).free();
        public final Mark itemInfoOwned = Mark.of(Pictures.ITEM_INFO_OWNED);

        @Override
        public Setup setup() {
            return Setup
                    .named("Destiny Fruit")
                    .allCut()
                    .back(Screens.DESTINY_FRUIT.destinyFruitOutside)
                    .notes("""
                            Item popup from World's apple (top right): Destiny Fruit, Owned 0 on 2026-12-09.
                            "Search the world map for mysterious rewards. Uncollected destiny resources disappear after a while."
                            Source: Commission, locked (padlock).
                            No close button: a tap below the panel closes it (destinyFruitOutside).\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/APPLE_INFO.png")
                    .takes(Duration.ofMillis(5400L))
                    .has(List.of(Groups.ITEM_POPUP))
                    .from(Screens.WORLD.worldAppleIcon);
        }
    }

    public static final DestinyFruit DESTINY_FRUIT = new DestinyFruit();

    public static final class ItemInfo extends Screen {
        public final Mark itemInfoOwned = Mark.of(Pictures.ITEM_INFO_OWNED);
        public final Mark itemInfoSource = Mark.of(Pictures.ITEM_INFO_SOURCE);
        public final Button itemInfoOutside = Button.beside(Pictures.ITEM_INFO_OWNED, 2.79, 20.8).free();
        @Override
        public Setup setup() {
            return Setup
                    .named("Item info")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.WORLD_CHEST.worldChestGoalRewardScroll)))
                    .back(Screens.ITEM_INFO.itemInfoOutside)
                    .notes("""
                            Generic item popup (Iron Hammer, Auroral Badge seen; both World chest goal rewards): item name, kind, Owned count, use line, description, Source rows.
                            Iron Hammer: mines iron ore in the Realm's Ironvein Pit; breaks after one use. Owned 0 on 2026-12-09.
                            Auroral Badge: 10 give a capsule from the Rare Aeonic Gacha. Owned 0 on 2026-12-09.
                            Source rows Shop Purchase and Commission are locked (padlock) on this account.
                            Stamina info, Rolla info and Destiny Fruit are this same popup for their own item, told apart by their item picture.
                            No close button: a tap below the panel (itemInfoOutside) closes it, back to the screen it opened over.
                            Not relit: which_screen proposed relit-item_info because the model found the moved Source label; do not learn it.\
                            """)
                    .owes(List
                            .of(
                                    "marker: Source label moves with the description's length (y 1050 Iron Hammer, 958 Auroral Badge); Owned alone is refused by add_marker's check though Stamina info and Destiny Fruit now carry Owned in larger sets (more markers wins); needs that check fixed in the SDK or a still part of the panel"))
                    .reached(Reached.SURVEYED)
                    .shot("screens/WORLD_CHEST_GOAL_REWARD.png")
                    .takes(Duration.ofMillis(5900L))
                    .has(List.of(Groups.ITEM_POPUP))
                    .from(Groups.EXPLORATION_TABS.worldChestGoalReward);
        }
    }

    public static final ItemInfo ITEM_INFO = new ItemInfo();

    public static final class Chat extends Screen {
        public final Mark chatTabServerSelected = Mark.of(Pictures.CHAT_TAB_SERVER_SELECTED);
        public final Button chatSettings = Button.of(Pictures.CHAT_SETTINGS).free();
        @Override
        public Setup setup() {
            return Setup
                    .named("Chat")
                    .selected(Groups.CHAT_BAR.chatTabServerSelected)
                    .allCut()
                    .back(Groups.CHAT_BAR.chatClose)
                    .notes("""
                            Server Chat, opened from Home's chat strip (homeChat2: the [Server] tag at a line's start). The chat reopens on the tab used last, so Home's way in may land on Private Chat.
                            Message rows: players' lines; an underlined <name> in a line is a link that opens Travel confirm (travel to another island), so the bot never presses message text. Rows and their @ buttons are not cut.
                            Bottom bar (Groups.CHAT_BAR, shared with Private Chat): close chevron (way back), message field, emoji, +, Send. Posting is never done by the bot.
                            Gear top left opens Settings (Game tab, Social Settings: which channels show on Home's chat).
                            Spends nothing, earns nothing.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/CHAT.png")
                    .takes(Duration.ofMillis(8100L))
                    .has(List.of(Groups.CHAT_BAR))
                    .from(Screens.HOME.homeChat2);
        }
    }

    public static final Chat CHAT = new Chat();

    public static final class PrivateChat extends Screen {
        public final Mark chatTabPrivateSelected = Mark.of(Pictures.CHAT_TAB_PRIVATE_SELECTED);
        public final Button chatTabServer = Button.of(Pictures.CHAT_TAB_SERVER).leaving();
        public final Button chatSettingsPrivate = Button.of(Pictures.CHAT_SETTINGS_PRIVATE).free();
        @Override
        public Setup setup() {
            return Setup
                    .named("Private Chat")
                    .selected(Groups.CHAT_BAR.chatTabPrivateSelected)
                    .allCut()
                    .notes("""
                            Private tab of Chat: "No chat messages." on 2026-12-09. Same bottom bar (Groups.CHAT_BAR). Its gear sits lower than Server Chat's (chat_settings_private) and opens Settings.
                            Spends nothing, earns nothing.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/PRIVATE_CHAT.png")
                    .tab()
                    .takes(Duration.ofMillis(5200L))
                    .has(List.of(Groups.CHAT_BAR))
                    .from(Groups.CHAT_BAR.chatTabPrivate);
        }
    }

    public static final PrivateChat PRIVATE_CHAT = new PrivateChat();

    public static final class EmailSubscriptionCenter extends Screen {
        public final Mark emailSubHeader = Mark.of(Pictures.EMAIL_SUB_HEADER);
        public final Button emailSubClose = Button.of(Pictures.EMAIL_SUB_CLOSE).free();
        public final Button emailSubField = Button.of(Pictures.EMAIL_SUB_FIELD).never("Subscribes an email to the game's mail; the bot types no email");
        public final Button emailSubSendCode = Button.of(Pictures.EMAIL_SUB_SEND_CODE).never("Sends a code to an email; the bot types no email");

        @Override
        public Setup setup() {
            return Setup
                    .named("Email Subscription Center")
                    .allCut()
                    .back(Screens.EMAIL_SUBSCRIPTION_CENTER.emailSubClose)
                    .notes("""
                            A web page in the game's browser: subscribe an email to the game's mail (email field, verification code, Send Code). The bot never types an email here.
                            The bottom bar is the browser's: back, forward and reload move within the page only; the X closes it back to User Center.\
                            """)
                    .reached(Reached.SURVEYED)
                    .shot("screens/UC_SUBSCRIPTION_EMAIL_ICON.png")
                    .takes(Duration.ofMillis(26400L))
                    .from(Screens.USER_CENTER.ucSubscriptionEmailIcon);
        }
    }

    public static final EmailSubscriptionCenter EMAIL_SUBSCRIPTION_CENTER = new EmailSubscriptionCenter();

    public static final class LinkAccount extends Screen {
        public final Mark linkAccountTitle = Mark.of(Pictures.LINK_ACCOUNT_TITLE);
        public final Button linkAccountClose = Button.of(Pictures.LINK_ACCOUNT_CLOSE).free();
        public final Button linkFacebookIcon = Button.of(Pictures.LINK_FACEBOOK_ICON).never("Links the account to Facebook; no Facebook account for this game");
        public final Button linkGoogleIcon = Button.of(Pictures.LINK_GOOGLE_ICON).free().tried();
        public final Button linkGoogle = Button.beside(Pictures.LINK_GOOGLE_ICON, 8.7, 0.0).free().tried();
        public final Readout googleBound = Readout.text(Area.of(Pictures.LINK_GOOGLE_ICON, 6.949, 0.128, 4.231, 0.769)).into(Progress::googleBound);
        public final Do linkGoogleAccount = Do.press(linkGoogle).serves(Goals.GOOGLE_LINKED).then(Bots.GOOGLE_CHOOSE_ACCOUNT)
                .ifShown(Texts.NO_CREDENTIALS_AVAILABLE).answeredBy(Bots.BOTMAKER_GOOGLE_SIGN_IN)
                .needs(Need.when(Progress::boundGameId).isUnset());

        @Override
        public Setup setup() {
            return Setup
                    .named("Link Account")
                    .back(Screens.LINK_ACCOUNT.linkAccountClose)
                    .notes("""
                            A dialog over Menu user center (the User Center page closes): rows Facebook and Google, each with "Link Account ›" on the right; the X closes it.
                            The row's icon does nothing; the "Link Account ›" text is the button (linkGoogle, a spot beside link_google_icon).
                            Google uses Android's Credential Manager: with no Google account signed into Android it only toasts "[-101]No credentials available" and stays.
                            Facebook never pressed: no Facebook account for this game.\
                            """)
                    .owes(List
                            .of(
                                    "linkGoogle with a Google account signed into Android: the credential sheet it raises is not mapped yet"))
                    .reached(Reached.TRIED)
                    .shot("screens/LINK_ACCOUNT.png")
                    .takes(Duration.ofMillis(5600L))
                    .from(Screens.USER_CENTER.ucLinkAccountIcon);
        }
    }

    public static final LinkAccount LINK_ACCOUNT = new LinkAccount();

    public static final class SwitchReminder extends Screen {
        public final Mark switchReminderText = Mark.of(Pictures.SWITCH_REMINDER_TEXT);
        public final Button switchReminderClose = Button.of(Pictures.SWITCH_REMINDER_CLOSE).free();
        public final Button switchReminderLinkAccount = Button.of(Pictures.SWITCH_REMINDER_LINK_ACCOUNT).free();
        public final Button switchReminderConfirm = Button.of(Pictures.SWITCH_REMINDER_CONFIRM)
                .never("leaves the guest account; only when the user's sign-in choice asks");

        @Override
        public Setup setup() {
            return Setup
                    .named("Switch Reminder")
                    .back(Screens.SWITCH_REMINDER.switchReminderClose)
                    .shot("screens/SWITCH_REMINDER.png")
                    .from(Screens.USER_CENTER.ucSwitchButton);
        }
    }

    public static final SwitchReminder SWITCH_REMINDER = new SwitchReminder();

    public static final class SwitchAccount extends Screen {
        public final Mark switchAccountLogo = Mark.of(Pictures.SWITCH_ACCOUNT_LOGO);
        public final Button switchAccountClose = Button.of(Pictures.SWITCH_ACCOUNT_CLOSE).free();
        public final Button switchAccountFacebook = Button.of(Pictures.SWITCH_ACCOUNT_FACEBOOK).never("no Facebook account for this game");
        public final Button switchAccountGoogle = Button.of(Pictures.SWITCH_ACCOUNT_GOOGLE)
                .never("signs in with Google; only when the user's sign-in choice asks");
        public final Button switchAccountGuest = Button.of(Pictures.SWITCH_ACCOUNT_GUEST).never("starts a new guest account; the user's call");
        public final Do signInWithGoogle = Do.press(switchAccountGoogle).serves(Goals.GOOGLE_SIGNED_IN)
                .then(Bots.GOOGLE_CHOOSE_ACCOUNT);

        @Override
        public Setup setup() {
            return Setup
                    .named("Switch Account")
                    .back(Screens.SWITCH_ACCOUNT.switchAccountClose)
                    .shot("screens/SWITCH_ACCOUNT.png")
                    .takes(Duration.ofMillis(8000L))
                    .from(Screens.SWITCH_REMINDER.switchReminderConfirm);
        }
    }

    public static final SwitchAccount SWITCH_ACCOUNT = new SwitchAccount();

    private Screens() {
    }
}
