package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuAvmE00 extends IVIMessage {
    public int huAvmCalCmd = -1;
    public int huAvmCalMethod = -1;
    public int huAvmCameraOff = -1;
    public int huAvmCrossLineMoveCmd = -1;
    public int huAvmFrontViewOption = -1;
    public int huAvmFrontViewPointOpt = -1;
    public int huAvmOption = -1;
    public int huAvmPtX = -1;
    public int huAvmPtY = -1;
    public int huAvmRearViewOption = -1;
    public int huAvmRearViewPointOpt = -1;
    public int huAvmSaveCtrlPoint = -1;
    public int huAvmSelectedMenu = -1;

    public static final class HuAvmCalCmd {
        public static final int ENTER = 3;
        public static final int FINISH = 4;
        public static final int FRONT_CAL = 5;
        public static final int INVALID = 15;
        public static final int LEFT_CAL = 7;
        public static final int OFF = 0;
        public static final int REAR_CAL = 6;
        public static final int RE_ENTER = 2;
        public static final int RIGHT_CAL = 8;
        public static final int UPDATE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "UPDATE";
                case 2:
                    return "RE_ENTER";
                case 3:
                    return "ENTER";
                case 4:
                    return "FINISH";
                case 5:
                    return "FRONT_CAL";
                case 6:
                    return "REAR_CAL";
                case 7:
                    return "LEFT_CAL";
                case 8:
                    return "RIGHT_CAL";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmCalMethod {
        public static final int AUTO = 2;
        public static final int INVALID = 3;
        public static final int MANUAL = 1;
        public static final int NO_INIT_CONDITION = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_INIT_CONDITION";
                case 1:
                    return "MANUAL";
                case 2:
                    return "AUTO";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmCameraOff {
        public static final int CAMERA_OFF = 1;
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "CAMERA_OFF";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmCrossLineMoveCmd {
        public static final int INVALID = 15;
        public static final int MOVE_DOWN = 4;
        public static final int MOVE_LEFT = 2;
        public static final int MOVE_RIGHT = 1;
        public static final int MOVE_UP = 3;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "MOVE_RIGHT";
                case 2:
                    return "MOVE_LEFT";
                case 3:
                    return "MOVE_UP";
                case 4:
                    return "MOVE_DOWN";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmFrontViewOption {
        public static final int AVM_FRONT = 1;
        public static final int FRONT2_SECTION_VIEW = 5;
        public static final int FRONT_LEFT_FRONT = 2;
        public static final int FRONT_RIGHT_FRONT = 3;
        public static final int FRONT_WIDE = 4;
        public static final int INVALID = 15;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "AVM_FRONT";
                case 2:
                    return "FRONT_LEFT_FRONT";
                case 3:
                    return "FRONT_RIGHT_FRONT";
                case 4:
                    return "FRONT_WIDE";
                case 5:
                    return "FRONT2_SECTION_VIEW";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmFrontViewPointOpt {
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

    public static final class HuAvmOption {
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

    public static final class HuAvmPtX {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmPtY {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmRearViewOption {
        public static final int AVM_REAR = 1;
        public static final int INVALID = 15;
        public static final int NONE = 0;
        public static final int REAR_LEFT_REAR = 2;
        public static final int REAR_RIGHT_REAR = 3;
        public static final int REAR_WIDE = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "AVM_REAR";
                case 2:
                    return "REAR_LEFT_REAR";
                case 3:
                    return "REAR_RIGHT_REAR";
                case 4:
                    return "REAR_WIDE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmRearViewPointOpt {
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

    public static final class HuAvmSaveCtrlPoint {
        public static final int INVALID = 3;
        public static final int NOT_USED = 0;
        public static final int RESERVED = 2;
        public static final int START_CMD = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "START_CMD";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmSelectedMenu {
        public static final int AVM_FRONT_VIEW = 2;
        public static final int AVM_PAS_REAR_VIEW = 10;
        public static final int AVM_REAR_VIEW = 1;
        public static final int FRONT2_SECTION_VIEW = 9;
        public static final int FRONT_LEFT_FRONT_VIEW = 4;
        public static final int FRONT_RIGHT_FRONT_VIEW = 6;
        public static final int FRONT_WIDE_VIEW = 8;
        public static final int INVALID = 31;
        public static final int OFF = 0;
        public static final int REAR_LEFT_REAR_VIEW = 3;
        public static final int REAR_RIGHT_REAR_VIEW = 5;
        public static final int REAR_WIDE_VIEW = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "AVM_REAR_VIEW";
                case 2:
                    return "AVM_FRONT_VIEW";
                case 3:
                    return "REAR_LEFT_REAR_VIEW";
                case 4:
                    return "FRONT_LEFT_FRONT_VIEW";
                case 5:
                    return "REAR_RIGHT_REAR_VIEW";
                case 6:
                    return "FRONT_RIGHT_FRONT_VIEW";
                case 7:
                    return "REAR_WIDE_VIEW";
                case 8:
                    return "FRONT_WIDE_VIEW";
                case 9:
                    return "FRONT2_SECTION_VIEW";
                case 10:
                    return "AVM_PAS_REAR_VIEW";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huAvmSaveCtrlPoint & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.huAvmCalMethod & 3) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.huAvmCalCmd & 15) << 0)));
        bArr[1] = (byte) ((this.huAvmPtX >>> 4) & 255);
        bArr[2] = (byte) (((this.huAvmPtX >>> 0) & 15) << 4);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.huAvmRearViewPointOpt & 15) << 0)));
        bArr[3] = (byte) ((this.huAvmPtY >>> 4) & 255);
        bArr[4] = (byte) (((this.huAvmPtY >>> 0) & 15) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.huAvmFrontViewPointOpt & 15) << 0)));
        bArr[5] = (byte) ((this.huAvmCameraOff & 3) << 5);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.huAvmSelectedMenu & 31) << 0)));
        bArr[6] = (byte) ((this.huAvmCrossLineMoveCmd & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.huAvmOption & 15) << 0)));
        bArr[7] = (byte) ((this.huAvmFrontViewOption & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.huAvmRearViewOption & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_AVM_E_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huAvmSaveCtrlPoint = 3;
        this.huAvmCalMethod = 3;
        this.huAvmCalCmd = 15;
        this.huAvmPtX = 1023;
        this.huAvmRearViewPointOpt = 15;
        this.huAvmPtY = 1023;
        this.huAvmFrontViewPointOpt = 15;
        this.huAvmCameraOff = 3;
        this.huAvmSelectedMenu = 31;
        this.huAvmCrossLineMoveCmd = 15;
        this.huAvmOption = 15;
        this.huAvmFrontViewOption = 15;
        this.huAvmRearViewOption = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuAvmE00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huAvmSaveCtrlPoint = (bArr[0] >>> 6) & 3;
        this.huAvmCalMethod = (bArr[0] >>> 4) & 3;
        this.huAvmCalCmd = (bArr[0] >>> 0) & 15;
        this.huAvmPtX = (((bArr[1] >>> 0) & 255) << 4) | (((bArr[2] >>> 4) & 15) << 0);
        this.huAvmRearViewPointOpt = (bArr[2] >>> 0) & 15;
        this.huAvmPtY = (((bArr[3] >>> 0) & 255) << 4) | (((bArr[4] >>> 4) & 15) << 0);
        this.huAvmFrontViewPointOpt = (bArr[4] >>> 0) & 15;
        this.huAvmCameraOff = (bArr[5] >>> 5) & 3;
        this.huAvmSelectedMenu = (bArr[5] >>> 0) & 31;
        this.huAvmCrossLineMoveCmd = (bArr[6] >>> 4) & 15;
        this.huAvmOption = (bArr[6] >>> 0) & 15;
        this.huAvmFrontViewOption = (bArr[7] >>> 4) & 15;
        this.huAvmRearViewOption = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huAvmSaveCtrlPoint = parcel.readInt();
        this.huAvmCalMethod = parcel.readInt();
        this.huAvmCalCmd = parcel.readInt();
        this.huAvmPtX = parcel.readInt();
        this.huAvmRearViewPointOpt = parcel.readInt();
        this.huAvmPtY = parcel.readInt();
        this.huAvmFrontViewPointOpt = parcel.readInt();
        this.huAvmCameraOff = parcel.readInt();
        this.huAvmSelectedMenu = parcel.readInt();
        this.huAvmCrossLineMoveCmd = parcel.readInt();
        this.huAvmOption = parcel.readInt();
        this.huAvmFrontViewOption = parcel.readInt();
        this.huAvmRearViewOption = parcel.readInt();
    }

    public HuAvmE00 setHuAvmCalCmd(int i) {
        this.huAvmCalCmd = i;
        return this;
    }

    public HuAvmE00 setHuAvmCalMethod(int i) {
        this.huAvmCalMethod = i;
        return this;
    }

    public HuAvmE00 setHuAvmCameraOff(int i) {
        this.huAvmCameraOff = i;
        return this;
    }

    public HuAvmE00 setHuAvmCrossLineMoveCmd(int i) {
        this.huAvmCrossLineMoveCmd = i;
        return this;
    }

    public HuAvmE00 setHuAvmFrontViewOption(int i) {
        this.huAvmFrontViewOption = i;
        return this;
    }

    public HuAvmE00 setHuAvmFrontViewPointOpt(int i) {
        this.huAvmFrontViewPointOpt = i;
        return this;
    }

    public HuAvmE00 setHuAvmOption(int i) {
        this.huAvmOption = i;
        return this;
    }

    public HuAvmE00 setHuAvmPtX(int i) {
        this.huAvmPtX = i;
        return this;
    }

    public HuAvmE00 setHuAvmPtY(int i) {
        this.huAvmPtY = i;
        return this;
    }

    public HuAvmE00 setHuAvmRearViewOption(int i) {
        this.huAvmRearViewOption = i;
        return this;
    }

    public HuAvmE00 setHuAvmRearViewPointOpt(int i) {
        this.huAvmRearViewPointOpt = i;
        return this;
    }

    public HuAvmE00 setHuAvmSaveCtrlPoint(int i) {
        this.huAvmSaveCtrlPoint = i;
        return this;
    }

    public HuAvmE00 setHuAvmSelectedMenu(int i) {
        this.huAvmSelectedMenu = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuAvmE00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_AVM_E_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huAvmSaveCtrlPoint=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmSaveCtrlPoint));
        stringBuffer.append("(" + HuAvmSaveCtrlPoint.valueToString(this.huAvmSaveCtrlPoint) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmCalMethod=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmCalMethod));
        stringBuffer.append("(" + HuAvmCalMethod.valueToString(this.huAvmCalMethod) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmCalCmd=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmCalCmd));
        stringBuffer.append("(" + HuAvmCalCmd.valueToString(this.huAvmCalCmd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmPtX=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmPtX));
        stringBuffer.append("(" + HuAvmPtX.valueToString(this.huAvmPtX) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmRearViewPointOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmRearViewPointOpt));
        stringBuffer.append("(" + HuAvmRearViewPointOpt.valueToString(this.huAvmRearViewPointOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmPtY=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmPtY));
        stringBuffer.append("(" + HuAvmPtY.valueToString(this.huAvmPtY) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmFrontViewPointOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmFrontViewPointOpt));
        stringBuffer.append("(" + HuAvmFrontViewPointOpt.valueToString(this.huAvmFrontViewPointOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmCameraOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmCameraOff));
        stringBuffer.append("(" + HuAvmCameraOff.valueToString(this.huAvmCameraOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmSelectedMenu=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmSelectedMenu));
        stringBuffer.append("(" + HuAvmSelectedMenu.valueToString(this.huAvmSelectedMenu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmCrossLineMoveCmd=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmCrossLineMoveCmd));
        stringBuffer.append("(" + HuAvmCrossLineMoveCmd.valueToString(this.huAvmCrossLineMoveCmd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmOption));
        stringBuffer.append("(" + HuAvmOption.valueToString(this.huAvmOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmFrontViewOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmFrontViewOption));
        stringBuffer.append("(" + HuAvmFrontViewOption.valueToString(this.huAvmFrontViewOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmRearViewOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmRearViewOption));
        stringBuffer.append("(" + HuAvmRearViewOption.valueToString(this.huAvmRearViewOption) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuAvmE00 huAvmE00 = (HuAvmE00) iVIMessage;
            if (huAvmE00.huAvmSaveCtrlPoint >= 0) {
                this.huAvmSaveCtrlPoint = huAvmE00.huAvmSaveCtrlPoint;
            }
            if (huAvmE00.huAvmCalMethod >= 0) {
                this.huAvmCalMethod = huAvmE00.huAvmCalMethod;
            }
            if (huAvmE00.huAvmCalCmd >= 0) {
                this.huAvmCalCmd = huAvmE00.huAvmCalCmd;
            }
            if (huAvmE00.huAvmPtX >= 0) {
                this.huAvmPtX = huAvmE00.huAvmPtX;
            }
            if (huAvmE00.huAvmRearViewPointOpt >= 0) {
                this.huAvmRearViewPointOpt = huAvmE00.huAvmRearViewPointOpt;
            }
            if (huAvmE00.huAvmPtY >= 0) {
                this.huAvmPtY = huAvmE00.huAvmPtY;
            }
            if (huAvmE00.huAvmFrontViewPointOpt >= 0) {
                this.huAvmFrontViewPointOpt = huAvmE00.huAvmFrontViewPointOpt;
            }
            if (huAvmE00.huAvmCameraOff >= 0) {
                this.huAvmCameraOff = huAvmE00.huAvmCameraOff;
            }
            if (huAvmE00.huAvmSelectedMenu >= 0) {
                this.huAvmSelectedMenu = huAvmE00.huAvmSelectedMenu;
            }
            if (huAvmE00.huAvmCrossLineMoveCmd >= 0) {
                this.huAvmCrossLineMoveCmd = huAvmE00.huAvmCrossLineMoveCmd;
            }
            if (huAvmE00.huAvmOption >= 0) {
                this.huAvmOption = huAvmE00.huAvmOption;
            }
            if (huAvmE00.huAvmFrontViewOption >= 0) {
                this.huAvmFrontViewOption = huAvmE00.huAvmFrontViewOption;
            }
            if (huAvmE00.huAvmRearViewOption >= 0) {
                this.huAvmRearViewOption = huAvmE00.huAvmRearViewOption;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huAvmSaveCtrlPoint);
        parcel.writeInt(this.huAvmCalMethod);
        parcel.writeInt(this.huAvmCalCmd);
        parcel.writeInt(this.huAvmPtX);
        parcel.writeInt(this.huAvmRearViewPointOpt);
        parcel.writeInt(this.huAvmPtY);
        parcel.writeInt(this.huAvmFrontViewPointOpt);
        parcel.writeInt(this.huAvmCameraOff);
        parcel.writeInt(this.huAvmSelectedMenu);
        parcel.writeInt(this.huAvmCrossLineMoveCmd);
        parcel.writeInt(this.huAvmOption);
        parcel.writeInt(this.huAvmFrontViewOption);
        parcel.writeInt(this.huAvmRearViewOption);
    }
}
