package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class EtcStatusChangeEvent extends IVIMessage {
    public int mode = -1;
    public int status = -1;

    public static final class Mode {
        public static final int ALT = 0;
        public static final int AUTO_LIGHT = 7;
        public static final int AUX = 4;
        public static final int CAM_POWER = 5;
        public static final int CD_INSERTED = 6;
        public static final int DOOR_OPEN = 12;
        public static final int D_GEAR = 14;
        public static final int IGN = 8;
        public static final int IGN3 = 9;
        public static final int ILL = 1;
        public static final int LOW_FUEL = 11;
        public static final int N_GEAR = 13;
        public static final int PARKING = 2;
        public static final int PARKING_POSITION = 10;
        public static final int REAR_GEAR = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALT";
                case 1:
                    return "ILL";
                case 2:
                    return "PARKING";
                case 3:
                    return "REAR_GEAR";
                case 4:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_AUX;
                case 5:
                    return "CAM_POWER";
                case 6:
                    return "CD_INSERTED";
                case 7:
                    return "AUTO_LIGHT";
                case 8:
                    return "IGN";
                case 9:
                    return "IGN3";
                case 10:
                    return "PARKING_POSITION";
                case 11:
                    return "LOW_FUEL";
                case 12:
                    return "DOOR_OPEN";
                case 13:
                    return "N_GEAR";
                case 14:
                    return "D_GEAR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Status {
        public static final int CD_IN = 1;
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;
        public static final int DOOR_CLOSE = 0;
        public static final int DOOR_OPEN = 1;
        public static final int DRIVING = 0;
        public static final int EMPTY = 0;
        public static final int FRONT = 0;
        public static final int GEAR_INVALID = 255;
        public static final int IGN_OFF = 0;
        public static final int IGN_ON = 1;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f645ON = 1;
        public static final int PARKING = 1;
        public static final int REAR = 1;
        public static final int SENSOR_DAY = 1;
        public static final int SENSOR_NIGHT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DOOR_CLOSE/OFF/DRIVING/FRONT/DISCONNECT/EMPTY/SENSOR_NIGHT/IGN_OFF";
                case 1:
                    return "DOOR_OPEN/ON/PARKING/REAR/CONNECT/CD_IN/SENSOR_DAY/IGN_ON";
                case 255:
                    return "GEAR_INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.status & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_STATUS_CHANGE_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.status = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("EtcStatusChangeEvent", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.status = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.status = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcStatusChangeEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_STATUS_CHANGE_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("status=");
        stringBuffer.append("0x" + Integer.toHexString(this.status));
        stringBuffer.append("(" + Status.valueToString(this.status) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcStatusChangeEvent etcStatusChangeEvent = (EtcStatusChangeEvent) iVIMessage;
            if (etcStatusChangeEvent.mode >= 0) {
                this.mode = etcStatusChangeEvent.mode;
            }
            if (etcStatusChangeEvent.status >= 0) {
                this.status = etcStatusChangeEvent.status;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.status);
    }
}
