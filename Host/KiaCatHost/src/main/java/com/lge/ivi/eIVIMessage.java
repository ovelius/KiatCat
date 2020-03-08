package com.lge.ivi;

import com.lge.ivi.message.*;
import com.lge.ivi.message.CanHuCluTpRx.CanTpId;
import com.lge.ivi.radio.RadioIpc.IpcSubGroup;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.lge.ivi.upgrade.IviUpgrade;

public enum eIVIMessage {
    ASK_POWER_MODE_REQUEST(580, "ASK_POWER_MODE_REQUEST", AskPowerModeRequest.class, eMessageType.MICOM),
    TMU_ASK_REMOTE_SERVICE_DATA(1832, "TMU_ASK_REMOTE_SERVICE_DATA", TmuAskRemoteServiceData.class, eMessageType.MICOM),
    TMU_ASK_BCM_ARM_STATUS_RESPONSE(34603, "TMU_ASK_BCM_ARM_STATUS_RESPONSE", TmuAskBcmArmStatusResponse.class, eMessageType.MICOM),
    TMU_EVENT_C_CAN_DATA_BMS8(35008, "TMU_EVENT_C_CAN_DATA_BMS8", TmuEventCCanDataBMS8.class, eMessageType.CAN),
    ASK_POWER_MODE_RESPONSE(33348, "ASK_POWER_MODE_RESPONSE", AskPowerModeResponse.class, eMessageType.MICOM),
    TMU_ASK_CAN_SLEEP_STATUS(1834, "TMU_ASK_CAN_SLEEP_STATUS", TmuAskCanSleepStatus.class, eMessageType.MICOM),
    TMU_CTRL_SLEEP_TIMER_RESET(1818, "TMU_CTRL_SLEEP_TIMER_RESET", TmuCtrlSleepTimerReset.class, eMessageType.MICOM),
    TMU_CTRL_ACTIVE_CAR_STATUS(1819, "TMU_CTRL_ACTIVE_CAR_STATUS", TmuCtrlActiveCarStatus.class, eMessageType.MICOM),
    TMU_CTRL_ACTIVE_CAR_STATUS_RESPONSE(34587, "TMU_CTRL_ACTIVE_CAR_STATUS_RESPONSE", TmuCtrlActiveCarStatusResponse.class, eMessageType.MICOM),
    TMU_ASK_BCM_ARM_STATUS(1835, "TMU_ASK_BCM_ARM_STATUS", TmuAskBcmArmStatus.class, eMessageType.MICOM),
    TMU_CTRL_REMOTE_SERVICE(1816, "TMU_CTRL_REMOTE_SERVICE", TmuCtrlRemoteService.class, eMessageType.MICOM),
    TMU_CTRL_SERVICE(1810, "TMU_CTRL_SERVICE", TmuCtrlService.class, eMessageType.MICOM),
    GW_EV_P_05(33865, "GW_EV_P_05", GwEvP05.class, eMessageType.CAN),
    GW_EV_P_07(33868, "GW_EV_P_07", GwEvP07.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS20(34821, "TMU_EVENT_C_CAN_DATA_BMS20", TmuEventCCanDataBMS20.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_CAR_IF(34620, "TMU_EVENT_B_CAN_CAR_IF", TmuEventBCanCarIf.class, eMessageType.MICOM),
    EVENT_CPU_BOOT_TIMER(33653, "EVENT_CPU_BOOT_TIMER", EventCpuBootTimer.class, eMessageType.MICOM),
    TMU_EVENT_CAN_SLEEP_STATUS(34628, "TMU_EVENT_CAN_SLEEP_STATUS", TmuEventCanSleepStatus.class, eMessageType.MICOM),
    TMU_CTRL_C_CAN_DATA_TMU11(2209, "TMU_CTRL_C_CAN_DATA_TMU11", TmuCtrlCCanDataTMU11.class, eMessageType.CAN),
    ETC_WATCHDOG_SET_RESPONSE(33153, "ETC_WATCHDOG_SET_RESPONE", EtcWatchdogSetResponse.class, eMessageType.MICOM),
    TMU_ASK_CAN_SLEEP_STATUS_RESPONSE(34602, "TMU_ASK_CAN_SLEEP_STATUS_RESPONSE", TmuAskCanSleepStatusResponse.class, eMessageType.MICOM),
    TMU_EVENT_B_CAN_STATUS(34626, "TMU_EVENT_B_CAN_STATUS", TmuEventBCanStatus.class, eMessageType.MICOM),
    PERIODIC_VEHICLE_SPEED(34321, "PERIODIC_VEHICLE_SPEED", PeriodicVehicleSpeed.class, eMessageType.MICOM),
    TMU_EVENT_C_CAN_DATA_BMS9(35009, "TMU_EVENT_C_CAN_DATA_BMS9", TmuEventCCanDataBMS9.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS21(34822, "TMU_EVENT_C_CAN_DATA_BMS21", TmuEventCCanDataBMS21.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS5(34820, "TMU_EVENT_C_CAN_DATA_BMS5", TmuEventCCanDataBMS5.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS22(34863, "TMU_EVENT_C_CAN_DATA_BMS22", TmuEventCCanDataBMS22.class, eMessageType.CAN),
    CAN_CLU_PE_00(34012, "CAN_CLU_PE_00", CanCluPe00.class, eMessageType.CAN),
    TMU_CTRL_C_CAN_DATA_TMU1(2214, "TMU_CTRL_C_CAN_DATA_TMU1", TmuCtrlCCanDataTMU1.class, eMessageType.CAN),
    TMU_CTRL_OBC_WAKE_UP(1824, "TMU_CTRL_OBC_WAKE_UP", TmuCtrlObcWakeUp.class, eMessageType.MICOM),
    TMU_CTRL_TELE_APP_BOOT_COMPLETE(1814, "TMU_CTRL_TELE_APP_BOOT_COMPLETE", TmuCtrlTeleAppBootComplete.class, eMessageType.MICOM),
    TMU_ASK_REMOTE_EV_PHEV_CAN_DATA(34608, "TMU_ASK_REMOTE_EV_PHEV_CAN_DATA", TmuAskRemoteEvPhevCanData.class, eMessageType.MICOM),
    TMU_ASK_B_CAN_STATUS_RESPONSE(34601, "TMU_ASK_B_CAN_STATUS_RESPONSE", TmuAskBCanStatusResponse.class, eMessageType.MICOM),
    ASK_EV_CAN_DATA(561, "ASK_EV_CAN_DATA", AskEvCanData.class, eMessageType.CAN),

    AUDIO_MAIN_CH_CHANGE(IpcSubGroup.ASK_RADIO_AUDIO_MAIN, "AUDIO_MAIN_CH_CHANGE", AudioMainChChange.class, eMessageType.MICOM),
    AUDIO_SUB_CH_CONTROL(273, "AUDIO_SUB_CH_CONTROL", AudioSubChControl.class, eMessageType.MICOM),
    AUDIO_CH_VOLUME_CTRL(274, "AUDIO_CH_VOLUME_CTRL", AudioChVolumeCtrl.class, eMessageType.MICOM),
    AUDIO_SETUP_CTRL(275, "AUDIO_SETUP_CTRL", AudioSetupCtrl.class, eMessageType.MICOM),
    AUDIO_BEEP_PLAY(276, "AUDIO_BEEP_PLAY", AudioBeepPlay.class, eMessageType.MICOM),
    DSP_MUTE(277, "DSP_MUTE", DspMute.class, eMessageType.MICOM),
    AUDIO_AMP_MUTE(278, "AUDIO_AMP_MUTE", AudioAmpMute.class, eMessageType.MICOM),
    AUDIO_REMOTE_KEY_MUTE(279, "AUDIO_REMOTE_KEY_MUTE", AudioRemoteKeyMute.class, eMessageType.MICOM),
    AUDIO_SOUND_SETUP_RESET(288, "AUDIO_SOUND_SETUP_RESET", AudioSoundSetupReset.class, eMessageType.MICOM),
    MAIN_IMAGE_UPGRADE(296, "MAIN_IMAGE_UPGRADE", MainImageUpgrade.class, eMessageType.MICOM),
    RADIO_FREQ_CHANGE(304, "RADIO_FREQ_CHANGE", RadioFreqChange.class, eMessageType.MICOM),
    RADIO_PRESET_RECALL(IpcSubGroup.ASK_RADIO_PRESET_RECALL, "RADIO_PRESET_RECALL", RadioPresetRecall.class, eMessageType.MICOM),
    RADIO_PRESET_STORE(IpcSubGroup.ASK_RADIO_PRESET_STORE, "RADIO_PRESET_STORE", RadioPresetStore.class, eMessageType.MICOM),
    RADIO_STATION_SEARCH(IpcSubGroup.ASK_RADIO_STATION_SEARCH, "RADIO_STATION_SEARCH", RadioStationSearch.class, eMessageType.MICOM),
    RADIO_PRESET_DELETE(308, "RADIO_PRESET_DELETE", RadioPresetDelete.class, eMessageType.MICOM),
    FM_LINKING(IpcSubGroup.ASK_DAB_RM_LINKING, "FM_LINKING", FmLinking.class, eMessageType.MICOM),
    DAB_FM_LINKING_STATUS(IpcSubGroup.ASK_DAB_FM_LINKING_STATUS, "DAB_FM_LINKING_STATUS", DabFmLinkingStatus.class, eMessageType.MICOM),
    TMC_AUTO_SEEK_MODE(IpcSubGroup.ASK_TMC_AUTO_SEEK_MODE, "TMC_AUTO_SEEK_MODE", TmcAutoSeekMode.class, eMessageType.MICOM),
    TMC_MANUAL_FREQ_CHANGE(IpcSubGroup.ASK_TMC_MANUAL_FREQ_CHANGE, "TMC_MANUAL_FREQ_CHANGE", TmcManualFreqChange.class, eMessageType.MICOM),
    TMC_PAY_SET(IpcSubGroup.ASK_TMC_PAY_SET, "TMC_PAY_SET", TmcPaySet.class, eMessageType.MICOM),
    TMC_OTHER_COUNTRY_SET(IpcSubGroup.ASK_TMC_OTHER_COUNTRY_SET, "TMC_OTHER_COUNTRY_SET", TmcOtherCountrySet.class, eMessageType.MICOM),
    ETC_POWER_CONTROL(368, "ETC_POWER_CONTROL", EtcPowerControl.class, eMessageType.MICOM),
    ETC_BACK_LIGHT_CONTROL(369, "ETC_BACK_LIGHT_CONTROL", EtcBackLightControl.class, eMessageType.MICOM),
    ETC_LCD_SET_CHANGE(370, "ETC_LCD_SET_CHANGE", EtcLcdSetChange.class, eMessageType.MICOM),
    ETC_FAN_CONTROL(371, "ETC_FAN_CONTROL", EtcFanControl.class, eMessageType.MICOM),
    ETC_REAR_CAM_DETECT(372, "ETC_REAR_CAM_DETECT", EtcRearCamDetect.class, eMessageType.MICOM),
    ETC_CD_RESET(373, "ETC_CD_RESET", EtcCdReset.class, eMessageType.MICOM),
    ETC_PHONE_MIC_CONTROL(374, "ETC_PHONE_MIC_CONTROL", EtcPhoneMicControl.class, eMessageType.MICOM),
    ETC_RTC_SET(375, "ETC_RTC_SET", EtcRtcSet.class, eMessageType.MICOM),
    ETC_NOTIFY_GUI_MODE(376, "ETC_NOTIFY_GUI_MODE", EtcNotifyGuiMode.class, eMessageType.MICOM),
    ETC_HW_RESET(378, "ETC_HW_RESET", EtcHwReset.class, eMessageType.MICOM),
    ETC_MODULE_BOOT_COMPLETE(379, "ETC_MODULE_BOOT_COMPLETE", EtcModuleBootComplete.class, eMessageType.MICOM),
    ETC_CAMERA_POWER_CONTROL(380, "ETC_CAMERA_POWER_CONTROL", EtcCameraPowerControl.class, eMessageType.MICOM),
    ETC_FACTORY_SETTING(381, "ETC_FACTORY_SETTING", EtcFactorySetting.class, eMessageType.MICOM),
    ETC_CD_INDICATOR(383, "ETC_CD_INDICATOR", EtcCdIndicator.class, eMessageType.MICOM),
    ETC_WATCHDOG_SET(385, "ETC_WATCHDOG_SET", EtcWatchdogSet.class, eMessageType.MICOM),
    ETC_TUNING_MODE_SET(386, "ETC_TUNING_MODE_SET", EtcTuningModeSet.class, eMessageType.MICOM),
    ETC_TEMPERATURE_UNIT_SET(387, "ETC_TEMPERATURE_UNIT_SET", EtcTemperatureUnitSet.class, eMessageType.MICOM),
    ETC_RRC_DISABLE_CONTROL(388, "ETC_RRC_DISABLE_CONTROL", EtcRrcDisableControl.class, eMessageType.MICOM),
    ETC_SLEEP_CONFIRM(409, "ETC_SLEEP_CONFIRM", EtcSleepConfirm.class, eMessageType.MICOM),
    CTRL_DTC_SETTING(416, "CTRL_DTC_SETTING", CtrlDtcSetting.class, eMessageType.MICOM),
    CTRL_DTC_ACK_FROM_MAIN(417, "CTRL_DTC_ACK_FROM_MAIN", CtrlDtcAckFromMain.class, eMessageType.MICOM),
    ETC_EEPROM_WRITE(496, "ETC_EEPROM_WRITE", EtcEepromWrite.class, eMessageType.MICOM),
    ASK_DTC_READ_REQUEST(547, "ASK_DTC_READ_REQUEST", AskDtcReadRequest.class, eMessageType.MICOM),
    ASK_DTC_CLEAR_REQUEST(548, "ASK_DTC_CLEAR_REQUEST", AskDtcClearRequest.class, eMessageType.MICOM),
    WATCHDOG_INFO(551, "WATCHDOG_INFO", WatchdogInfo.class, eMessageType.MICOM),
    AUDIO_INFO(576, "AUDIO_INFO", AudioInfo.class, eMessageType.MICOM),
    AUDIO_MUTE_INFO(577, "AUDIO_MUTE_INFO", AudioMuteInfo.class, eMessageType.MICOM),
    MKBD_MON_VERSION(1024, "MKBD_MON_VERSION", MkbdMonVersion.class, eMessageType.MICOM),
    HU_NAVI_STD_META_E(1040, "HU_NAVI_STD_META_E", HuNaviStdMetaE.class, eMessageType.CAN),
    HU_NAVI_STD_POS_P(1041, "HU_NAVI_STD_POS_P", HuNaviStdPosP.class, eMessageType.CAN),
    HU_NAVI_STD_PROLONG_E(1042, "HU_NAVI_STD_PROLONG_E", HuNaviStdProlongE.class, eMessageType.CAN),
    HU_NAVI_STD_PROSHORT_E(1043, "HU_NAVI_STD_PROSHORT_E", HuNaviStdProshortE.class, eMessageType.CAN),
    HU_NAVI_STD_SEG_E(1044, "HU_NAVI_STD_SEG_E", HuNaviStdSegE.class, eMessageType.CAN),
    HU_NAVI_STD_STUB_E(1045, "HU_NAVI_STD_STUB_E", HuNaviStdStubE.class, eMessageType.CAN),
    HU_NAVI_P_00(1046, "HU_NAVI_P_00", HuNaviP00.class, eMessageType.CAN),
    HU_GW_E_00(1097, "HU_GW_E_00", HuGwE00.class, eMessageType.CAN),
    HU_NAVI_P_01(1047, "HU_NAVI_P_01", HuNaviP01.class, eMessageType.CAN),
    HU_NAVI_P_02(1048, "HU_NAVI_P_02", HuNaviP02.class, eMessageType.CAN),
    HU_NAVI_P_03(1049, "HU_NAVI_P_03", HuNaviP03.class, eMessageType.CAN),
    HU_NAVI_P_04(1050, "HU_NAVI_P_04", HuNaviP04.class, eMessageType.CAN),
    HU_NAVI_P_05(1051, "HU_NAVI_P_05", HuNaviP05.class, eMessageType.CAN),
    CAN_HU_SCC_01(1052, "CAN_HU_SCC_01", CanHuScc01.class, eMessageType.CAN),
    HU_CLOCK_PE_01(1072, "HU_CLOCK_PE_01", HuClockPe01.class, eMessageType.CAN),
    HU_CLOCK_PE_02(1073, "HU_CLOCK_PE_02", HuClockPe02.class, eMessageType.CAN),
    HU_GW_P_01(1088, "HU_GW_P_01", HuGwP01.class, eMessageType.CAN),
    HU_GW_P_02(1089, "HU_GW_P_02", HuGwP02.class, eMessageType.CAN),
    HU_GW_P_05(1090, "HU_GW_P_05", HuGwP05.class, eMessageType.CAN),
    HU_GW_P_00(1091, "HU_GW_P_00", HuGwP00.class, eMessageType.CAN),
    HU_DATC_PE_00(1184, "HU_DATC_PE_00", HuDatcPe00.class, eMessageType.CAN),
    HU_AVM_E_00(1200, "HU_AVM_E_00", HuAvmE00.class, eMessageType.CAN),
    HU_AVM_E_01(1201, "HU_AVM_E_01", HuAvmE01.class, eMessageType.CAN),
    HU_AVM_PE_00(1202, "HU_AVM_PE_00", HuAvmPe00.class, eMessageType.CAN),
	HU_EV_PE_00(1105, "HU_EV_PE_00", HuEvPe00.class, eMessageType.CAN),
    HU_AVM_PE_01(1203, "HU_AVM_PE_01", HuAvmPe01.class, eMessageType.CAN),
    CAN_CLU_P_00_EVT(1232, "CAN_CLU_P_00_EVT", CanCluP00Evt.class, eMessageType.CAN),
    CAN_CLU_PE_02_EVT(1233, "CAN_CLU_PE_02_EVT", CanCluPe02Evt.class, eMessageType.CAN),
    CAN_CLU_PE_01_EVT(1234, "CAN_CLU_PE_01_EVT", CanCluPe01Evt.class, eMessageType.CAN),
    CAN_CLU_PE_05_EVT(1235, "CAN_CLU_PE_05_EVT", CanCluPe05Evt.class, eMessageType.CAN),
    CAN_CLU_PE_11_EVT(1236, "CAN_CLU_PE_11_EVT", CanCluPe11Evt.class, eMessageType.CAN),
    CAN_CLU_PE_03_EVT(1237, "CAN_CLU_PE_03_EVT", CanCluPe03Evt.class, eMessageType.CAN),
    CAN_CLU_PE_06_EVT(1238, "CAN_CLU_PE_06_EVT", CanCluPe06Evt.class, eMessageType.CAN),
    CAN_CLU_PE_07_EVT(1242, "CAN_CLU_PE_07_EVT", CanCluPe07Evt.class, eMessageType.CAN),
    CAN_CLU_NAVI_E_00_EVT(1243, "CAN_CLU_NAVI_E_00_EVT", CanCluNaviE00Evt.class, eMessageType.CAN),
    CAN_HU_CLU_TP_RX(1248, "CAN_HU_CLU_TP_RX", CanHuCluTpRx.class, eMessageType.CAN),

    HU_EV_P_00(1106, "HU_EV_P_00", HuEvP00.class, eMessageType.CAN),
    HU_EV_P_01(1107, "HU_EV_P_01", HuEvP01.class, eMessageType.CAN),
    HU_EV_P_02(1108, "HU_EV_P_02", HuEvP02.class, eMessageType.CAN),
    /*
    MICOM_UPGRADE_START_REQUEST(HvacManager.HVAC_PE05_SmartVentOnOffStatus, "MICOM_UPGRADE_START_REQUEST", MicomUpgradeStartRequest.class, eMessageType.MICOM),
    MSG_SELF_EPV_REQUEST(HvacManager.HVAC_PE05_AdsOnOffStatus, "MSG_SELF_EPV_REQUEST", MsgSelfEpvRequest.class, eMessageType.MICOM),
    MSG_SELF_ERASE_REQUEST(HvacManager.HVAC_PE05_AcDispOsd, "MSG_SELF_ERASE_REQUEST", MsgSelfEraseRequest.class, eMessageType.MICOM),
    MSG_SELF_PROGRAM_REQUEST(HvacManager.HVAC_PE05_PsModeDispOsd, "MSG_SELF_PROGRAM_REQUEST", MsgSelfProgramRequest.class, eMessageType.MICOM),
    MSG_SELF_PROGEND_REQUEST(HvacManager.HVAC_PE05_ModeDispOsd, "MSG_SELF_PROGEND_REQUEST", MsgSelfProgendRequest.class, eMessageType.MICOM),
    MSG_SELF_RESET_REQUEST(HvacManager.HVAC_PE05_MAX, "MSG_SELF_RESET_REQUEST", MsgSelfResetRequest.class, eMessageType.MICOM),
    */

    MASS_PRODUCTION_TEST_ON_REQUEST(1344, "MASS_PRODUCTION_TEST_ON_REQUEST", MassProductionTestOnRequest.class, eMessageType.MICOM),
    MP_AUTO_TEST_REQUEST(1345, "MP_AUTO_TEST_REQUEST", MpAutoTestRequest.class, eMessageType.MICOM),
    SUB_TUNER_FREQ_SET(1346, "SUB_TUNER_FREQ_SET", SubTunerFreqSet.class, eMessageType.MICOM),
    FM_QUALITY_WEIGHT_SET(1347, "FM_QUALITY_WEIGHT_SET", FmQualityWeightSet.class, eMessageType.MICOM),
    RADIO_ANTENNA_SET(1348, "RADIO_ANTENNA_SET", RadioAntennaSet.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_REQUEST(IpcSubGroup.ASK_RDS_DIAG_INFO, "DIAGNOSTIC_INFO_REQUEST", DiagnosticInfoRequest.class, eMessageType.MICOM),
    SOUND_FUNCTION_CTRL(1376, "SOUND_FUNCTION_CTRL", SoundFunctionCtrl.class, eMessageType.MICOM),
    SOUND_BEEP_OFFSET(1377, "SOUND_BEEP_OFFSET", SoundBeepOffset.class, eMessageType.MICOM),
    SOUND_SOURCE_SCALE_CTRL(1378, "SOUND_SOURCE_SCALE_CTRL", SoundSourceScaleCtrl.class, eMessageType.MICOM),
    SOUND_SOURCE_CTRL(1379, "SOUND_SOURCE_CTRL", SoundSourceCtrl.class, eMessageType.MICOM),
    BUYER_OPTION_SET(1393, "BUYER_OPTION_SET", BuyerOptionSet.class, eMessageType.MICOM),
    DSP_TEST_MODE_SELECT(1394, "DSP_TEST_MODE_SELECT", DspTestModeSelect.class, eMessageType.MICOM),
    MTC_INFO_SET_REQUEST(1395, "MTC_INFO_SET_REQUEST", MtcInfoSetRequest.class, eMessageType.MICOM),
    ENG_WATCHDOG_SET(1396, "ENG_WATCHDOG_SET", EngWatchdogSet.class, eMessageType.MICOM),
    MAIN_IMAGE_UPGRADE_RESPONSE(33064, "MAIN_IMAGE_UPGRADE_RESPONSE", MainImageUpgradeResponse.class, eMessageType.MICOM),
    ASK_BACK_LIGHT_VALUE(33138, "ASK_BACK_LIGHT_VALUE", AskBackLightValue.class, eMessageType.MICOM),
    ASK_BOOT_INFO_1(33295, "ASK_BOOT_INFO_1", AskBootInfo1.class, eMessageType.MICOM),
    ASK_BOOT_INFO_2(IpcSubGroup.CTRL_RADIO_BOOT_INFO, "ASK_BOOT_INFO_2", AskBootInfo2.class, eMessageType.MICOM),
    ASK_BOOTING_TYPE(33297, "ASK_BOOTING_TYPE", AskBootingType.class, eMessageType.MICOM),
    ASK_GUI_MODE(33298, "ASK_GUI_MODE", AskGuiMode.class, eMessageType.MICOM),
    ASK_REBOOT_COUNTER(33299, "ASK_REBOOT_COUNTER", AskRebootCounter.class, eMessageType.MICOM),
    ASK_MP_TEST_INFO(33300, "ASK_MP_TEST_INFO", AskMpTestInfo.class, eMessageType.MICOM),
    ASK_CAR_IF(33301, "ASK_CAR_IF", AskCarIf.class, eMessageType.MICOM),
    ASK_AUDIO_LAST_MEMORY(IpcSubGroup.CTRL_RADIO_AUDIO_LAST_MEMORY, "ASK_AUDIO_LAST_MEMORY", AskAudioLastMemory.class, eMessageType.MICOM),
    ASK_MICOM_VERSION(33303, "ASK_MICOM_VERSION", AskMicomVersion.class, eMessageType.MICOM),
    ASK_DSP_VERSION(33304, "ASK_DSP_VERSION", AskDspVersion.class, eMessageType.MICOM),
    ASK_EXTERNAL_AMP_VERSION(33305, "ASK_EXTERNAL_AMP_VERSION", AskExternalAmpVersion.class, eMessageType.MICOM),
    ASK_VOLUME(33306, "ASK_VOLUME", AskVolume.class, eMessageType.MICOM),
    ASK_SOUND_SETUP_INFO(33307, "ASK_SOUND_SETUP_INFO", AskSoundSetupInfo.class, eMessageType.MICOM),
    ASK_RTC_INFO(33308, "ASK_RTC_INFO", AskRtcInfo.class, eMessageType.MICOM),
    BROADCASTING_INFO(IpcSubGroup.CTRL_RADIO_BROADCASTING_INFO, "BROADCASTING_INFO", BroadcastingInfo.class, eMessageType.MICOM),
    ASK_PRESET(IpcSubGroup.CTRL_RADIO_ASK_PRESET, "ASK_PRESET", AskPreset.class, eMessageType.MICOM),
    ASK_RADIO_EACH_PRESET_INFO(IpcSubGroup.CTRL_RADIO_ASK_EACH_PRESET_INFO, "ASK_RADIO_EACH_PRESET_INFO", AskRadioEachPresetInfo.class, eMessageType.MICOM),
    ASK_CPU_DATA(33313, "ASK_CPU_DATA", AskCpuData.class, eMessageType.MICOM),
    ASK_CAN_DATA(33314, "ASK_CAN_DATA", AskCanData.class, eMessageType.MICOM),
    ASK_DTC_READ_RESPONSE(33315, "ASK_DTC_READ_RESPONSE", AskDtcReadResponse.class, eMessageType.MICOM),
    ASK_DTC_CLEAR_RESPONSE(33316, "ASK_DTC_CLEAR_RESPONSE", AskDtcClearResponse.class, eMessageType.MICOM),
    ASK_RDS_OPTION(IpcSubGroup.CTRL_RDS_OPTION_GET, "ASK_RDS_OPTION", AskRdsOption.class, eMessageType.MICOM),
    ASK_MTC_INFO(33318, "ASK_MTC_INFO", AskMtcInfo.class, eMessageType.MICOM),
    ASK_WATCHDOG_INFO(33319, "ASK_WATCHDOG_INFO", AskWatchdogInfo.class, eMessageType.MICOM),
    ASK_ENGINEERING_MODE_INFO(33328, "ASK_ENGINEERING_MODE_INFO", AskEngineeringModeInfo.class, eMessageType.MICOM),
    ASK_AUDIO_BEEP_OFFSET(33329, "ASK_AUDIO_BEEP_OFFSET", AskAudioBeepOffset.class, eMessageType.MICOM),
    ASK_AUDIO_SOURCE_SCALE_INFO(33330, "ASK_AUDIO_SOURCE_SCALE_INFO", AskAudioSourceScaleInfo.class, eMessageType.MICOM),
    ASK_AUDIO_BEEP_INFO(33331, "ASK_AUDIO_BEEP_INFO", AskAudioBeepInfo.class, eMessageType.MICOM),
    ASK_CAN_DB_VERSION(33332, "ASK_CAN_DB_VERSION", AskCanDbVersion.class, eMessageType.MICOM),
    ASK_AUDIO_INFO(33344, "ASK_AUDIO_INFO", AskAudioInfo.class, eMessageType.MICOM),
    ASK_AUDIO_MUTE_INFO(33345, "ASK_AUDIO_MUTE_INFO", AskAudioMuteInfo.class, eMessageType.MICOM),
    AUDIO_VOLUME_UPDATE_EVENT(33552, "AUDIO_VOLUME_UPDATE_EVENT", AudioVolumeUpdateEvent.class, eMessageType.MICOM),
    RADIO_BSM_PRESET_UPDATE(33568, "RADIO_BSM_PRESET_UPDATE", RadioBsmPresetUpdate.class, eMessageType.MICOM),
    RADIO_UPDATE_STATION_LIST_UPDATE(33569, "RADIO_UPDATE_STATION_LIST_UPDATE", RadioUpdateStationListUpdate.class, eMessageType.MICOM),
    RADIO_SEARCH_FINISH_EVENT(33570, "RADIO_SEARCH_FINISH_EVENT", RadioSearchFinishEvent.class, eMessageType.MICOM),
    DAB_TO_FM_QUALITY(IpcSubGroup.CTRL_DAB_TO_FM_QUALITY, "DAB_TO_FM_QUALITY", DabToFmQuality.class, eMessageType.MICOM),
    DAB_TO_FM_CO_CHANNEL_DETECT(IpcSubGroup.CTRL_DAB_TO_FM_CO_CHANNEL_DETECT, "DAB_TO_FM_CO_CHANNEL_DETECT", DabToFmCoChannelDetect.class, eMessageType.MICOM),
    TMC_INFO_UPDATE_EVENT(IpcSubGroup.CTRL_TMC_INFO_UPDATE_EVENT, "TMC_INFO_UPDATE_EVENT", TmcInfoUpdateEvent.class, eMessageType.MICOM),
    TMC_INFO_DECODE_COMPLETE_EVENT(IpcSubGroup.CTRL_TMC_INFO_DECODE_COMPLETE_EVENT, "TMC_INFO_DECODE_COMPLETE_EVENT", TmcInfoDecodeCompleteEvent.class, eMessageType.MICOM),
    MICOM_KEY_EVENT(33616, "MICOM_KEY_EVENT", MicomKeyEvent.class, eMessageType.MICOM),
    ETC_SW_REMOTE_KEY_EVENT(33617, "ETC_SW_REMOTE_KEY_EVENT", EtcSwRemoteKeyEvent.class, eMessageType.MICOM),
    ETC_ACC_SIGNAL_EVENT(33618, "ETC_ACC_SIGNAL_EVENT", EtcAccSignalEvent.class, eMessageType.MICOM),
    ETC_STATUS_CHANGE_EVENT(33619, "ETC_STATUS_CHANGE_EVENT", EtcStatusChangeEvent.class, eMessageType.MICOM),
    POP_UP_EVENT(33625, "POP_UP_EVENT", PopUpEvent.class, eMessageType.MICOM),
    ETC_SLEEP_REQUEST(33689, "ETC_SLEEP_REQUEST", EtcSleepRequest.class, eMessageType.MICOM),
    ASK_MKBD_MON_VERSION(33792, "ASK_MKBD_MON_VERSION", AskMkbdMonVersion.class, eMessageType.MICOM),
    CAN_SCC_SYNC_TIMER(33823, "CAN_SCC_SYNC_TIMER", CanSccSyncTimer.class, eMessageType.CAN),
    CAN_MKBD_HU_E_01(33824, "CAN_MKBD_HU_E_01", CanMkbdHuE01.class, eMessageType.CAN),
    CAN_MKBD_HU_E_02(33825, "CAN_MKBD_HU_E_02", CanMkbdHuE02.class, eMessageType.CAN),
    CLOCK_E_01(33840, "CLOCK_E_01", ClockE01.class, eMessageType.CAN),
    CLOCK_p_01(33841, "CLOCK_p_01", ClockP01.class, eMessageType.CAN),
    CLOCK_E_SYS(33842, "CLOCK_E_SYS", ClockESys.class, eMessageType.CAN),
    GW_HEV_PE_01(33856, "GW_HEV_PE_01", GwHevPe01.class, eMessageType.CAN),
    GW_HEV_PE_03(33857, "GW_HEV_PE_03", GwHevPe03.class, eMessageType.CAN),
    GW_PHEV_P_01(33858, "GW_PHEV_P_01", GwPhevP01.class, eMessageType.CAN),
    CAN_GW_EV_P_00(33859, "CAN_GW_EV_P_00", CanGwEvP00.class, eMessageType.CAN),
    CAN_GW_EV_P_01(33860, "CAN_GW_EV_P_01", CanGwEvP01.class, eMessageType.CAN),
    GW_PHEV_P_00(33863, "GW_PHEV_P_00", GwPhevP00.class, eMessageType.CAN),
    EVENT_EXT_CPU_DTC_REQ(33888, "EVENT_EXT_CPU_DTC_REQ", EventExtCpuDtcReq.class, eMessageType.MICOM),
    EVENT_EXT_CPU_DTC_FINISH(33889, "EVENT_EXT_CPU_DTC_FINISH", EventExtCpuDtcFinish.class, eMessageType.MICOM),
    DATC_PE_02(33952, "DATC_PE_02", DatcPe02.class, eMessageType.CAN),
    DATC_PE_03(33953, "DATC_PE_03", DatcPe03.class, eMessageType.CAN),
    DATC_PE_04(33954, "DATC_PE_04", DatcPe04.class, eMessageType.CAN),
    DATC_P_2(33955, "DATC_P_2", DatcP2.class, eMessageType.CAN),
    DATC_PE_05(33956, "DATC_PE_05", DatcPe05.class, eMessageType.CAN),
    DATC_P_C_01(33957, "DATC_P_C_01", DatcPC01.class, eMessageType.CAN),
    DATC_P_B_01(33958, "DATC_P_B_01", DatcPB01.class, eMessageType.CAN),
    GW_DATC_P_5(33959, "GW_DATC_P_5", GwDatcP5.class, eMessageType.CAN),
    CAN_CLU_P_01(34000, "CAN_CLU_P_01", CanCluP01.class, eMessageType.CAN),
    CAN_CLU_HU_E_SYS(34001, "CAN_CLU_HU_E_SYS", CanCluHuESys.class, eMessageType.CAN),
    CAN_CLU_HU_E_00(34002, "CAN_CLU_HU_E_00", CanCluHuE00.class, eMessageType.CAN),
    CAN_CLU_P_00(34003, "CAN_CLU_P_00", CanCluP00.class, eMessageType.CAN),
    CAN_CLU_PE_01(34005, "CAN_CLU_PE_01", CanCluPe01.class, eMessageType.CAN),
    CAN_CLU_P_05(34006, "CAN_CLU_P_05", CanCluP05.class, eMessageType.CAN),
    CAN_GW_CHASSIS_PE_1(34007, "CAN_GW_CHASSIS_PE_1", CanGwChassisPe1.class, eMessageType.CAN),
    CAN_GW_IPM_PE_1(34008, "CAN_GW_IPM_PE_1", CanGwIpmPe1.class, eMessageType.CAN),
    CAN_CLU_P_04(34009, "CAN_CLU_P_04", CanCluP04.class, eMessageType.CAN),
    CAN_CLU_PE_02(34010, "CAN_CLU_PE_02", CanCluPe02.class, eMessageType.CAN),
    CAN_CLU_PE_03(34011, "CAN_CLU_PE_03", CanCluPe03.class, eMessageType.CAN),
    AVM_PE_00(34016, "AVM_PE_00", AvmPe00.class, eMessageType.CAN),
    CAN_GW_DDM_PE_TX(34021, "CAN_GW_DDM_PE_TX", CanGwDdmPeTx.class, eMessageType.CAN),
    AVM_PE_01(34022, "AVM_PE_01", AvmPe01.class, eMessageType.CAN),
    MICOM_UPGRADE_START_RESPONSE(34064, "MICOM_UPGRADE_START_RESPONSE", MicomUpgradeStartResponse.class, eMessageType.MICOM),
    MSG_SELF_EPV_RESPONSE(34065, "MSG_SELF_EPV_RESPONSE", MsgSelfEpvResponse.class, eMessageType.MICOM),
    MSG_SELF_ERASE_RESPONSE(34066, "MSG_SELF_ERASE_RESPONSE", MsgSelfEraseResponse.class, eMessageType.MICOM),
    MSG_SELF_PROGRAM_RESPONSE(34067, "MSG_SELF_PROGRAM_RESPONSE", MsgSelfProgramResponse.class, eMessageType.MICOM),
    MSG_SELF_PROGEND_RESPONSE(34068, "MSG_SELF_PROGEND_RESPONSE", MsgSelfProgendResponse.class, eMessageType.MICOM),
    MSG_SELF_RESET_RESPONSE(34069, "MSG_SELF_RESET_RESPONSE", MsgSelfResetResponse.class, eMessageType.MICOM),
    MSG_EMERGENCY_GO(34070, "MSG_EMERGENCY_GO", MsgEmergencyGo.class, eMessageType.MICOM),
    MASS_PRODUCTION_TEST_ON_RESPONSE(34112, "MASS_PRODUCTION_TEST_ON_RESPONSE", MassProductionTestOnResponse.class, eMessageType.MICOM),
    MP_AUTO_TEST_RESPONSE(34113, "MP_AUTO_TEST_RESPONSE", MpAutoTestResponse.class, eMessageType.MICOM),
    FM_QUALITY_WEIGHT_SET_RESPONSE(34115, "FM_QUALITY_WEIGHT_SET_RESPONSE", FmQualityWeightSetResponse.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_DAB_ANT_STATUS(34121, "DIAGNOSTIC_INFO_RESPONSE_DAB_ANT_STATUS", DiagnosticInfoResponseDabAntStatus.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_AM(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_TUNER_1, "DIAGNOSTIC_INFO_RESPONSE_AM", DiagnosticInfoResponseAm.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_FM(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_RADIO, "DIAGNOSTIC_INFO_RESPONSE_FM", DiagnosticInfoResponseFm.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_TMC(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_TUNER_2, "DIAGNOSTIC_INFO_RESPONSE_TMC", DiagnosticInfoResponseTmc.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_SOUND_A(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_SOUND_A, "DIAGNOSTIC_INFO_RESPONSE_SOUND_A", DiagnosticInfoResponseSoundA.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_SOUND_B(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_SOUND_B, "DIAGNOSTIC_INFO_RESPONSE_SOUND_B", DiagnosticInfoResponseSoundB.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_RDS_AF_LOG(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_RDS_AF_LOG, "DIAGNOSTIC_INFO_RESPONSE_RDS_AF_LOG", DiagnosticInfoResponseRdsAfLog.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_AF_TRACE_LOG(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_AF_TRACE_LOG, "DIAGNOSTIC_INFO_RESPONSE_AF_TRACE_LOG", DiagnosticInfoResponseAfTraceLog.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_FM_NEW(IpcSubGroup.CTRL_RDS_DIAGNOSTIC_INFO_RES, "DIAGNOSTIC_INFO_RESPONSE_FM_NEW", DiagnosticInfoResponseFmNew.class, eMessageType.MICOM),
    DIAGNOSTIC_INFO_RESPONSE_TUNER_STATUS(34137, "DIAGNOSTIC_INFO_RESPONSE_TUNER_STATUS", DiagnosticInfoResponseTunerStatus.class, eMessageType.MICOM),
    TEST_MODE_CONTROL(34160, "TEST_MODE_CONTROL", TestModeControl.class, eMessageType.MICOM),
    MTC_INFO_SET_RESPONSE(34163, "MTC_INFO_SET_RESPONSE", MtcInfoSetResponse.class, eMessageType.MICOM),
    PERIODIC_AVN_STATUS(34320, "PERIODIC_AVN_STATUS", PeriodicAvnStatus.class, eMessageType.MICOM),
    ECALL_STATUS_EVENT(33634, "ECALL_STATUS_EVENT", eCallStatusEvent.class, eMessageType.MICOM),
    //HU_TMU_E_02(HvacManager.HVAC_PE04_DiagMode, "HU_TMU_E_02", HuTmuE02.class, eMessageType.CAN),
  //  HU_TMU_P_01(HvacManager.HVAC_PE04_AqsLevelOut, "HU_TMU_P_01", HuTmuP01.class, eMessageType.CAN),
   // HU_TMU_P_02(HvacManager.HVAC_PE04_MAX, "HU_TMU_P_02", HuTmuP02.class, eMessageType.CAN),
    TMC_COUNTRY_CODE_DECODE_STATUS(337, "TMC_COUNTRY_CODE_DECODE_STATUS", TmcCountryCodeDecodeStatus.class, eMessageType.MICOM),
    HU_NAVI_E_00(CanTpId.ID_DMB_CLU, "HU_NAVI_E_00", HuNaviE00.class, eMessageType.CAN),
    GW_WARNING_PE_02(34030, "GW_WARNING_PE_02", GwWarningPe02.class, eMessageType.CAN);
   // HU_TMU_PE_01(HvacManager.HVAC_PE04_SelfDiagDisp, "HU_TMU_PE_01", HuTmuPe01.class, eMessageType.CAN),
    

    /* renamed from: e */
    private static HashMap<Integer, eIVIMessage> message_id_to_message  = new HashMap<>();

    /* renamed from: a */
    int message_id;

    /* renamed from: b */
    String message_name;

    /* renamed from: c */
    Class clazz;

    /* renamed from: d */
    eMessageType messageType;

    public enum eMessageType {
        CAN("CAN", 1),
        MICOM("MICOM", 0),
        MPDT("MPDT", 2),
        TYPE_ERROR("TYPE_ERROR", 3);

        public final String str;
        public final int i;

        eMessageType(String str, int i) {
            this.str = str;
            this.i = i;
        }
    }

    private eIVIMessage(int message_id, String str, Class cls, eMessageType emessagetype) {
        this.message_id = message_id;
        this.message_name = str;
        this.clazz = cls;
        this.messageType = emessagetype;
    }

    public static int[] getCanIds() {
        eIVIMessage[] values;
        int i = 0;
        ArrayList arrayList = new ArrayList();
        for (eIVIMessage eivimessage : values()) {
            if (eivimessage.messageType == eMessageType.CAN) {
                arrayList.add(Integer.valueOf(eivimessage.message_id));
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        int[] iArr = new int[arrayList.size()];
        while (true) {
            int i2 = i;
            if (i2 >= iArr.length) {
                return iArr;
            }
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            i = i2 + 1;
        }
    }

    public static List<String> reflectFields(eIVIMessage msg) {
        ArrayList<String> fields = new ArrayList<>();
        Field[] allFields = msg.clazz.getDeclaredFields();
        for (Field f : allFields) {
            fields.add(f.getType() + " " + f.getName());
        }
        return fields;
    }

    public static List<String> reflectFieldNames(eIVIMessage msg) {
        ArrayList<String> fields = new ArrayList<>();
        Field[] allFields = msg.clazz.getDeclaredFields();
        for (Field f : allFields) {
            if (!java.lang.reflect.Modifier.isStatic(f.getModifiers())
               && f.getType().toString().equals("int")) {
                fields.add(f.getName());
            }
        }
        return fields;
    }

    public static List<String> reflectInnerClasses(eIVIMessage msg) {
        ArrayList<String> fields = new ArrayList<>();
        for (Class<?> c : msg.clazz.getClasses()) {
            if (c.getSimpleName().equals("CommandGroup") || c.getSimpleName().equals("CommandGroupEnum")) {
                continue;
            }
            fields.add("Class:" + c.getSimpleName());
            for (Field f : c.getDeclaredFields()) {
                try {
                    fields.add(f.getName() + "=" + f.get(null));
                } catch (Exception e) {

                }
            }
        }
        return fields;
    }

    public static IVIMessage createMessageWithData(eIVIMessage msg, HashMap<String, String> values) throws Exception {
        IVIMessage message = (IVIMessage)msg.clazz.getDeclaredConstructor().newInstance();
        Field[] allFields = msg.clazz.getDeclaredFields();
        for (Field f : allFields) {
            if (!java.lang.reflect.Modifier.isStatic(f.getModifiers())
                    && f.getType().toString().equals("int")) {
                if (values.containsKey(f.getName())) {
                    Integer val = Integer.valueOf(values.get(f.getName()));
                    f.setInt(message, val);
                } else {
                    System.err.println("No value for: " + f.getName());
                }
            }
        }
        return message;
    }

    public static Map<String, List<String>> reflectInnerClassesWithValues(eIVIMessage msg) {
        HashMap<String, List<String>> fields = new HashMap<>();
        for (Class<?> c : msg.clazz.getClasses()) {
            if (c.getSimpleName().equals("CommandGroup") || c.getSimpleName().equals("CommandGroupEnum")) {
                continue;
            }
            String name = c.getSimpleName().toLowerCase();
            fields.put(name, new ArrayList<>());
            for (Field f : c.getDeclaredFields()) {
                try {
                    fields.get(name).add(f.getName() + "=" + f.get(null));
                } catch (Exception e) {

                }
            }
        }
        return fields;
    }



    public static eIVIMessage getEClass(int i) {
        eIVIMessage eivimessage = (eIVIMessage) message_id_to_message.get(Integer.valueOf(i));
        if (eivimessage != null) {
            return eivimessage;
        }
        eIVIMessage[] values = values();
        int length = values.length;
        int i2 = 0;
        eIVIMessage eivimessage2 = eivimessage;
        while (i2 < length) {
            eIVIMessage eivimessage3 = values[i2];
            if (eivimessage3.message_id != i) {
                eivimessage3 = eivimessage2;
            }
            i2++;
            eivimessage2 = eivimessage3;
        }
        if (eivimessage2 != null) {
            message_id_to_message.put(Integer.valueOf(i), eivimessage2);
        }
        return eivimessage2;
    }

    public static String getName(int i) {
        eIVIMessage[] values;
        for (eIVIMessage eivimessage : values()) {
            if (eivimessage.message_id == i) {
                return eivimessage.message_name;
            }
        }
        return IviUpgrade.STR_BLANK;
    }

    public static eMessageType getType(int i) {
        eIVIMessage[] values;
        for (eIVIMessage eivimessage : values()) {
            if (eivimessage.message_id == i) {
                return eivimessage.messageType;
            }
        }
        return eMessageType.TYPE_ERROR;
    }

    public int getID() {
        return this.message_id;
    }

    public eMessageType getType() {
        return this.messageType;
    }
}
