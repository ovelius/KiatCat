package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuAvmPe01 extends IVIMessage {
    public int huPgsParkGuideState = -1;
    public int huPgsState = -1;

    public static final class HuPgsParkGuideState {
        public static final int DESCRIP_FIRST_ST_ANG_SET = 5;
        public static final int DESCRIP_GUIDE_LINE_SET = 8;
        public static final int DESCRIP_INIT_POSITION_SET = 2;
        public static final int DESCRIP_PARKDONE = 14;
        public static final int DESCRIP_SECOND_ST_ANG_SET = 11;
        public static final int FIRST_ST_ANG_SET_GEARNORMAL = 3;
        public static final int FIRST_ST_ANG_SET_GEAR_TOGGLE = 4;
        public static final int GUIDE_LINE_SETTING_TOGGLE = 7;
        public static final int GUIDE_LINE_SET_GEAR_NORMAL = 6;
        public static final int INIT_POSITION_SET = 1;
        public static final int INVALID = 31;
        public static final int OFF = 0;
        public static final int PARKING_DONE_NORMAL = 12;
        public static final int PARKING_DONE_TOGGLE = 13;
        public static final int SECOND_ST_ANG_SET_GEAR_NORMAL = 9;
        public static final int SECOND_ST_ANG_SET_GEAR_TOGGLE = 10;
        public static final int UNUSUAL_FINISH_ANGLE = 17;
        public static final int UNUSUAL_FINISH_GEAR = 16;
        public static final int UNUSUAL_FINISH_SPEED = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "INIT_POSITION_SET";
                case 2:
                    return "DESCRIP_INIT_POSITION_SET";
                case 3:
                    return "FIRST_ST_ANG_SET_GEARNORMAL";
                case 4:
                    return "FIRST_ST_ANG_SET_GEAR_TOGGLE";
                case 5:
                    return "DESCRIP_FIRST_ST_ANG_SET";
                case 6:
                    return "GUIDE_LINE_SET_GEAR_NORMAL";
                case 7:
                    return "GUIDE_LINE_SETTING_TOGGLE";
                case 8:
                    return "DESCRIP_GUIDE_LINE_SET";
                case 9:
                    return "SECOND_ST_ANG_SET_GEAR_NORMAL";
                case 10:
                    return "SECOND_ST_ANG_SET_GEAR_TOGGLE";
                case 11:
                    return "DESCRIP_SECOND_ST_ANG_SET";
                case 12:
                    return "PARKING_DONE_NORMAL";
                case 13:
                    return "PARKING_DONE_TOGGLE";
                case 14:
                    return "DESCRIP_PARKDONE";
                case 15:
                    return "UNUSUAL_FINISH_SPEED";
                case 16:
                    return "UNUSUAL_FINISH_GEAR";
                case 17:
                    return "UNUSUAL_FINISH_ANGLE";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuPgsState {
        public static final int DESCRIPTION_MODE_SELECT = 3;
        public static final int FRONT_CAMERA_VIEW = 1;
        public static final int GARAGE_PARKING = 4;
        public static final int GARAGE_PARKING_LEFT = 5;
        public static final int GARAGE_PARKING_RIGHT = 6;
        public static final int HEAD_UNIT_BOOTING = 11;
        public static final int INVALID = 15;
        public static final int OFF = 0;
        public static final int PARALLEL_PARKING = 7;
        public static final int PARALLEL_PARKING_LEFT = 8;
        public static final int PARALLEL_PARKING_RIGHT = 9;
        public static final int REAR_CAMERA_VIEW = 2;
        public static final int SETTING_VIEW = 10;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "FRONT_CAMERA_VIEW";
                case 2:
                    return "REAR_CAMERA_VIEW";
                case 3:
                    return "DESCRIPTION_MODE_SELECT";
                case 4:
                    return "GARAGE_PARKING";
                case 5:
                    return "GARAGE_PARKING_LEFT";
                case 6:
                    return "GARAGE_PARKING_RIGHT";
                case 7:
                    return "PARALLEL_PARKING";
                case 8:
                    return "PARALLEL_PARKING_LEFT";
                case 9:
                    return "PARALLEL_PARKING_RIGHT";
                case 10:
                    return "SETTING_VIEW";
                case 11:
                    return "HEAD_UNIT_BOOTING";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huPgsState & 15) << 0);
        bArr[1] = (byte) ((this.huPgsParkGuideState & 31) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_AVM_PE_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huPgsState = 15;
        this.huPgsParkGuideState = 31;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuAvmPe01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huPgsState = (bArr[0] >>> 0) & 15;
        this.huPgsParkGuideState = (bArr[1] >>> 0) & 31;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huPgsState = parcel.readInt();
        this.huPgsParkGuideState = parcel.readInt();
    }

    public HuAvmPe01 setHuPgsParkGuideState(int i) {
        this.huPgsParkGuideState = i;
        return this;
    }

    public HuAvmPe01 setHuPgsState(int i) {
        this.huPgsState = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuAvmPe01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_AVM_PE_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huPgsState=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPgsState));
        stringBuffer.append("(" + HuPgsState.valueToString(this.huPgsState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPgsParkGuideState=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPgsParkGuideState));
        stringBuffer.append("(" + HuPgsParkGuideState.valueToString(this.huPgsParkGuideState) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuAvmPe01 huAvmPe01 = (HuAvmPe01) iVIMessage;
            if (huAvmPe01.huPgsState >= 0) {
                this.huPgsState = huAvmPe01.huPgsState;
            }
            if (huAvmPe01.huPgsParkGuideState >= 0) {
                this.huPgsParkGuideState = huAvmPe01.huPgsParkGuideState;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huPgsState);
        parcel.writeInt(this.huPgsParkGuideState);
    }
}
