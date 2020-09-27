package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AvmPe01 extends IVIMessage {
    public int avmParkingAssistStep = -1;
    public int avmPopupMsg = -1;
    public int pgsOption = -1;
    public int pgsParkGuideState = -1;
    public int pgsState = -1;
    public int pgsVersion = -1;
    public int rearCameraReq = -1;

    public static final class AvmParkingAssistStep {
        public static final int GARAGE_PARK_COMPLETED = 6;
        public static final int LEFT_GARAGE_STEP1 = 2;
        public static final int LEFT_GARAGE_STEP2 = 3;
        public static final int LEFT_PARALLEL_STEP1 = 7;
        public static final int LEFT_PARALLEL_STEP2 = 8;
        public static final int MESSAGE_NOT_DISPLAY = 1;
        public static final int NOT_USED = 0;
        public static final int RIGHT_GARAGE_STEP1 = 4;
        public static final int RIGHT_GARAGE_STEP2 = 5;
        public static final int RIGHT_PARALLEL = 10;
        public static final int RIGHT_PARALLEL_STEP1 = 9;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "MESSAGE_NOT_DISPLAY";
                case 2:
                    return "LEFT_GARAGE_STEP1";
                case 3:
                    return "LEFT_GARAGE_STEP2";
                case 4:
                    return "RIGHT_GARAGE_STEP1";
                case 5:
                    return "RIGHT_GARAGE_STEP2";
                case 6:
                    return "GARAGE_PARK_COMPLETED";
                case 7:
                    return "LEFT_PARALLEL_STEP1";
                case 8:
                    return "LEFT_PARALLEL_STEP2";
                case 9:
                    return "RIGHT_PARALLEL_STEP1";
                case 10:
                    return "RIGHT_PARALLEL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmPopupMsg {
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;
        public static final int NO_MESSAGE = 1;
        public static final int RELEASE_PARKING_ASSIST_MODE = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "NO_MESSAGE";
                case 2:
                    return "RELEASE_PARKING_ASSIST_MODE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PgsOption {
        public static final int INVALID = 31;

        public static String valueToString(int i) {
            switch (i) {
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PgsParkGuideState {
        public static final int DESCRIPTION_INIT_POSITION_SET1 = 2;
        public static final int DESCRIPTION_ST_ANG_SET2_2 = 5;
        public static final int GUIDE_LINE_SET = 6;
        public static final int INIT_POSITION_SET1 = 1;
        public static final int INVALID = 31;
        public static final int OFF = 0;
        public static final int ST_ANG_SET_GEAR_NORMAL2_1 = 3;
        public static final int ST_ANG_SET_GEAR_TOG_2_1 = 4;
        public static final int UNUSUAL_FINISH_ANGLE = 17;
        public static final int UNUSUAL_FINISH_GEAR = 16;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "INIT_POSITION_SET1";
                case 2:
                    return "DESCRIPTION_INIT_POSITION_SET1";
                case 3:
                    return "ST_ANG_SET_GEAR_NORMAL2_1";
                case 4:
                    return "ST_ANG_SET_GEAR_TOG_2_1";
                case 5:
                    return "DESCRIPTION_ST_ANG_SET2_2";
                case 6:
                    return "GUIDE_LINE_SET";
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

    public static final class PgsState {
        public static final int DESCRIPTION_MODE_SELECT = 3;
        public static final int FRONT_CAMERA_VIEW = 1;
        public static final int GARAGE_PARKING = 4;
        public static final int GARAGE_PARKING_LEFT = 5;
        public static final int GARAGE_PARKING_RIGHT = 6;
        public static final int HEAD_UNIT = 11;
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
                    return "HEAD_UNIT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PgsVersion {
        public static final int INVALID = 65535;
        public static final int NOT_USE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USE";
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RearCameraReq {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f521ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) ((this.pgsState & 15) << 0), (byte) ((this.pgsParkGuideState & 31) << 0), (byte) ((this.pgsOption & 31) << 0), (byte) ((this.pgsVersion >>> 8) & 255), (byte) (((this.pgsVersion >>> 0) & 255) << 0), (byte) ((this.avmParkingAssistStep & 15) << 0), (byte) ((this.avmPopupMsg & 15) << 0), (byte) ((this.rearCameraReq & 3) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AVM_PE_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.pgsState = 0;
        this.pgsParkGuideState = 31;
        this.pgsOption = 31;
        this.pgsVersion = 65535;
        this.avmParkingAssistStep = 0;
        this.avmPopupMsg = 15;
        this.rearCameraReq = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("AvmPe01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.pgsState = (bArr[0] >>> 0) & 15;
        this.pgsParkGuideState = (bArr[1] >>> 0) & 31;
        this.pgsOption = (bArr[2] >>> 0) & 31;
        this.pgsVersion = (((bArr[3] >>> 0) & 255) << 8) | (((bArr[4] >>> 0) & 255) << 0);
        this.avmParkingAssistStep = (bArr[5] >>> 0) & 15;
        this.avmPopupMsg = (bArr[6] >>> 0) & 15;
        this.rearCameraReq = (bArr[7] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.pgsState = parcel.readInt();
        this.pgsParkGuideState = parcel.readInt();
        this.pgsOption = parcel.readInt();
        this.pgsVersion = parcel.readInt();
        this.avmParkingAssistStep = parcel.readInt();
        this.avmPopupMsg = parcel.readInt();
        this.rearCameraReq = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AvmPe01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AVM_PE_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("pgsState=");
        stringBuffer.append("0x" + Integer.toHexString(this.pgsState));
        stringBuffer.append("(" + PgsState.valueToString(this.pgsState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("pgsParkGuideState=");
        stringBuffer.append("0x" + Integer.toHexString(this.pgsParkGuideState));
        stringBuffer.append("(" + PgsParkGuideState.valueToString(this.pgsParkGuideState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("pgsOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.pgsOption));
        stringBuffer.append("(" + PgsOption.valueToString(this.pgsOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("pgsVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.pgsVersion));
        stringBuffer.append("(" + PgsVersion.valueToString(this.pgsVersion) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmParkingAssistStep=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmParkingAssistStep));
        stringBuffer.append("(" + AvmParkingAssistStep.valueToString(this.avmParkingAssistStep) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmPopupMsg=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmPopupMsg));
        stringBuffer.append("(" + AvmPopupMsg.valueToString(this.avmPopupMsg) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rearCameraReq=");
        stringBuffer.append("0x" + Integer.toHexString(this.rearCameraReq));
        stringBuffer.append("(" + RearCameraReq.valueToString(this.rearCameraReq) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AvmPe01 avmPe01 = (AvmPe01) iVIMessage;
            if (avmPe01.pgsState >= 0) {
                this.pgsState = avmPe01.pgsState;
            }
            if (avmPe01.pgsParkGuideState >= 0) {
                this.pgsParkGuideState = avmPe01.pgsParkGuideState;
            }
            if (avmPe01.pgsOption >= 0) {
                this.pgsOption = avmPe01.pgsOption;
            }
            if (avmPe01.pgsVersion >= 0) {
                this.pgsVersion = avmPe01.pgsVersion;
            }
            if (avmPe01.avmParkingAssistStep >= 0) {
                this.avmParkingAssistStep = avmPe01.avmParkingAssistStep;
            }
            if (avmPe01.avmPopupMsg >= 0) {
                this.avmPopupMsg = avmPe01.avmPopupMsg;
            }
            if (avmPe01.rearCameraReq >= 0) {
                this.rearCameraReq = avmPe01.rearCameraReq;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.pgsState);
        parcel.writeInt(this.pgsParkGuideState);
        parcel.writeInt(this.pgsOption);
        parcel.writeInt(this.pgsVersion);
        parcel.writeInt(this.avmParkingAssistStep);
        parcel.writeInt(this.avmPopupMsg);
        parcel.writeInt(this.rearCameraReq);
    }
}
