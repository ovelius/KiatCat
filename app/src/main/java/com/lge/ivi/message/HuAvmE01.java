package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class HuAvmE01 extends IVIMessage {
    public int cSelectedMenu = -1;
    public int ccpKeyValue = -1;
    public int huAvmAdditionalOption = -1;
    public int huAvmBtnEvent = -1;
    public int huAvmParkingAssistMenu = -1;
    public int huAvmParkingAssistSb = -1;
    public int huPgsOption = -1;
    public int huPgsSelectedMenu = -1;

    public static final class CSelectedMenu {
        public static final int BACK = 4;
        public static final int INVALID = 7;
        public static final int OFF = 0;
        public static final int PARALLEL = 2;
        public static final int TOP_VIEW = 3;
        public static final int VERTICAL = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VERTICAL";
                case 2:
                    return "PARALLEL";
                case 3:
                    return "TOP_VIEW";
                case 4:
                    return "BACK";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CcpKeyValue {
        public static final int BACK = 6;
        public static final int INVALID = 65535;
        public static final int MOVE_LEFT = 5;
        public static final int MOVE_RIGHT = 4;
        public static final int OFF = 0;

        /* renamed from: OK */
        public static final int f648OK = 1;
        public static final int TURN_LEFT = 3;
        public static final int TURN_RIGHT = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "OK";
                case 2:
                    return "TURN_RIGHT";
                case 3:
                    return "TURN_LEFT";
                case 4:
                    return "MOVE_RIGHT";
                case 5:
                    return "MOVE_LEFT";
                case 6:
                    return "BACK";
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmAdditionalOption {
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

    public static final class HuAvmBtnEvent {
        public static final int INVALID = 15;
        public static final int NOT_UESD = 0;
        public static final int PUSH_EXIT_DOOR_OPEN_BTN = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_UESD";
                case 1:
                    return "PUSH_EXIT_DOOR_OPEN_BTN";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmParkingAssistMenu {
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;
        public static final int PARKING_ASSIST_BTN_SELECT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "PARKING_ASSIST_BTN_SELECT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmParkingAssistSb {
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;
        public static final int PARALLEL_LEFT = 3;
        public static final int PARALLEL_RIGHT = 4;
        public static final int RIGHT_ANGLE_LEFT = 1;
        public static final int RIGHT_ANGLE_RIGHT = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "RIGHT_ANGLE_LEFT";
                case 2:
                    return "RIGHT_ANGLE_RIGHT";
                case 3:
                    return "PARALLEL_LEFT";
                case 4:
                    return "PARALLEL_RIGHT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuPgsOption {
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

    public static final class HuPgsSelectedMenu {
        public static final int DESCRIPTION = 1;
        public static final int FINISH = 7;
        public static final int GARAGE_PARK = 2;
        public static final int HEAD_UNIT_BOOTING = 9;
        public static final int INVALID = 15;
        public static final int NORMAL_VIEW = 5;
        public static final int OFF = 0;
        public static final int PARALLEL_PARK = 3;
        public static final int PREVIOUS = 8;
        public static final int SETTING = 4;
        public static final int TOP_VIEW = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "DESCRIPTION";
                case 2:
                    return "GARAGE_PARK";
                case 3:
                    return "PARALLEL_PARK";
                case 4:
                    return MetaInfo.EXTRA_APP_TYPE_SETTING;
                case 5:
                    return "NORMAL_VIEW";
                case 6:
                    return "TOP_VIEW";
                case 7:
                    return "FINISH";
                case 8:
                    return "PREVIOUS";
                case 9:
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
        bArr[0] = (byte) ((this.huPgsSelectedMenu & 15) << 0);
        bArr[1] = (byte) ((this.huPgsOption & 31) << 0);
        bArr[2] = (byte) ((this.ccpKeyValue >>> 8) & 255);
        bArr[3] = (byte) (((this.ccpKeyValue >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.cSelectedMenu & 7) << 0);
        bArr[6] = (byte) ((this.huAvmAdditionalOption & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.huAvmBtnEvent & 15) << 0)));
        bArr[7] = (byte) ((this.huAvmParkingAssistSb & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.huAvmParkingAssistMenu & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_AVM_E_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huPgsSelectedMenu = 15;
        this.huPgsOption = 31;
        this.ccpKeyValue = 65535;
        this.cSelectedMenu = 7;
        this.huAvmAdditionalOption = 255;
        this.huAvmBtnEvent = 15;
        this.huAvmParkingAssistSb = 15;
        this.huAvmParkingAssistMenu = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuAvmE01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huPgsSelectedMenu = (bArr[0] >>> 0) & 15;
        this.huPgsOption = (bArr[1] >>> 0) & 31;
        this.ccpKeyValue = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.cSelectedMenu = (bArr[4] >>> 0) & 7;
        this.huAvmAdditionalOption = (bArr[6] >>> 4) & 15;
        this.huAvmBtnEvent = (bArr[6] >>> 0) & 15;
        this.huAvmParkingAssistSb = (bArr[7] >>> 4) & 15;
        this.huAvmParkingAssistMenu = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huPgsSelectedMenu = parcel.readInt();
        this.huPgsOption = parcel.readInt();
        this.ccpKeyValue = parcel.readInt();
        this.cSelectedMenu = parcel.readInt();
        this.huAvmAdditionalOption = parcel.readInt();
        this.huAvmBtnEvent = parcel.readInt();
        this.huAvmParkingAssistSb = parcel.readInt();
        this.huAvmParkingAssistMenu = parcel.readInt();
    }

    public HuAvmE01 setCSelectedMenu(int i) {
        this.cSelectedMenu = i;
        return this;
    }

    public HuAvmE01 setCcpKeyValue(int i) {
        this.ccpKeyValue = i;
        return this;
    }

    public HuAvmE01 setHuAvmAdditionalOption(int i) {
        this.huAvmAdditionalOption = i;
        return this;
    }

    public HuAvmE01 setHuAvmBtnEvent(int i) {
        this.huAvmBtnEvent = i;
        return this;
    }

    public HuAvmE01 setHuAvmParkingAssistMenu(int i) {
        this.huAvmParkingAssistMenu = i;
        return this;
    }

    public HuAvmE01 setHuAvmParkingAssistSb(int i) {
        this.huAvmParkingAssistSb = i;
        return this;
    }

    public HuAvmE01 setHuPgsOption(int i) {
        this.huPgsOption = i;
        return this;
    }

    public HuAvmE01 setHuPgsSelectedMenu(int i) {
        this.huPgsSelectedMenu = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuAvmE01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_AVM_E_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huPgsSelectedMenu=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPgsSelectedMenu));
        stringBuffer.append("(" + HuPgsSelectedMenu.valueToString(this.huPgsSelectedMenu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPgsOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPgsOption));
        stringBuffer.append("(" + HuPgsOption.valueToString(this.huPgsOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("ccpKeyValue=");
        stringBuffer.append("0x" + Integer.toHexString(this.ccpKeyValue));
        stringBuffer.append("(" + CcpKeyValue.valueToString(this.ccpKeyValue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cSelectedMenu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cSelectedMenu));
        stringBuffer.append("(" + CSelectedMenu.valueToString(this.cSelectedMenu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmAdditionalOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmAdditionalOption));
        stringBuffer.append("(" + HuAvmAdditionalOption.valueToString(this.huAvmAdditionalOption) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmBtnEvent=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmBtnEvent));
        stringBuffer.append("(" + HuAvmBtnEvent.valueToString(this.huAvmBtnEvent) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmParkingAssistSb=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmParkingAssistSb));
        stringBuffer.append("(" + HuAvmParkingAssistSb.valueToString(this.huAvmParkingAssistSb) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmParkingAssistMenu=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmParkingAssistMenu));
        stringBuffer.append("(" + HuAvmParkingAssistMenu.valueToString(this.huAvmParkingAssistMenu) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuAvmE01 huAvmE01 = (HuAvmE01) iVIMessage;
            if (huAvmE01.huPgsSelectedMenu >= 0) {
                this.huPgsSelectedMenu = huAvmE01.huPgsSelectedMenu;
            }
            if (huAvmE01.huPgsOption >= 0) {
                this.huPgsOption = huAvmE01.huPgsOption;
            }
            if (huAvmE01.ccpKeyValue >= 0) {
                this.ccpKeyValue = huAvmE01.ccpKeyValue;
            }
            if (huAvmE01.cSelectedMenu >= 0) {
                this.cSelectedMenu = huAvmE01.cSelectedMenu;
            }
            if (huAvmE01.huAvmAdditionalOption >= 0) {
                this.huAvmAdditionalOption = huAvmE01.huAvmAdditionalOption;
            }
            if (huAvmE01.huAvmBtnEvent >= 0) {
                this.huAvmBtnEvent = huAvmE01.huAvmBtnEvent;
            }
            if (huAvmE01.huAvmParkingAssistSb >= 0) {
                this.huAvmParkingAssistSb = huAvmE01.huAvmParkingAssistSb;
            }
            if (huAvmE01.huAvmParkingAssistMenu >= 0) {
                this.huAvmParkingAssistMenu = huAvmE01.huAvmParkingAssistMenu;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huPgsSelectedMenu);
        parcel.writeInt(this.huPgsOption);
        parcel.writeInt(this.ccpKeyValue);
        parcel.writeInt(this.cSelectedMenu);
        parcel.writeInt(this.huAvmAdditionalOption);
        parcel.writeInt(this.huAvmBtnEvent);
        parcel.writeInt(this.huAvmParkingAssistSb);
        parcel.writeInt(this.huAvmParkingAssistMenu);
    }
}
