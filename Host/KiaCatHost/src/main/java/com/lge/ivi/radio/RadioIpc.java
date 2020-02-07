package com.lge.ivi.radio;

public class RadioIpc {

    public class AMLW_HighestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 288;
        public static final int AUSTRALIA = 288;
        public static final int EUROPE_NORTH_ASIA = 288;
        public static final int SOUTH_ASIA_PACIFIC = 288;
        public static final int SOUTH_KOREA = 288;

        public AMLW_HighestFrequencyByCountry() {
        }
    }

    public class AMLW_LowestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 144;
        public static final int AUSTRALIA = 144;
        public static final int EUROPE_NORTH_ASIA = 144;
        public static final int SOUTH_ASIA_PACIFIC = 144;
        public static final int SOUTH_KOREA = 144;

        public AMLW_LowestFrequencyByCountry() {
        }
    }

    public class AMMW_HighestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 1602;
        public static final int AUSTRALIA = 1710;
        public static final int EUROPE_NORTH_ASIA = 1629;
        public static final int JAPAN = 1602;
        public static final int NORTH_AMERICA = 1710;
        public static final int SOUTH_ASIA_PACIFIC = 1602;
        public static final int SOUTH_CENTRAL_AMERICA = 1710;
        public static final int SOUTH_KOREA = 1602;

        public AMMW_HighestFrequencyByCountry() {
        }
    }

    public class AMMW_LowestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 531;
        public static final int AUSTRALIA = 522;
        public static final int EUROPE_NORTH_ASIA = 522;
        public static final int JAPAN = 531;
        public static final int NORTH_AMERICA = 530;
        public static final int SOUTH_ASIA_PACIFIC = 531;
        public static final int SOUTH_CENTRAL_AMERICA = 530;
        public static final int SOUTH_KOREA = 531;

        public AMMW_LowestFrequencyByCountry() {
        }
    }

    public class CommonConstants {
        public static final int BAND_INFO_AM_MW = 3;
        public static final int BAND_INFO_FM = 1;
        public static final int BAND_INFO_FM2 = 2;
        public static final int MAX_AM_LW = 288;
        public static final int MAX_AM_MW = 1710;
        public static final int MAX_FM = 10800;
        public static final int MIN_AM_LW = 144;
        public static final int MIN_AM_MW = 522;
        public static final int MIN_FM = 7600;

        public CommonConstants() {
        }
    }

    public class DataFunc {
        public static final int CTRL_RADIO_AUTO_STORE = 5;
        public static final int CTRL_RADIO_FAST_SEEK_DOWN = 9;
        public static final int CTRL_RADIO_FAST_SEEK_UP = 8;
        public static final int CTRL_RADIO_PRESET_SCAN = 7;
        public static final int CTRL_RADIO_SCAN = 0;
        public static final int CTRL_RADIO_SEARCH_STOP = 16;
        public static final int CTRL_RADIO_SEARCH_STOP_MUTE_ON = 17;
        public static final int CTRL_RADIO_SEEK_DOWN = 1;
        public static final int CTRL_RADIO_SEEK_UP = 2;
        public static final int CTRL_RADIO_TP_SEARCH = 10;
        public static final int CTRL_RADIO_TUNE_DOWN = 3;
        public static final int CTRL_RADIO_TUNE_UP = 4;

        public DataFunc() {
        }
    }

    public class FM2_HighestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 10800;
        public static final int AUSTRALIA = 10800;
        public static final int EUROPE_NORTH_ASIA = 10800;
        public static final int JAPAN = 9000;
        public static final int NORTH_AMERICA = 10790;
        public static final int SOUTH_ASIA_PACIFIC = 10800;
        public static final int SOUTH_CENTRAL_AMERICA = 10790;
        public static final int SOUTH_KOREA = 10800;

        public FM2_HighestFrequencyByCountry() {
        }
    }

    public class FM2_LowestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 8750;
        public static final int AUSTRALIA = 8750;
        public static final int EUROPE_NORTH_ASIA = 8750;
        public static final int JAPAN = 7600;
        public static final int NORTH_AMERICA = 8770;
        public static final int SOUTH_ASIA_PACIFIC = 8750;
        public static final int SOUTH_CENTRAL_AMERICA = 8770;
        public static final int SOUTH_KOREA = 8750;

        public FM2_LowestFrequencyByCountry() {
        }
    }

    public class FM_HighestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 10800;
        public static final int AUSTRALIA = 10800;
        public static final int EUROPE_NORTH_ASIA = 10800;
        public static final int JAPAN = 9000;
        public static final int NORTH_AMERICA = 10790;
        public static final int SOUTH_ASIA_PACIFIC = 10800;
        public static final int SOUTH_CENTRAL_AMERICA = 10790;
        public static final int SOUTH_KOREA = 10800;

        public FM_HighestFrequencyByCountry() {
        }
    }

    public class FM_LowestFrequencyByCountry {
        public static final int AFRICA_MIDDLE_EAST = 8750;
        public static final int AUSTRALIA = 8750;
        public static final int EUROPE_NORTH_ASIA = 8750;
        public static final int JAPAN = 7600;
        public static final int NORTH_AMERICA = 8770;
        public static final int SOUTH_ASIA_PACIFIC = 8750;
        public static final int SOUTH_CENTRAL_AMERICA = 8770;
        public static final int SOUTH_KOREA = 8750;

        public FM_LowestFrequencyByCountry() {
        }
    }

    public class IpcGroup {
        public static final int ASK_MSG = 2;
        public static final int ASK_RESPONSE_MSG = 130;
        public static final int CONTROL_MSG = 1;
        public static final int CTL_RESPONSE_MSG = 129;
        public static final int EVENT_MSG = 3;
        public static final int EVENT_RESPONSE_MSG = 131;
        public static final int RETURN_MSG = 129;
    }

    public class IpcSubGroup {
        public static final int ASK_DAB_FM_LINKING_STATUS = 326;
        public static final int ASK_DAB_RM_LINKING = 325;
        public static final int ASK_RADIO_ASK_EACH_PRESET_INFO = 544;
        public static final int ASK_RADIO_ASK_PRESET = 543;
        public static final int ASK_RADIO_AUDIO_LAST_MEMORY = 534;
        public static final int ASK_RADIO_AUDIO_MAIN = 272;
        public static final int ASK_RADIO_BOOT_INFO = 527;
        public static final int ASK_RADIO_BROADCASTING_INFO = 542;
        public static final int ASK_RADIO_BSM_PRESET_UPDATE = 33568;
        public static final int ASK_RADIO_DISPLAY = 33584;
        public static final int ASK_RADIO_PRESET_DELETE = 308;
        public static final int ASK_RADIO_PRESET_RECALL = 305;
        public static final int ASK_RADIO_PRESET_STORE = 306;
        public static final int ASK_RADIO_SEARCH_FINISH_EVENT = 33570;
        public static final int ASK_RADIO_STATION_SEARCH = 307;
        public static final int ASK_RADIO_TUNE = 304;
        public static final int ASK_RADIO_UPDATE_STATION_LIST_UPDATE = 33569;
        public static final int ASK_RDS_DIAG_INFO = 1360;
        public static final int ASK_RDS_INFO_CANCEL = 322;
        public static final int ASK_RDS_INFO_CHECK_ENABLE = 324;
        public static final int ASK_RDS_OPTION_GET = 549;
        public static final int ASK_RDS_OPTION_SET = 321;
        public static final int ASK_TMC_AUTO_SEEK_MODE = 336;
        public static final int ASK_TMC_MANUAL_FREQ_CHANGE = 340;
        public static final int ASK_TMC_OTHER_COUNTRY_SET = 343;
        public static final int ASK_TMC_PAY_SET = 342;
        public static final int CTRL_DAB_FM_LINGKING = 33093;
        public static final int CTRL_DAB_TO_FM_CO_CHANNEL_DETECT = 33594;
        public static final int CTRL_DAB_TO_FM_QUALITY = 33593;
        public static final int CTRL_RADIO_ASK_EACH_PRESET_INFO = 33312;
        public static final int CTRL_RADIO_ASK_PRESET = 33311;
        public static final int CTRL_RADIO_AUDIO_LAST_MEMORY = 33302;
        public static final int CTRL_RADIO_BOOT_INFO = 33296;
        public static final int CTRL_RADIO_BROADCASTING_INFO = 33310;
        public static final int CTRL_RADIO_BSM_PRESET_UPDATE = 33568;
        public static final int CTRL_RADIO_DISPLAY = 33584;
        public static final int CTRL_RADIO_NO_TP_STATION = 33595;
        public static final int CTRL_RADIO_PRESET_DELETE = 33076;
        public static final int CTRL_RADIO_PRESET_RECALL = 33073;
        public static final int CTRL_RADIO_PRESET_STORE = 33074;
        public static final int CTRL_RADIO_SEARCH_FINISH_EVENT = 33570;
        public static final int CTRL_RADIO_STATION_SEARCH = 33075;
        public static final int CTRL_RADIO_TUNE = 33072;
        public static final int CTRL_RADIO_UPDATE_STATION_LIST_UPDATE = 33569;
        public static final int CTRL_RADIO_VOLUME = 19;
        public static final int CTRL_RDS = 64;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_AF_TRACE_LOG = 34135;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_RADIO = 34130;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_RDS_AF_LOG = 34134;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_RES = 34136;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_SOUND_A = 34132;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_SOUND_B = 34133;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_TUNER_1 = 34129;
        public static final int CTRL_RDS_DIAGNOSTIC_INFO_TUNER_2 = 34131;
        public static final int CTRL_RDS_ETEXT_UPDATE_EVENT = 33591;
        public static final int CTRL_RDS_EXPANDED_DATA_UPDATE = 33588;
        public static final int CTRL_RDS_INFO_CANCEL = 33090;
        public static final int CTRL_RDS_INFO_FINISH_EVENT = 33586;
        public static final int CTRL_RDS_INFO_START_EVENT = 33585;
        public static final int CTRL_RDS_OPTIONS_SET = 33089;
        public static final int CTRL_RDS_OPTION_GET = 33317;
        public static final int CTRL_RDS_RTPLUS_UPDATE_EVENT = 33592;
        public static final int CTRL_RDS_TEXT_UPDATE_EVENT = 33590;
        public static final int CTRL_RDS_TP_LOSS_EVENT = 33589;
        public static final int CTRL_TMC_AUTO_SEEK_MODE = 33104;
        public static final int CTRL_TMC_INFO_DECODE_COMPLETE_EVENT = 33601;
        public static final int CTRL_TMC_INFO_UPDATE_EVENT = 33600;
        public static final int CTRL_TMC_MANUAL_FREQ_CHANGE = 33108;
        public static final int CTRL_TMC_OTHER_COUNTRY_SET = 33111;
        public static final int CTRL_TMC_PAY_SET = 33110;
        public static final int RDS_AF_LIST = 70;
        public static final int RDS_AF_QUALITY = 72;
        public static final int RDS_BASE_INFO = 65;
        public static final int RDS_DISTANCE = 78;
        public static final int RDS_EON = 68;
        public static final int RDS_ERROR_RATE = 76;
        public static final int RDS_NEWS_ALARM = 77;
        public static final int RDS_PHASE_DIVERSITY_QUALITY = 73;
        public static final int RDS_PSN_DISPLAY = 71;
        public static final int RDS_PSN_UPDATE = 66;
        public static final int RDS_RT = 67;
        public static final int RDS_SELECT_TABLE = 74;
        public static final int RDS_STATION_LIST = 75;
        public static final int RDS_TA = 69;

        public IpcSubGroup() {
        }
    }
}
