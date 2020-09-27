package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe03Evt extends IVIMessage {
    public int dmbPresetNo = -1;
    public int huIntegPresetNum = -1;
    public int huOpstateDis2 = -1;
    public int radioArea = -1;
    public int radioPresetNo = -1;

    public static final class DmbPresetNo {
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

    public static final class HuIntegPresetNum {
        public static final int INVALID = 255;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuOpstateDis2 {
        public static final int ACN = 27;
        public static final int ACRIVE_CALL = 114;

        /* renamed from: AM */
        public static final int f553AM = 20;
        public static final int AM_HD = 36;
        public static final int APPS = 1;
        public static final int AUX_AUDIO = 107;
        public static final int AUX_VIDEO = 108;
        public static final int AV_OFF = 10;
        public static final int AV_PWR_OFF = 11;
        public static final int BLUELINKASSISTANT = 29;
        public static final int BLUETOOTH_AUDIO = 8;
        public static final int BSMING = 23;

        /* renamed from: CD */
        public static final int f554CD = 80;
        public static final int CD_AUDIO = 81;
        public static final int CD_MP3 = 82;
        public static final int CENTER_CALL = 28;
        public static final int DAB = 54;
        public static final int DAB_RECEIVING = 62;
        public static final int DAT_SIGNAL_WEAK = 63;
        public static final int DISC_ERROR = 95;
        public static final int DISC_READING = 89;
        public static final int DISPLAY_NAVI = 14;
        public static final int DMB_RADIO = 70;
        public static final int DMB_SEARCHING_ = 71;
        public static final int DMB_TV = 69;
        public static final int DVD_V = 84;
        public static final int D_RADIO_RECEIVING = 59;
        public static final int D_RADIO_SIGNAL_LOST = 61;
        public static final int D_RADIO_SINGAL_WEAK = 60;
        public static final int D_TV_NO_CHANNEL = 74;
        public static final int D_TV_RECEIVING_ = 75;
        public static final int D_TV_SIGNAL_WEAK = 76;
        public static final int D_TV_SINGAL_LOST = 77;
        public static final int EMERGENCY_CALL = 26;

        /* renamed from: FM */
        public static final int f555FM = 17;
        public static final int FM_HD = 33;
        public static final int HANG_UP = 115;
        public static final int INCOMMING_CALL = 113;
        public static final int INITIAL = 0;
        public static final int INTERNET = 4;
        public static final int INVALID = 127;
        public static final int IOS_IN_THE_CAR = 110;
        public static final int IOS_IN_THE_LOADING = 111;
        public static final int IPOD = 97;
        public static final int IPOD_READING = 104;
        public static final int JUKE_BOX = 7;
        public static final int LAST_CALL = 116;
        public static final int MOZEN_ACTIVE_CALL = 43;
        public static final int MOZEN_HANGUP = 44;
        public static final int MOZEN_INCOMMING_CALL = 42;
        public static final int MOZEN_OUTGOINNG_CALL = 45;
        public static final int NAVI_TBT = 9;
        public static final int NOT_USED = 12;
        public static final int PANDORA = 13;
        public static final int REAR_USB_VIDEO = 98;
        public static final int REAR_USE_AUDIO = 99;
        public static final int USB_MUSIC = 101;
        public static final int USB_READING = 105;
        public static final int USB_VIDEO = 100;
        public static final int VCD = 85;

        /* renamed from: XM */
        public static final int f556XM = 49;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "APPS";
                case 4:
                    return "INTERNET";
                case 7:
                    return "JUKE_BOX";
                case 8:
                    return "BLUETOOTH_AUDIO";
                case 9:
                    return "NAVI_TBT";
                case 10:
                    return "AV_OFF";
                case 11:
                    return "AV_PWR_OFF";
                case 12:
                    return "NOT_USED";
                case 13:
                    return "PANDORA";
                case 14:
                    return "DISPLAY_NAVI";
                case 17:
                    return "FM";
                case 20:
                    return "AM";
                case 23:
                    return "BSMING";
                case 26:
                    return "EMERGENCY_CALL";
                case 27:
                    return "ACN";
                case 28:
                    return "CENTER_CALL";
                case 29:
                    return "BLUELINKASSISTANT";
                case 33:
                    return "FM_HD";
                case 36:
                    return "AM_HD";
                case 42:
                    return "MOZEN_INCOMMING_CALL";
                case 43:
                    return "MOZEN_ACTIVE_CALL";
                case 44:
                    return "MOZEN_HANGUP";
                case 45:
                    return "MOZEN_OUTGOINNG_CALL";
                case 49:
                    return "XM";
                case 54:
                    return "DAB";
                case 59:
                    return "D_RADIO_RECEIVING";
                case 60:
                    return "D_RADIO_SINGAL_WEAK";
                case 61:
                    return "D_RADIO_SIGNAL_LOST";
                case 62:
                    return "DAB_RECEIVING";
                case 63:
                    return "DAT_SIGNAL_WEAK";
                case 69:
                    return "DMB_TV";
                case 70:
                    return "DMB_RADIO";
                case 71:
                    return "DMB_SEARCHING_";
                case 74:
                    return "D_TV_NO_CHANNEL";
                case 75:
                    return "D_TV_RECEIVING_";
                case 76:
                    return "D_TV_SIGNAL_WEAK";
                case 77:
                    return "D_TV_SINGAL_LOST";
                case 80:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_CD;
                case 81:
                    return "CD_AUDIO";
                case 82:
                    return "CD_MP3";
                case 84:
                    return "DVD_V";
                case 85:
                    return "VCD";
                case 89:
                    return "DISC_READING";
                case 95:
                    return "DISC_ERROR";
                case 97:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_IPOD;
                case 98:
                    return "REAR_USB_VIDEO";
                case 99:
                    return "REAR_USE_AUDIO";
                case 100:
                    return "USB_VIDEO";
                case 101:
                    return "USB_MUSIC";
                case 104:
                    return "IPOD_READING";
                case 105:
                    return "USB_READING";
                case 107:
                    return "AUX_AUDIO";
                case 108:
                    return "AUX_VIDEO";
                case 110:
                    return "IOS_IN_THE_CAR";
                case 111:
                    return "IOS_IN_THE_LOADING";
                case 113:
                    return "INCOMMING_CALL";
                case 114:
                    return "ACRIVE_CALL";
                case 115:
                    return "HANG_UP";
                case 116:
                    return "LAST_CALL";
                case 127:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RadioArea {
        public static final int CHINA = 5;
        public static final int EUROPE = 3;
        public static final int INVALID = 7;
        public static final int JAPAN = 4;
        public static final int KOREA = 1;
        public static final int OFF = 0;
        public static final int RESERVED = 6;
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
                    return "CHINA";
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RadioPresetNo {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.huIntegPresetNum & 255);
        bArr[1] = (byte) ((this.radioArea >>> 5) & 7);
        bArr[2] = (byte) (((this.radioArea >>> 0) & 31) << 3);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.radioPresetNo >>> 2) & 7)));
        bArr[3] = (byte) (((this.radioPresetNo >>> 0) & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.dmbPresetNo & 31) << 1)));
        bArr[4] = (byte) ((this.huOpstateDis2 & 127) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_03_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huIntegPresetNum = 255;
        this.radioArea = 7;
        this.radioPresetNo = 31;
        this.dmbPresetNo = 31;
        this.huOpstateDis2 = 127;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe03Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huIntegPresetNum = (bArr[0] >>> 0) & 255;
        this.radioArea = (((bArr[1] >>> 0) & 7) << 5) | (((bArr[2] >>> 3) & 31) << 0);
        this.radioPresetNo = (((bArr[2] >>> 0) & 7) << 2) | (((bArr[3] >>> 6) & 3) << 0);
        this.dmbPresetNo = (bArr[3] >>> 1) & 31;
        this.huOpstateDis2 = (bArr[4] >>> 0) & 127;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huIntegPresetNum = parcel.readInt();
        this.radioArea = parcel.readInt();
        this.radioPresetNo = parcel.readInt();
        this.dmbPresetNo = parcel.readInt();
        this.huOpstateDis2 = parcel.readInt();
    }

    public CanCluPe03Evt setDmbPresetNo(int i) {
        this.dmbPresetNo = i;
        return this;
    }

    public CanCluPe03Evt setHuIntegPresetNum(int i) {
        this.huIntegPresetNum = i;
        return this;
    }

    public CanCluPe03Evt setHuOpstateDis2(int i) {
        this.huOpstateDis2 = i;
        return this;
    }

    public CanCluPe03Evt setRadioArea(int i) {
        this.radioArea = i;
        return this;
    }

    public CanCluPe03Evt setRadioPresetNo(int i) {
        this.radioPresetNo = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe03Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_03_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huIntegPresetNum=");
        stringBuffer.append("0x" + Integer.toHexString(this.huIntegPresetNum));
        stringBuffer.append("(" + HuIntegPresetNum.valueToString(this.huIntegPresetNum) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("radioArea=");
        stringBuffer.append("0x" + Integer.toHexString(this.radioArea));
        stringBuffer.append("(" + RadioArea.valueToString(this.radioArea) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("radioPresetNo=");
        stringBuffer.append("0x" + Integer.toHexString(this.radioPresetNo));
        stringBuffer.append("(" + RadioPresetNo.valueToString(this.radioPresetNo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("dmbPresetNo=");
        stringBuffer.append("0x" + Integer.toHexString(this.dmbPresetNo));
        stringBuffer.append("(" + DmbPresetNo.valueToString(this.dmbPresetNo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huOpstateDis2=");
        stringBuffer.append("0x" + Integer.toHexString(this.huOpstateDis2));
        stringBuffer.append("(" + HuOpstateDis2.valueToString(this.huOpstateDis2) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe03Evt canCluPe03Evt = (CanCluPe03Evt) iVIMessage;
            if (canCluPe03Evt.huIntegPresetNum >= 0) {
                this.huIntegPresetNum = canCluPe03Evt.huIntegPresetNum;
            }
            if (canCluPe03Evt.radioArea >= 0) {
                this.radioArea = canCluPe03Evt.radioArea;
            }
            if (canCluPe03Evt.radioPresetNo >= 0) {
                this.radioPresetNo = canCluPe03Evt.radioPresetNo;
            }
            if (canCluPe03Evt.dmbPresetNo >= 0) {
                this.dmbPresetNo = canCluPe03Evt.dmbPresetNo;
            }
            if (canCluPe03Evt.huOpstateDis2 >= 0) {
                this.huOpstateDis2 = canCluPe03Evt.huOpstateDis2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huIntegPresetNum);
        parcel.writeInt(this.radioArea);
        parcel.writeInt(this.radioPresetNo);
        parcel.writeInt(this.dmbPresetNo);
        parcel.writeInt(this.huOpstateDis2);
    }
}
