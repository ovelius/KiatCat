package com.lge.ivi.app;

public class MetaInfo {
    public static final String APP_MEDIA_TYPE = "com.lge.ivi.app.media.type";
    public static final String APP_TYPE = "com.lge.ivi.app.type";
    public static final String DISP_TYPE = "com.lge.ivi.power.disp";
    public static final String EXTRA_APP_MEDIA_TYPE_AUX = "AUX";
    public static final String EXTRA_APP_MEDIA_TYPE_BT_STREAM = "BT_STREAM";
    public static final String EXTRA_APP_MEDIA_TYPE_CD = "CD";
    public static final String EXTRA_APP_MEDIA_TYPE_DMB = "DMB";
    public static final String EXTRA_APP_MEDIA_TYPE_IPOD = "IPOD";
    public static final String EXTRA_APP_MEDIA_TYPE_MYMUSIC = "MYMUSIC";
    public static final String EXTRA_APP_MEDIA_TYPE_RADIO = "RADIO";
    public static final String EXTRA_APP_MEDIA_TYPE_USB = "USB";
    public static final String EXTRA_APP_MEDIA_TYPE_VIDEO = "VIDEO";
    public static final String EXTRA_APP_TYPE_ANDROID_AUTO = "ANDROID_AUTO";
    public static final String EXTRA_APP_TYPE_CAMERA = "CAMERA";
    public static final String EXTRA_APP_TYPE_CAMERA_OVERLAY = "CAMERA_OVERLAY";
    public static final String EXTRA_APP_TYPE_CARLIFE = "CARLIFE";
    public static final String EXTRA_APP_TYPE_CARPLAY = "CARPLAY";
    public static final String EXTRA_APP_TYPE_CLIMATE = "CLIMATE";
    public static final String EXTRA_APP_TYPE_CUSTOM_KEY = "CUSTOM_KEY";
    public static final String EXTRA_APP_TYPE_HOME = "HOME";
    public static final String EXTRA_APP_TYPE_INFO = "INFO";
    public static final String EXTRA_APP_TYPE_LEGAL = "LEGAL";
    public static final String EXTRA_APP_TYPE_MEDIA = "MEDIA";
    public static final String EXTRA_APP_TYPE_MEDIAGATE = "MEDIAGATE";
    public static final String EXTRA_APP_TYPE_MEDIA_SUB = "MEDIA_SUB";
    public static final String EXTRA_APP_TYPE_MIRRORLINK = "MIRRORLINK";
    public static final String EXTRA_APP_TYPE_NAVI = "NAVI";
    public static final String EXTRA_APP_TYPE_OTHER = "OTHER";
    public static final String EXTRA_APP_TYPE_PHONE = "PHONE";
    public static final String EXTRA_APP_TYPE_POWER_OFF = "POWER_OFF";
    public static final String EXTRA_APP_TYPE_SETTING = "SETTING";
    public static final String EXTRA_APP_TYPE_SETTING_SUB = "SETTING_SUB";
    public static final String EXTRA_APP_TYPE_TELEMATICS = "TELEMATICS";
    public static final String EXTRA_APP_TYPE_TELEMATICS_CALL = "TELEMATICS_CALL";
    public static final String EXTRA_APP_TYPE_USB_GALLERY = "USB_GALLERY";
    public static final String EXTRA_APP_TYPE_VMEMO = "VMEMO";
    public static final String EXTRA_APP_TYPE_VR_TTS = "VR_TTS";
    public static final String EXTRA_DISP_TYPE_OFF = "OFF";
    public static final String EXTRA_DISP_TYPE_ON = "ON";

    public static boolean isCameraType(String appType) {
        return EXTRA_APP_TYPE_CAMERA.equals(appType) || EXTRA_APP_TYPE_CAMERA_OVERLAY.equals(appType);
    }

    public static boolean isSettingType(String appType) {
        return EXTRA_APP_TYPE_SETTING.equals(appType) || EXTRA_APP_TYPE_SETTING_SUB.equals(appType);
    }
}
