package com.lge.ivi;

import com.lge.ivi.engineer.EngineerAMPMessage;
import com.lge.ivi.hvac.HvacManager;
import com.lge.ivi.message.AmpHuE01;
import com.lge.ivi.message.AmpHuP01;
import com.lge.ivi.message.AmpHuPe01;
import com.lge.ivi.message.AmpHuPe02;
import com.lge.ivi.message.AskAudioBeepInfo;
import com.lge.ivi.message.AskAudioBeepOffset;
import com.lge.ivi.message.AskAudioInfo;
import com.lge.ivi.message.AskAudioLastMemory;
import com.lge.ivi.message.AskAudioMuteInfo;
import com.lge.ivi.message.AskAudioSourceScaleInfo;
import com.lge.ivi.message.AskBackLightRheostatValue;
import com.lge.ivi.message.AskBackLightRheostatValueResponse;
import com.lge.ivi.message.AskBackLightValue;
import com.lge.ivi.message.AskBcCanDbVersionRequest;
import com.lge.ivi.message.AskBcCanDbVersionResponse;
import com.lge.ivi.message.AskBootInfo1;
import com.lge.ivi.message.AskBootInfo2;
import com.lge.ivi.message.AskBootingType;
import com.lge.ivi.message.AskCanData;
import com.lge.ivi.message.AskCanDbVersion;
import com.lge.ivi.message.AskCarIf;
import com.lge.ivi.message.AskCpuData;
import com.lge.ivi.message.AskDrivingRestrictionInfo;
import com.lge.ivi.message.AskDrivingrestrictionInfoResponse;
import com.lge.ivi.message.AskDrvTypeInfo;
import com.lge.ivi.message.AskDrvTypeInfoResponse;
import com.lge.ivi.message.AskDrvmodeCanData;
import com.lge.ivi.message.AskDspVersion;
import com.lge.ivi.message.AskDtcClearRequest;
import com.lge.ivi.message.AskDtcClearResponse;
import com.lge.ivi.message.AskDtcReadRequest;
import com.lge.ivi.message.AskDtcReadResponse;
import com.lge.ivi.message.AskEchoOptionInfo;
import com.lge.ivi.message.AskEngineeringModeInfo;
import com.lge.ivi.message.AskEqStatus;
import com.lge.ivi.message.AskEtcHwReset;
import com.lge.ivi.message.AskEvCanData;
import com.lge.ivi.message.AskExternalAmpSurroundInfo;
import com.lge.ivi.message.AskExternalAmpVersion;
import com.lge.ivi.message.AskGuiMode;
import com.lge.ivi.message.AskHevCanData;
import com.lge.ivi.message.AskInvalidChecksum;
import com.lge.ivi.message.AskInvalidData;
import com.lge.ivi.message.AskMainHWVersion;
import com.lge.ivi.message.AskMicomSopVersionRequest;
import com.lge.ivi.message.AskMicomSopVersionResponse;
import com.lge.ivi.message.AskMicomVersion;
import com.lge.ivi.message.AskMkbdMonVersion;
import com.lge.ivi.message.AskModuleVersionRequest;
import com.lge.ivi.message.AskModuleVersionResponse;
import com.lge.ivi.message.AskMpTestInfo;
import com.lge.ivi.message.AskMtcInfo;
import com.lge.ivi.message.AskNLZCountryCode;
import com.lge.ivi.message.AskPhevCanData;
import com.lge.ivi.message.AskPowerModeRequest;
import com.lge.ivi.message.AskPowerModeResponse;
import com.lge.ivi.message.AskPreset;
import com.lge.ivi.message.AskRadioEachPresetInfo;
import com.lge.ivi.message.AskRdsOption;
import com.lge.ivi.message.AskRebootCounter;
import com.lge.ivi.message.AskRtcInfo;
import com.lge.ivi.message.AskSoundSetupInfo;
import com.lge.ivi.message.AskTcuType;
import com.lge.ivi.message.AskTcuTypeResponse;
import com.lge.ivi.message.AskTransMissionInfo;
import com.lge.ivi.message.AskVarientType;
import com.lge.ivi.message.AskVarientTypeResponse;
import com.lge.ivi.message.AskVolume;
import com.lge.ivi.message.AskVolume2;
import com.lge.ivi.message.AskWatchdogInfo;
import com.lge.ivi.message.AudioAmpMute;
import com.lge.ivi.message.AudioBeepPlay;
import com.lge.ivi.message.AudioChVolumeCtrl;
import com.lge.ivi.message.AudioInfo;
import com.lge.ivi.message.AudioLastMemoryChange;
import com.lge.ivi.message.AudioMainChChange;
import com.lge.ivi.message.AudioMuteInfo;
import com.lge.ivi.message.AudioRemoteKeyMute;
import com.lge.ivi.message.AudioSetupCtrl;
import com.lge.ivi.message.AudioSetupVolumeMainChChange;
import com.lge.ivi.message.AudioSoundSetupReset;
import com.lge.ivi.message.AudioSoundSetupResetResponse;
import com.lge.ivi.message.AudioSubChControl;
import com.lge.ivi.message.AudioSubChControlResponse;
import com.lge.ivi.message.AudioVolumeUpdateEvent;
import com.lge.ivi.message.AvmPe00;
import com.lge.ivi.message.AvmPe01;
import com.lge.ivi.message.BroadcastingInfo;
import com.lge.ivi.message.BuyerOptionSet;
import com.lge.ivi.message.CanCluHuE00;
import com.lge.ivi.message.CanCluHuESys;
import com.lge.ivi.message.CanCluNaviE00Evt;
import com.lge.ivi.message.CanCluP00;
import com.lge.ivi.message.CanCluP00Evt;
import com.lge.ivi.message.CanCluP01;
import com.lge.ivi.message.CanCluP02;
import com.lge.ivi.message.CanCluP04;
import com.lge.ivi.message.CanCluP05;
import com.lge.ivi.message.CanCluPe00;
import com.lge.ivi.message.CanCluPe01;
import com.lge.ivi.message.CanCluPe01Evt;
import com.lge.ivi.message.CanCluPe02;
import com.lge.ivi.message.CanCluPe02Evt;
import com.lge.ivi.message.CanCluPe03;
import com.lge.ivi.message.CanCluPe03Evt;
import com.lge.ivi.message.CanCluPe05Evt;
import com.lge.ivi.message.CanCluPe06Evt;
import com.lge.ivi.message.CanCluPe07Evt;
import com.lge.ivi.message.CanCluPe10Evt;
import com.lge.ivi.message.CanCluPe11Evt;
import com.lge.ivi.message.CanGwChassisPe1;
import com.lge.ivi.message.CanGwDdmPeTx;
import com.lge.ivi.message.CanGwEvP00;
import com.lge.ivi.message.CanGwEvP01;
import com.lge.ivi.message.CanGwIpmPe1;
import com.lge.ivi.message.CanHuCluTpRx;
import com.lge.ivi.message.CanHuCluTpRx.CanTpId;
import com.lge.ivi.message.CanHuGwPe01;
import com.lge.ivi.message.CanHuNaviE01Evt;
import com.lge.ivi.message.CanHuScc01;
import com.lge.ivi.message.CanMkbdHuE01;
import com.lge.ivi.message.CanMkbdHuE02;
import com.lge.ivi.message.CanNmNodeStatusEvent;
import com.lge.ivi.message.CanSccSyncTimer;
import com.lge.ivi.message.ClockE01;
import com.lge.ivi.message.ClockESys;
import com.lge.ivi.message.ClockP01;
import com.lge.ivi.message.CtrlDtcAckFromMain;
import com.lge.ivi.message.CtrlDtcSetting;
import com.lge.ivi.message.DabFmLinkingStatus;
import com.lge.ivi.message.DabToFmCoChannelDetect;
import com.lge.ivi.message.DabToFmQuality;
import com.lge.ivi.message.DatcP2;
import com.lge.ivi.message.DatcPB01;
import com.lge.ivi.message.DatcPC01;
import com.lge.ivi.message.DatcPe02;
import com.lge.ivi.message.DatcPe03;
import com.lge.ivi.message.DatcPe04;
import com.lge.ivi.message.DatcPe05;
import com.lge.ivi.message.DatcPe06;
import com.lge.ivi.message.DiagnosticInfoRequest;
import com.lge.ivi.message.DiagnosticInfoResponseAfTraceLog;
import com.lge.ivi.message.DiagnosticInfoResponseAm;
import com.lge.ivi.message.DiagnosticInfoResponseDabAntStatus;
import com.lge.ivi.message.DiagnosticInfoResponseFm;
import com.lge.ivi.message.DiagnosticInfoResponseFmNew;
import com.lge.ivi.message.DiagnosticInfoResponseRdsAfLog;
import com.lge.ivi.message.DiagnosticInfoResponseSoundA;
import com.lge.ivi.message.DiagnosticInfoResponseSoundB;
import com.lge.ivi.message.DiagnosticInfoResponseTmc;
import com.lge.ivi.message.DiagnosticInfoResponseTunerStatus;
import com.lge.ivi.message.DspMute;
import com.lge.ivi.message.DspTestModeSelect;
import com.lge.ivi.message.DtcBtIoControlEvent;
import com.lge.ivi.message.DtcBtIoControlReturnEvent;
import com.lge.ivi.message.DtcBtIoControlStatus;
import com.lge.ivi.message.DtcSessionEvent;
import com.lge.ivi.message.DtcSwVerHexRead;
import com.lge.ivi.message.EchoOptionInfo;
import com.lge.ivi.message.EngKeyTestPressDetect;
import com.lge.ivi.message.EngKeyTestStart;
import com.lge.ivi.message.EngLcdTuningSetRequest;
import com.lge.ivi.message.EngLcdTuningSetResponse;
import com.lge.ivi.message.EngRebootCounterResetRequest;
import com.lge.ivi.message.EngSoundNewBeepCtrl;
import com.lge.ivi.message.EngSoundNewBeepInfo;
import com.lge.ivi.message.EngSoundNewBeepInfoResponse;
import com.lge.ivi.message.EngSpeakerDiagnosisRequest;
import com.lge.ivi.message.EngSpeakerDiagnosisResult;
import com.lge.ivi.message.EngTouchDiagnosisReq;
import com.lge.ivi.message.EngTouchDiagnosisRes;
import com.lge.ivi.message.EngWatchdogSet;
import com.lge.ivi.message.EtcAccSignalEvent;
import com.lge.ivi.message.EtcBackLightControl;
import com.lge.ivi.message.EtcBackLightEvent;
import com.lge.ivi.message.EtcBtAddressControl;
import com.lge.ivi.message.EtcCameraPowerControl;
import com.lge.ivi.message.EtcCdIndicator;
import com.lge.ivi.message.EtcCdReset;
import com.lge.ivi.message.EtcEchoOptionControl;
import com.lge.ivi.message.EtcEepromWrite;
import com.lge.ivi.message.EtcFactorySetting;
import com.lge.ivi.message.EtcFanControl;
import com.lge.ivi.message.EtcHwReset;
import com.lge.ivi.message.EtcHwResetResponse;
import com.lge.ivi.message.EtcLcdSetChange;
import com.lge.ivi.message.EtcModuleBootComplete;
import com.lge.ivi.message.EtcNotifyGuiMode;
import com.lge.ivi.message.EtcPhoneMicControl;
import com.lge.ivi.message.EtcPowerControl;
import com.lge.ivi.message.EtcRearCamDetect;
import com.lge.ivi.message.EtcRrcDisableControl;
import com.lge.ivi.message.EtcRtcSet;
import com.lge.ivi.message.EtcSleepConfirm;
import com.lge.ivi.message.EtcSleepRequest;
import com.lge.ivi.message.EtcStatusChangeEvent;
import com.lge.ivi.message.EtcSwRemoteKeyEvent;
import com.lge.ivi.message.EtcTemperatureUnitSet;
import com.lge.ivi.message.EtcTuningModeSet;
import com.lge.ivi.message.EtcWatchdogSet;
import com.lge.ivi.message.EtcWatchdogSetResponse;
import com.lge.ivi.message.EventCpuBootTimer;
import com.lge.ivi.message.EventExtCpuDtcFinish;
import com.lge.ivi.message.EventExtCpuDtcReq;
import com.lge.ivi.message.EventExternalAmpSurroundInfo;
import com.lge.ivi.message.EventPowerConditionForOfflineVcrm;
import com.lge.ivi.message.ExternalAmpInitLog;
import com.lge.ivi.message.FmLinking;
import com.lge.ivi.message.FmQualityWeightSet;
import com.lge.ivi.message.FmQualityWeightSetResponse;
import com.lge.ivi.message.GwAmpPe01;
import com.lge.ivi.message.GwCarInfo;
import com.lge.ivi.message.GwCluP;
import com.lge.ivi.message.GwDatcP5;
import com.lge.ivi.message.GwEvP02;
import com.lge.ivi.message.GwEvP03;
import com.lge.ivi.message.GwEvP04;
import com.lge.ivi.message.GwEvP05;
import com.lge.ivi.message.GwEvP06;
import com.lge.ivi.message.GwEvP07;
import com.lge.ivi.message.GwEvP08;
import com.lge.ivi.message.GwEvP09;
import com.lge.ivi.message.GwEvP10;
import com.lge.ivi.message.GwEvP11;
import com.lge.ivi.message.GwEvPe00;
import com.lge.ivi.message.GwHevPe01;
import com.lge.ivi.message.GwHevPe03;
import com.lge.ivi.message.GwHuE00;
import com.lge.ivi.message.GwHuPe00;
import com.lge.ivi.message.GwHuPe04;
import com.lge.ivi.message.GwHuPe05;
import com.lge.ivi.message.GwHuPe06;
import com.lge.ivi.message.GwPhevP00;
import com.lge.ivi.message.GwPhevP01;
import com.lge.ivi.message.GwRvmPe00Tx;
import com.lge.ivi.message.GwUsmPe01;
import com.lge.ivi.message.GwUsmPe02;
import com.lge.ivi.message.GwUsmPe03;
import com.lge.ivi.message.GwWarningPe;
import com.lge.ivi.message.GwWarningPe02;
import com.lge.ivi.message.HUVerInfo;
import com.lge.ivi.message.HUVerSet;
import com.lge.ivi.message.HuAmpE01;
import com.lge.ivi.message.HuAmpE02;
import com.lge.ivi.message.HuAvmE00;
import com.lge.ivi.message.HuAvmE01;
import com.lge.ivi.message.HuAvmPe00;
import com.lge.ivi.message.HuAvmPe01;
import com.lge.ivi.message.HuClockPe01;
import com.lge.ivi.message.HuClockPe02;
import com.lge.ivi.message.HuDatcE02Evt;
import com.lge.ivi.message.HuDatcE03Evt;
import com.lge.ivi.message.HuDatcPe00;
import com.lge.ivi.message.HuEvP00;
import com.lge.ivi.message.HuEvP01;
import com.lge.ivi.message.HuEvP02;
import com.lge.ivi.message.HuEvPe00;
import com.lge.ivi.message.HuGwE00;
import com.lge.ivi.message.HuGwE01;
import com.lge.ivi.message.HuGwP00;
import com.lge.ivi.message.HuGwP01;
import com.lge.ivi.message.HuGwP02;
import com.lge.ivi.message.HuGwP03;
import com.lge.ivi.message.HuGwP04;
import com.lge.ivi.message.HuGwP05;
import com.lge.ivi.message.HuGwP06;
import com.lge.ivi.message.HuGwP07;
import com.lge.ivi.message.HuNaviE00;
import com.lge.ivi.message.HuNaviP00;
import com.lge.ivi.message.HuNaviP01;
import com.lge.ivi.message.HuNaviP02;
import com.lge.ivi.message.HuNaviP03;
import com.lge.ivi.message.HuNaviP04;
import com.lge.ivi.message.HuNaviP05;
import com.lge.ivi.message.HuNaviStdMetaE;
import com.lge.ivi.message.HuNaviStdPosP;
import com.lge.ivi.message.HuNaviStdProlongE;
import com.lge.ivi.message.HuNaviStdProshortE;
import com.lge.ivi.message.HuNaviStdSegE;
import com.lge.ivi.message.HuNaviStdStubE;
import com.lge.ivi.message.HuPhevP00;
import com.lge.ivi.message.HuRvmE00;
import com.lge.ivi.message.HuTmuE02;
import com.lge.ivi.message.HuTmuP01;
import com.lge.ivi.message.HuTmuP02;
import com.lge.ivi.message.HuTmuPe01;
import com.lge.ivi.message.HuUsmE01;
import com.lge.ivi.message.HuUsmE02;
import com.lge.ivi.message.HuUsmE05;
import com.lge.ivi.message.InternalAmpLog;
import com.lge.ivi.message.LcdOptionSetRequest;
import com.lge.ivi.message.LcdOptionSetResponse;
import com.lge.ivi.message.LcdRheostatSetChange;
import com.lge.ivi.message.MainImageUpgrade;
import com.lge.ivi.message.MainImageUpgradeResponse;
import com.lge.ivi.message.MassProductionTestOnRequest;
import com.lge.ivi.message.MassProductionTestOnResponse;
import com.lge.ivi.message.MicomKeyEvent;
import com.lge.ivi.message.MicomUpgradeStartRequest;
import com.lge.ivi.message.MicomUpgradeStartResponse;
import com.lge.ivi.message.MkbdMonVersion;
import com.lge.ivi.message.MpAutoTestRequest;
import com.lge.ivi.message.MpAutoTestResponse;
import com.lge.ivi.message.MpBCanSignalDetEvent;
import com.lge.ivi.message.MpCCanSignalDetEvent;
import com.lge.ivi.message.MpMmCanSignalDetEvent;
import com.lge.ivi.message.MsgEmergencyGo;
import com.lge.ivi.message.MsgHuAmpE01;
import com.lge.ivi.message.MsgHuAmpE04;
import com.lge.ivi.message.MsgSelfEpvRequest;
import com.lge.ivi.message.MsgSelfEpvResponse;
import com.lge.ivi.message.MsgSelfEraseRequest;
import com.lge.ivi.message.MsgSelfEraseResponse;
import com.lge.ivi.message.MsgSelfProgendRequest;
import com.lge.ivi.message.MsgSelfProgendResponse;
import com.lge.ivi.message.MsgSelfProgramRequest;
import com.lge.ivi.message.MsgSelfProgramResponse;
import com.lge.ivi.message.MsgSelfResetRequest;
import com.lge.ivi.message.MsgSelfResetResponse;
import com.lge.ivi.message.MtcInfoSetRequest;
import com.lge.ivi.message.MtcInfoSetResponse;
import com.lge.ivi.message.PeriodicAvnStatus;
import com.lge.ivi.message.PeriodicVehicleSpeed;
import com.lge.ivi.message.PopUpEvent;
import com.lge.ivi.message.RadioAntennaSet;
import com.lge.ivi.message.RadioBsmPresetUpdate;
import com.lge.ivi.message.RadioFreqChange;
import com.lge.ivi.message.RadioPresetDelete;
import com.lge.ivi.message.RadioPresetRecall;
import com.lge.ivi.message.RadioPresetSorting;
import com.lge.ivi.message.RadioPresetStore;
import com.lge.ivi.message.RadioSearchFinishEvent;
import com.lge.ivi.message.RadioStationSearch;
import com.lge.ivi.message.RadioUpdateStationListUpdate;
import com.lge.ivi.message.ScheduleUpgradeStatus;
import com.lge.ivi.message.ScheduledUpgrade;
import com.lge.ivi.message.SoundBeepOffset;
import com.lge.ivi.message.SoundFunctionCtrl;
import com.lge.ivi.message.SoundSourceCtrl;
import com.lge.ivi.message.SoundSourceScaleCtrl;
import com.lge.ivi.message.SubTunerFreqSet;
import com.lge.ivi.message.TcuTypeEvent;
import com.lge.ivi.message.TestModeControl;
import com.lge.ivi.message.TmcAutoSeekMode;
import com.lge.ivi.message.TmcCountryCodeDecodeStatus;
import com.lge.ivi.message.TmcInfoDecodeCompleteEvent;
import com.lge.ivi.message.TmcInfoUpdateEvent;
import com.lge.ivi.message.TmcManualFreqChange;
import com.lge.ivi.message.TmcOtherCountrySet;
import com.lge.ivi.message.TmcPaySet;
import com.lge.ivi.message.TmuAskBCanStatus;
import com.lge.ivi.message.TmuAskBCanStatusResponse;
import com.lge.ivi.message.TmuAskBcmArmStatus;
import com.lge.ivi.message.TmuAskBcmArmStatusResponse;
import com.lge.ivi.message.TmuAskCanData;
import com.lge.ivi.message.TmuAskCanSleepStatus;
import com.lge.ivi.message.TmuAskCanSleepStatusResponse;
import com.lge.ivi.message.TmuAskDiagRmkeyStuckRequest;
import com.lge.ivi.message.TmuAskDiagRmkeyStuckResponse;
import com.lge.ivi.message.TmuAskDiagVinInformRequest;
import com.lge.ivi.message.TmuAskDiagVinInformResponse;
import com.lge.ivi.message.TmuAskRemoteEvPhevCanData;
import com.lge.ivi.message.TmuAskRemoteServiceData;
import com.lge.ivi.message.TmuAskVcrmGatherDataRequest;
import com.lge.ivi.message.TmuAskVrmGatherDataRequest;
import com.lge.ivi.message.TmuCtrlActiveCarStatus;
import com.lge.ivi.message.TmuCtrlActiveCarStatusResponse;
import com.lge.ivi.message.TmuCtrlBCanDataIBOXmsg01;
import com.lge.ivi.message.TmuCtrlBCanDataIBOXmsg05;
import com.lge.ivi.message.TmuCtrlCCanDataTMU1;
import com.lge.ivi.message.TmuCtrlCCanDataTMU11;
import com.lge.ivi.message.TmuCtrlCCanDataTMU13;
import com.lge.ivi.message.TmuCtrlCCanDataTMU16;
import com.lge.ivi.message.TmuCtrlDtcModemInfo;
import com.lge.ivi.message.TmuCtrlObcWakeUp;
import com.lge.ivi.message.TmuCtrlProvisionInfo;
import com.lge.ivi.message.TmuCtrlRemoteService;
import com.lge.ivi.message.TmuCtrlService;
import com.lge.ivi.message.TmuCtrlSleepTimerReset;
import com.lge.ivi.message.TmuCtrlTeleAppBootComplete;
import com.lge.ivi.message.TmuCtrlVcrmDtcReadRequest;
import com.lge.ivi.message.TmuCtrlVcrmTp;
import com.lge.ivi.message.TmuCtrlVrmRequest;
import com.lge.ivi.message.TmuEventBCanCarIf;
import com.lge.ivi.message.TmuEventBCanDataADMmsg09;
import com.lge.ivi.message.TmuEventBCanDataBCMmsg17;
import com.lge.ivi.message.TmuEventBCanDataBCMmsg18;
import com.lge.ivi.message.TmuEventBCanDataBCMmsg19;
import com.lge.ivi.message.TmuEventBCanDataBCMmsg24;
import com.lge.ivi.message.TmuEventBCanDataDDMmsg09;
import com.lge.ivi.message.TmuEventBCanDataSJBmsg05;
import com.lge.ivi.message.TmuEventBCanDataSMKMSG19;
import com.lge.ivi.message.TmuEventBCanDataSMKmsg18;
import com.lge.ivi.message.TmuEventBCanStatus;
import com.lge.ivi.message.TmuEventCCanDataAAF11;
import com.lge.ivi.message.TmuEventCCanDataACU11;
import com.lge.ivi.message.TmuEventCCanDataACU13;
import com.lge.ivi.message.TmuEventCCanDataBAT11;
import com.lge.ivi.message.TmuEventCCanDataBMS20;
import com.lge.ivi.message.TmuEventCCanDataBMS21;
import com.lge.ivi.message.TmuEventCCanDataBMS22;
import com.lge.ivi.message.TmuEventCCanDataBMS5;
import com.lge.ivi.message.TmuEventCCanDataBMS8;
import com.lge.ivi.message.TmuEventCCanDataBMS9;
import com.lge.ivi.message.TmuEventCCanDataCGW1;
import com.lge.ivi.message.TmuEventCCanDataDATC1;
import com.lge.ivi.message.TmuEventCCanDataDATC3;
import com.lge.ivi.message.TmuEventCCanDataDATC5;
import com.lge.ivi.message.TmuEventCCanDataEBS1;
import com.lge.ivi.message.TmuEventCCanDataEMS1;
import com.lge.ivi.message.TmuEventCCanDataEMS2;
import com.lge.ivi.message.TmuEventCCanDataEMS3;
import com.lge.ivi.message.TmuEventCCanDataEMS6;
import com.lge.ivi.message.TmuEventCCanDataEPB11;
import com.lge.ivi.message.TmuEventCCanDataEWP1;
import com.lge.ivi.message.TmuEventCCanDataHCU1;
import com.lge.ivi.message.TmuEventCCanDataHCU12;
import com.lge.ivi.message.TmuEventCCanDataHCU13;
import com.lge.ivi.message.TmuEventCCanDataHCU20;
import com.lge.ivi.message.TmuEventCCanDataHCU21;
import com.lge.ivi.message.TmuEventCCanDataHCU22;
import com.lge.ivi.message.TmuEventCCanDataHCU23;
import com.lge.ivi.message.TmuEventCCanDataHCU24;
import com.lge.ivi.message.TmuEventCCanDataHCU25;
import com.lge.ivi.message.TmuEventCCanDataHCU3;
import com.lge.ivi.message.TmuEventCCanDataHCU5;
import com.lge.ivi.message.TmuEventCCanDataHEV_CP1;
import com.lge.ivi.message.TmuEventCCanDataHEV_CP2;
import com.lge.ivi.message.TmuEventCCanDataHEV_CP5;
import com.lge.ivi.message.TmuEventCCanDataLDC1;
import com.lge.ivi.message.TmuEventCCanDataMCU1;
import com.lge.ivi.message.TmuEventCCanDataMCU2;
import com.lge.ivi.message.TmuEventCCanDataMCU20;
import com.lge.ivi.message.TmuEventCCanDataMCU21;
import com.lge.ivi.message.TmuEventCCanDataMCU22;
import com.lge.ivi.message.TmuEventCCanDataMCU3;
import com.lge.ivi.message.TmuEventCCanDataMCU6;
import com.lge.ivi.message.TmuEventCCanDataOBC1;
import com.lge.ivi.message.TmuEventCCanDataODS11;
import com.lge.ivi.message.TmuEventCCanDataOPU1;
import com.lge.ivi.message.TmuEventCCanDataOPU2;
import com.lge.ivi.message.TmuEventCCanDataSPAS11;
import com.lge.ivi.message.TmuEventCCanDataSPAS12;
import com.lge.ivi.message.TmuEventCCanDataTCS13;
import com.lge.ivi.message.TmuEventCCanDataTCS15;
import com.lge.ivi.message.TmuEventCCanDataTCU1;
import com.lge.ivi.message.TmuEventCCanDataTCU11;
import com.lge.ivi.message.TmuEventCCanDataTCU15;
import com.lge.ivi.message.TmuEventCCanDataTCU16;
import com.lge.ivi.message.TmuEventCCanDataTCU5;
import com.lge.ivi.message.TmuEventCCanDataTCU6;
import com.lge.ivi.message.TmuEventCCanDataTPMS11;
import com.lge.ivi.message.TmuEventCCanDataWHL_PUL11;
import com.lge.ivi.message.TmuEventCCanDataWHL_SPD11;
import com.lge.ivi.message.TmuEventCanSleepStatus;
import com.lge.ivi.message.TmuEventDiagUrobotConnect;
import com.lge.ivi.message.TmuEventFuelConsumption;
import com.lge.ivi.message.TmuEventHSCanDataABS11;
import com.lge.ivi.message.TmuEventHSCanDataAEB11;
import com.lge.ivi.message.TmuEventHSCanDataAFLS11;
import com.lge.ivi.message.TmuEventHSCanDataBMS14;
import com.lge.ivi.message.TmuEventHSCanDataBMS15;
import com.lge.ivi.message.TmuEventHSCanDataBMS20;
import com.lge.ivi.message.TmuEventHSCanDataBMS21;
import com.lge.ivi.message.TmuEventHSCanDataBMS22;
import com.lge.ivi.message.TmuEventHSCanDataBMS23;
import com.lge.ivi.message.TmuEventHSCanDataBMS24;
import com.lge.ivi.message.TmuEventHSCanDataBMS7;
import com.lge.ivi.message.TmuEventHSCanDataCGW2;
import com.lge.ivi.message.TmuEventHSCanDataCGW4;
import com.lge.ivi.message.TmuEventHSCanDataCGW5;
import com.lge.ivi.message.TmuEventHSCanDataCLU14;
import com.lge.ivi.message.TmuEventHSCanDataCLU15;
import com.lge.ivi.message.TmuEventHSCanDataCLU16;
import com.lge.ivi.message.TmuEventHSCanDataCgwUsm1;
import com.lge.ivi.message.TmuEventHSCanDataDATC1;
import com.lge.ivi.message.TmuEventHSCanDataDATC11;
import com.lge.ivi.message.TmuEventHSCanDataDATC2;
import com.lge.ivi.message.TmuEventHSCanDataDatcHuPe01;
import com.lge.ivi.message.TmuEventHSCanDataDatcHuPe02;
import com.lge.ivi.message.TmuEventHSCanDataECS11;
import com.lge.ivi.message.TmuEventHSCanDataEMS13;
import com.lge.ivi.message.TmuEventHSCanDataEMS21;
import com.lge.ivi.message.TmuEventHSCanDataEMSV13;
import com.lge.ivi.message.TmuEventHSCanDataEMSV14;
import com.lge.ivi.message.TmuEventHSCanDataEMSV15;
import com.lge.ivi.message.TmuEventHSCanDataEVCP1;
import com.lge.ivi.message.TmuEventHSCanDataEVCP2;
import com.lge.ivi.message.TmuEventHSCanDataEVCP5;
import com.lge.ivi.message.TmuEventHSCanDataEWP2;
import com.lge.ivi.message.TmuEventHSCanDataLCA11;
import com.lge.ivi.message.TmuEventHSCanDataLKAS12;
import com.lge.ivi.message.TmuEventHSCanDataMCU20;
import com.lge.ivi.message.TmuEventHSCanDataMCU21;
import com.lge.ivi.message.TmuEventHSCanDataMCU22;
import com.lge.ivi.message.TmuEventHSCanDataMCU3;
import com.lge.ivi.message.TmuEventHSCanDataMDPS12;
import com.lge.ivi.message.TmuEventHSCanDataOBC2;
import com.lge.ivi.message.TmuEventHSCanDataOBC3;
import com.lge.ivi.message.TmuEventHSCanDataOBC5;
import com.lge.ivi.message.TmuEventHSCanDataPAS11;
import com.lge.ivi.message.TmuEventHSCanDataSCC11;
import com.lge.ivi.message.TmuEventHSCanDataSCU1;
import com.lge.ivi.message.TmuEventHSCanDataVCU1;
import com.lge.ivi.message.TmuEventHSCanDataVCU12;
import com.lge.ivi.message.TmuEventHSCanDataVCU2;
import com.lge.ivi.message.TmuEventHSCanDataVCU20;
import com.lge.ivi.message.TmuEventHSCanDataVCU3;
import com.lge.ivi.message.TmuEventHSCanDataVCU5;
import com.lge.ivi.message.TmuEventHSCanDataVSM11;
import com.lge.ivi.message.TmuEventHSCanDataYRS11;
import com.lge.ivi.message.TmuEventHSCanDataYRS12;
import com.lge.ivi.message.TmuEventPCanDataBAT11;
import com.lge.ivi.message.TmuEventPCanDataCGW1;
import com.lge.ivi.message.TmuEventPCanDataCGWCP1;
import com.lge.ivi.message.TmuEventPCanDataCGWCP2;
import com.lge.ivi.message.TmuEventPCanDataCGWCP3;
import com.lge.ivi.message.TmuEventPCanDataCGWCP5;
import com.lge.ivi.message.TmuEventPCanDataCGWCP6;
import com.lge.ivi.message.TmuEventPCanDataCGWTPMS11;
import com.lge.ivi.message.TmuEventPCanDataCLU11;
import com.lge.ivi.message.TmuEventPCanDataCLU12;
import com.lge.ivi.message.TmuEventPCanDataCLU13;
import com.lge.ivi.message.TmuEventPCanDataDATC12;
import com.lge.ivi.message.TmuEventPCanDataDATC13;
import com.lge.ivi.message.TmuEventPCanDataDATC3;
import com.lge.ivi.message.TmuEventPCanDataEMS11;
import com.lge.ivi.message.TmuEventPCanDataEMS12;
import com.lge.ivi.message.TmuEventPCanDataEMS14;
import com.lge.ivi.message.TmuEventPCanDataEMS15;
import com.lge.ivi.message.TmuEventPCanDataEMS16;
import com.lge.ivi.message.TmuEventPCanDataEMS19;
import com.lge.ivi.message.TmuEventPCanDataEMS20;
import com.lge.ivi.message.TmuEventPCanDataEMSH12;
import com.lge.ivi.message.TmuEventPCanDataEMSV11;
import com.lge.ivi.message.TmuEventPCanDataEMSV12;
import com.lge.ivi.message.TmuEventPCanDataEPB11;
import com.lge.ivi.message.TmuEventPCanDataESP11;
import com.lge.ivi.message.TmuEventPCanDataESP12;
import com.lge.ivi.message.TmuEventPCanDataEngFrzFrm12;
import com.lge.ivi.message.TmuEventPCanDataFATC11;
import com.lge.ivi.message.TmuEventPCanDataGST1;
import com.lge.ivi.message.TmuEventPCanDataLDWS1;
import com.lge.ivi.message.TmuEventPCanDataLKAS11;
import com.lge.ivi.message.TmuEventPCanDataMDPS11;
import com.lge.ivi.message.TmuEventPCanDataOBC11;
import com.lge.ivi.message.TmuEventPCanDataSAS11;
import com.lge.ivi.message.TmuEventPCanDataSCC12;
import com.lge.ivi.message.TmuEventPCanDataTCS11;
import com.lge.ivi.message.TmuEventPCanDataTCS13;
import com.lge.ivi.message.TmuEventPCanDataTCS15;
import com.lge.ivi.message.TmuEventPCanDataTCU11;
import com.lge.ivi.message.TmuEventPCanDataTCU12;
import com.lge.ivi.message.TmuEventPCanDataTCU13;
import com.lge.ivi.message.TmuEventPCanDataTcuDCT13;
import com.lge.ivi.message.TmuEventPCanDataTcuDCT14;
import com.lge.ivi.message.TmuEventPCanDataWhlPul11;
import com.lge.ivi.message.TmuEventPCanDataWhlSpd11;
import com.lge.ivi.message.TmuEventPowerCondition;
import com.lge.ivi.message.TmuEventRearSeatRemindAlarm;
import com.lge.ivi.message.TmuEventRemoteServiceTeleCrank;
import com.lge.ivi.message.TmuEventRemoteServiceTeleHeat;
import com.lge.ivi.message.TmuEventRheostatState;
import com.lge.ivi.message.TmuEventRmKey;
import com.lge.ivi.message.TmuEventRmkeyStuck;
import com.lge.ivi.message.TmuEventServiceAlarm;
import com.lge.ivi.message.TmuEventServiceBootStatus;
import com.lge.ivi.message.TmuEventSignalStatus;
import com.lge.ivi.message.TmuEventVcrmGatherResEnd;
import com.lge.ivi.message.TmuEventVcrmTpData;
import com.lge.ivi.message.TmuEventViStatus;
import com.lge.ivi.message.TmuEventVrmGatherResEnd;
import com.lge.ivi.message.TmuEventVrmResponse;
import com.lge.ivi.message.TmuEventVrmResponseException;
import com.lge.ivi.message.TmuEvnetBcmArmStatus;
import com.lge.ivi.message.TmuMassProductionTestOn;
import com.lge.ivi.message.TransMissionInfoEvent;
import com.lge.ivi.message.VarientOptionSet;
import com.lge.ivi.message.WatchdogCanError;
import com.lge.ivi.message.WatchdogInfo;
import com.lge.ivi.message.eCallStatusEvent;
import com.lge.ivi.mof.MOFConstant;
import com.lge.ivi.radio.RadioIpc.IpcSubGroup;
import com.lge.ivi.upgrade.IviUpgrade;
import java.util.ArrayList;
import java.util.HashMap;

public enum eIVIMessage {
    AUDIO_MAIN_CH_CHANGE(272, "AUDIO_MAIN_CH_CHANGE", AudioMainChChange.class, eMessageType.MICOM),
    AUDIO_SUB_CH_CONTROL(EngineerAMPMessage.AMP_HU_PE_02_RearSpMuteState, "AUDIO_SUB_CH_CONTROL", AudioSubChControl.class, eMessageType.MICOM),
    AUDIO_CH_VOLUME_CTRL(EngineerAMPMessage.AMP_HU_PE_02_SurroundModeState, "AUDIO_CH_VOLUME_CTRL", AudioChVolumeCtrl.class, eMessageType.MICOM),
    AUDIO_SETUP_CTRL(EngineerAMPMessage.AMP_HU_PE_02_QLSModeState, "AUDIO_SETUP_CTRL", AudioSetupCtrl.class, eMessageType.MICOM),
    AUDIO_BEEP_PLAY(EngineerAMPMessage.AMP_HU_PE_02_BeatsModeState, "AUDIO_BEEP_PLAY", AudioBeepPlay.class, eMessageType.MICOM),
    DSP_MUTE(EngineerAMPMessage.AMP_HU_PE_02_VIPModeState, "DSP_MUTE", DspMute.class, eMessageType.MICOM),
    AUDIO_AMP_MUTE(EngineerAMPMessage.AMP_HU_PE_01_SignalDoctorState, "AUDIO_AMP_MUTE", AudioAmpMute.class, eMessageType.MICOM),
    AUDIO_REMOTE_KEY_MUTE(EngineerAMPMessage.AMP_HU_PE_01_InitInfo, "AUDIO_REMOTE_KEY_MUTE", AudioRemoteKeyMute.class, eMessageType.MICOM),
    AUDIO_LAST_MEMORY_CHANGE(EngineerAMPMessage.AMP_LOG_MAX, "AUDIO_LAST_MEMORY_CHANGE", AudioLastMemoryChange.class, eMessageType.MICOM),
    AUDIO_SOUND_SETUP_RESET(288, "AUDIO_SOUND_SETUP_RESET", AudioSoundSetupReset.class, eMessageType.MICOM),
    AUDIO_SOUND_SETUP_MAIN_CH_CHANGE(290, "AUDIO_SOUND_SETUP_MAIN_CH_CHANGE", AudioSetupVolumeMainChChange.class, eMessageType.MICOM),
    MAIN_IMAGE_UPGRADE(296, "MAIN_IMAGE_UPGRADE", MainImageUpgrade.class, eMessageType.MICOM),
    SCHEDULED_UPGRADE(297, "SCHEDULED_UPGRADE", ScheduledUpgrade.class, eMessageType.MICOM),
    SCHEDULE_UPGRADE_STATUS(298, "SCHEDULE_UPGRADE_STATUS", ScheduleUpgradeStatus.class, eMessageType.MICOM),
    RADIO_FREQ_CHANGE(304, "RADIO_FREQ_CHANGE", RadioFreqChange.class, eMessageType.MICOM),
    RADIO_PRESET_RECALL(IpcSubGroup.ASK_RADIO_PRESET_RECALL, "RADIO_PRESET_RECALL", RadioPresetRecall.class, eMessageType.MICOM),
    RADIO_PRESET_STORE(IpcSubGroup.ASK_RADIO_PRESET_STORE, "RADIO_PRESET_STORE", RadioPresetStore.class, eMessageType.MICOM),
    RADIO_STATION_SEARCH(IpcSubGroup.ASK_RADIO_STATION_SEARCH, "RADIO_STATION_SEARCH", RadioStationSearch.class, eMessageType.MICOM),
    RADIO_PRESET_DELETE(308, "RADIO_PRESET_DELETE", RadioPresetDelete.class, eMessageType.MICOM),
    RADIO_USB_PRESET_STORE_KOR(IpcSubGroup.ASK_RADIO_USB_PRESET_STORE_KOR, "RADIO_USB_PRESET_STORE_KOR", RadioPresetDelete.class, eMessageType.MICOM),
    RADIO_USB_PRESET_STORE_EUR(IpcSubGroup.ASK_RDS_USB_PRESET_STORE, "RADIO_USB_PRESET_STORE_EUR", RadioPresetDelete.class, eMessageType.MICOM),
    RADIO_PRESET_SORTING(IpcSubGroup.ASK_RADIO_PRESET_SORTING, "RADIO_PRESET_SORTING", RadioPresetSorting.class, eMessageType.MICOM),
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
    ETC_ECHO_OPTION_CONTROL(389, "ETC_ECHO_OPTION_CONTROL", EtcEchoOptionControl.class, eMessageType.MICOM),
    ETC_BT_ADDRESS_CONTROL(390, "ETC_BT_ADDRESS_CONTROL", EtcBtAddressControl.class, eMessageType.MICOM),
    DTC_BT_IO_CONTROL_STATUS(391, "DTC_BT_IO_CONTROL_STATUS", DtcBtIoControlStatus.class, eMessageType.MICOM),
    LCD_RHEOSTAT_SET_CHANGE(393, "LCD_RHEOSTAT_SET_CHANGE", LcdRheostatSetChange.class, eMessageType.MICOM),
    ETC_SLEEP_CONFIRM(409, "ETC_SLEEP_CONFIRM", EtcSleepConfirm.class, eMessageType.MICOM),
    CTRL_DTC_SETTING(416, "CTRL_DTC_SETTING", CtrlDtcSetting.class, eMessageType.MICOM),
    CTRL_DTC_ACK_FROM_MAIN(417, "CTRL_DTC_ACK_FROM_MAIN", CtrlDtcAckFromMain.class, eMessageType.MICOM),
    ETC_EEPROM_WRITE(496, "ETC_EEPROM_WRITE", EtcEepromWrite.class, eMessageType.MICOM),
    HU_VER_SET(497, "HU_VER_SET", HUVerSet.class, eMessageType.MICOM),
    HU_VER_INFO(498, "HU_VER_INFO", HUVerInfo.class, eMessageType.MICOM),
    DTC_SW_VER_HEX_READ(499, "DTC_SW_VER_HEX_READ", DtcSwVerHexRead.class, eMessageType.MICOM),
    ASK_DTC_READ_REQUEST(547, "ASK_DTC_READ_REQUEST", AskDtcReadRequest.class, eMessageType.MICOM),
    ASK_DTC_CLEAR_REQUEST(548, "ASK_DTC_CLEAR_REQUEST", AskDtcClearRequest.class, eMessageType.MICOM),
    WATCHDOG_INFO(551, "WATCHDOG_INFO", WatchdogInfo.class, eMessageType.MICOM),
    ASK_DRIVING_RESTRICTION_INFO(552, "w", AskDrivingRestrictionInfo.class, eMessageType.MICOM),
    ASK_HEV_CAN_DATA(553, "ASK_HEV_CAN_DATA", AskHevCanData.class, eMessageType.CAN),
    ASK_VARIENT_TYPE(556, "ASK_VARIENT_TYPE", AskVarientType.class, eMessageType.MICOM),
    ASK_PHEV_CAN_DATA(560, "ASK_PHEV_CAN_DATA", AskPhevCanData.class, eMessageType.CAN),
    ASK_EV_CAN_DATA(561, "ASK_EV_CAN_DATA", AskEvCanData.class, eMessageType.CAN),
    ASK_BC_CAN_DB_VERSION_REQUEST(567, "ASK_BC_CAN_DB_VERSION_REQUEST", AskBcCanDbVersionRequest.class, eMessageType.MICOM),
    ASK_MODULE_VERSION_REQUEST(568, "ASK_MODULE_VERSION_REQUEST", AskModuleVersionRequest.class, eMessageType.MICOM),
    ASK_MICOM_SOP_VERSION_REQUEST(569, "ASK_MICOM_SOP_VERSION_REQUEST", AskMicomSopVersionRequest.class, eMessageType.MICOM),
    AUDIO_INFO(576, "AUDIO_INFO", AudioInfo.class, eMessageType.MICOM),
    AUDIO_MUTE_INFO(577, "AUDIO_MUTE_INFO", AudioMuteInfo.class, eMessageType.MICOM),
    ASK_ECHO_OPTION_INFO(578, "ASK_ECHO_OPTION_INFO", AskEchoOptionInfo.class, eMessageType.MICOM),
    ASK_TCU_TYPE(593, "ASK_TCU_TYPE", AskTcuType.class, eMessageType.MICOM),
    ASK_TRANS_MISSION_INFO(594, "ASK_TRANS_MISSION_INFO", AskTransMissionInfo.class, eMessageType.MICOM),
    ASK_DRVMODE_CAN_DATA(MOFConstant.VRM_SERVER_ERROR, "ASK_DRVMODE_CAN_DATA", AskDrvmodeCanData.class, eMessageType.MICOM),
    ASK_DRV_TYPE_INFO(596, "ASK_DRV_TYPE_INFO", AskDrvTypeInfo.class, eMessageType.MICOM),
    ASK_BACK_LIGHT_RHEOSTAT_VALUE(597, "ASK_BACK_LIGHT_RHEOSTAT_VALUE", AskBackLightRheostatValue.class, eMessageType.MICOM),
    MKBD_MON_VERSION(1024, "MKBD_MON_VERSION", MkbdMonVersion.class, eMessageType.MICOM),
    HU_NAVI_STD_META_E(HvacManager.HVAC_PE04_MAX, "HU_NAVI_STD_META_E", HuNaviStdMetaE.class, eMessageType.CAN),
    HU_NAVI_STD_POS_P(1041, "HU_NAVI_STD_POS_P", HuNaviStdPosP.class, eMessageType.CAN),
    HU_NAVI_STD_PROLONG_E(1042, "HU_NAVI_STD_PROLONG_E", HuNaviStdProlongE.class, eMessageType.CAN),
    HU_NAVI_STD_PROSHORT_E(1043, "HU_NAVI_STD_PROSHORT_E", HuNaviStdProshortE.class, eMessageType.CAN),
    HU_NAVI_STD_SEG_E(1044, "HU_NAVI_STD_SEG_E", HuNaviStdSegE.class, eMessageType.CAN),
    HU_NAVI_STD_STUB_E(1045, "HU_NAVI_STD_STUB_E", HuNaviStdStubE.class, eMessageType.CAN),
    HU_NAVI_P_00(1046, "HU_NAVI_P_00", HuNaviP00.class, eMessageType.CAN),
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
    HU_GW_P_03(1092, "HU_GW_P_03", HuGwP03.class, eMessageType.CAN),
    HU_GW_P_04(1093, "HU_GW_P_04", HuGwP04.class, eMessageType.CAN),
    HU_GW_P_05(1090, "HU_GW_P_05", HuGwP05.class, eMessageType.CAN),
    HU_GW_P_00(1091, "HU_GW_P_00", HuGwP00.class, eMessageType.CAN),
    HU_GW_E_01(1096, "HU_GW_E_01", HuGwE01.class, eMessageType.CAN),
    HU_GW_E_00(1097, "HU_GW_E_00", HuGwE00.class, eMessageType.CAN),
    HU_GW_P_06(1098, "HU_GW_P_06", HuGwP06.class, eMessageType.CAN),
    HU_GW_P_07(1099, "HU_GW_P_07", HuGwP07.class, eMessageType.CAN),
    HU_PHEV_P_00(1104, "HU_PHEV_P_00", HuPhevP00.class, eMessageType.CAN),
    HU_EV_PE_00(1105, "HU_EV_PE_00", HuEvPe00.class, eMessageType.CAN),
    HU_EV_P_00(1106, "HU_EV_P_00", HuEvP00.class, eMessageType.CAN),
    HU_EV_P_01(1107, "HU_EV_P_01", HuEvP01.class, eMessageType.CAN),
    HU_EV_P_02(1108, "HU_EV_P_02", HuEvP02.class, eMessageType.CAN),
    HU_DATC_PE_00(1184, "HU_DATC_PE_00", HuDatcPe00.class, eMessageType.CAN),
    HU_DATC_E_02_EVT(1186, "HU_DATC_E_02_EVT", HuDatcE02Evt.class, eMessageType.CAN),
    HU_USM_E_02(1187, "HU_USM_E_02", HuUsmE02.class, eMessageType.CAN),
    HU_DATC_E_03_EVT(1188, "HU_DATC_E_03_EVT", HuDatcE03Evt.class, eMessageType.CAN),
    HU_AVM_E_00(1200, "HU_AVM_E_00", HuAvmE00.class, eMessageType.CAN),
    HU_AVM_E_01(1201, "HU_AVM_E_01", HuAvmE01.class, eMessageType.CAN),
    HU_AVM_PE_00(1202, "HU_AVM_PE_00", HuAvmPe00.class, eMessageType.CAN),
    HU_AVM_PE_01(1203, "HU_AVM_PE_01", HuAvmPe01.class, eMessageType.CAN),
    HU_RVM_E_00(1205, "HU_RVM_E_00", HuRvmE00.class, eMessageType.CAN),
    HU_USM_E_01(1217, "HU_USM_E_01", HuUsmE01.class, eMessageType.CAN),
    HU_USM_E_05(1218, "HU_USM_E_05", HuUsmE05.class, eMessageType.CAN),
    CAN_HU_GW_PE_01(1219, "CAN_HU_GW_PE_01", CanHuGwPe01.class, eMessageType.CAN),
    CAN_CLU_P_00_EVT(1232, "CAN_CLU_P_00_EVT", CanCluP00Evt.class, eMessageType.CAN),
    CAN_CLU_PE_02_EVT(1233, "CAN_CLU_PE_02_EVT", CanCluPe02Evt.class, eMessageType.CAN),
    CAN_CLU_PE_01_EVT(1234, "CAN_CLU_PE_01_EVT", CanCluPe01Evt.class, eMessageType.CAN),
    CAN_CLU_PE_05_EVT(1235, "CAN_CLU_PE_05_EVT", CanCluPe05Evt.class, eMessageType.CAN),
    CAN_CLU_PE_11_EVT(1236, "CAN_CLU_PE_11_EVT", CanCluPe11Evt.class, eMessageType.CAN),
    CAN_CLU_PE_03_EVT(1237, "CAN_CLU_PE_03_EVT", CanCluPe03Evt.class, eMessageType.CAN),
    CAN_CLU_PE_06_EVT(1238, "CAN_CLU_PE_06_EVT", CanCluPe06Evt.class, eMessageType.CAN),
    CAN_CLU_PE_07_EVT(1242, "CAN_CLU_PE_07_EVT", CanCluPe07Evt.class, eMessageType.CAN),
    CAN_CLU_NAVI_E_00_EVT(1243, "CAN_CLU_NAVI_E_00_EVT", CanCluNaviE00Evt.class, eMessageType.CAN),
    CAN_CLU_PE_10_EVT(1244, "CAN_CLU_PE_10_EVT", CanCluPe10Evt.class, eMessageType.CAN),
    CAN_HU_CLU_TP_RX(1248, "CAN_HU_CLU_TP_RX", CanHuCluTpRx.class, eMessageType.CAN),
    MSG_HU_AMP_E01(1264, "MSG_HU_AMP_E01", MsgHuAmpE01.class, eMessageType.CAN),
    MSG_HU_AMP_E04(CanTpId.ID_CARPLAY_CLU, "MSG_HU_AMP_E04", MsgHuAmpE04.class, eMessageType.CAN),
    MICOM_UPGRADE_START_REQUEST(HvacManager.HVAC_PE05_SmartVentOnOffStatus, "MICOM_UPGRADE_START_REQUEST", MicomUpgradeStartRequest.class, eMessageType.MICOM),
    MSG_SELF_EPV_REQUEST(HvacManager.HVAC_PE05_AdsOnOffStatus, "MSG_SELF_EPV_REQUEST", MsgSelfEpvRequest.class, eMessageType.MICOM),
    MSG_SELF_ERASE_REQUEST(HvacManager.HVAC_PE05_AcDispOsd, "MSG_SELF_ERASE_REQUEST", MsgSelfEraseRequest.class, eMessageType.MICOM),
    MSG_SELF_PROGRAM_REQUEST(HvacManager.HVAC_PE05_PsModeDispOsd, "MSG_SELF_PROGRAM_REQUEST", MsgSelfProgramRequest.class, eMessageType.MICOM),
    MSG_SELF_PROGEND_REQUEST(HvacManager.HVAC_PE05_ModeDispOsd, "MSG_SELF_PROGEND_REQUEST", MsgSelfProgendRequest.class, eMessageType.MICOM),
    MSG_SELF_RESET_REQUEST(HvacManager.HVAC_PE05_MAX, "MSG_SELF_RESET_REQUEST", MsgSelfResetRequest.class, eMessageType.MICOM),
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
    ENG_SOUND_NEW_BEEP_INFO(1380, "ENG_SOUND_NEW_BEEP_INFO", EngSoundNewBeepInfo.class, eMessageType.MICOM),
    ENG_SOUND_NEW_BEEP_CTRL(1381, "ENG_SOUND_NEW_BEEP_CTRL", EngSoundNewBeepCtrl.class, eMessageType.MICOM),
    BUYER_OPTION_SET(1393, "BUYER_OPTION_SET", BuyerOptionSet.class, eMessageType.MICOM),
    DSP_TEST_MODE_SELECT(1394, "DSP_TEST_MODE_SELECT", DspTestModeSelect.class, eMessageType.MICOM),
    MTC_INFO_SET_REQUEST(1395, "MTC_INFO_SET_REQUEST", MtcInfoSetRequest.class, eMessageType.MICOM),
    ENG_WATCHDOG_SET(1396, "ENG_WATCHDOG_SET", EngWatchdogSet.class, eMessageType.MICOM),
    ENG_TOUCH_DIAGNOSIS_REQ(1397, "ENG_TOUCH_DIAGNOSIS_REQ", EngTouchDiagnosisReq.class, eMessageType.MICOM),
    ENG_LCD_TUNING_SET_REQUEST(1398, "ENG_LCD_TUNING_SET_REQUEST", EngLcdTuningSetRequest.class, eMessageType.MICOM),
    ENG_REBOOT_COUNTER_RESET_REQUEST(1399, "ENG_REBOOT_COUNTER_RESET_REQUEST", EngRebootCounterResetRequest.class, eMessageType.MICOM),
    LCD_OPTION_SET_REQUEST(1400, "LCD_OPTION_SET_REQUEST", LcdOptionSetRequest.class, eMessageType.MICOM),
    VARIENT_OPTION_SET(1401, "VARIENT_OPTION_SET", VarientOptionSet.class, eMessageType.MICOM),
    ENG_KEY_TEST_START(1456, "ENG_KEY_TEST_START", EngKeyTestStart.class, eMessageType.MICOM),
    ENG_SPEAKER_DIAGNOSIS_REQUEST(1458, "ENG_SPEAKER_DIAGNOSIS_REQUEST", EngSpeakerDiagnosisRequest.class, eMessageType.MICOM),
    AUDIO_SUB_CH_CONTROL_RESPONSE(33041, "AUDIO_SUB_CH_CONTROL_RESPONSE", AudioSubChControlResponse.class, eMessageType.MICOM),
    AUDIO_SOUND_SETUP_RESET_RESPONSE(33056, "AUDIO_SOUND_SETUP_RESET_RESPONSE", AudioSoundSetupResetResponse.class, eMessageType.MICOM),
    MAIN_IMAGE_UPGRADE_RESPONSE(33064, "MAIN_IMAGE_UPGRADE_RESPONSE", MainImageUpgradeResponse.class, eMessageType.MICOM),
    ETC_BACK_LIGHT_EVENT(33137, "ETC_BACK_LIGHT_EVENT", EtcBackLightEvent.class, eMessageType.MICOM),
    ASK_BACK_LIGHT_VALUE(33138, "ASK_BACK_LIGHT_VALUE", AskBackLightValue.class, eMessageType.MICOM),
    ETC_WATCHDOG_SET_RESPONSE(33153, "ETC_WATCHDOG_SET_RESPONE", EtcWatchdogSetResponse.class, eMessageType.MICOM),
    ASK_ETC_HW_RESET(33146, "ASK_ETC_HW_RESET", AskEtcHwReset.class, eMessageType.MICOM),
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
    ASK_DRIVING_RESTRICTION_INFO_RESPONSE(33320, "ASK_DRIVING_RESTRICTION_INFO_RESPONSE", AskDrivingrestrictionInfoResponse.class, eMessageType.MICOM),
    ASK_NLZ_COUNTRY_CODE(33321, "ASK_NLZ_COUNTRY_CODE", AskNLZCountryCode.class, eMessageType.MICOM),
    ASK_VOLUME2(33322, "ASK_VOLUME2", AskVolume2.class, eMessageType.MICOM),
    ASK_EQ_STATUS(33323, "ASK_EQ_STATUS", AskEqStatus.class, eMessageType.MICOM),
    ASK_VARIENT_TYPE_RESPONSE(33324, "ASK_VARIENT_TYPE_RESPONSE", AskVarientTypeResponse.class, eMessageType.MICOM),
    ASK_ENGINEERING_MODE_INFO(33328, "ASK_ENGINEERING_MODE_INFO", AskEngineeringModeInfo.class, eMessageType.MICOM),
    ASK_AUDIO_BEEP_OFFSET(33329, "ASK_AUDIO_BEEP_OFFSET", AskAudioBeepOffset.class, eMessageType.MICOM),
    ASK_AUDIO_SOURCE_SCALE_INFO(33330, "ASK_AUDIO_SOURCE_SCALE_INFO", AskAudioSourceScaleInfo.class, eMessageType.MICOM),
    ASK_AUDIO_BEEP_INFO(33331, "ASK_AUDIO_BEEP_INFO", AskAudioBeepInfo.class, eMessageType.MICOM),
    ASK_CAN_DB_VERSION(33332, "ASK_CAN_DB_VERSION", AskCanDbVersion.class, eMessageType.MICOM),
    ASK_EXTERNAL_AMP_SURROUND_INFO(33334, "ASK_EXTERNAL_AMP_SURROUND_INFO", AskExternalAmpSurroundInfo.class, eMessageType.MICOM),
    ASK_BC_CAN_DB_VERSION_RESPONSE(33335, "ASK_BC_CAN_DB_VERSION_RESPONSE", AskBcCanDbVersionResponse.class, eMessageType.MICOM),
    ASK_MODULE_VERSION_RESPONSE(33336, "ASK_MODULE_VERSION_RESPONSE", AskModuleVersionResponse.class, eMessageType.MICOM),
    ASK_MICOM_SOP_VERSION_RESPONSE(33337, "ASK_MICOM_SOP_VERSION_RESPONSE", AskMicomSopVersionResponse.class, eMessageType.MICOM),
    ASK_AUDIO_INFO(33344, "ASK_AUDIO_INFO", AskAudioInfo.class, eMessageType.MICOM),
    ASK_AUDIO_MUTE_INFO(33345, "ASK_AUDIO_MUTE_INFO", AskAudioMuteInfo.class, eMessageType.MICOM),
    ASK_POWER_MODE_REQUEST(580, "ASK_POWER_MODE_REQUEST", AskPowerModeRequest.class, eMessageType.MICOM),
    ASK_POWER_MODE_RESPONSE(33348, "ASK_POWER_MODE_RESPONSE", AskPowerModeResponse.class, eMessageType.MICOM),
    ASK_MAIN_HW_VERSION(33333, "ASK_MAIN_HW_VERSION", AskMainHWVersion.class, eMessageType.MICOM),
    ECHO_OPTION_INFO(33346, "ECHO_OPTION_INFO", EchoOptionInfo.class, eMessageType.MICOM),
    ASK_TCU_TYPE_RESPONSE(33361, "ASK_TCU_TYPE_RESPONSE", AskTcuTypeResponse.class, eMessageType.MICOM),
    TRANS_MISSION_INFO_EVENT(33362, "TRANS_MISSION_INFO_EVENT", TransMissionInfoEvent.class, eMessageType.MICOM),
    ASK_DRV_TYPE_INFO_RESPONSE(33364, "ASK_DRV_TYPE_INFO_RESPONSE", AskDrvTypeInfoResponse.class, eMessageType.MICOM),
    ASK_BACK_LIGHT_RHEOSTAT_VALUE_RESPONSE(33365, "ASK_BACK_LIGHT_RHEOSTAT_VALUE_RESPONSE", AskBackLightRheostatValueResponse.class, eMessageType.MICOM),
    AUDIO_VOLUME_UPDATE_EVENT(33552, "AUDIO_VOLUME_UPDATE_EVENT", AudioVolumeUpdateEvent.class, eMessageType.MICOM),
    EVENT_EXTERNAL_AMP_SURROUND_INFO(33555, "EVENT_EXTERNAL_AMP_SURROUND_INFO", EventExternalAmpSurroundInfo.class, eMessageType.MICOM),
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
    CAN_NM_NODE_STATUS_EVENT(33636, "CAN_NM_NODE_STATUS_EVENT", CanNmNodeStatusEvent.class, eMessageType.MICOM),
    DTC_SESSION_EVENT(33637, "DTC_SESSION_EVENT", DtcSessionEvent.class, eMessageType.MICOM),
    DTC_BT_IO_CONTROL_EVENT(33638, "DTC_BT_IO_CONTROL_EVENT", DtcBtIoControlEvent.class, eMessageType.MICOM),
    DTC_BT_IO_CONTROL_RETURN_EVENT(33639, "DTC_BT_IO_CONTROL_RETURN_EVENT", DtcBtIoControlReturnEvent.class, eMessageType.MICOM),
    EXTERNAL_AMP_INIT_LOG(33648, "EXTERNAL_AMP_INIT_LOG", ExternalAmpInitLog.class, eMessageType.MICOM),
    MP_MM_CAN_SIGNAL_DET_EVENT(33649, "MP_MM_CAN_SIGNAL_DET_EVENT", MpMmCanSignalDetEvent.class, eMessageType.MICOM),
    MP_C_CAN_SIGNAL_DET_EVENT(33650, "MP_C_CAN_SIGNAL_DET_EVENT", MpCCanSignalDetEvent.class, eMessageType.MICOM),
    MP_B_CAN_SIGNAL_DET_EVENT(33651, "MP_B_CAN_SIGNAL_DET_EVENT", MpBCanSignalDetEvent.class, eMessageType.MICOM),
    EVENT_CPU_BOOT_TIMER(33653, "EVENT_CPU_BOOT_TIMER", EventCpuBootTimer.class, eMessageType.MICOM),
    EVENT_POWER_CONDITION_FOR_OFFLINE_VCRM(33654, "EVENT_POWER_CONDITION_FOR_OFFLINE_VCRM", EventPowerConditionForOfflineVcrm.class, eMessageType.MICOM),
    ETC_SLEEP_REQUEST(33689, "ETC_SLEEP_REQUEST", EtcSleepRequest.class, eMessageType.MICOM),
    ASK_INVALID_DATA(33780, "ASK_INVALID_DATA", AskInvalidData.class, eMessageType.MICOM),
    ASK_INVALID_CHECKSUM(33781, "ASK_INVALID_CHECKSUM", AskInvalidChecksum.class, eMessageType.MICOM),
    INTERNAL_AMP_LOG(33783, "INTERNAL_AMP_LOG", InternalAmpLog.class, eMessageType.MICOM),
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
    GW_EV_P_03(33861, "GW_EV_P_03", GwEvP03.class, eMessageType.CAN),
    GW_EV_P_04(33862, "GW_EV_P_04", GwEvP04.class, eMessageType.CAN),
	// This message is listened for.
    GW_EV_PE_00(33864, "GW_EV_PE_00", GwEvPe00.class, eMessageType.CAN),
    GW_EV_P_05(33865, "GW_EV_P_05", GwEvP05.class, eMessageType.CAN),
    GW_EV_P_02(33866, "GW_EV_P_02", GwEvP02.class, eMessageType.CAN),
    GW_EV_P_06(33867, "GW_EV_P_06", GwEvP06.class, eMessageType.CAN),
    GW_EV_P_07(33868, "GW_EV_P_07", GwEvP07.class, eMessageType.CAN),
    GW_EV_P_08(33869, "GW_EV_P_08", GwEvP08.class, eMessageType.CAN),
    GW_EV_P_10(33870, "GW_EV_P_10", GwEvP10.class, eMessageType.CAN),
    GW_EV_P_09(33871, "GW_EV_P_09", GwEvP09.class, eMessageType.CAN),
    GW_HU_PE_06(33874, "GW_HU_PE_06", GwHuPe06.class, eMessageType.CAN),
    GW_EV_P_11(33875, "GW_EV_P_11", GwEvP11.class, eMessageType.CAN),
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
    DATC_PE_06(33960, "DATC_PE_06", DatcPe06.class, eMessageType.CAN),
    GW_USM_PE_01(33990, "GW_USM_PE_01", GwUsmPe01.class, eMessageType.CAN),
    GW_USM_PE_03(33991, "GW_USM_PE_03", GwUsmPe03.class, eMessageType.CAN),
    CAN_CLU_P_01(34000, "CAN_CLU_P_01", CanCluP01.class, eMessageType.CAN),
    CAN_CLU_HU_E_SYS(34001, "CAN_CLU_HU_E_SYS", CanCluHuESys.class, eMessageType.CAN),
    CAN_CLU_HU_E_00(34002, "CAN_CLU_HU_E_00", CanCluHuE00.class, eMessageType.CAN),
    CAN_CLU_P_00(34003, "CAN_CLU_P_00", CanCluP00.class, eMessageType.CAN),
    CAN_CLU_P_02(34004, "CAN_CLU_P_02", CanCluP02.class, eMessageType.CAN),
    CAN_CLU_PE_01(34005, "CAN_CLU_PE_01", CanCluPe01.class, eMessageType.CAN),
    CAN_CLU_P_05(34006, "CAN_CLU_P_05", CanCluP05.class, eMessageType.CAN),
    CAN_GW_CHASSIS_PE_1(34007, "CAN_GW_CHASSIS_PE_1", CanGwChassisPe1.class, eMessageType.CAN),
    CAN_GW_IPM_PE_1(34008, "CAN_GW_IPM_PE_1", CanGwIpmPe1.class, eMessageType.CAN),
    CAN_CLU_P_04(34009, "CAN_CLU_P_04", CanCluP04.class, eMessageType.CAN),
    CAN_CLU_PE_02(34010, "CAN_CLU_PE_02", CanCluPe02.class, eMessageType.CAN),
    CAN_CLU_PE_03(34011, "CAN_CLU_PE_03", CanCluPe03.class, eMessageType.CAN),
    CAN_CLU_PE_00(34012, "CAN_CLU_PE_00", CanCluPe00.class, eMessageType.CAN),
    AVM_PE_00(34016, "AVM_PE_00", AvmPe00.class, eMessageType.CAN),
    GW_CARINFO(34019, "GW_CARINFO", GwCarInfo.class, eMessageType.CAN),
    CAN_GW_DDM_PE_TX(34021, "CAN_GW_DDM_PE_TX", CanGwDdmPeTx.class, eMessageType.CAN),
    AVM_PE_01(34022, "AVM_PE_01", AvmPe01.class, eMessageType.CAN),
    GW_HU_E_00(34025, "GW_HU_E_00 ", GwHuE00.class, eMessageType.CAN),
    GW_WARNING_PE(34028, "GW_WARNING_PE", GwWarningPe.class, eMessageType.CAN),
    GW_CLU_P(34029, "GW_CLU_P", GwCluP.class, eMessageType.CAN),
    GW_RVM_PE_00_TX(34031, "GW_RVM_PE_00_TX", GwRvmPe00Tx.class, eMessageType.CAN),
    HU_AMP_E01(34032, "HU_AMP_E01", HuAmpE01.class, eMessageType.CAN),
    HU_AMP_E02(34033, "HU_AMP_E02", HuAmpE02.class, eMessageType.CAN),
    AMP_HU_E01(34037, "AMP_HU_E01", AmpHuE01.class, eMessageType.CAN),
    AMP_HU_PE01(34038, "AMP_HU_PE01", AmpHuPe01.class, eMessageType.CAN),
    AMP_HU_PE02(34039, "AMP_HU_PE02", AmpHuPe02.class, eMessageType.CAN),
    AMP_HU_P01(34040, "AMP_HU_P01", AmpHuP01.class, eMessageType.CAN),
    GW_AMP_PE_01(34041, "GW_AMP_PE_01", GwAmpPe01.class, eMessageType.CAN),
    GW_HU_PE_00(34042, "GW_HU_PE_00", GwHuPe00.class, eMessageType.CAN),
    GW_HU_PE_04(34043, "GW_HU_PE_04", GwHuPe04.class, eMessageType.CAN),
    GW_HU_PE_05(34044, "GW_HU_PE_05", GwHuPe05.class, eMessageType.CAN),
    GW_USM_PE_02(34046, "GW_USM_PE_02", GwUsmPe02.class, eMessageType.CAN),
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
    ENG_SOUND_NEW_BEEP_INFO_RESPONSE(34148, "ENG_SOUND_NEW_BEEP_INFO_RESPONSE", EngSoundNewBeepInfoResponse.class, eMessageType.MICOM),
    TEST_MODE_CONTROL(34160, "TEST_MODE_CONTROL", TestModeControl.class, eMessageType.MICOM),
    MTC_INFO_SET_RESPONSE(34163, "MTC_INFO_SET_RESPONSE", MtcInfoSetResponse.class, eMessageType.MICOM),
    ENG_TOUCH_DIAGNOSIS_RES(34165, "ENG_TOUCH_DIAGNOSIS_RES", EngTouchDiagnosisRes.class, eMessageType.MICOM),
    ENG_LCD_TUNING_SET_RESPONSE(34166, "ENG_LCD_TUNING_SET_RESPONSE", EngLcdTuningSetResponse.class, eMessageType.MICOM),
    LCD_OPTION_SET_RESPONSE(34168, "LCD_OPTION_SET_RESPONSE", LcdOptionSetResponse.class, eMessageType.MICOM),
    ENG_KEY_TEST_PRESS_DETECT(34225, "ENG_KEY_TEST_PRESS_DECTECT", EngKeyTestPressDetect.class, eMessageType.MICOM),
    ENG_SPEAKER_DIAGNOSIS_RESULT(34227, "ENG_SPEAKER_DIAGNOSIS_RESULT", EngSpeakerDiagnosisResult.class, eMessageType.MICOM),
    PERIODIC_AVN_STATUS(34320, "PERIODIC_AVN_STATUS", PeriodicAvnStatus.class, eMessageType.MICOM),
    PERIODIC_VEHICLE_SPEED(34321, "PERIODIC_VEHICLE_SPEED", PeriodicVehicleSpeed.class, eMessageType.MICOM),
    TMU_MASS_PRODUCTION_TEST_ON(1349, "TMU_MASS_PRODUCTION_TEST_ON", TmuMassProductionTestOn.class, eMessageType.MICOM),
    TMU_CTRL_SERVICE(1810, "TMU_CTRL_SERVICE", TmuCtrlService.class, eMessageType.MICOM),
    TMU_CTRL_PROVISION_INFO(1811, "TMU_CTRL_PROVISION_INFO", TmuCtrlProvisionInfo.class, eMessageType.MICOM),
    TMU_CTRL_VRM_REQUEST(1812, "TMU_CTRL_VRM_REQUEST", TmuCtrlVrmRequest.class, eMessageType.MICOM),
    TMU_CTRL_VCRM_TP(1813, "TMU_CTRL_VCRM_TP", TmuCtrlVcrmTp.class, eMessageType.MICOM),
    TMU_CTRL_TELE_APP_BOOT_COMPLETE(1814, "TMU_CTRL_TELE_APP_BOOT_COMPLETE", TmuCtrlTeleAppBootComplete.class, eMessageType.MICOM),
    TMU_CTRL_DTC_MODEM_INFO(1815, "TMU_CTRL_DTC_MODEM_INFO", TmuCtrlDtcModemInfo.class, eMessageType.MICOM),
    TMU_CTRL_REMOTE_SERVICE(1816, "TMU_CTRL_REMOTE_SERVICE", TmuCtrlRemoteService.class, eMessageType.MICOM),
    TMU_CTRL_VCRM_DTC_READ_REQUEST(1817, "TMU_CTRL_VCRM_DTC_READ_REQUEST", TmuCtrlVcrmDtcReadRequest.class, eMessageType.MICOM),
    TMU_CTRL_SLEEP_TIMER_RESET(1818, "TMU_CTRL_SLEEP_TIMER_RESET", TmuCtrlSleepTimerReset.class, eMessageType.MICOM),
    TMU_CTRL_ACTIVE_CAR_STATUS(1819, "TMU_CTRL_ACTIVE_CAR_STATUS", TmuCtrlActiveCarStatus.class, eMessageType.MICOM),
    TMU_CTRL_OBC_WAKE_UP(1824, "TMU_CTRL_OBC_WAKE_UP", TmuCtrlObcWakeUp.class, eMessageType.MICOM),
    TMU_ASK_CAN_DATA(1827, "TMU_ASK_CAN_DATA", TmuAskCanData.class, eMessageType.MICOM),
    TMU_ASK_VRM_GATHER_DATA_REQUEST(1828, "TMU_ASK_VRM_GATHER_DATA_REQUEST", TmuAskVrmGatherDataRequest.class, eMessageType.MICOM),
    TMU_ASK_VCRM_GATHER_DATA_REQUEST(1829, "TMU_ASK_VCRM_GATHER_DATA_REQUEST", TmuAskVcrmGatherDataRequest.class, eMessageType.MICOM),
    TMU_ASK_DIAG_VIN_INFORM_REQUEST(1830, "TMU_ASK_DIAG_VIN_INFORM_REQUEST", TmuAskDiagVinInformRequest.class, eMessageType.MICOM),
    TMU_ASK_DIAG_RMKEY_STUCK_REQUEST(1831, "TMU_ASK_DIAG_RMKEY_STUCK_REQUEST", TmuAskDiagRmkeyStuckRequest.class, eMessageType.MICOM),
    TMU_ASK_REMOTE_SERVICE_DATA(1832, "TMU_ASK_REMOTE_SERVICE_DATA", TmuAskRemoteServiceData.class, eMessageType.MICOM),
    TMU_ASK_B_CAN_STATUS(1833, "TMU_ASK_B_CAN_STATUS", TmuAskBCanStatus.class, eMessageType.MICOM),
    TMU_ASK_CAN_SLEEP_STATUS(1834, "TMU_ASK_CAN_SLEEP_STATUS", TmuAskCanSleepStatus.class, eMessageType.MICOM),
    TMU_ASK_BCM_ARM_STATUS(1835, "TMU_ASK_BCM_ARM_STATUS", TmuAskBcmArmStatus.class, eMessageType.MICOM),
    TMU_CTRL_ACTIVE_CAR_STATUS_RESPONSE(34587, "TMU_CTRL_ACTIVE_CAR_STATUS_RESPONSE", TmuCtrlActiveCarStatusResponse.class, eMessageType.MICOM),
    TMU_EVENT_VRM_GATHER_RES_END(34596, "TMU_EVENT_VRM_GATHER_RES_END", TmuEventVrmGatherResEnd.class, eMessageType.MICOM),
    TMU_EVENT_VCRM_GATHER_RES_END(34597, "TMU_EVENT_VCRM_GATHER_RES_END", TmuEventVcrmGatherResEnd.class, eMessageType.MICOM),
    TMU_ASK_REMOTE_EV_PHEV_CAN_DATA(34608, "TMU_ASK_REMOTE_EV_PHEV_CAN_DATA", TmuAskRemoteEvPhevCanData.class, eMessageType.MICOM),
    TMU_ASK_DIAG_VIN_INFORM_RESPONSE(34598, "TMU_ASK_DIAG_VIN_INFORM_RESPONSE", TmuAskDiagVinInformResponse.class, eMessageType.MICOM),
    TMU_ASK_DIAG_RMKEY_STUCK_RESPONSE(34599, "TMU_ASK_DIAG_RMKEY_STUCK_RESPONSE", TmuAskDiagRmkeyStuckResponse.class, eMessageType.MICOM),
    TMU_ASK_B_CAN_STATUS_RESPONSE(34601, "TMU_ASK_B_CAN_STATUS_RESPONSE", TmuAskBCanStatusResponse.class, eMessageType.MICOM),
    TMU_ASK_CAN_SLEEP_STATUS_RESPONSE(34602, "TMU_ASK_CAN_SLEEP_STATUS_RESPONSE", TmuAskCanSleepStatusResponse.class, eMessageType.MICOM),
    TMU_ASK_BCM_ARM_STATUS_RESPONSE(34603, "TMU_ASK_BCM_ARM_STATUS_RESPONSE", TmuAskBcmArmStatusResponse.class, eMessageType.MICOM),
    TMU_EVENT_VRM_RESPONSE_EXCEPTION(34618, "TMU_EVENT_VRM_RESPONSE_EXCEPTION", TmuEventVrmResponseException.class, eMessageType.MICOM),
    TMU_EVENT_FUEL_CONSUMPTION(34619, "TMU_EVENT_FUEL_CONSUMPTION", TmuEventFuelConsumption.class, eMessageType.MICOM),
    TMU_EVENT_POWER_CONDITION(34610, "TMU_EVENT_POWER_CONDITION", TmuEventPowerCondition.class, eMessageType.MICOM),
    TMU_EVENT_SERVICE_BOOT_STATUS(34611, "TMU_EVENT_SERVICE_BOOT_STATUS", TmuEventServiceBootStatus.class, eMessageType.MICOM),
    TMU_EVENT_VRM_RESPONSE(34612, "TMU_EVENT_VRM_RESPONSE", TmuEventVrmResponse.class, eMessageType.MICOM),
    TMU_EVENT_DIAG_UROBOT_CONNECT(34613, "TMU_EVENT_DIAG_UROBOT_CONNECT", TmuEventDiagUrobotConnect.class, eMessageType.MICOM),
    TMU_EVENT_RM_KEY(34614, "TMU_EVENT_RM_KEY", TmuEventRmKey.class, eMessageType.MICOM),
    TMU_EVENT_SERVICE_ALARM(34615, "TMU_EVENT_SERVICE_ALARM", TmuEventServiceAlarm.class, eMessageType.MICOM),
    TMU_EVENT_VCRM_TP_DATA(34616, "TMU_EVENT_VCRM_TP_DATA ", TmuEventVcrmTpData.class, eMessageType.MICOM),
    TMU_EVENT_RMKEY_STUCK(34617, "TMU_EVENT_RMKEY_STUCK", TmuEventRmkeyStuck.class, eMessageType.MICOM),
    TMU_EVENT_B_CAN_CAR_IF(34620, "TMU_EVENT_B_CAN_CAR_IF", TmuEventBCanCarIf.class, eMessageType.MICOM),
    TMU_EVENT_REMOTE_SERVICE_TELE_CRANK(34621, "TMU_EVENT_REMOTE_SERVICE_TELE_CRANK", TmuEventRemoteServiceTeleCrank.class, eMessageType.MICOM),
    TMU_EVENT_REMOTE_SERVICE_TELE_HEAT(34622, "TMU_EVENT_REMOTE_SERVICE_TELE_HEAT", TmuEventRemoteServiceTeleHeat.class, eMessageType.MICOM),
    TMU_EVENT_SIGNAL_STATUS(34623, "TMU_EVENT_SIGNAL_STATUS", TmuEventSignalStatus.class, eMessageType.MICOM),
    TMU_EVENT_RHEOSTAT_STATE(34624, "TMU_EVENT_RHEOSTAT_STATE", TmuEventRheostatState.class, eMessageType.MICOM),
    TMU_EVENT_VI_STATUS(34625, "TMU_EVENT_VI_STATUS", TmuEventViStatus.class, eMessageType.MICOM),
    TMU_EVENT_B_CAN_STATUS(34626, "TMU_EVENT_B_CAN_STATUS", TmuEventBCanStatus.class, eMessageType.MICOM),
    TMU_EVENT_REAR_SEAT_REMIND_ALARM(34627, "TMU_EVENT_REAR_SEAT_REMIND_ALARM", TmuEventRearSeatRemindAlarm.class, eMessageType.MICOM),
    TMU_EVENT_CAN_SLEEP_STATUS(34628, "TMU_EVENT_CAN_SLEEP_STATUS", TmuEventCanSleepStatus.class, eMessageType.MICOM),
    TMU_EVENT_BCM_ARM_STATUS(34629, "TMU_EVENT_BCM_ARM_STATUS", TmuEvnetBcmArmStatus.class, eMessageType.MICOM),
    TMU_EVENT_C_CAN_DATA_AAF11(34817, "TMU_EVENT_C_CAN_DATA_AAF11", TmuEventCCanDataAAF11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_ACU11(34818, "TMU_EVENT_C_CAN_DATA_ACU11", TmuEventCCanDataACU11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_ACU13(34819, "TMU_EVENT_C_CAN_DATA_ACU13", TmuEventCCanDataACU13.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS5(34820, "TMU_EVENT_C_CAN_DATA_BMS5", TmuEventCCanDataBMS5.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS8(35008, "TMU_EVENT_C_CAN_DATA_BMS8", TmuEventCCanDataBMS8.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS9(35009, "TMU_EVENT_C_CAN_DATA_BMS9", TmuEventCCanDataBMS9.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_DATC3(35010, "TMU_EVENT_P_CAN_DATA_DATC3", TmuEventPCanDataDATC3.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_SPAS11(35011, "TMU_EVENT_C_CAN_DATA_SPAS11", TmuEventCCanDataSPAS11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_SPAS12(35012, "TMU_EVENT_C_CAN_DATA_SPAS12", TmuEventCCanDataSPAS12.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU3(35013, "TMU_EVENT_C_CAN_DATA_HCU3", TmuEventCCanDataHCU3.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_OPU1(35014, "TMU_EVENT_C_CAN_DATA_OPU1", TmuEventCCanDataOPU1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_OPU2(35015, "TMU_EVENT_C_CAN_DATA_OPU2", TmuEventCCanDataOPU2.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU1(35016, "TMU_EVENT_C_CAN_DATA_MCU1", TmuEventCCanDataMCU1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU6(35017, "TMU_EVENT_C_CAN_DATA_MCU6", TmuEventCCanDataMCU6.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_ESP11(35018, "TMU_EVENT_P_CAN_DATA_ESP11", TmuEventPCanDataESP11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCU_DCT13(35019, "TMU_EVENT_P_CAN_DATA_TCU_DCT13", TmuEventPCanDataTcuDCT13.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCU_DCT14(35020, "TMU_EVENT_P_CAN_DATA_TCU_DCT14", TmuEventPCanDataTcuDCT14.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_OBC11(35021, "TMU_EVENT_P_CAN_DATA_OBC11", TmuEventPCanDataOBC11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_LDWS1(35022, "TMU_EVENT_P_CAN_DATA_LDWS1", TmuEventPCanDataLDWS1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS20(34821, "TMU_EVENT_C_CAN_DATA_BMS20", TmuEventCCanDataBMS20.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS21(34822, "TMU_EVENT_C_CAN_DATA_BMS21", TmuEventCCanDataBMS21.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_CGW1(34823, "TMU_EVENT_C_CAN_DATA_CGW1", TmuEventCCanDataCGW1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EPB11(34824, "TMU_EVENT_C_CAN_DATA_EPB11", TmuEventCCanDataEPB11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HEV_CP1(34826, "TMU_EVENT_C_CAN_DATA_HEV_CP1", TmuEventCCanDataHEV_CP1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HEV_CP2(34827, "TMU_EVENT_C_CAN_DATA_HEV_CP2", TmuEventCCanDataHEV_CP2.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HEV_CP5(34828, "TMU_EVENT_C_CAN_DATA_HEV_CP5", TmuEventCCanDataHEV_CP5.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TPMS11(34829, "TMU_EVENT_C_CAN_DATA_TPMS11", TmuEventCCanDataTPMS11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_DATC1(34830, "TMU_EVENT_C_CAN_DATA_DATC1", TmuEventCCanDataDATC1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_DATC3(34831, "TMU_EVENT_C_CAN_DATA_DATC3", TmuEventCCanDataDATC3.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_DATC5(34832, "TMU_EVENT_C_CAN_DATA_DATC5", TmuEventCCanDataDATC5.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BAT11(34833, "TMU_EVENT_C_CAN_DATA_BAT11", TmuEventCCanDataBAT11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EMS1(34834, "TMU_EVENT_C_CAN_DATA_EMS1", TmuEventCCanDataEMS1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EMS2(34835, "TMU_EVENT_C_CAN_DATA_EMS2", TmuEventCCanDataEMS2.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EMS3(34836, "TMU_EVENT_C_CAN_DATA_EMS3", TmuEventCCanDataEMS3.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EMS6(34837, "TMU_EVENT_C_CAN_DATA_EMS6", TmuEventCCanDataEMS6.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EWP1(34838, "TMU_EVENT_C_CAN_DATA_EWP1", TmuEventCCanDataEWP1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU1(34839, "TMU_EVENT_C_CAN_DATA_HCU1", TmuEventCCanDataHCU1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU12(34840, "TMU_EVENT_C_CAN_DATA_HCU12", TmuEventCCanDataHCU12.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU20(34841, "TMU_EVENT_C_CAN_DATA_HCU20", TmuEventCCanDataHCU20.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU21(34842, "TMU_EVENT_C_CAN_DATA_HCU21", TmuEventCCanDataHCU21.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU23(34843, "TMU_EVENT_C_CAN_DATA_HCU23", TmuEventCCanDataHCU23.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU5(34845, "TMU_EVENT_C_CAN_DATA_HCU5", TmuEventCCanDataHCU5.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_LDC1(34846, "TMU_EVENT_C_CAN_DATA_LDC1", TmuEventCCanDataLDC1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU2(34848, "TMU_EVENT_C_CAN_DATA_MCU2", TmuEventCCanDataMCU2.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU20(34849, "TMU_EVENT_C_CAN_DATA_MCU20", TmuEventCCanDataMCU20.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU3(34850, "TMU_EVENT_C_CAN_DATA_MCU3", TmuEventCCanDataMCU3.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_OBC1(34851, "TMU_EVENT_C_CAN_DATA_OBC1", TmuEventCCanDataOBC1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_ODS11(34852, "TMU_EVENT_C_CAN_DATA_ODS11", TmuEventCCanDataODS11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCU11(34854, "TMU_EVENT_C_CAN_DATA_TCU11", TmuEventCCanDataTCU11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCU15(34855, "TMU_EVENT_C_CAN_DATA_TCU15", TmuEventCCanDataTCU15.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCU16(34856, "TMU_EVENT_C_CAN_DATA_TCU16", TmuEventCCanDataTCU16.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_EBS1(34857, "TMU_EVENT_C_CAN_DATA_EBS1", TmuEventCCanDataEBS1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCS13(34859, "TMU_EVENT_C_CAN_DATA_TCS13", TmuEventCCanDataTCS13.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCS15(34860, "TMU_EVENT_C_CAN_DATA_TCS15", TmuEventCCanDataTCS15.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_WHL_PUL11(34861, "TMU_EVENT_C_CAN_DATA_WHL_PUL11", TmuEventCCanDataWHL_PUL11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_WHL_SPD11(34862, "TMU_EVENT_C_CAN_DATA_WHL_SPD11", TmuEventCCanDataWHL_SPD11.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_BMS22(34863, "TMU_EVENT_C_CAN_DATA_BMS22", TmuEventCCanDataBMS22.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU13(34864, "TMU_EVENT_C_CAN_DATA_HCU13", TmuEventCCanDataHCU13.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU22(34865, "TMU_EVENT_C_CAN_DATA_HCU22", TmuEventCCanDataHCU22.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU24(34866, "TMU_EVENT_C_CAN_DATA_HCU24", TmuEventCCanDataHCU24.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_HCU25(34867, "TMU_EVENT_C_CAN_DATA_HCU25", TmuEventCCanDataHCU25.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU21(34868, "TMU_EVENT_C_CAN_DATA_MCU21", TmuEventCCanDataMCU21.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_MCU22(34869, "TMU_EVENT_C_CAN_DATA_MCU22", TmuEventCCanDataMCU22.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCU1(34870, "TMU_EVENT_C_CAN_DATA_TCU1", TmuEventCCanDataTCU1.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCU5(34871, "TMU_EVENT_C_CAN_DATA_TCU5", TmuEventCCanDataTCU5.class, eMessageType.CAN),
    TMU_EVENT_C_CAN_DATA_TCU6(34872, "TMU_EVENT_C_CAN_DATA_TCU6", TmuEventCCanDataTCU6.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_WHL_PUL11(34896, "TMU_EVENT_P_CAN_DATA_WHL_PUL11", TmuEventPCanDataWhlPul11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_WHL_SPD11(34897, "TMU_EVENT_P_CAN_DATA_WHL_SPD11", TmuEventPCanDataWhlSpd11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW1(34898, "TMU_EVENT_P_CAN_DATA_CGW1", TmuEventPCanDataCGW1.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW_CP1(34899, "TMU_EVENT_P_CAN_DATA_CGW_CP1", TmuEventPCanDataCGWCP1.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW_CP2(34900, "TMU_EVENT_P_CAN_DATA_CGW_CP2", TmuEventPCanDataCGWCP2.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW_CP3(34901, "TMU_EVENT_P_CAN_DATA_CGW_CP3", TmuEventPCanDataCGWCP3.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW_CP5(34902, "TMU_EVENT_P_CAN_DATA_CGW_CP5", TmuEventPCanDataCGWCP5.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW_CP6(34903, "TMU_EVENT_P_CAN_DATA_CGW_CP6", TmuEventPCanDataCGWCP6.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EPB11(34904, "TMU_EVENT_P_CAN_DATA_EPB11", TmuEventPCanDataEPB11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_GST1(34905, "TMU_EVENT_P_CAN_DATA_GST1", TmuEventPCanDataGST1.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_SAS11(34906, "TMU_EVENT_P_CAN_DATA_SAS11", TmuEventPCanDataSAS11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_SCC12(34907, "TMU_EVENT_P_CAN_DATA_SCC12", TmuEventPCanDataSCC12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CGW_TPMS11(34908, "TMU_EVENT_P_CAN_DATA_CGW_TPMS11", TmuEventPCanDataCGWTPMS11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_DATC12(34909, "TMU_EVENT_P_CAN_DATA_DATC12", TmuEventPCanDataDATC12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_DATC13(34910, "TMU_EVENT_P_CAN_DATA_DATC13", TmuEventPCanDataDATC13.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_FATC11(34911, "TMU_EVENT_P_CAN_DATA_FATC11", TmuEventPCanDataFATC11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_BAT11(34912, "TMU_EVENT_P_CAN_DATA_BAT11", TmuEventPCanDataBAT11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS11(34913, "TMU_EVENT_P_CAN_DATA_EMS11", TmuEventPCanDataEMS11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS12(34914, "TMU_EVENT_P_CAN_DATA_EMS12", TmuEventPCanDataEMS12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS14(34915, "TMU_EVENT_P_CAN_DATA_EMS14", TmuEventPCanDataEMS14.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS15(34916, "TMU_EVENT_P_CAN_DATA_EMS15", TmuEventPCanDataEMS15.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS16(34917, "TMU_EVENT_P_CAN_DATA_EMS16", TmuEventPCanDataEMS16.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS19(34918, "TMU_EVENT_P_CAN_DATA_EMS19", TmuEventPCanDataEMS19.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS20(34919, "TMU_EVENT_P_CAN_DATA_EMS20", TmuEventPCanDataEMS20.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMS_H12(34920, "TMU_EVENT_P_CAN_DATA_EMS_H12", TmuEventPCanDataEMSH12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMSV11(34921, "TMU_EVENT_P_CAN_DATA_EMSV11", TmuEventPCanDataEMSV11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_EMSV12(34922, "TMU_EVENT_P_CAN_DATA_EMSV12", TmuEventPCanDataEMSV12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_ENG_FRZ_FRM12(34923, "TMU_EVENT_P_CAN_DATA_ENG_FRZ_FRM12", TmuEventPCanDataEngFrzFrm12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCS11(34925, "TMU_EVENT_P_CAN_DATA_TCS11", TmuEventPCanDataTCS11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCS13(34926, "TMU_EVENT_P_CAN_DATA_TCS13", TmuEventPCanDataTCS13.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCS15(34927, "TMU_EVENT_P_CAN_DATA_TCS15", TmuEventPCanDataTCS15.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCU11(34932, "TMU_EVENT_P_CAN_DATA_TCU11", TmuEventPCanDataTCU11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCU12(34933, "TMU_EVENT_P_CAN_DATA_TCU12", TmuEventPCanDataTCU12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_TCU13(34934, "TMU_EVENT_P_CAN_DATA_TCU13", TmuEventPCanDataTCU13.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CLU11(34935, "TMU_EVENT_P_CAN_DATA_CLU11", TmuEventPCanDataCLU11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CLU12(34936, "TMU_EVENT_P_CAN_DATA_CLU12", TmuEventPCanDataCLU12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_CLU13(34937, "TMU_EVENT_P_CAN_DATA_CLU13", TmuEventPCanDataCLU13.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_LKAS11(34938, "TMU_EVENT_P_CAN_DATA_LKAS11", TmuEventPCanDataLKAS11.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_ESP12(34939, "TMU_EVENT_P_CAN_DATA_ESP12", TmuEventPCanDataESP12.class, eMessageType.CAN),
    TMU_EVENT_P_CAN_DATA_MDPS11(34940, "TMU_EVENT_P_CAN_DATA_MDPS11", TmuEventPCanDataMDPS11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_ABS11(34941, "TMU_EVENT_HS_CAN_DATA_ABS11", TmuEventHSCanDataABS11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_AEB11(34942, "TMU_EVENT_HS_CAN_DATA_AEB11", TmuEventHSCanDataAEB11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_AFLS11(34943, "TMU_EVENT_HS_CAN_DATA_AFLS11", TmuEventHSCanDataAFLS11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CGW_USM1(34944, "TMU_EVENT_HS_CAN_DATA_CGW_USM1", TmuEventHSCanDataCgwUsm1.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CGW2(34945, "TMU_EVENT_HS_CAN_DATA_CGW2", TmuEventHSCanDataCGW2.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CGW4(34946, "TMU_EVENT_HS_CAN_DATA_CGW4", TmuEventHSCanDataCGW4.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CGW5(34947, "TMU_EVENT_HS_CAN_DATA_CGW5", TmuEventHSCanDataCGW5.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CLU14(34948, "TMU_EVENT_HS_CAN_DATA_CLU14", TmuEventHSCanDataCLU14.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CLU15(34949, "TMU_EVENT_HS_CAN_DATA_CLU15", TmuEventHSCanDataCLU15.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_CLU16(34950, "TMU_EVENT_HS_CAN_DATA_CLU16", TmuEventHSCanDataCLU16.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_DATC11(34951, "TMU_EVENT_HS_CAN_DATA_DATC11", TmuEventHSCanDataDATC11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EMS13(34952, "TMU_EVENT_HS_CAN_DATA_EMS13", TmuEventHSCanDataEMS13.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EMS21(34953, "TMU_EVENT_HS_CAN_DATA_EMS21", TmuEventHSCanDataEMS21.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EMSV13(34954, "TMU_EVENT_HS_CAN_DATA_EMSV13", TmuEventHSCanDataEMSV13.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EMSV14(34955, "TMU_EVENT_HS_CAN_DATA_EMSV14", TmuEventHSCanDataEMSV14.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EMSV15(34956, "TMU_EVENT_HS_CAN_DATA_EMSV15", TmuEventHSCanDataEMSV15.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_LCA11(34957, "TMU_EVENT_HS_CAN_DATA_LCA11", TmuEventHSCanDataLCA11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_LKAS12(34958, "TMU_EVENT_P_CAN_DATA_LKAS12", TmuEventHSCanDataLKAS12.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_MDPS12(34959, "TMU_EVENT_HS_CAN_DATA_MDPS12", TmuEventHSCanDataMDPS12.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_PAS11(34960, "TMU_EVENT_HS_CAN_DATA_PAS11", TmuEventHSCanDataPAS11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_SCC11(34961, "TMU_EVENT_HS_CAN_DATA_SCC11", TmuEventHSCanDataSCC11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VSM11(34962, "TMU_EVENT_HS_CAN_DATA_VSM11", TmuEventHSCanDataVSM11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_YRS11(34963, "TMU_EVENT_HS_CAN_DATA_YRS11", TmuEventHSCanDataYRS11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_YRS12(34964, "TMU_EVENT_HS_CAN_DATA_YRS12", TmuEventHSCanDataYRS12.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_ECS11(34965, "TMU_EVENT_HS_CAN_DATA_ECS11", TmuEventHSCanDataECS11.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS7(34966, "TMU_EVENT_HS_CAN_DATA_BMS7", TmuEventHSCanDataBMS7.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS20(34967, "TMU_EVENT_HS_CAN_DATA_BMS20", TmuEventHSCanDataBMS20.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS21(34968, "TMU_EVENT_HS_CAN_DATA_BMS21", TmuEventHSCanDataBMS21.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS22(34969, "TMU_EVENT_HS_CAN_DATA_BMS22", TmuEventHSCanDataBMS22.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS23(34970, "TMU_EVENT_HS_CAN_DATA_BMS23", TmuEventHSCanDataBMS23.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS24(34971, "TMU_EVENT_HS_CAN_DATA_BMS24", TmuEventHSCanDataBMS24.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EVCP1(34972, "TMU_EVENT_HS_CAN_DATA_EVCP1", TmuEventHSCanDataEVCP1.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EVCP2(34973, "TMU_EVENT_HS_CAN_DATA_EVCP2", TmuEventHSCanDataEVCP2.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EVCP5(34974, "TMU_EVENT_HS_CAN_DATA_EVCP5", TmuEventHSCanDataEVCP5.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_DATC1(34975, "TMU_EVENT_HS_CAN_DATA_DATC1", TmuEventHSCanDataDATC1.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_DATC_HU_PE_01(34992, "TMU_EVENT_HS_CAN_DATA_DATC_HU_PE_01", TmuEventHSCanDataDatcHuPe01.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_DATC_HU_PE_02(34993, "TMU_EVENT_HS_CAN_DATA_DATC_HU_PE_02", TmuEventHSCanDataDatcHuPe02.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_MCU3(34994, "TMU_EVENT_HS_CAN_DATA_MCU3", TmuEventHSCanDataMCU3.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_MCU20(34995, "TMU_EVENT_HS_CAN_DATA_MCU20", TmuEventHSCanDataMCU20.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_MCU21(34996, "TMU_EVENT_HS_CAN_DATA_MCU21", TmuEventHSCanDataMCU21.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_MCU22(34997, "TMU_EVENT_HS_CAN_DATA_MCU21", TmuEventHSCanDataMCU22.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_OBC2(34998, "TMU_EVENT_HS_CAN_DATA_OBC2", TmuEventHSCanDataOBC2.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_OBC3(34999, "TMU_EVENT_HS_CAN_DATA_OBC3", TmuEventHSCanDataOBC3.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_SCU1(35000, "TMU_EVENT_HS_CAN_DATA_SCU1", TmuEventHSCanDataSCU1.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VCU1(35001, "TMU_EVENT_HS_CAN_DATA_VCU1", TmuEventHSCanDataVCU1.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VCU2(35002, "TMU_EVENT_HS_CAN_DATA_VCU2", TmuEventHSCanDataVCU2.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VCU3(35003, "TMU_EVENT_HS_CAN_DATA_VCU3", TmuEventHSCanDataVCU3.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VCU5(35004, "TMU_EVENT_HS_CAN_DATA_VCU5", TmuEventHSCanDataVCU5.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VCU20(35005, "TMU_EVENT_HS_CAN_DATA_VCU20", TmuEventHSCanDataVCU20.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_VCU12(35006, "TMU_EVENT_HS_CAN_DATA_VCU12", TmuEventHSCanDataVCU12.class, eMessageType.CAN),
    TMU_CTRL_C_CAN_DATA_TMU11(2209, "TMU_CTRL_C_CAN_DATA_TMU11", TmuCtrlCCanDataTMU11.class, eMessageType.CAN),
    TMU_CTRL_C_CAN_DATA_TMU13(2210, "TMU_CTRL_C_CAN_DATA_TMU13", TmuCtrlCCanDataTMU13.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS14(35025, "TMU_EVENT_HS_CAN_DATA_BMS14", TmuEventHSCanDataBMS14.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_BMS15(35026, "TMU_EVENT_HS_CAN_DATA_BMS15", TmuEventHSCanDataBMS15.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_EWP2(35027, "TMU_EVENT_HS_CAN_DATA_EWP2", TmuEventHSCanDataEWP2.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_OBC5(35028, "TMU_EVENT_HS_CAN_DATA_OBC5", TmuEventHSCanDataOBC5.class, eMessageType.CAN),
    TMU_EVENT_HS_CAN_DATA_DATC2(35029, "TMU_EVENT_HS_CAN_DATA_DATC2", TmuEventHSCanDataDATC2.class, eMessageType.CAN),
    TMU_CTRL_C_CAN_DATA_TMU16(2213, "TMU_CTRL_C_CAN_DATA_TMU16", TmuCtrlCCanDataTMU16.class, eMessageType.CAN),
    TMU_CTRL_C_CAN_DATA_TMU1(2214, "TMU_CTRL_C_CAN_DATA_TMU1", TmuCtrlCCanDataTMU1.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_BCMMSG17(35073, "TMU_EVENT_B_CAN_DATA_BCMMSG17", TmuEventBCanDataBCMmsg17.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_BCMMSG18(35074, "TMU_EVENT_B_CAN_DATA_BCMMSG18", TmuEventBCanDataBCMmsg18.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_SMKMSG18(35075, "TMU_EVENT_B_CAN_DATA_SMKMSG18", TmuEventBCanDataSMKmsg18.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_DDMMSG09(35076, "TMU_EVENT_B_CAN_DATA_DDMMSG09", TmuEventBCanDataDDMmsg09.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_ADMMSG09(35077, "TMU_EVENT_B_CAN_DATA_ADMMSG09", TmuEventBCanDataADMmsg09.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_SJBMSG05(35078, "TMU_EVENT_B_CAN_DATA_SJBMSG05", TmuEventBCanDataSJBmsg05.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_SMKMSG19(35079, "TMU_EVENT_B_CAN_DATA_SMKMSG19", TmuEventBCanDataSMKMSG19.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_BCMMSG19(35080, "TMU_EVENT_B_CAN_DATA_BCMMSG19", TmuEventBCanDataBCMmsg19.class, eMessageType.CAN),
    TMU_EVENT_B_CAN_DATA_BCMMSG24(35081, "TMU_EVENT_B_CAN_DATA_BCMMSG24", TmuEventBCanDataBCMmsg24.class, eMessageType.CAN),
    TMU_CTRL_B_CAN_DATA_IBOXMSG01(2465, "TMU_CTRL_B_CAN_DATA_IBOXMSG01", TmuCtrlBCanDataIBOXmsg01.class, eMessageType.CAN),
    TMU_CTRL_B_CAN_DATA_IBOXMSG05(2466, "TMU_CTRL_B_CAN_DATA_IBOXMSG05", TmuCtrlBCanDataIBOXmsg05.class, eMessageType.CAN),
    WATCHDOG_CAN_ERROR(34550, "WATCHDOG_CAN_ERROR", WatchdogCanError.class, eMessageType.MICOM),
    ECALL_STATUS_EVENT(33634, "ECALL_STATUS_EVENT", eCallStatusEvent.class, eMessageType.MICOM),
    TCU_TYPE_EVENT(33635, "TCU_TYPE_EVENT", TcuTypeEvent.class, eMessageType.CAN),
    HU_TMU_E_02(HvacManager.HVAC_PE04_DiagMode, "HU_TMU_E_02", HuTmuE02.class, eMessageType.CAN),
    HU_TMU_P_01(HvacManager.HVAC_PE04_AqsLevelOut, "HU_TMU_P_01", HuTmuP01.class, eMessageType.CAN),
    HU_TMU_P_02(HvacManager.HVAC_PE04_CO2OnOffStatus, "HU_TMU_P_02", HuTmuP02.class, eMessageType.CAN),
    TMC_COUNTRY_CODE_DECODE_STATUS(337, "TMC_COUNTRY_CODE_DECODE_STATUS", TmcCountryCodeDecodeStatus.class, eMessageType.MICOM),
    HU_NAVI_E_00(CanTpId.ID_DMB_CLU, "HU_NAVI_E_00", HuNaviE00.class, eMessageType.CAN),
    GW_WARNING_PE_02(34030, "GW_WARNING_PE_02", GwWarningPe02.class, eMessageType.CAN),
    HU_TMU_PE_01(HvacManager.HVAC_PE04_SelfDiagDisp, "HU_TMU_PE_01", HuTmuPe01.class, eMessageType.CAN),
    ETC_HW_RESET_RESPONSE(33146, "ETC_HW_RESET_RESPONSE", EtcHwResetResponse.class, eMessageType.MICOM),
    CAN_HU_NAVI_E_01_EVT(1053, "CAN_HU_NAVI_E_01_EVT", CanHuNaviE01Evt.class, eMessageType.CAN);
    
    private static HashMap<Integer, eIVIMessage> mIviMsgMap;
    Class cls;

    /* renamed from: id */
    int f21id;
    eMessageType messageType;
    String str;

    public enum eMessageType {
        private static final /* synthetic */ eMessageType[] $VALUES = null;
        public static final eMessageType CAN = null;
        public static final eMessageType MICOM = null;
        public static final eMessageType MPDT = null;
        public static final eMessageType TYPE_ERROR = null;

        private eMessageType(String str, int i) {
        }

        public static eMessageType valueOf(String name) {
            return (eMessageType) Enum.valueOf(eMessageType.class, name);
        }

        public static eMessageType[] values() {
            return (eMessageType[]) $VALUES.clone();
        }

        static {
            MICOM = new eMessageType("MICOM", 0);
            CAN = new eMessageType("CAN", 1);
            MPDT = new eMessageType("MPDT", 2);
            TYPE_ERROR = new eMessageType("TYPE_ERROR", 3);
            $VALUES = new eMessageType[]{MICOM, CAN, MPDT, TYPE_ERROR};
        }
    }

    static {
        mIviMsgMap = new HashMap<>();
    }

    private eIVIMessage(int id, String str2, Class cls2, eMessageType type) {
        this.f21id = id;
        this.str = str2;
        this.cls = cls2;
        this.messageType = type;
    }

    public int getID() {
        return this.f21id;
    }

    public eMessageType getType() {
        return this.messageType;
    }

    public static String getName(int id) {
        eIVIMessage[] arr$;
        for (eIVIMessage msg : values()) {
            if (msg.f21id == id) {
                return msg.str;
            }
        }
        return IviUpgrade.STR_BLANK;
    }

    public static eMessageType getType(int id) {
        eIVIMessage[] arr$;
        for (eIVIMessage msg : values()) {
            if (msg.f21id == id) {
                return msg.messageType;
            }
        }
        return eMessageType.TYPE_ERROR;
    }

    public static eIVIMessage getEClass(int id) {
        eIVIMessage[] arr$;
        eIVIMessage m = (eIVIMessage) mIviMsgMap.get(Integer.valueOf(id));
        if (m != null) {
            return m;
        }
        for (eIVIMessage msg : values()) {
            if (msg.f21id == id) {
                m = msg;
            }
        }
        if (m != null) {
            mIviMsgMap.put(Integer.valueOf(id), m);
        }
        return m;
    }

    public static int[] getCanIds() {
        eIVIMessage[] arr$;
        ArrayList<Integer> list = new ArrayList<>();
        for (eIVIMessage msg : values()) {
            if (msg.messageType == eMessageType.CAN) {
                list.add(Integer.valueOf(msg.f21id));
            }
        }
        if (list.size() <= 0) {
            return null;
        }
        int[] canIds = new int[list.size()];
        for (int i = 0; i < canIds.length; i++) {
            canIds[i] = ((Integer) list.get(i)).intValue();
        }
        return canIds;
    }
}
