package com.lge.ivi.config;

import java.util.ArrayList;
import java.util.List;

public class ConfigurationManager {
    public static final String ACTION_CONFIG_RRC_NOTIFICATION = "com.lge.ivi.action.CONFIG_RRC_NOTIFICATION";
    public static final String ACTION_CONFIG_VR = "com.lge.ivi.action.CONFIG_VR";
    public static final String ACTION_SETUP_INITIALIZE = "com.lge.ivi.action.SETUP_INITALIZE";
    public static final int AMP_EXT = 1;
    public static final int AMP_INT = 0;
    public static final int AUDIO = 2;
    public static final int AUDIO_AUX_BASS = 12;
    public static final int AUDIO_AUX_MIDDLE = 13;
    public static final int AUDIO_AUX_OFFSET = 10;
    public static final int AUDIO_AUX_TREBLE = 14;
    public static final int AUDIO_BALANCE = 0;
    public static final int AUDIO_BASS = 2;
    public static final int AUDIO_BEEP = 8;
    public static final int AUDIO_FADER = 1;
    public static final int AUDIO_HIFI = 17;
    public static final int AUDIO_HIFI_AVC = 16;
    public static final int AUDIO_INIT_ALL = 100;
    public static final int AUDIO_INIT_BALANCE_FADER = 101;
    public static final int AUDIO_INIT_EQUALIZER = 102;
    public static final int AUDIO_INIT_PART = 103;
    public static final int AUDIO_LOCK = 11;
    public static final int AUDIO_MAX = 18;
    public static final int AUDIO_MIDDLE = 3;
    public static final int AUDIO_NAVI_MIXING = 5;
    public static final int AUDIO_NAVI_VOL_KNOB_CTRL = 15;
    public static final int AUDIO_REAR_WARNING_MIXING = 9;
    public static final int AUDIO_SDVC = 6;
    public static final int AUDIO_SURROUND_EQ = 7;
    public static final int AUDIO_TREBLE = 4;
    public static final int AUDIO_VOLUME_STARTUP = 10;
    public static final int AUTOMODE_AL_DAY = 10;
    public static final int AUTOMODE_AL_NIGHT = 6;
    public static final int AUX_ASPECT_RATIO = 18;
    public static final int AUX_BASE = 12;
    public static final int AUX_BRIGHTNESS = 13;
    public static final int AUX_CONTRAST = 15;
    public static final int AUX_GAMMA = 17;
    public static final int AUX_HUE = 14;
    public static final int AUX_NO = 0;
    public static final int AUX_SATURATION = 16;
    public static final int AUX_YES = 1;
    public static final int BODY_CUV = 18;
    public static final int BODY_DEFAULT = 255;
    public static final int BODY_DOOR_2 = 3;
    public static final int BODY_DOOR_3 = 11;
    public static final int BODY_DOOR_4 = 4;
    public static final int BODY_DOOR_5 = 5;
    public static final int BODY_PE = 9;
    public static final int BODY_SEDAN = 2;
    public static final int BODY_SHOOTING_BRAKE = 17;
    public static final int BODY_VAN = 10;
    public static final int BODY_WAGON = 6;
    public static final int BROADCAST_DAB = 2;
    public static final int BROADCAST_DMB = 1;
    public static final int BROADCAST_HDDMB = 3;
    public static final int BROADCAST_NO = 0;
    private static final int BYTE_1 = 8;
    public static final int CARMODEL_AB = 44;
    public static final int CARMODEL_AD = 2;
    public static final int CARMODEL_AE_EV = 32;
    public static final int CARMODEL_AE_HEV = 4;
    public static final int CARMODEL_AE_PHEV = 20;
    public static final int CARMODEL_BD = 49;
    public static final int CARMODEL_BD_19MY = 64;
    public static final int CARMODEL_CD = 41;
    public static final int CARMODEL_CK = 28;
    public static final int CARMODEL_CK_19MY = 63;
    public static final int CARMODEL_DEFAULT = 255;
    public static final int CARMODEL_DE_EV = 33;
    public static final int CARMODEL_DE_HEV = 19;
    public static final int CARMODEL_DE_HEV_17MY = 42;
    public static final int CARMODEL_DE_HEV_19MY = 54;
    public static final int CARMODEL_DE_PHEV = 22;
    public static final int CARMODEL_FB = 37;
    public static final int CARMODEL_HC = 25;
    public static final int CARMODEL_HM = 57;
    public static final int CARMODEL_IA = 26;
    public static final int CARMODEL_JA = 10;
    public static final int CARMODEL_JD = 27;
    public static final int CARMODEL_JD_17MY = 36;
    public static final int CARMODEL_JF = 0;
    public static final int CARMODEL_JF_17MY = 11;
    public static final int CARMODEL_JF_EV = 34;
    public static final int CARMODEL_JF_HEV = 5;
    public static final int CARMODEL_JF_PE = 55;
    public static final int CARMODEL_JF_PE_HEV = 58;
    public static final int CARMODEL_JF_PE_PHEV = 59;
    public static final int CARMODEL_JF_PHEV = 21;
    public static final int CARMODEL_LF = 18;
    public static final int CARMODEL_PD = 24;
    public static final int CARMODEL_PS = 9;
    public static final int CARMODEL_QL = 1;
    public static final int CARMODEL_QL_17MY = 12;
    public static final int CARMODEL_QL_17MY2 = 40;
    public static final int CARMODEL_QL_PE = 61;
    public static final int CARMODEL_RP = 8;
    public static final int CARMODEL_TAM_PE = 56;
    public static final int CARMODEL_TQ = 17;
    public static final int CARMODEL_UC = 39;
    public static final int CARMODEL_UM_19MY = 60;
    public static final int CARMODEL_UM_PE = 50;
    public static final int CARMODEL_VF = 35;
    public static final int CARMODEL_YB = 23;
    public static final int CARMODEL_YD = 3;
    public static final int CARMODEL_YG = 16;
    public static final int CARMODEL_YG_17MY = 38;
    public static final int CARMODEL_YG_18MY = 53;
    public static final int CARMODEL_YG_HEV = 6;
    public static final int CARMODEL_YG_HEV_18MY = 51;
    public static final int CARMODEL_YP = 7;
    public static final int CARMODEL_YP_18MY = 43;
    public static final int CARMODEL_YP_PE = 48;
    public static final int CAROPTION_AMP = 107;
    public static final int CAROPTION_AUX = 122;
    public static final int CAROPTION_BASE = 100;
    public static final int CAROPTION_BODY = 104;
    public static final int CAROPTION_BROADCAST = 106;
    public static final int CAROPTION_CAMERATUNE = 121;
    public static final int CAROPTION_CARMODEL = 100;
    public static final int CAROPTION_COUNTRY = 114;
    public static final int CAROPTION_CUSTOMKEY = 117;
    public static final int CAROPTION_DATC = 112;
    public static final int CAROPTION_ECALL = 108;
    public static final int CAROPTION_ENV = 105;
    public static final int CAROPTION_LCD = 109;
    @Deprecated
    public static final int CAROPTION_MARKET = 103;
    public static final int CAROPTION_MODEM = 111;
    public static final int CAROPTION_MYEAR = 120;
    public static final int CAROPTION_OPTIONNUMBER = 101;
    public static final int CAROPTION_PGTYPE = 113;
    public static final int CAROPTION_PLATFORM = 118;
    public static final int CAROPTION_PROJECTCODE = 103;
    public static final int CAROPTION_PTT = 116;
    public static final int CAROPTION_SWFEATURES = 115;
    public static final int CAROPTION_UXVERSION = 119;
    public static final int CAROPTION_VENDOR = 102;
    public static final int CAROPTION_VR = 110;
    private static final String CARTYPE_SYS_PROP = "misc.configuration.carType";
    public static final int CLOCK_ANALOGUE = 1;
    public static final int CLOCK_DIGITAL = 2;
    private static final String CONFIGMANAGER_THREAD_NAME = "ConfigManagerThread";
    public static final int CONFIG_DB = 6;
    public static final int COUNTRY_AUS = 2;
    public static final int COUNTRY_CHN = 5;
    public static final int COUNTRY_EEU = 4;
    public static final int COUNTRY_GBR = 1;
    public static final int COUNTRY_KOR = 0;
    public static final int COUNTRY_RUS = 3;
    public static final int CUSTOMKEY_NO = 0;
    public static final int CUSTOMKEY_YES = 1;
    public static final int DATC_NO = 0;
    public static final int DATC_YES = 1;
    public static final int DAYMODE_AL_DAY = 10;
    public static final int DAYMODE_AL_NIGHT = 9;
    public static final int DEFAULT_CYRILLIC = 3;
    public static final int DEFAULT_ENGLISH = 1;
    public static final int DEFAULT_EUROPEAN = 2;
    public static final int DEFAULT_KOREAN = 4;
    public static final int DISABLE = 0;
    public static final int DISPLAY = 1;
    public static final int DISPLAY_ASPECT_RATIO = 6;
    public static final int DISPLAY_AUTOLIGHT_STATE = 28;
    public static final int DISPLAY_BRIGHTNESS = 1;
    public static final int DISPLAY_BRIGHTNESS_NIGHT = 27;
    public static final int DISPLAY_CONTRAST = 3;
    public static final int DISPLAY_GAMMA = 5;
    public static final int DISPLAY_HUE = 2;
    public static final int DISPLAY_ILL_LOCK = 25;
    public static final int DISPLAY_INIT_ALL = 100;
    public static final int DISPLAY_INIT_AUXVIDEO_EQUALIZER = 105;
    public static final int DISPLAY_INIT_DMBVIDEO_EQUALIZER = 104;
    public static final int DISPLAY_INIT_EQUALIZER_DAY = 102;
    public static final int DISPLAY_INIT_EQUALIZER_NIGHT = 103;
    public static final int DISPLAY_INIT_EQUALIZER_RHEOSTAT = 107;
    public static final int DISPLAY_INIT_MODE = 101;
    public static final int DISPLAY_INIT_USBVIDEO_EQUALIZER = 106;
    public static final int DISPLAY_MAX = 27;
    public static final int DISPLAY_MODE = 0;
    public static final int DISPLAY_RHEOSTAT_VALUE = 26;
    public static final int DISPLAY_SATURATION = 4;
    public static final int DMB_ASPECT_RATIO = 12;
    public static final int DMB_BASE = 6;
    public static final int DMB_BRIGHTNESS = 7;
    public static final int DMB_CONTRAST = 9;
    public static final int DMB_GAMMA = 11;
    public static final int DMB_HUE = 8;
    public static final int DMB_SATURATION = 10;
    public static final int DRIVER_SIDE_LHD = 1;
    public static final int DRIVER_SIDE_NOTSET = 0;
    public static final int DRIVER_SIDE_RHD = 2;
    public static final int ECALL_NO = 0;
    public static final int ECALL_YES = 1;
    public static final int ENABLE = 1;
    public static final int ENG_DB = 7;
    public static final int ENV_EV = 3;
    public static final int ENV_HEV = 1;
    public static final int ENV_NO = 0;
    public static final int ENV_PHEV = 2;
    public static final String EXTRA_CONFIG_RRC_VALUE = "value";
    public static final String EXTRA_CONFIG_VR_GUIDANCE = "VR_GUIDANCE";
    public static final String EXTRA_CONFIG_VR_VOICETYPE = "VR_VOICETYPE";
    public static final String EXTRA_SETUP_INITIALIZE_END = "END";
    public static final String EXTRA_SETUP_INITIALIZE_START = "START";
    public static final String INIT_ALL = "com.lge.ivi.config.INIT_ALL";
    public static final int INVALID = 255;
    public static final int KEYBOARD_ABCD = 4;
    public static final int KEYBOARD_AZERTY = 3;
    public static final int KEYBOARD_NONE = 99;
    public static final int KEYBOARD_NON_QWERTY = 2;
    public static final int KEYBOARD_QWERTY = 1;
    public static final int KEYBOARD_QWERTZ = 2;
    public static final int KEYBOARD_TENKEY = 5;
    public static final int LCD_7 = 1;
    public static final int LCD_8 = 2;
    public static final int LCD_DEFAULT = 0;
    public static final int LOCALE_AUSTRAILIAN = 18;
    public static final int LOCALE_CHINA = 19;
    public static final int LOCALE_CZECH = 13;
    public static final int LOCALE_DANISH = 9;
    public static final int LOCALE_DUTCH = 7;
    public static final int LOCALE_FRENCH = 4;
    public static final int LOCALE_GERMAN = 3;
    public static final int LOCALE_HUNGRAIAN = 17;
    public static final int LOCALE_ITALIAN = 6;
    public static final int LOCALE_KOREA = 0;
    public static final int LOCALE_MAX = 20;
    public static final int LOCALE_NORWEGIAN = 16;
    public static final int LOCALE_POLISH = 14;
    public static final int LOCALE_PORTUGUESE = 10;
    public static final int LOCALE_RUSSIAN = 11;
    public static final int LOCALE_SLOVAKIA = 15;
    public static final int LOCALE_SPANISH = 5;
    public static final int LOCALE_SWEDISH = 8;
    public static final int LOCALE_TURKISH = 12;
    public static final int LOCALE_UK = 2;
    public static final int LOCALE_US = 1;
    @Deprecated
    public static final int MARKET_AUS = 2;
    @Deprecated
    public static final int MARKET_CHN = 3;
    @Deprecated
    public static final int MARKET_EUR = 1;
    @Deprecated
    public static final int MARKET_KOR = 0;
    public static final int MICOM_HW_VERSION = 2;
    public static final int MICOM_SW_VERSION = 1;
    public static final int MODEM_NO = 0;
    public static final int MODEM_YES = 1;
    private static final int MSG_RESTART = 768;
    public static final int NIGHTMODE_AL_DAY = 9;
    public static final int NIGHTMODE_AL_NIGHT = 6;
    public static final int OFF = 0;

    /* renamed from: ON */
    public static final int f12ON = 1;
    public static final int PGTYPE_AVN = 1;
    public static final int PGTYPE_CAM = 0;
    public static final int PLATFORM_COMPACT = 1;
    public static final int PLATFORM_INT = 2;
    public static final int PLATFORM_STD = 3;
    public static final int PLATFORM_UNDEFINED = 0;
    public static final int PROJECTCODE_AUECN = 2;
    public static final int PROJECTCODE_CNECN = 3;
    public static final int PROJECTCODE_EUECN = 1;
    public static final int PROJECTCODE_KOECN = 0;
    private static final String PROP_RO_GPS = "ro.lge.gps";
    private static final String PROP_RO_NAVI = "ro.lge.navigation";
    public static final int PTT_NO = 0;
    public static final int PTT_YES = 1;
    public static final int RRC_CONTROL_DISABLE = 1;
    public static final int RRC_CONTROL_ENABLE = 0;
    public static final int SCREEN_FULL = 2;
    public static final int SCREEN_NORMAL = 1;
    public static final int SCREEN_SAVER_CLOCK = 1;
    public static final int SCREEN_SAVER_IMAGE = 2;
    public static final int SCREEN_SAVER_NONE = 3;
    public static final int SCREEN_WIDE = 3;
    public static final int SOUND_DEFAULT = 0;
    public static final int SOUND_TYPE = 99;
    public static final int SOUND_VAN = 2;
    public static final int SOUND_WAGON = 1;
    public static final int SWFEATURES_MAX = 20;
    private static final int SWFEATURE_1ST = 0;
    private static final int SWFEATURE_2nd = 1;
    private static final int SWFEATURE_3rd = 2;
    private static final int SWFEATURE_4th = 3;
    private static final int SWFEATURE_5th = 4;
    private static final int SWFEATURE_6th = 5;
    public static final int SWFEATURE_ANDDROIDAUTO = 8;
    public static final int SWFEATURE_BEEP_VOLUME = 19;
    public static final int SWFEATURE_BTSMS = 17;
    public static final int SWFEATURE_BTSMS_TTS = 18;
    public static final int SWFEATURE_CARLIFE = 11;
    public static final int SWFEATURE_CARPLAY = 9;
    public static final int SWFEATURE_HYBRID_VR = 5;
    public static final int SWFEATURE_MIRRORLINK = 10;
    public static final int SWFEATURE_MYMUSIC = 1;
    public static final int SWFEATURE_NEW_RHEOSTAT = 16;
    public static final int SWFEATURE_SCHED_UPDATE = 6;
    public static final int SWFEATURE_SCHED_UPDATE_PCAN = 7;
    public static final int SWFEATURE_USBVIDEO = 2;
    public static final int SWFEATURE_VCRM = 4;
    public static final int SWFEATURE_VOICEMEMO = 3;
    public static final int SWFEATURE_VR = 0;
    public static final int SYSTEM = 3;
    public static final int SYSTEM_AGREEMENT = 5;
    public static final int SYSTEM_CAMERA_TERMINATION = 14;
    public static final int SYSTEM_CLOCK_TYPE = 4;
    public static final int SYSTEM_CURRENT_KB = 10;
    public static final int SYSTEM_DEFAULT_KB = 7;
    public static final int SYSTEM_DRIVER_SIDE = 19;
    public static final int SYSTEM_EN_KB = 2;
    public static final int SYSTEM_GPSTIME = 6;
    public static final int SYSTEM_HEADLAMP_NOTIFICATION = 16;
    public static final int SYSTEM_HYBRID_VR = 18;
    public static final int SYSTEM_INIT_ALL = 100;
    public static final int SYSTEM_KEYBOARD_TYPE = 8;
    public static final int SYSTEM_KR_KB = 1;
    public static final int SYSTEM_LOCALE = 0;
    public static final int SYSTEM_MAX = 20;
    public static final int SYSTEM_MEDIA_NOTIFICATION = 13;
    public static final int SYSTEM_NAVI_MAP_TUNEKNOB = 17;
    public static final int SYSTEM_RETURN_TO_MAP_TIMER = 15;
    public static final int SYSTEM_RRC_CONTROL = 9;
    public static final int SYSTEM_SCR_SAVER = 3;
    public static final int SYSTEM_VR_GUIDANCE = 11;
    public static final int SYSTEM_VR_VOICETYPE = 12;
    private static final String TAG = "Config_Manager";
    public static final int TIME = 4;
    public static final int TIME_SET24HOUR = 2;
    public static final int TIME_SETTIME = 1;
    public static final int USB_VIDEO_ASPECT_RATIO = 24;
    public static final int USB_VIDEO_BASE = 18;
    public static final int USB_VIDEO_BRIGHTNESS = 19;
    public static final int USB_VIDEO_CONTRAST = 21;
    public static final int USB_VIDEO_GAMMA = 23;
    public static final int USB_VIDEO_HUE = 20;
    public static final int USB_VIDEO_SATURATION = 22;
    public static final int USB_VIDEO_UPDATE_LASTFRAME = 100;
    public static final int UXVERSION_0 = 0;
    public static final int UXVERSION_10 = 10;
    public static final int VARIABLE_EQ_CONCERT = 192;
    public static final int VARIABLE_EQ_NORMAL = 64;
    public static final int VARIABLE_EQ_POWER = 128;
    public static final int VENDOR_HMC = 0;
    public static final int VENDOR_KMC = 1;
    public static final int VENDOR_MOTREX = 2;
    public static final int VERSION = 5;
    public static final int VERSION_BODYTYPE = 10;
    public static final int VERSION_BUYER = 5;
    public static final int VERSION_CARDOOR_LIST = 9;
    public static final int VERSION_CAROPTION = 8;
    public static final int VERSION_CARTYPE = 6;
    public static final int VERSION_CARTYPE_LIST = 7;
    public static final int VERSION_EXT_AMP_SURROUND_INFO = 13;
    public static final int VERSION_FW = 1;
    public static final int VERSION_HW = 14;
    public static final int VERSION_INIT_ALL = 100;
    public static final int VERSION_MICOM = 3;
    public static final int VERSION_NAVI = 4;
    public static final int VERSION_NLZ_COUNTRY_CODE = 11;
    public static final int VERSION_NLZ_EXTEND_COUNTRY_CODE = 12;
    public static final int VERSION_SUPPORT_DEVICE_CONNECTIVITY = 15;
    public static final int VERSION_SW = 2;
    public static final int VERSION_USE_DEVICE_CONNECTIVITY = 16;
    public static final int VR_DETAILED_GUIDANCE = 0;
    public static final int VR_EXPERT = 2;
    public static final int VR_NO = 0;
    public static final int VR_SIMPLE_GUIDANCE = 1;
    public static final int VR_VOICETYPE_1 = 0;
    public static final int VR_VOICETYPE_2 = 1;
    public static final int VR_VOICETYPE_3 = 2;
    public static final int VR_VOICETYPE_4 = 3;
    public static final int VR_YES = 1;
    public static ConfigurationManager mInstance;
    private static List<String> mScheduleUpdateList = new ArrayList<String>() {
        {
            add("BD");
            add("QL_17MY2");
        }
    };
    /*
    private static IConfigurationManager mService;
    private static boolean sGps = false;
    private static boolean sNavigation = false;
    private AskEqStatus mAskEqStatus;
    private AskExternalAmpSurroundInfo mAskExternalAmpSurroundInfo;
    private CarOption mCarOptionFullInfo;
    private final HashMap<Integer, HashMap<int[], IConfigurationListener>> mConfigListenerList = new HashMap<>();
    private String mCstkProp = IviUpgrade.STR_BLANK;
    private EventExternalAmpSurroundInfo mEventExternalAmpSurroundInfo;
     access modifiers changed from: private
    public Handler mHandlerReStart = null;
    private String mPttProp = IviUpgrade.STR_BLANK;

    public static final class AmbienceSurround {
        public static final int CLUB = 4;
        public static final int LIVE = 3;
        public static final int LOUNGE = 2;
        public static final int NATURAL = 1;
    }

    private class ConfigurationDeathRecipient implements DeathRecipient {
        private final IConfigurationManager iService;

        public ConfigurationDeathRecipient(IConfigurationManager service) {
            this.iService = service;
        }

        public void binderDied() {
            Slog.e(ConfigurationManager.TAG, "binderDied...  will be reStarted... ");
            this.iService.asBinder().unlinkToDeath(this, 0);
            ConfigurationManager.this.reStartService();
        }
    }

    public static final class DeviceConnectivity {
        public static final int ANDROID_AUTO = 0;
        public static final int CARLIFE = 3;
        public static final int CARPLAY = 1;
        public static final int MIRROR_LINK = 2;

        public static String toString(int devName) {
            switch (devName) {
                case 0:
                    return MetaInfo.EXTRA_APP_TYPE_ANDROID_AUTO;
                case 1:
                    return MetaInfo.EXTRA_APP_TYPE_CARPLAY;
                case 2:
                    return "MIRROR_LINK";
                case 3:
                    return MetaInfo.EXTRA_APP_TYPE_CARLIFE;
                default:
                    return "UNKNOWN";
            }
        }
    }

    private class ReStartThread implements Runnable {
        private ReStartThread() {
        }

        public void run() {
            Looper.prepare();
            ConfigurationManager.this.mHandlerReStart = new Handler() {
                public void handleMessage(Message msg) {
                    switch (msg.what) {
                        case 768:
                            IConfigurationManager service = ConfigurationManager.this.getServiceInterface();
                            ConfigurationManager.this.reRegisterListener();
                            if (service == null) {
                                ConfigurationManager.this.mHandlerReStart.removeMessages(768);
                                Message reMsg = ConfigurationManager.this.mHandlerReStart.obtainMessage();
                                reMsg.what = 768;
                                ConfigurationManager.this.mHandlerReStart.sendMessageDelayed(reMsg, 500);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
            };
            Looper.loop();
        }
    }

    public static final class ReturnToMapTimer {
        public static final int OFF = 0;
        public static final int TIMER_10S = 10000;
        public static final int TIMER_20S = 20000;
        public static final int TIMER_5S = 5000;
    }

    public static final class SupportSurround {
        public static final int BEATS_MODE = 8;
        public static final int LIVE_DYNAMIC_CONCERT = 256;
        public static final int LIVE_DYNAMIC_NATURAL = 128;
        public static final int LIVE_DYNAMIC_ON = 512;
        public static final int QLS = 0;
        public static final int QLS_AUDIENCE = 4;
        public static final int QLS_ONSTAGE = 2;
        public static final int SIGNAL_DOCTOR_MODE = 32;
        public static final int SURROUND_MODE = 1;
        public static final int VEQ = 64;
        public static final int VIP_MODE = 16;
    }

    private ConfigurationManager() {
        getServiceInterface();
        new Thread(new ReStartThread(), CONFIGMANAGER_THREAD_NAME).start();
    }

    public static ConfigurationManager getInstance() {
        if (mInstance == null) {
            mInstance = new ConfigurationManager();
        }
        return mInstance;
    }

    public synchronized IConfigurationManager getServiceInterface() {
        IConfigurationManager iConfigurationManager;
        if (mService == null) {
            mService = Stub.asInterface(ServiceManager.getService("com.lge.ivi.server.configuration"));
            if (mService == null) {
                iConfigurationManager = null;
            } else {
                try {
                    mService.asBinder().linkToDeath(new ConfigurationDeathRecipient(mService), 0);
                } catch (RemoteException e) {
                    Slog.e(TAG, "getServiceInterface, failed to link to death.", e);
                    reStartService();
                }
            }
        }
        iConfigurationManager = mService;
        return iConfigurationManager;
    }

    public void reStartService() {
        synchronized (this) {
            mService = null;
            Message msg = this.mHandlerReStart.obtainMessage();
            msg.what = 768;
            this.mHandlerReStart.sendMessageDelayed(msg, 500);
        }
    }

    private void backListener(int mainID, int[] ids, IConfigurationListener liastener, boolean update) {
        HashMap hashMap;
        synchronized (this.mConfigListenerList) {
            hashMap = (HashMap) this.mConfigListenerList.get(Integer.valueOf(mainID));
        }
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        hashMap.put(ids, liastener);
        if (update) {
            synchronized (this.mConfigListenerList) {
                this.mConfigListenerList.put(Integer.valueOf(mainID), hashMap);
            }
        }
    }

    public void reRegisterListener() {
        synchronized (this.mConfigListenerList) {
            for (Entry<Integer, HashMap<int[], IConfigurationListener>> entry : this.mConfigListenerList.entrySet()) {
                int mainID = ((Integer) entry.getKey()).intValue();
                for (Entry<int[], IConfigurationListener> subEntry : ((HashMap) entry.getValue()).entrySet()) {
                    IConfigurationListener l = (IConfigurationListener) subEntry.getValue();
                    Slog.e(TAG, "Configuration Listener register" + mainID);
                    registerConfigurationListener(mainID, (int[]) subEntry.getKey(), l, false);
                }
            }
        }
    }

    public boolean init(int tableName, int index) {
        IConfigurationManager service = getServiceInterface();
        String[] data = {Integer.toString(tableName), Integer.toString(index)};
        if (service != null) {
            try {
                service.initConfigValue(data);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    public void setConfigValue(int tableName, int index, int value) {
        setConfigValue(Integer.toString(tableName), Integer.toString(index), Integer.toString(value));
    }

    public void setConfigValue(int tableName, int index, int value, int value2) {
        setConfigValue(Integer.toString(tableName), Integer.toString(index), Integer.toString(value), Integer.toString(value2));
    }

    public void setConfigValue(int tableName, int index, String value) {
        setConfigValue(Integer.toString(tableName), Integer.toString(index), value);
    }

    public void setConfigValue(String... values) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.setConfigValue(values);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
    }

    public int getConfigValue(int tableName, int index) {
        return Integer.parseInt(getConfigValue(Integer.toString(tableName), Integer.toString(index)));
    }

    public int getConfigValue(int tableName, int index, int ext_arg1) {
        return Integer.parseInt(getConfigValue(Integer.toString(tableName), Integer.toString(index), Integer.toString(ext_arg1)));
    }

    public String getConfigValue(String... values) {
        String value = IviUpgrade.UPGRADE_STARTED_TIME_NONE;
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return value;
            }
            List<String> data = service.getConfigValue(values);
            if (data.size() > 0) {
                return (String) data.get(0);
            }
            return value;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return value;
        }
    }

    public Uri getUri(String tableName) {
        return null;
    }

    public void registerConfigurationListener(int mainID, int[] ids, IConfigurationListener listener) {
        registerConfigurationListener(mainID, ids, listener, true);
    }

    private void registerConfigurationListener(int mainID, int[] ids, IConfigurationListener listener, boolean update) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                backListener(mainID, ids, listener, update);
                service.registerConfigurationListener(mainID, ids, listener);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
    }

    public void registerConfigurationStateListener(IConfigurationStateListener listener) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.registerConfigurationStateListener(listener);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void registerCarOptionReadyListener(ICarOptionReadyListener listener) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.registerCarOptionReadyListener(listener);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void unRegisterConfigurationListener(int mainID, int[] ids, IConfigurationListener listener) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.unRegisterConfigurationListener(mainID, ids, listener);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
    }

    public void unRegisterConfigurationStateListener(IConfigurationStateListener listener) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.unRegisterConfigurationStateListener(listener);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void unRegisterCarOptionReadyListener(ICarOptionReadyListener listener) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.unRegisterCarOptionReadyListener(listener);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setDBValue(String tableName, String Label, String value) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.setConfigValue(new String[]{Integer.toString(6), tableName, Label, value});
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
    }

    public String getDBValue(String tableName, String Label) {
        String value = "null";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return value;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(6), tableName, Label});
            if (values.size() > 0) {
                return (String) values.get(0);
            }
            return value;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return value;
        }
    }

    public void setValue(String tableName, String Label, String value) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                service.setConfigValue(new String[]{Integer.toString(7), tableName, Label, value});
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
    }

    public String getValue(String tableName, String Label) {
        String value = "null";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return value;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(7), tableName, Label});
            if (values.size() > 0) {
                return (String) values.get(0);
            }
            return value;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return value;
        }
    }

    public int setValues(String tableName, List<String> values) {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                String[] data = new String[(values.size() + 2)];
                data[0] = Integer.toString(7);
                data[1] = tableName;
                String[] array = new String[values.size()];
                values.toArray(array);
                System.arraycopy(array, 0, data, 2, values.size());
                service.setConfigValue(data);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
        return -1;
    }

    public List<String> getValues(String tableName) {
        List<String> retVal = new ArrayList<>();
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            return service.getConfigValue(new String[]{Integer.toString(7), tableName});
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public void setDisplayOnOff(int value) {
        setConfigValue(Integer.toString(1), "setDispayOnOff");
    }

    public void setBacklight(int mode, int value) {
        setConfigValue(Integer.toString(1), Integer.toString(1), Integer.toString(mode), Integer.toString(value));
    }

    public int getBacklight(int mode) {
        return Integer.parseInt(getConfigValue(Integer.toString(1), Integer.toString(1), Integer.toString(mode)));
    }

    public boolean getAutoLightStatus() {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return false;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(1), Integer.toString(28)});
            if (values.size() > 0) {
                return Boolean.parseBoolean((String) values.get(0));
            }
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return false;
        }
    }

    public String getSWVersion() {
        String retVal = "SW";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(2)});
            if (values.size() > 0) {
                return (String) values.get(0);
            }
            return retVal;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public String getFWVersion() {
        String retVal = "FW";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(1)});
            if (values.size() > 0) {
                return (String) values.get(0);
            }
            return retVal;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public String getHWVersion() {
        String retVal = "HW";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(14)});
            if (values.size() > 0) {
                return (String) values.get(0);
            }
            return retVal;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public String[] getNaviVersion() {
        String[] retVal = {"NaviVersion", "MapVersion", "ETC Info", "GPSVersion"};
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> val = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(4)});
            if (val.size() == 4) {
                return (String[]) val.toArray(new String[val.size()]);
            }
            return retVal;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public String getMicomVersion(int id) {
        String retVal = "MICOM";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(3), Integer.toString(id)});
            if (values.size() > 0) {
                return (String) values.get(0);
            }
            return retVal;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public void setBuyer(String carType) {
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setConfigValue(new String[]{Integer.toString(5), Integer.toString(6), carType});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public String getBuyer() {
        String retVal = "none";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(6)});
            if (values.size() <= 0) {
                return retVal;
            }
            String retVal2 = (String) values.get(0);
            if (retVal2.split("\\.").length > 0) {
                return retVal2.split("\\.")[0];
            }
            return retVal2;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public String getCarType() {
        String retVal = "none";
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            List<String> values = service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(6)});
            if (values.size() <= 0) {
                return retVal;
            }
            String retVal2 = (String) values.get(0);
            if (retVal2.split("\\.").length > 1) {
                return retVal2.split("\\.")[1];
            }
            return retVal2;
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public List<String> getCarTypeList(String Buyer) {
        List<String> retVal = new ArrayList<>();
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            return service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(7), Buyer});
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public List<String> getCarDoorList(String carType) {
        List<String> retVal = new ArrayList<>();
        try {
            IConfigurationManager service = getServiceInterface();
            if (service == null) {
                return retVal;
            }
            return service.getConfigValue(new String[]{Integer.toString(5), Integer.toString(9), carType});
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
            return retVal;
        }
    }

    public int getCarOption(int type) {
        return Integer.parseInt(getConfigValue(Integer.toString(5), Integer.toString(type)));
    }

    public int getSwFeatures(int swType) {
        return Integer.parseInt(getConfigValue(Integer.toString(5), Integer.toString(115), Integer.toString(swType)));
    }

    public static String getMicomVersion(int data_h, int data_l) {
        StringBuffer hw = new StringBuffer();
        if (data_h < 562 || data_h >= 687) {
            if (data_h < 1179 || data_h >= 1441) {
                if (data_h < 1661 || data_h >= 2030) {
                    if (data_h < 2212 || data_h >= 2703) {
                        if (data_h < 2765 || data_h >= 3379) {
                            if (data_h < 3456 || data_h >= 4224) {
                                hw.append("00");
                            } else if (data_l >= 562 && data_l < 687) {
                                hw.append("28");
                            } else if (data_l >= 1179 && data_l < 1441) {
                                hw.append("28");
                            } else if (data_l >= 1661 && data_l < 2030) {
                                hw.append("29");
                            } else if (data_l >= 2212 && data_l < 2703) {
                                hw.append("30");
                            } else if (data_l >= 2765 && data_l < 3379) {
                                hw.append("31");
                            } else if (data_l < 3456 || data_l >= 4224) {
                                hw.append("00");
                            } else {
                                hw.append("32");
                            }
                        } else if (data_l >= 562 && data_l < 687) {
                            hw.append("22");
                        } else if (data_l >= 1179 && data_l < 1441) {
                            hw.append("23");
                        } else if (data_l >= 1661 && data_l < 2030) {
                            hw.append("24");
                        } else if (data_l >= 2212 && data_l < 2703) {
                            hw.append("25");
                        } else if (data_l >= 2765 && data_l < 3379) {
                            hw.append("26");
                        } else if (data_l < 3456 || data_l >= 4224) {
                            hw.append("00");
                        } else {
                            hw.append("27");
                        }
                    } else if (data_l >= 562 && data_l < 687) {
                        hw.append("17");
                    } else if (data_l >= 1179 && data_l < 1441) {
                        hw.append("17");
                    } else if (data_l >= 1661 && data_l < 2030) {
                        hw.append("18");
                    } else if (data_l >= 2212 && data_l < 2703) {
                        hw.append("19");
                    } else if (data_l >= 2765 && data_l < 3379) {
                        hw.append("20");
                    } else if (data_l < 3456 || data_l >= 4224) {
                        hw.append("00");
                    } else {
                        hw.append("21");
                    }
                } else if (data_l >= 562 && data_l < 687) {
                    hw.append("12");
                } else if (data_l >= 1179 && data_l < 1441) {
                    hw.append("12");
                } else if (data_l >= 1661 && data_l < 2030) {
                    hw.append("13");
                } else if (data_l >= 2212 && data_l < 2703) {
                    hw.append("14");
                } else if (data_l >= 2765 && data_l < 3379) {
                    hw.append("15");
                } else if (data_l < 3456 || data_l >= 4224) {
                    hw.append("00");
                } else {
                    hw.append("16");
                }
            } else if (data_l >= 562 && data_l < 687) {
                hw.append("07");
            } else if (data_l >= 1179 && data_l < 1441) {
                hw.append("07");
            } else if (data_l >= 1661 && data_l < 2030) {
                hw.append("08");
            } else if (data_l >= 2212 && data_l < 2703) {
                hw.append("09");
            } else if (data_l >= 2765 && data_l < 3379) {
                hw.append("10");
            } else if (data_l < 3456 || data_l >= 4224) {
                hw.append("00");
            } else {
                hw.append("11");
            }
        } else if (data_l >= 562 && data_l < 687) {
            hw.append("01");
        } else if (data_l >= 1179 && data_l < 1441) {
            hw.append("02");
        } else if (data_l >= 1661 && data_l < 2030) {
            hw.append("03");
        } else if (data_l >= 2212 && data_l < 2703) {
            hw.append("04");
        } else if (data_l >= 2765 && data_l < 3379) {
            hw.append("05");
        } else if (data_l < 3456 || data_l >= 4224) {
            hw.append("00");
        } else {
            hw.append("06");
        }
        return hw.toString();
    }

    public boolean getConfigurationReady() {
        try {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                return service.getConfigurationReady();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            reStartService();
        }
        return false;
    }

    public boolean isCustomKey() {
        boolean retVal = false;
        if (this.mCstkProp == null || this.mCstkProp.equals(IviUpgrade.STR_BLANK)) {
            this.mCstkProp = SystemProperties.get("persist.sys.custom_hk.value");
        }
        if ("true".equals(this.mCstkProp)) {
            retVal = true;
        } else if ("false".equals(this.mCstkProp)) {
            retVal = false;
        } else if (getCarOption(117) == 1) {
            retVal = true;
        }
        Slog.i(TAG, "isCustomKey() is " + retVal);
        return retVal;
    }

    public boolean isPtt() {
        boolean retVal = false;
        if (this.mPttProp == null || this.mPttProp.equals(IviUpgrade.STR_BLANK)) {
            this.mPttProp = SystemProperties.get("persist.sys.ptt.enable");
        }
        if ("true".equals(this.mPttProp)) {
            retVal = true;
        } else if ("false".equals(this.mPttProp)) {
            retVal = false;
        } else if (getCarOption(116) == 1) {
            retVal = true;
        }
        Slog.i(TAG, "isPtt() is " + retVal);
        return retVal;
    }

    public static boolean isMmVcrm() {
        if (mInstance == null) {
            Slog.i(TAG, "ConfigurationManager instance not created yet...");
        }
        int ret = getInstance().getSwFeatures(4);
        if (ret < 1) {
            Slog.i(TAG, "isMmVcrm : false. It may because lack of cartype and caroption information.");
        }
        if (ret > 0) {
            return true;
        }
        return false;
    }

    public static boolean isNavigation() {
        if (!sNavigation) {
            if ("1".equals(SystemProperties.get(PROP_RO_NAVI, "1"))) {
                sNavigation = true;
            }
        }
        return sNavigation;
    }

    public static boolean isGPS() {
        if (!sGps) {
            if ("1".equals(SystemProperties.get(PROP_RO_GPS, "1"))) {
                sGps = true;
            }
        }
        return sGps;
    }

    public void updateUsbVideoLastFrame(int x, int y, int width, int height) {
        setConfigValue(Integer.toString(1), Integer.toString(100), Integer.toString(x), Integer.toString(y), Integer.toString(width), Integer.toString(height));
    }

    public void setSupportDeviceConnectivity(int devIndex, boolean onOff) {
        String mainID = Integer.toString(5);
        String subID = Integer.toString(15);
        String arg1 = Integer.toString(devIndex);
        String arg2 = onOff ? "true" : "false";
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setConfigValue(new String[]{mainID, subID, arg1, arg2});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void setUseDeviceConnectivity(int devIndex, boolean onOff) {
        String mainID = Integer.toString(5);
        String subID = Integer.toString(16);
        String arg1 = Integer.toString(devIndex);
        String arg2 = onOff ? "true" : "false";
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setConfigValue(new String[]{mainID, subID, arg1, arg2});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean getSupportDeviceConnectivity(int devIndex) {
        String str = IviUpgrade.STR_BLANK;
        if (getConfigValue(Integer.toString(5), Integer.toString(15), Integer.toString(devIndex)).equals("true")) {
            return true;
        }
        return false;
    }

    public boolean getUseDeviceConnectivity(int devIndex) {
        String str = IviUpgrade.STR_BLANK;
        if (getConfigValue(Integer.toString(5), Integer.toString(16), Integer.toString(devIndex)).equals("true")) {
            return true;
        }
        return false;
    }

    public boolean isSupportScheduleUpdate() {
        if (mScheduleUpdateList.contains(SystemProperties.get("misc.configuration.carType", "NONE")) && ConfigInfo.getInstance().isMODEM()) {
            return true;
        }
        return false;
    }

    public CarOption getCarOptionFullInfo() {
        if (this.mCarOptionFullInfo == null) {
            IConfigurationManager service = getServiceInterface();
            if (service != null) {
                try {
                    this.mCarOptionFullInfo = service.getCarOptionFullInfo();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        return this.mCarOptionFullInfo;
    }

    public boolean isSeamlessLCD() {
        return getCarOptionFullInfo().LCD.toLowerCase().contains("s");
    }

    public AskExternalAmpSurroundInfo getAskExternalAmpSurroundInfo() {
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                this.mAskExternalAmpSurroundInfo = (AskExternalAmpSurroundInfo) service.getAskExternalAmpSurroundInfo();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return this.mAskExternalAmpSurroundInfo;
    }

    public EventExternalAmpSurroundInfo getEventExternalAmpSurroundInfo() {
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                this.mEventExternalAmpSurroundInfo = (EventExternalAmpSurroundInfo) service.getEventExternalAmpSurroundInfo();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return this.mEventExternalAmpSurroundInfo;
    }

    public AskEqStatus getEqStatus() {
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                this.mAskEqStatus = (AskEqStatus) service.getEqStatus();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return this.mAskEqStatus;
    }

    public void setEqStatus(AskEqStatus in) {
        IConfigurationManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setEqStatus(in);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isArkamys() {
        if (this.mCarOptionFullInfo == null) {
            getCarOptionFullInfo();
        }
        if (!this.mCarOptionFullInfo.CarModel.equals("JF_PE_PHEV") || !this.mCarOptionFullInfo.OptionNumber.equals("19")) {
            return false;
        }
        return true;
    }

    */
}
