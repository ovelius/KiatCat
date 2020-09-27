package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe05Evt extends IVIMessage {
    public int huCameraOsdOnOff = -1;
    public int huDistanceUnit = -1;
    public int huLanguageInfo = -1;
    public int huLanguageInfoOnOff = -1;
    public int huMuteStatus = -1;
    public int huNaniCamSettingStatus = -1;
    public int huNaviDisp = -1;
    public int huNaviOnOff = -1;
    public int huNaviStatus = -1;
    public int huVolumeStatus = -1;

    public static final class HuCameraOsdOnOff {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f557ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuDistanceUnit {
        public static final int INVALID = 3;
        public static final int KILOMETER = 1;
        public static final int MILE = 2;
        public static final int RESERVED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 1:
                    return "KILOMETER";
                case 2:
                    return "MILE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuLanguageInfo {
        public static final int ARABIC = 8;
        public static final int CHINESS_CANTONESE = 5;
        public static final int CHINESS_MANDARIN = 4;
        public static final int CZECH = 9;
        public static final int DANISH = 10;
        public static final int DUTCH = 13;
        public static final int ENGLISH_UK = 3;
        public static final int ENGLISH_US = 2;
        public static final int FRENCH_EU = 6;
        public static final int FRENCH_US = 20;
        public static final int GERMAN = 11;
        public static final int INVALID = 255;
        public static final int ITALIAN = 12;
        public static final int KOREA = 1;
        public static final int OFF = 0;
        public static final int POLISH = 14;
        public static final int PORTUGUESE = 15;
        public static final int RUSSAIN = 16;
        public static final int SLOVAK = 17;
        public static final int SPANISH_EU = 7;
        public static final int SPANISH_US = 21;
        public static final int SWEDISH = 18;
        public static final int TURKISH = 19;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "KOREA";
                case 2:
                    return "ENGLISH_US";
                case 3:
                    return "ENGLISH_UK";
                case 4:
                    return "CHINESS_MANDARIN";
                case 5:
                    return "CHINESS_CANTONESE";
                case 6:
                    return "FRENCH_EU";
                case 7:
                    return "SPANISH_EU";
                case 8:
                    return "ARABIC";
                case 9:
                    return "CZECH";
                case 10:
                    return "DANISH";
                case 11:
                    return "GERMAN";
                case 12:
                    return "ITALIAN";
                case 13:
                    return "DUTCH";
                case 14:
                    return "POLISH";
                case 15:
                    return "PORTUGUESE";
                case 16:
                    return "RUSSAIN";
                case 17:
                    return "SLOVAK";
                case 18:
                    return "SWEDISH";
                case 19:
                    return "TURKISH";
                case 20:
                    return "FRENCH_US";
                case 21:
                    return "SPANISH_US";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuLanguageInfoOnOff {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f558ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuMuteStatus {
        public static final int INVALID = 3;
        public static final int MUTE_ON = 1;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "MUTE_ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuNaniCamSettingStatus {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuNaviDisp {
        public static final int INVALID = 3;
        public static final int NAVI = 1;
        public static final int NON_NAVI = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NON_NAVI";
                case 1:
                    return MetaInfo.EXTRA_APP_TYPE_NAVI;
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuNaviOnOff {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f559ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuNaviStatus {
        public static final int BOOTING = 0;
        public static final int INVALID = 3;
        public static final int NORMAL_OPERATION = 1;
        public static final int NO_SDCARD = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "BOOTING";
                case 1:
                    return "NORMAL_OPERATION";
                case 2:
                    return "NO_SDCARD";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuVolumeStatus {
        public static final int INVALID = 63;

        public static String valueToString(int i) {
            switch (i) {
                case 63:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.huLanguageInfo & 255);
        bArr[1] = (byte) ((this.huVolumeStatus & 63) << 2);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.huMuteStatus & 3) << 0)));
        bArr[2] = (byte) ((this.huNaviOnOff & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.huDistanceUnit & 3) << 4)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.huNaviStatus & 3) << 2)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.huNaviDisp & 3) << 0)));
        bArr[3] = (byte) ((this.huCameraOsdOnOff & 3) << 2);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.huLanguageInfoOnOff & 3) << 0)));
        bArr[4] = (byte) (this.huNaniCamSettingStatus & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_05_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huLanguageInfo = 255;
        this.huVolumeStatus = 63;
        this.huMuteStatus = 3;
        this.huNaviOnOff = 3;
        this.huDistanceUnit = 3;
        this.huNaviStatus = 3;
        this.huNaviDisp = 3;
        this.huCameraOsdOnOff = 3;
        this.huLanguageInfoOnOff = 3;
        this.huNaniCamSettingStatus = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe05Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huLanguageInfo = (bArr[0] >>> 0) & 255;
        this.huVolumeStatus = (bArr[1] >>> 2) & 63;
        this.huMuteStatus = (bArr[1] >>> 0) & 3;
        this.huNaviOnOff = (bArr[2] >>> 6) & 3;
        this.huDistanceUnit = (bArr[2] >>> 4) & 3;
        this.huNaviStatus = (bArr[2] >>> 2) & 3;
        this.huNaviDisp = (bArr[2] >>> 0) & 3;
        this.huCameraOsdOnOff = (bArr[3] >>> 2) & 3;
        this.huLanguageInfoOnOff = (bArr[3] >>> 0) & 3;
        this.huNaniCamSettingStatus = (bArr[4] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huLanguageInfo = parcel.readInt();
        this.huVolumeStatus = parcel.readInt();
        this.huMuteStatus = parcel.readInt();
        this.huNaviOnOff = parcel.readInt();
        this.huDistanceUnit = parcel.readInt();
        this.huNaviStatus = parcel.readInt();
        this.huNaviDisp = parcel.readInt();
        this.huCameraOsdOnOff = parcel.readInt();
        this.huLanguageInfoOnOff = parcel.readInt();
        this.huNaniCamSettingStatus = parcel.readInt();
    }

    public CanCluPe05Evt setHuCameraOsdOnOff(int i) {
        this.huCameraOsdOnOff = i;
        return this;
    }

    public CanCluPe05Evt setHuDistanceUnit(int i) {
        this.huDistanceUnit = i;
        return this;
    }

    public CanCluPe05Evt setHuLanguageInfo(int i) {
        this.huLanguageInfo = i;
        return this;
    }

    public CanCluPe05Evt setHuLanguageInfoOnOff(int i) {
        this.huLanguageInfoOnOff = i;
        return this;
    }

    public CanCluPe05Evt setHuMuteStatus(int i) {
        this.huMuteStatus = i;
        return this;
    }

    public CanCluPe05Evt setHuNaniCamSettingStatus(int i) {
        this.huNaniCamSettingStatus = i;
        return this;
    }

    public CanCluPe05Evt setHuNaviDisp(int i) {
        this.huNaviDisp = i;
        return this;
    }

    public CanCluPe05Evt setHuNaviOnOff(int i) {
        this.huNaviOnOff = i;
        return this;
    }

    public CanCluPe05Evt setHuNaviStatus(int i) {
        this.huNaviStatus = i;
        return this;
    }

    public CanCluPe05Evt setHuVolumeStatus(int i) {
        this.huVolumeStatus = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe05Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_05_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huLanguageInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.huLanguageInfo));
        stringBuffer.append("(" + HuLanguageInfo.valueToString(this.huLanguageInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huVolumeStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huVolumeStatus));
        stringBuffer.append("(" + HuVolumeStatus.valueToString(this.huVolumeStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huMuteStatus));
        stringBuffer.append("(" + HuMuteStatus.valueToString(this.huMuteStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huNaviOnOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.huNaviOnOff));
        stringBuffer.append("(" + HuNaviOnOff.valueToString(this.huNaviOnOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huDistanceUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.huDistanceUnit));
        stringBuffer.append("(" + HuDistanceUnit.valueToString(this.huDistanceUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huNaviStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huNaviStatus));
        stringBuffer.append("(" + HuNaviStatus.valueToString(this.huNaviStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huNaviDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.huNaviDisp));
        stringBuffer.append("(" + HuNaviDisp.valueToString(this.huNaviDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huCameraOsdOnOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.huCameraOsdOnOff));
        stringBuffer.append("(" + HuCameraOsdOnOff.valueToString(this.huCameraOsdOnOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huLanguageInfoOnOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.huLanguageInfoOnOff));
        stringBuffer.append("(" + HuLanguageInfoOnOff.valueToString(this.huLanguageInfoOnOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huNaniCamSettingStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huNaniCamSettingStatus));
        stringBuffer.append("(" + HuNaniCamSettingStatus.valueToString(this.huNaniCamSettingStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe05Evt canCluPe05Evt = (CanCluPe05Evt) iVIMessage;
            if (canCluPe05Evt.huLanguageInfo >= 0) {
                this.huLanguageInfo = canCluPe05Evt.huLanguageInfo;
            }
            if (canCluPe05Evt.huVolumeStatus >= 0) {
                this.huVolumeStatus = canCluPe05Evt.huVolumeStatus;
            }
            if (canCluPe05Evt.huMuteStatus >= 0) {
                this.huMuteStatus = canCluPe05Evt.huMuteStatus;
            }
            if (canCluPe05Evt.huNaviOnOff >= 0) {
                this.huNaviOnOff = canCluPe05Evt.huNaviOnOff;
            }
            if (canCluPe05Evt.huDistanceUnit >= 0) {
                this.huDistanceUnit = canCluPe05Evt.huDistanceUnit;
            }
            if (canCluPe05Evt.huNaviStatus >= 0) {
                this.huNaviStatus = canCluPe05Evt.huNaviStatus;
            }
            if (canCluPe05Evt.huNaviDisp >= 0) {
                this.huNaviDisp = canCluPe05Evt.huNaviDisp;
            }
            if (canCluPe05Evt.huCameraOsdOnOff >= 0) {
                this.huCameraOsdOnOff = canCluPe05Evt.huCameraOsdOnOff;
            }
            if (canCluPe05Evt.huLanguageInfoOnOff >= 0) {
                this.huLanguageInfoOnOff = canCluPe05Evt.huLanguageInfoOnOff;
            }
            if (canCluPe05Evt.huNaniCamSettingStatus >= 0) {
                this.huNaniCamSettingStatus = canCluPe05Evt.huNaniCamSettingStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huLanguageInfo);
        parcel.writeInt(this.huVolumeStatus);
        parcel.writeInt(this.huMuteStatus);
        parcel.writeInt(this.huNaviOnOff);
        parcel.writeInt(this.huDistanceUnit);
        parcel.writeInt(this.huNaviStatus);
        parcel.writeInt(this.huNaviDisp);
        parcel.writeInt(this.huCameraOsdOnOff);
        parcel.writeInt(this.huLanguageInfoOnOff);
        parcel.writeInt(this.huNaniCamSettingStatus);
    }
}
