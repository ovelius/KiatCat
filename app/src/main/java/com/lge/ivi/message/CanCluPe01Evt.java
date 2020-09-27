package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe01Evt extends IVIMessage {
    public int huDiscSelectNo = -1;
    public int huFrequency = -1;
    public int huNaviOnOff = -1;
    public int huOpState = -1;
    public int huPlayTimeHour = -1;
    public int huPlayTimeMin = -1;
    public int huPlayTimeSec = -1;
    public int huPresetNumber = -1;
    public int huTrackNumber = -1;
    public int huTunerArea = -1;

    public static final class HuDiscSelectNo {
        public static final int INVALID = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuFrequency {
        public static final int INVALID = 511;

        public static String valueToString(int i) {
            switch (i) {
                case 511:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuNaviOnOff {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f541ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuOpState {
        public static final int ACN = 27;
        public static final int ACTIVE_CALL = 114;
        public static final int AHA_RADIO = 16;

        /* renamed from: AM */
        public static final int f542AM = 20;
        public static final int AMA = 25;
        public static final int AM_HD = 36;
        public static final int ANDROID_AUTO = 111;
        public static final int AUX = 99;
        public static final int AUX_AUDIO = 107;
        public static final int AUX_NO_SIGNAL = 109;
        public static final int AUX_VIDEO = 108;
        public static final int AV_OFF = 10;
        public static final int AV_POWEROFF = 11;
        public static final int BLUELINK_ASSISTANT = 29;
        public static final int BLUELINK_MODE = 122;
        public static final int BLUETOOTH_AUDIO = 8;
        public static final int BSMING = 23;
        public static final int CAR_PLAY = 110;

        /* renamed from: CD */
        public static final int f543CD = 80;
        public static final int CDCCD = 87;
        public static final int CDCMP3 = 88;
        public static final int CD_AUDIO = 81;
        public static final int CD_MP3 = 82;
        public static final int CD_VIDEO = 91;
        public static final int CENTER_CALL = 28;
        public static final int DAB = 54;
        public static final int DAB1 = 55;
        public static final int DAB2 = 56;
        public static final int DAB3 = 57;
        public static final int DISCONNECTION = 117;
        public static final int DISC_ERROR = 95;
        public static final int DISC_READING = 89;
        public static final int DISPALY_NAVI = 14;
        public static final int DLNA = 2;
        public static final int DMB1_RADIO = 66;
        public static final int DMB1_TV = 65;
        public static final int DMB2_RADIO = 68;
        public static final int DMB2_TV = 67;
        public static final int DMB_RADIO = 70;
        public static final int DMB_SEARCHING = 71;
        public static final int DMB_TV = 69;
        public static final int DVDVIDEO = 86;
        public static final int DVD_AUDIO = 83;
        public static final int DVD_MUSIC = 92;
        public static final int DVD_V = 84;
        public static final int D_RADIO_RECEIVING = 59;
        public static final int D_RADIO_SIGNAL_LOST = 61;
        public static final int D_RADIO_SIGNAL_WEAK = 60;
        public static final int D_TV_NO_CHANNE = 74;
        public static final int D_TV_RECEIVING = 75;
        public static final int D_TV_SIGNAL_LOST = 77;
        public static final int D_TV_SIGNAL_WEAK = 76;
        public static final int EMERGENCY_CAL = 26;

        /* renamed from: FM */
        public static final int f544FM = 17;
        public static final int FM1 = 18;
        public static final int FM1_HD = 34;
        public static final int FM2 = 19;
        public static final int FM2_HD = 35;
        public static final int FMA = 24;
        public static final int FM_HD = 33;
        public static final int HANGUP = 115;
        public static final int IBOX_APP = 1;
        public static final int IBOX_AV = 3;
        public static final int INCOMING_CAL = 113;
        public static final int INITIAL = 0;
        public static final int INTERNET = 4;
        public static final int INTERNET_RADIO_PANDORA = 13;
        public static final int INVALID = 127;
        public static final int IPOD = 97;
        public static final int IPOD_READING = 104;
        public static final int IVR_CALL_FOR_CHN = 120;
        public static final int IVR_CALL_FOR_NA = 118;
        public static final int JUKEBOX_VIDE = 15;
        public static final int JUKE_BOX = 7;
        public static final int LAST_CALL = 116;
        public static final int LOADING = 96;
        public static final int LOADING_CD = 94;

        /* renamed from: LW */
        public static final int f545LW = 21;
        public static final int MORELIKE_THIS = 5;
        public static final int MOZEN_ACTIVE_CALL = 43;
        public static final int MOZEN_HANGUP = 44;
        public static final int MOZEN_INCOMING_CALL = 42;
        public static final int MOZEN_MODE_FOR_CUBIS_T = 123;
        public static final int MOZEN_OUTGOING_CALL = 45;

        /* renamed from: MW */
        public static final int f546MW = 22;
        public static final int MY_MUSIC_RIPPING = 12;
        public static final int NAVI_TBT = 9;
        public static final int READING_CD = 93;
        public static final int READING_MEDIA = 106;
        public static final int SOS_CALL_FOR_CHN = 121;
        public static final int SOS_CALL_FOR_NA = 119;
        public static final int USB = 98;
        public static final int USB_MUSIC = 101;
        public static final int USB_PHOTO = 102;
        public static final int USB_READING = 105;
        public static final int USB_VIDEO = 100;
        public static final int VCD = 85;
        public static final int VIRTUAL_DISCMTSONLY = 90;

        /* renamed from: XM */
        public static final int f547XM = 49;
        public static final int XM1 = 50;
        public static final int XM2 = 51;
        public static final int XM3 = 52;
        public static final int ZUNE = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "IBOX_APP";
                case 2:
                    return "DLNA";
                case 3:
                    return "IBOX_AV";
                case 4:
                    return "INTERNET";
                case 5:
                    return "MORELIKE_THIS";
                case 6:
                    return "ZUNE";
                case 7:
                    return "JUKE_BOX";
                case 8:
                    return "BLUETOOTH_AUDIO";
                case 9:
                    return "NAVI_TBT";
                case 10:
                    return "AV_OFF";
                case 11:
                    return "AV_POWEROFF";
                case 12:
                    return "MY_MUSIC_RIPPING";
                case 13:
                    return "INTERNET_RADIO_PANDORA";
                case 14:
                    return "DISPALY_NAVI";
                case 15:
                    return "JUKEBOX_VIDE";
                case 16:
                    return "AHA_RADIO";
                case 17:
                    return "FM";
                case 18:
                    return "FM1";
                case 19:
                    return "FM2";
                case 20:
                    return "AM";
                case 21:
                    return "LW";
                case 22:
                    return "MW";
                case 23:
                    return "BSMING";
                case 24:
                    return "FMA";
                case 25:
                    return "AMA";
                case 26:
                    return "EMERGENCY_CAL";
                case 27:
                    return "ACN";
                case 28:
                    return "CENTER_CALL";
                case 29:
                    return "BLUELINK_ASSISTANT";
                case 33:
                    return "FM_HD";
                case 34:
                    return "FM1_HD";
                case 35:
                    return "FM2_HD";
                case 36:
                    return "AM_HD";
                case 42:
                    return "MOZEN_INCOMING_CALL";
                case 43:
                    return "MOZEN_ACTIVE_CALL";
                case 44:
                    return "MOZEN_HANGUP";
                case 45:
                    return "MOZEN_OUTGOING_CALL";
                case 49:
                    return "XM";
                case 50:
                    return "XM1";
                case 51:
                    return "XM2";
                case 52:
                    return "XM3";
                case 54:
                    return "DAB";
                case 55:
                    return "DAB1";
                case 56:
                    return "DAB2";
                case 57:
                    return "DAB3";
                case 59:
                    return "D_RADIO_RECEIVING";
                case 60:
                    return "D_RADIO_SIGNAL_WEAK";
                case 61:
                    return "D_RADIO_SIGNAL_LOST";
                case 65:
                    return "DMB1_TV";
                case 66:
                    return "DMB1_RADIO";
                case 67:
                    return "DMB2_TV";
                case 68:
                    return "DMB2_RADIO";
                case 69:
                    return "DMB_TV";
                case 70:
                    return "DMB_RADIO";
                case 71:
                    return "DMB_SEARCHING";
                case 74:
                    return "D_TV_NO_CHANNE";
                case 75:
                    return "D_TV_RECEIVING";
                case 76:
                    return "D_TV_SIGNAL_WEAK";
                case 77:
                    return "D_TV_SIGNAL_LOST";
                case 80:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_CD;
                case 81:
                    return "CD_AUDIO";
                case 82:
                    return "CD_MP3";
                case 83:
                    return "DVD_AUDIO";
                case 84:
                    return "DVD_V";
                case 85:
                    return "VCD";
                case 86:
                    return "DVDVIDEO";
                case 87:
                    return "CDCCD";
                case 88:
                    return "CDCMP3";
                case 89:
                    return "DISC_READING";
                case 90:
                    return "VIRTUAL_DISCMTSONLY";
                case 91:
                    return "CD_VIDEO";
                case DVD_MUSIC /*92*/:
                    return "DVD_MUSIC";
                case 93:
                    return "READING_CD";
                case 94:
                    return "LOADING_CD";
                case 95:
                    return "DISC_ERROR";
                case 96:
                    return "LOADING";
                case 97:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_IPOD;
                case 98:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_USB;
                case 99:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_AUX;
                case 100:
                    return "USB_VIDEO";
                case 101:
                    return "USB_MUSIC";
                case 102:
                    return "USB_PHOTO";
                case 104:
                    return "IPOD_READING";
                case 105:
                    return "USB_READING";
                case 106:
                    return "READING_MEDIA";
                case 107:
                    return "AUX_AUDIO";
                case 108:
                    return "AUX_VIDEO";
                case 109:
                    return "AUX_NO_SIGNAL";
                case 110:
                    return "CAR_PLAY";
                case 111:
                    return MetaInfo.EXTRA_APP_TYPE_ANDROID_AUTO;
                case 113:
                    return "INCOMING_CAL";
                case 114:
                    return "ACTIVE_CALL";
                case 115:
                    return "HANGUP";
                case 116:
                    return "LAST_CALL";
                case 117:
                    return "DISCONNECTION";
                case 118:
                    return "IVR_CALL_FOR_NA";
                case 119:
                    return "SOS_CALL_FOR_NA";
                case 120:
                    return "IVR_CALL_FOR_CHN";
                case 121:
                    return "SOS_CALL_FOR_CHN";
                case 122:
                    return "BLUELINK_MODE";
                case 123:
                    return "MOZEN_MODE_FOR_CUBIS_T";
                case 127:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuPlayTimeHour {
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

    public static final class HuPlayTimeMin {
        public static final int INVALID = 127;

        public static String valueToString(int i) {
            switch (i) {
                case 127:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuPlayTimeSec {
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

    public static final class HuPresetNumber {
        public static final int INVALID = 31;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuTrackNumber {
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

    public static final class HuTunerArea {
        public static final int COLUMBIA = 5;
        public static final int EUROPE = 3;
        public static final int INVALID = 7;
        public static final int JAPAN = 4;
        public static final int KOREA = 1;
        public static final int OFF = 0;
        public static final int SOUTH_AMERICA = 6;
        public static final int USA = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "KOREA";
                case 2:
                    return "USA";
                case 3:
                    return "EUROPE";
                case 4:
                    return "JAPAN";
                case 5:
                    return "COLUMBIA";
                case 6:
                    return "SOUTH_AMERICA";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huNaviOnOff & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.huOpState & 127) << 0)));
        bArr[1] = (byte) ((this.huTunerArea & 7) << 5);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.huPresetNumber & 31) << 0)));
        bArr[2] = (byte) ((this.huTrackNumber >>> 8) & 255);
        bArr[3] = (byte) (((this.huTrackNumber >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.huPlayTimeSec & 63) << 2);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.huPlayTimeMin >>> 4) & 3)));
        bArr[5] = (byte) (((this.huPlayTimeMin >>> 0) & 15) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.huPlayTimeHour >>> 3) & 15)));
        bArr[6] = (byte) (((this.huPlayTimeHour >>> 0) & 7) << 5);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.huFrequency >>> 4) & 31)));
        bArr[7] = (byte) (((this.huFrequency >>> 0) & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.huDiscSelectNo & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_01_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huNaviOnOff = 0;
        this.huOpState = 127;
        this.huTunerArea = 7;
        this.huPresetNumber = 31;
        this.huTrackNumber = 255;
        this.huPlayTimeSec = 63;
        this.huPlayTimeMin = 127;
        this.huPlayTimeHour = 63;
        this.huFrequency = 511;
        this.huDiscSelectNo = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe01Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huNaviOnOff = (bArr[0] >>> 7) & 1;
        this.huOpState = (bArr[0] >>> 0) & 127;
        this.huTunerArea = (bArr[1] >>> 5) & 7;
        this.huPresetNumber = (bArr[1] >>> 0) & 31;
        this.huTrackNumber = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.huPlayTimeSec = (bArr[4] >>> 2) & 63;
        this.huPlayTimeMin = (((bArr[4] >>> 0) & 3) << 4) | (((bArr[5] >>> 4) & 15) << 0);
        this.huPlayTimeHour = (((bArr[5] >>> 0) & 15) << 3) | (((bArr[6] >>> 5) & 7) << 0);
        this.huFrequency = (((bArr[6] >>> 0) & 31) << 4) | (((bArr[7] >>> 4) & 15) << 0);
        this.huDiscSelectNo = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huNaviOnOff = parcel.readInt();
        this.huOpState = parcel.readInt();
        this.huTunerArea = parcel.readInt();
        this.huPresetNumber = parcel.readInt();
        this.huTrackNumber = parcel.readInt();
        this.huPlayTimeSec = parcel.readInt();
        this.huPlayTimeMin = parcel.readInt();
        this.huPlayTimeHour = parcel.readInt();
        this.huFrequency = parcel.readInt();
        this.huDiscSelectNo = parcel.readInt();
    }

    public CanCluPe01Evt setHuDiscSelectNo(int i) {
        this.huDiscSelectNo = i;
        return this;
    }

    public CanCluPe01Evt setHuFrequency(int i) {
        this.huFrequency = i;
        return this;
    }

    public CanCluPe01Evt setHuNaviOnOff(int i) {
        this.huNaviOnOff = i;
        return this;
    }

    public CanCluPe01Evt setHuOpState(int i) {
        this.huOpState = i;
        return this;
    }

    public CanCluPe01Evt setHuPlayTimeHour(int i) {
        this.huPlayTimeHour = i;
        return this;
    }

    public CanCluPe01Evt setHuPlayTimeMin(int i) {
        this.huPlayTimeMin = i;
        return this;
    }

    public CanCluPe01Evt setHuPlayTimeSec(int i) {
        this.huPlayTimeSec = i;
        return this;
    }

    public CanCluPe01Evt setHuPresetNumber(int i) {
        this.huPresetNumber = i;
        return this;
    }

    public CanCluPe01Evt setHuTrackNumber(int i) {
        this.huTrackNumber = i;
        return this;
    }

    public CanCluPe01Evt setHuTunerArea(int i) {
        this.huTunerArea = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe01Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_01_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huNaviOnOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.huNaviOnOff));
        stringBuffer.append("(" + HuNaviOnOff.valueToString(this.huNaviOnOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huOpState=");
        stringBuffer.append("0x" + Integer.toHexString(this.huOpState));
        stringBuffer.append("(" + HuOpState.valueToString(this.huOpState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huTunerArea=");
        stringBuffer.append("0x" + Integer.toHexString(this.huTunerArea));
        stringBuffer.append("(" + HuTunerArea.valueToString(this.huTunerArea) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPresetNumber=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPresetNumber));
        stringBuffer.append("(" + HuPresetNumber.valueToString(this.huPresetNumber) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huTrackNumber=");
        stringBuffer.append("0x" + Integer.toHexString(this.huTrackNumber));
        stringBuffer.append("(" + HuTrackNumber.valueToString(this.huTrackNumber) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPlayTimeSec=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPlayTimeSec));
        stringBuffer.append("(" + HuPlayTimeSec.valueToString(this.huPlayTimeSec) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPlayTimeMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPlayTimeMin));
        stringBuffer.append("(" + HuPlayTimeMin.valueToString(this.huPlayTimeMin) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPlayTimeHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPlayTimeHour));
        stringBuffer.append("(" + HuPlayTimeHour.valueToString(this.huPlayTimeHour) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huFrequency=");
        stringBuffer.append("0x" + Integer.toHexString(this.huFrequency));
        stringBuffer.append("(" + HuFrequency.valueToString(this.huFrequency) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huDiscSelectNo=");
        stringBuffer.append("0x" + Integer.toHexString(this.huDiscSelectNo));
        stringBuffer.append("(" + HuDiscSelectNo.valueToString(this.huDiscSelectNo) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe01Evt canCluPe01Evt = (CanCluPe01Evt) iVIMessage;
            if (canCluPe01Evt.huNaviOnOff >= 0) {
                this.huNaviOnOff = canCluPe01Evt.huNaviOnOff;
            }
            if (canCluPe01Evt.huOpState >= 0) {
                this.huOpState = canCluPe01Evt.huOpState;
            }
            if (canCluPe01Evt.huTunerArea >= 0) {
                this.huTunerArea = canCluPe01Evt.huTunerArea;
            }
            if (canCluPe01Evt.huPresetNumber >= 0) {
                this.huPresetNumber = canCluPe01Evt.huPresetNumber;
            }
            if (canCluPe01Evt.huTrackNumber >= 0) {
                this.huTrackNumber = canCluPe01Evt.huTrackNumber;
            }
            if (canCluPe01Evt.huPlayTimeSec >= 0) {
                this.huPlayTimeSec = canCluPe01Evt.huPlayTimeSec;
            }
            if (canCluPe01Evt.huPlayTimeMin >= 0) {
                this.huPlayTimeMin = canCluPe01Evt.huPlayTimeMin;
            }
            if (canCluPe01Evt.huPlayTimeHour >= 0) {
                this.huPlayTimeHour = canCluPe01Evt.huPlayTimeHour;
            }
            if (canCluPe01Evt.huFrequency >= 0) {
                this.huFrequency = canCluPe01Evt.huFrequency;
            }
            if (canCluPe01Evt.huDiscSelectNo >= 0) {
                this.huDiscSelectNo = canCluPe01Evt.huDiscSelectNo;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huNaviOnOff);
        parcel.writeInt(this.huOpState);
        parcel.writeInt(this.huTunerArea);
        parcel.writeInt(this.huPresetNumber);
        parcel.writeInt(this.huTrackNumber);
        parcel.writeInt(this.huPlayTimeSec);
        parcel.writeInt(this.huPlayTimeMin);
        parcel.writeInt(this.huPlayTimeHour);
        parcel.writeInt(this.huFrequency);
        parcel.writeInt(this.huDiscSelectNo);
    }
}
