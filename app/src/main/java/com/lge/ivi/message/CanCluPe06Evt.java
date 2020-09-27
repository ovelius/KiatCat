package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe06Evt extends IVIMessage {
    public int huDecimalPoint = -1;
    public int huFrequencyNew = -1;
    public int huOpSateNew = -1;
    public int huPlayTimeHourNew = -1;
    public int huPlayTimeMinNew = -1;
    public int huPlayTimeSecNew = -1;
    public int huTrackNumberNew = -1;

    public static final class HuDecimalPoint {
        public static final int DIGITS_2_UNDER_POINT = 2;
        public static final int DIGIT_1_UNDER_POINT = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "DIGIT_1_UNDER_POINT";
                case 2:
                    return "DIGITS_2_UNDER_POINT";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuFrequencyNew {
        public static final int INVALID = 8191;

        public static String valueToString(int i) {
            switch (i) {
                case 8191:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuOpSateNew {
        public static final int ACN = 27;
        public static final int ACTIVE_CALL = 114;
        public static final int AHA_RADIO = 16;

        /* renamed from: AM */
        public static final int f560AM = 20;
        public static final int AMA = 25;
        public static final int AMA_OLD = 38;
        public static final int AM_HD = 36;
        public static final int ANDROID_AUTO = 111;
        public static final int AUX = 99;
        public static final int AUX_AUDIO = 107;
        public static final int AUX_VIDEO = 108;
        public static final int AV_OFF = 10;
        public static final int AV_POWEROFF = 11;
        public static final int BLUELINK_MODE = 122;
        public static final int BLUETOOTH_AUDIO = 8;
        public static final int CARPLAY = 110;

        /* renamed from: CD */
        public static final int f561CD = 80;
        public static final int CD_AUDIO = 81;
        public static final int CD_MP3 = 82;
        public static final int CENTER_CALL = 28;
        public static final int DAB = 54;
        public static final int DAB1 = 55;
        public static final int DAB2 = 56;
        public static final int DAB3 = 57;
        public static final int DAB_RECEIVING = 62;
        public static final int DAB_SIGNAL_WEAK = 63;
        public static final int DISC_READING = 89;
        public static final int DMB1_TV = 65;
        public static final int DMB_RADIO = 70;
        public static final int DMB_RECEIVING = 75;
        public static final int DMB_SEARCHING = 71;
        public static final int DMB_SIGNAL_WEAK = 76;
        public static final int DMB_TV = 69;
        public static final int EMERGENCY_CALL = 26;

        /* renamed from: FM */
        public static final int f562FM = 17;
        public static final int FM1 = 18;
        public static final int FM1_HD = 34;
        public static final int FM2 = 19;
        public static final int FM2_HD = 35;
        public static final int FMA = 24;
        public static final int FMA_OLD = 37;
        public static final int FM_HD = 33;
        public static final int HANGUP = 115;
        public static final int IBOX_APP = 1;
        public static final int INCOMING_CALL = 113;
        public static final int INITIAL = 0;
        public static final int INTERNET_RADIO = 13;
        public static final int INVALID = 127;
        public static final int IPOD = 97;
        public static final int IPOD_READING = 104;
        public static final int JUKEBOX_VIDEO = 15;
        public static final int JUKE_BOX = 7;
        public static final int LAST_CALL = 116;
        public static final int LOADING = 96;
        public static final int LOADING_CD = 94;
        public static final int MOZEN_ACTIVE_CALL = 43;
        public static final int MOZEN_HANGUP = 44;
        public static final int MOZEN_INCOMING_CALL = 42;
        public static final int MOZEN_MODE_FOR_CUBIS_T = 123;
        public static final int MOZEN_OUTGOING_CALL = 45;
        public static final int MY_MUSIC = 12;
        public static final int READING_CD = 93;
        public static final int READING_MEDIA = 106;
        public static final int REAR_USB_AUDIO = 103;
        public static final int REAR_USB_VIDEO = 102;
        public static final int SXM = 49;
        public static final int SXM_RECEIVING = 59;
        public static final int SXM_SIGNAL_WEAK = 60;
        public static final int USB = 98;
        public static final int USB_MUSIC = 101;
        public static final int USB_READING = 105;
        public static final int USB_VIDEO = 100;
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
                case 6:
                    return "ZUNE";
                case 7:
                    return "JUKE_BOX";
                case 8:
                    return "BLUETOOTH_AUDIO";
                case 10:
                    return "AV_OFF";
                case 11:
                    return "AV_POWEROFF";
                case 12:
                    return "MY_MUSIC";
                case 13:
                    return "INTERNET_RADIO";
                case 15:
                    return "JUKEBOX_VIDEO";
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
                case 24:
                    return "FMA";
                case 25:
                    return "AMA";
                case 26:
                    return "EMERGENCY_CALL";
                case 27:
                    return "ACN";
                case 28:
                    return "CENTER_CALL";
                case 33:
                    return "FM_HD";
                case 34:
                    return "FM1_HD";
                case 35:
                    return "FM2_HD";
                case 36:
                    return "AM_HD";
                case 37:
                    return "FMA_OLD";
                case 38:
                    return "AMA_OLD";
                case 42:
                    return "MOZEN_INCOMING_CALL";
                case 43:
                    return "MOZEN_ACTIVE_CALL";
                case 44:
                    return "MOZEN_HANGUP";
                case 45:
                    return "MOZEN_OUTGOING_CALL";
                case 49:
                    return "SXM";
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
                    return "SXM_RECEIVING";
                case 60:
                    return "SXM_SIGNAL_WEAK";
                case 62:
                    return "DAB_RECEIVING";
                case 63:
                    return "DAB_SIGNAL_WEAK";
                case 65:
                    return "DMB1_TV";
                case 69:
                    return "DMB_TV";
                case 70:
                    return "DMB_RADIO";
                case 71:
                    return "DMB_SEARCHING";
                case 75:
                    return "DMB_RECEIVING";
                case 76:
                    return "DMB_SIGNAL_WEAK";
                case 80:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_CD;
                case 81:
                    return "CD_AUDIO";
                case 82:
                    return "CD_MP3";
                case 89:
                    return "DISC_READING";
                case 93:
                    return "READING_CD";
                case 94:
                    return "LOADING_CD";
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
                    return "REAR_USB_VIDEO";
                case 103:
                    return "REAR_USB_AUDIO";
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
                case 110:
                    return MetaInfo.EXTRA_APP_TYPE_CARPLAY;
                case 111:
                    return MetaInfo.EXTRA_APP_TYPE_ANDROID_AUTO;
                case 113:
                    return "INCOMING_CALL";
                case 114:
                    return "ACTIVE_CALL";
                case 115:
                    return "HANGUP";
                case 116:
                    return "LAST_CALL";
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

    public static final class HuPlayTimeHourNew {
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

    public static final class HuPlayTimeMinNew {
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

    public static final class HuPlayTimeSecNew {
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

    public static final class HuTrackNumberNew {
        public static final int INVALID = 65535;

        public static String valueToString(int i) {
            switch (i) {
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huOpSateNew & 127) << 0);
        bArr[1] = (byte) ((this.huDecimalPoint & 3) << 6);
        bArr[2] = (byte) ((this.huTrackNumberNew >>> 8) & 255);
        bArr[3] = (byte) (((this.huTrackNumberNew >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.huPlayTimeSecNew & 63) << 2);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.huPlayTimeMinNew >>> 4) & 3)));
        bArr[5] = (byte) (((this.huPlayTimeMinNew >>> 0) & 15) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.huPlayTimeHourNew >>> 3) & 15)));
        bArr[6] = (byte) (((this.huPlayTimeHourNew >>> 0) & 7) << 5);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.huFrequencyNew >>> 8) & 31)));
        bArr[7] = (byte) (((this.huFrequencyNew >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_06_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huOpSateNew = 127;
        this.huDecimalPoint = 3;
        this.huTrackNumberNew = 65535;
        this.huPlayTimeSecNew = 63;
        this.huPlayTimeMinNew = 63;
        this.huPlayTimeHourNew = 127;
        this.huFrequencyNew = 8191;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe06Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huOpSateNew = (bArr[0] >>> 0) & 127;
        this.huDecimalPoint = (bArr[1] >>> 6) & 3;
        this.huTrackNumberNew = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.huPlayTimeSecNew = (bArr[4] >>> 2) & 63;
        this.huPlayTimeMinNew = (((bArr[4] >>> 0) & 3) << 4) | (((bArr[5] >>> 4) & 15) << 0);
        this.huPlayTimeHourNew = (((bArr[5] >>> 0) & 15) << 3) | (((bArr[6] >>> 5) & 7) << 0);
        this.huFrequencyNew = (((bArr[6] >>> 0) & 31) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huOpSateNew = parcel.readInt();
        this.huDecimalPoint = parcel.readInt();
        this.huTrackNumberNew = parcel.readInt();
        this.huPlayTimeSecNew = parcel.readInt();
        this.huPlayTimeMinNew = parcel.readInt();
        this.huPlayTimeHourNew = parcel.readInt();
        this.huFrequencyNew = parcel.readInt();
    }

    public CanCluPe06Evt setHuDecimalPoint(int i) {
        this.huDecimalPoint = i;
        return this;
    }

    public CanCluPe06Evt setHuFrequencyNew(int i) {
        this.huFrequencyNew = i;
        return this;
    }

    public CanCluPe06Evt setHuOpSateNew(int i) {
        this.huOpSateNew = i;
        return this;
    }

    public CanCluPe06Evt setHuPlayTimeHourNew(int i) {
        this.huPlayTimeHourNew = i;
        return this;
    }

    public CanCluPe06Evt setHuPlayTimeMinNew(int i) {
        this.huPlayTimeMinNew = i;
        return this;
    }

    public CanCluPe06Evt setHuPlayTimeSecNew(int i) {
        this.huPlayTimeSecNew = i;
        return this;
    }

    public CanCluPe06Evt setHuTrackNumberNew(int i) {
        this.huTrackNumberNew = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe06Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_06_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huOpSateNew=");
        stringBuffer.append("0x" + Integer.toHexString(this.huOpSateNew));
        stringBuffer.append("(" + HuOpSateNew.valueToString(this.huOpSateNew) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huDecimalPoint=");
        stringBuffer.append("0x" + Integer.toHexString(this.huDecimalPoint));
        stringBuffer.append("(" + HuDecimalPoint.valueToString(this.huDecimalPoint) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huTrackNumberNew=");
        stringBuffer.append("0x" + Integer.toHexString(this.huTrackNumberNew));
        stringBuffer.append("(" + HuTrackNumberNew.valueToString(this.huTrackNumberNew) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPlayTimeSecNew=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPlayTimeSecNew));
        stringBuffer.append("(" + HuPlayTimeSecNew.valueToString(this.huPlayTimeSecNew) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPlayTimeMinNew=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPlayTimeMinNew));
        stringBuffer.append("(" + HuPlayTimeMinNew.valueToString(this.huPlayTimeMinNew) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPlayTimeHourNew=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPlayTimeHourNew));
        stringBuffer.append("(" + HuPlayTimeHourNew.valueToString(this.huPlayTimeHourNew) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huFrequencyNew=");
        stringBuffer.append("0x" + Integer.toHexString(this.huFrequencyNew));
        stringBuffer.append("(" + HuFrequencyNew.valueToString(this.huFrequencyNew) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe06Evt canCluPe06Evt = (CanCluPe06Evt) iVIMessage;
            if (canCluPe06Evt.huOpSateNew >= 0) {
                this.huOpSateNew = canCluPe06Evt.huOpSateNew;
            }
            if (canCluPe06Evt.huDecimalPoint >= 0) {
                this.huDecimalPoint = canCluPe06Evt.huDecimalPoint;
            }
            if (canCluPe06Evt.huTrackNumberNew >= 0) {
                this.huTrackNumberNew = canCluPe06Evt.huTrackNumberNew;
            }
            if (canCluPe06Evt.huPlayTimeSecNew >= 0) {
                this.huPlayTimeSecNew = canCluPe06Evt.huPlayTimeSecNew;
            }
            if (canCluPe06Evt.huPlayTimeMinNew >= 0) {
                this.huPlayTimeMinNew = canCluPe06Evt.huPlayTimeMinNew;
            }
            if (canCluPe06Evt.huPlayTimeHourNew >= 0) {
                this.huPlayTimeHourNew = canCluPe06Evt.huPlayTimeHourNew;
            }
            if (canCluPe06Evt.huFrequencyNew >= 0) {
                this.huFrequencyNew = canCluPe06Evt.huFrequencyNew;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huOpSateNew);
        parcel.writeInt(this.huDecimalPoint);
        parcel.writeInt(this.huTrackNumberNew);
        parcel.writeInt(this.huPlayTimeSecNew);
        parcel.writeInt(this.huPlayTimeMinNew);
        parcel.writeInt(this.huPlayTimeHourNew);
        parcel.writeInt(this.huFrequencyNew);
    }
}
