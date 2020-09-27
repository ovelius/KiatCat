package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AvmPe00 extends IVIMessage {
    public int avmCameraType = -1;
    public int avmDisplayMessage = -1;
    public int avmFrontBtnType = -1;
    public int avmHuBlackScreen = -1;
    public int avmHuFrontViewOption = -1;
    public int avmHuFrontViewPointOpt = -1;
    public int avmHuRearViewOption = -1;
    public int avmHuRearViewPointOpt = -1;
    public int avmOption = -1;
    public int avmParkingAssistBtnSts = -1;
    public int avmReady = -1;
    public int avmType = -1;
    public int avmVersion = -1;
    public int avmView = -1;

    public static final class AvmCameraType {
        public static final int FULL_TYPE = 1;
        public static final int HALF_TYPE = 2;
        public static final int INVALID = 7;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "FULL_TYPE";
                case 2:
                    return "HALF_TYPE";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmDisplayMessage {
        public static final int CALIBRATION_MODE = 2;
        public static final int INVALID = 255;
        public static final int NO_MESSAGE = 1;
        public static final int OFF = 0;
        public static final int SELECT_PARKINGASSIST_MODE = 58;
        public static final int WARNING_FRONT = 62;
        public static final int WARNING_REAR = 63;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "NO_MESSAGE";
                case 2:
                    return "CALIBRATION_MODE";
                case 58:
                    return "SELECT_PARKINGASSIST_MODE";
                case 62:
                    return "WARNING_FRONT";
                case 63:
                    return "WARNING_REAR";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmFrontBtnType {
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;
        public static final int SECTION_TYPE = 2;
        public static final int WIDE_BTN_TYPE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "WIDE_BTN_TYPE";
                case 2:
                    return "SECTION_TYPE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmHuBlackScreen {
        public static final int AVM_MODE_END_REQUEST = 2;
        public static final int AVM_MODE_START_REQUEST = 1;
        public static final int BLACK_SCREEN_OFF_REQUEST = 4;
        public static final int BLACK_SCREEN_ON_REQUEST = 3;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "AVM_MODE_START_REQUEST";
                case 2:
                    return "AVM_MODE_END_REQUEST";
                case 3:
                    return "BLACK_SCREEN_ON_REQUEST";
                case 4:
                    return "BLACK_SCREEN_OFF_REQUEST";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmHuFrontViewOption {
        public static final int AVM_FRONT = 1;
        public static final int FRONT_FULL = 4;
        public static final int FR_LH_FRONT = 2;
        public static final int FR_RH_FRONT = 3;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "AVM_FRONT";
                case 2:
                    return "FR_LH_FRONT";
                case 3:
                    return "FR_RH_FRONT";
                case 4:
                    return "FRONT_FULL";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmHuFrontViewPointOpt {
        public static final int DEGREE_30 = 1;
        public static final int DEGREE_45 = 2;
        public static final int DEGREE_60 = 3;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "DEGREE_30";
                case 2:
                    return "DEGREE_45";
                case 3:
                    return "DEGREE_60";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmHuRearViewOption {
        public static final int AVM_REAR = 1;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;
        public static final int REAR_FULL = 4;
        public static final int RR_LH_REAR = 2;
        public static final int RR_RH_REAR = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "AVM_REAR";
                case 2:
                    return "RR_LH_REAR";
                case 3:
                    return "RR_RH_REAR";
                case 4:
                    return "REAR_FULL";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmHuRearViewPointOpt {
        public static final int DEGREE_30 = 1;
        public static final int DEGREE_45 = 2;
        public static final int DEGREE_60 = 3;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "DEGREE_30";
                case 2:
                    return "DEGREE_45";
                case 3:
                    return "DEGREE_60";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmOption {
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

    public static final class AvmParkingAssistBtnSts {
        public static final int EXIT = 3;
        public static final int INVALID = 7;
        public static final int NOT_USED = 0;
        public static final int START_BTN = 2;
        public static final int START_BTN_DEACTIVATION = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "START_BTN_DEACTIVATION";
                case 2:
                    return "START_BTN";
                case 3:
                    return "EXIT";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmReady {
        public static final int AVM_MODE_END_REQUEST = 2;
        public static final int AVM_MODE_START_REQUEST = 1;
        public static final int BLACK_SCREEN_OFF_REQUEST = 4;
        public static final int BLACK_SCREEN_ON_REQUEST = 3;
        public static final int INVALID = 15;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "AVM_MODE_START_REQUEST";
                case 2:
                    return "AVM_MODE_END_REQUEST";
                case 3:
                    return "BLACK_SCREEN_ON_REQUEST";
                case 4:
                    return "BLACK_SCREEN_OFF_REQUEST";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmType {
        public static final int CHINA = 4;
        public static final int DOM = 1;

        /* renamed from: EU */
        public static final int f519EU = 3;
        public static final int INVALID = 15;

        /* renamed from: NA */
        public static final int f520NA = 2;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "DOM";
                case 2:
                    return "NA";
                case 3:
                    return "EU";
                case 4:
                    return "CHINA";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AvmVersion {
        public static final int INVALID = 65535;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public  static final class AvmView {
        public static final int AVM_FRONT_VIEW = 3;
        public static final int AVM_OFF = 1;
        public static final int AVM_PAS_FRONT_VIEW = 20;
        public static final int AVM_PAS_REAR_VIEW = 21;
        public static final int AVM_REAR_VIEW = 2;
        public static final int CALIBRATION_INITIAL = 10;
        public static final int DIRECT_AVM_VIDEO_OUT_VIEW = 15;
        public static final int FRONT_2_SECTION_VIEW = 19;
        public static final int FRONT_CAMERA_CALIBRATION_VIEW = 11;
        public static final int FRONT_LEFT_FRONT_VIEW = 5;
        public static final int FRONT_RIGHT_FRONT_VIEW = 7;
        public static final int FRONT_WIDE_VIEW = 9;
        public static final int HALF_CALIBRATION_INIT_VIEW = 22;
        public static final int INVALID = 31;
        public static final int LEFT_CAMERA_CALIBRATION_VIEW = 13;
        public static final int NOT_USED = 0;
        public static final int PARKING_ASSIST_FRONT_VIEW = 18;
        public static final int PARKING_ASSIST_INIT_VIEW = 16;
        public static final int PARKING_ASSIST_REAR_VIEW = 17;
        public static final int REAR_CAMERA_CALIBRATION_VIEW = 12;
        public static final int REAR_LEFT_REAR_VIEW = 4;
        public static final int REAR_RIGHT_REAR_VIEW = 6;
        public static final int REAR_WIDE_VIEW = 8;
        public static final int RIGHT_CAMERA_CALIBRATION_VIEW = 14;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "AVM_OFF";
                case 2:
                    return "AVM_REAR_VIEW";
                case 3:
                    return "AVM_FRONT_VIEW";
                case 4:
                    return "REAR_LEFT_REAR_VIEW";
                case 5:
                    return "FRONT_LEFT_FRONT_VIEW";
                case 6:
                    return "REAR_RIGHT_REAR_VIEW";
                case 7:
                    return "FRONT_RIGHT_FRONT_VIEW";
                case 8:
                    return "REAR_WIDE_VIEW";
                case 9:
                    return "FRONT_WIDE_VIEW";
                case 10:
                    return "CALIBRATION_INITIAL";
                case 11:
                    return "FRONT_CAMERA_CALIBRATION_VIEW";
                case 12:
                    return "REAR_CAMERA_CALIBRATION_VIEW";
                case 13:
                    return "LEFT_CAMERA_CALIBRATION_VIEW";
                case 14:
                    return "RIGHT_CAMERA_CALIBRATION_VIEW";
                case 15:
                    return "DIRECT_AVM_VIDEO_OUT_VIEW";
                case 16:
                    return "PARKING_ASSIST_INIT_VIEW";
                case 17:
                    return "PARKING_ASSIST_REAR_VIEW";
                case 18:
                    return "PARKING_ASSIST_FRONT_VIEW";
                case 19:
                    return "FRONT_2_SECTION_VIEW";
                case 20:
                    return "AVM_PAS_FRONT_VIEW";
                case 21:
                    return "AVM_PAS_REAR_VIEW";
                case 22:
                    return "HALF_CALIBRATION_INIT_VIEW";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.avmParkingAssistBtnSts & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.avmView & 31) << 0)));
        bArr[1] = (byte) (this.avmDisplayMessage & 255);
        bArr[2] = (byte) ((this.avmReady & 15) << 4);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.avmHuBlackScreen & 15) << 0)));
        bArr[3] = (byte) ((this.avmHuRearViewPointOpt & 15) << 4);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.avmType & 15) << 0)));
        bArr[4] = (byte) ((this.avmHuFrontViewPointOpt & 15) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.avmOption & 15) << 0)));
        bArr[5] = (byte) ((this.avmHuFrontViewOption & 15) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.avmHuRearViewOption & 15) << 0)));
        bArr[6] = (byte) ((this.avmVersion >>> 8) & 255);
        bArr[7] = (byte) (((this.avmVersion >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AVM_PE_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.avmParkingAssistBtnSts = 7;
        this.avmView = 31;
        this.avmDisplayMessage = 255;
        this.avmReady = 15;
        this.avmHuBlackScreen = 15;
        this.avmHuRearViewPointOpt = 15;
        this.avmType = 15;
        this.avmFrontBtnType = 15;
        this.avmHuFrontViewPointOpt = 15;
        this.avmCameraType = 7;
        this.avmOption = 15;
        this.avmHuFrontViewOption = 15;
        this.avmHuRearViewOption = 15;
        this.avmVersion = 65535;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("AvmPe00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.avmParkingAssistBtnSts = (bArr[0] >>> 5) & 7;
        this.avmView = (bArr[0] >>> 0) & 31;
        this.avmDisplayMessage = (bArr[1] >>> 0) & 255;
        this.avmReady = (bArr[2] >>> 4) & 15;
        this.avmHuBlackScreen = (bArr[2] >>> 0) & 15;
        this.avmHuRearViewPointOpt = (bArr[3] >>> 4) & 15;
        this.avmType = (bArr[3] >>> 0) & 15;
        this.avmFrontBtnType = this.avmType;
        this.avmHuFrontViewPointOpt = (bArr[4] >>> 4) & 15;
        this.avmCameraType = this.avmHuFrontViewPointOpt & 7;
        this.avmOption = (bArr[4] >>> 0) & 15;
        this.avmHuFrontViewOption = (bArr[5] >>> 4) & 15;
        this.avmHuRearViewOption = (bArr[5] >>> 0) & 15;
        this.avmVersion = (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.avmParkingAssistBtnSts = parcel.readInt();
        this.avmView = parcel.readInt();
        this.avmDisplayMessage = parcel.readInt();
        this.avmReady = parcel.readInt();
        this.avmHuBlackScreen = parcel.readInt();
        this.avmHuRearViewPointOpt = parcel.readInt();
        this.avmType = parcel.readInt();
        this.avmFrontBtnType = parcel.readInt();
        this.avmHuFrontViewPointOpt = parcel.readInt();
        this.avmCameraType = parcel.readInt();
        this.avmOption = parcel.readInt();
        this.avmHuFrontViewOption = parcel.readInt();
        this.avmHuRearViewOption = parcel.readInt();
        this.avmVersion = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AvmPe00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AVM_PE_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("avmParkingAssistBtnSts=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmParkingAssistBtnSts));
        stringBuffer.append("(" + AvmParkingAssistBtnSts.valueToString(this.avmParkingAssistBtnSts) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmView=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmView));
        stringBuffer.append("(" + AvmView.valueToString(this.avmView) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmDisplayMessage=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmDisplayMessage));
        stringBuffer.append("(" + AvmDisplayMessage.valueToString(this.avmDisplayMessage) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmReady=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmReady));
        stringBuffer.append("(" + AvmReady.valueToString(this.avmReady) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmHuBlackScreen=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmHuBlackScreen));
        stringBuffer.append("(" + AvmHuBlackScreen.valueToString(this.avmHuBlackScreen) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmHuRearViewPointOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmHuRearViewPointOpt));
        stringBuffer.append("(" + AvmHuRearViewPointOpt.valueToString(this.avmHuRearViewPointOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmType=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmType));
        stringBuffer.append("(" + AvmType.valueToString(this.avmType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("0x" + Integer.toHexString(this.avmFrontBtnType));
        stringBuffer.append("(" + AvmFrontBtnType.valueToString(this.avmFrontBtnType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmHuFrontViewPointOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmHuFrontViewPointOpt));
        stringBuffer.append("(" + AvmHuFrontViewPointOpt.valueToString(this.avmHuFrontViewPointOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("0x" + Integer.toHexString(this.avmCameraType));
        stringBuffer.append("(" + AvmCameraType.valueToString(this.avmCameraType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmOption));
        stringBuffer.append("(" + AvmOption.valueToString(this.avmOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmHuFrontViewOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmHuFrontViewOption));
        stringBuffer.append("(" + AvmHuFrontViewOption.valueToString(this.avmHuFrontViewOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmHuRearViewOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmHuRearViewOption));
        stringBuffer.append("(" + AvmHuRearViewOption.valueToString(this.avmHuRearViewOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avmVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.avmVersion));
        stringBuffer.append("(" + AvmVersion.valueToString(this.avmVersion) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AvmPe00 avmPe00 = (AvmPe00) iVIMessage;
            if (avmPe00.avmParkingAssistBtnSts >= 0) {
                this.avmParkingAssistBtnSts = avmPe00.avmParkingAssistBtnSts;
            }
            if (avmPe00.avmView >= 0) {
                this.avmView = avmPe00.avmView;
            }
            if (avmPe00.avmDisplayMessage >= 0) {
                this.avmDisplayMessage = avmPe00.avmDisplayMessage;
            }
            if (avmPe00.avmReady >= 0) {
                this.avmReady = avmPe00.avmReady;
            }
            if (avmPe00.avmHuBlackScreen >= 0) {
                this.avmHuBlackScreen = avmPe00.avmHuBlackScreen;
            }
            if (avmPe00.avmHuRearViewPointOpt >= 0) {
                this.avmHuRearViewPointOpt = avmPe00.avmHuRearViewPointOpt;
            }
            if (avmPe00.avmType >= 0) {
                this.avmType = avmPe00.avmType;
            }
            if (avmPe00.avmFrontBtnType >= 0) {
                this.avmFrontBtnType = avmPe00.avmFrontBtnType;
            }
            if (avmPe00.avmHuFrontViewPointOpt >= 0) {
                this.avmHuFrontViewPointOpt = avmPe00.avmHuFrontViewPointOpt;
            }
            if (avmPe00.avmCameraType >= 0) {
                this.avmCameraType = avmPe00.avmCameraType;
            }
            if (avmPe00.avmOption >= 0) {
                this.avmOption = avmPe00.avmOption;
            }
            if (avmPe00.avmHuFrontViewOption >= 0) {
                this.avmHuFrontViewOption = avmPe00.avmHuFrontViewOption;
            }
            if (avmPe00.avmHuRearViewOption >= 0) {
                this.avmHuRearViewOption = avmPe00.avmHuRearViewOption;
            }
            if (avmPe00.avmVersion >= 0) {
                this.avmVersion = avmPe00.avmVersion;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.avmParkingAssistBtnSts);
        parcel.writeInt(this.avmView);
        parcel.writeInt(this.avmDisplayMessage);
        parcel.writeInt(this.avmReady);
        parcel.writeInt(this.avmHuBlackScreen);
        parcel.writeInt(this.avmHuRearViewPointOpt);
        parcel.writeInt(this.avmType);
        parcel.writeInt(this.avmFrontBtnType);
        parcel.writeInt(this.avmHuFrontViewPointOpt);
        parcel.writeInt(this.avmCameraType);
        parcel.writeInt(this.avmOption);
        parcel.writeInt(this.avmHuFrontViewOption);
        parcel.writeInt(this.avmHuRearViewOption);
        parcel.writeInt(this.avmVersion);
    }
}
