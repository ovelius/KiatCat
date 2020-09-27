package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskBootingType extends IVIMessage {
    public int bootState = -1;
    public int bootingType = -1;
    public int buyer = -1;
    public int carOption = -1;
    public int carType = -1;

    public static final class BootState {
        public static final int AV_OFF = 5;
        public static final int LOGIC_OFF = 2;
        public static final int LOGIC_ON = 1;
        public static final int NORMAL_OFF = 4;
        public static final int NORMAL_ON = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "LOGIC_ON";
                case 2:
                    return "LOGIC_OFF";
                case 3:
                    return "NORMAL_ON";
                case 4:
                    return "NORMAL_OFF";
                case 5:
                    return "AV_OFF";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public enum BootingTypeEnum {
        NORMAL, //0
        POWER_INIT, //1
        SURGE, // 2
        KEYLESS, //3
        CD_INSERT, //4
        POWER_KEY,//5
        UNKNOWN, //6
        UNKNOWN2, //7
        CD_EJECT,//8
        DOOR_OPEN,// 9
        CAN_DOOR_UNLOCK, // 10
        CAN_DOOR_OPEN, // 11
        CAN_VAN, // 12
        UNKNOWN3, //13
        UNKNOWN4, //14
        TMU_MSG , // 15
        WATCHDOG, // 16
        SW_RESET, // 17
        WELCOME_LIGHT, // 18
        RR_RESET_REMIND, // 19
        FAILURE;

        public static BootingTypeEnum fromInt(int i) {
            if (i < 0 || i >= 19) {
                return BootingTypeEnum.UNKNOWN;
            }
            return BootingTypeEnum.values()[i];
        }
    }

    public static final class BootingType {
        public static final int CAN_DOOR_OPEN = 11;
        public static final int CAN_DOOR_UNLOCK = 10;
        public static final int CAN_VAN = 12;
        public static final int CD_EJECT = 8;
        public static final int CD_INSERT = 4;
        public static final int DOOR_OPEN = 9;
        public static final int KEYLESS = 3;
        public static final int NORMAL = 0;
        public static final int POWER_INIT = 1;
        public static final int POWER_KEY = 5;
        public static final int RR_RESET_REMIND = 19;
        public static final int SURGE = 2;
        public static final int SW_RESET = 17;
        public static final int TMU_MSG = 15;
        public static final int WATCHDOG = 16;
        public static final int WELCOME_LIGHT = 18;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "POWER_INIT";
                case 2:
                    return "SURGE";
                case 3:
                    return "KEYLESS";
                case 4:
                    return "CD_INSERT";
                case 5:
                    return "LOGIN_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Buyer {
        public static final int HMC = 0;
        public static final int KMC = 1;
        public static final int MOTREX = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "HMC";
                case 1:
                    return "KMC";
                case 2:
                    return "MOTREX";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CarType {

        /* renamed from: AD */
        public static final int f495AD = 2;
        public static final int AE_EV = 32;
        public static final int AE_HEV = 4;
        public static final int AE_PHEV = 20;
        public static final int DEFAULT = 255;
        public static final int DE_EV = 33;
        public static final int DE_HEV = 19;
        public static final int DE_PHEV = 22;

        /* renamed from: JF */
        public static final int f496JF = 0;
        public static final int JF_HEV = 5;
        public static final int JF_PHEV = 21;

        /* renamed from: LF */
        public static final int f497LF = 18;
        public static final int NBr = 25;

        /* renamed from: PD */
        public static final int f498PD = 24;

        /* renamed from: QL */
        public static final int f499QL = 1;

        /* renamed from: TQ */
        public static final int f500TQ = 17;

        /* renamed from: YB */
        public static final int f501YB = 23;

        /* renamed from: YD */
        public static final int f502YD = 3;

        /* renamed from: YG */
        public static final int f503YG = 16;
        public static final int YG_HEV = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "JF";
                case 1:
                    return "QL";
                case 2:
                    return "AD";
                case 3:
                    return "YD";
                case 4:
                    return "AE_HEV";
                case 5:
                    return "JF_HEV";
                case 6:
                    return "YG_HEV";
                case 16:
                    return "YG";
                case 17:
                    return "TQ";
                case 18:
                    return "LF";
                case 19:
                    return "DE_HEV";
                case 20:
                    return "AE_PHEV";
                case 21:
                    return "JF_PHEV";
                case 22:
                    return "DE_PHEV";
                case 23:
                    return "YB";
                case 24:
                    return "PD";
                case 25:
                    return "NBr";
                case 32:
                    return "AE_EV";
                case 33:
                    return "DE_EV";
                case 255:
                    return "DEFAULT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.bootingType & 255);
        bArr[1] = (byte) (this.bootState & 255);
        bArr[2] = (byte) (this.buyer & 255);
        bArr[3] = (byte) (this.carType & 255);
        bArr[4] = (byte) (this.carOption & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_BOOTING_TYPE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.bootingType = 0;
        this.bootState = 0;
        this.buyer = 0;
        this.carType = 0;
        this.carOption = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("AskBootingType", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.bootingType = (bArr[0] >>> 0) & 255;
        this.bootState = (bArr[1] >>> 0) & 255;
        this.buyer = (bArr[2] >>> 0) & 255;
        this.carType = (bArr[3] >>> 0) & 255;
        this.carOption = (bArr[4] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.bootingType = parcel.readInt();
        this.bootState = parcel.readInt();
        this.buyer = parcel.readInt();
        this.carType = parcel.readInt();
        this.carOption = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskBootingType(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_BOOTING_TYPE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("bootingType=");
        stringBuffer.append("0x" + Integer.toHexString(this.bootingType));
        stringBuffer.append("(" + BootingType.valueToString(this.bootingType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("bootState=");
        stringBuffer.append("0x" + Integer.toHexString(this.bootState));
        stringBuffer.append("(" + BootState.valueToString(this.bootState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("buyer=");
        stringBuffer.append("0x" + Integer.toHexString(this.buyer));
        stringBuffer.append("(" + Buyer.valueToString(this.buyer) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("carType=");
        stringBuffer.append("0x" + Integer.toHexString(this.carType));
        stringBuffer.append("(" + CarType.valueToString(this.carType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("carOption=");
        stringBuffer.append("0x" + Integer.toHexString(this.carOption));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskBootingType askBootingType = (AskBootingType) iVIMessage;
            if (askBootingType.bootingType >= 0) {
                this.bootingType = askBootingType.bootingType;
            }
            if (askBootingType.bootState >= 0) {
                this.bootState = askBootingType.bootState;
            }
            if (askBootingType.buyer >= 0) {
                this.buyer = askBootingType.buyer;
            }
            if (askBootingType.carType >= 0) {
                this.carType = askBootingType.carType;
            }
            if (askBootingType.carOption >= 0) {
                this.carOption = askBootingType.carOption;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.bootingType);
        parcel.writeInt(this.bootState);
        parcel.writeInt(this.buyer);
        parcel.writeInt(this.carType);
        parcel.writeInt(this.carOption);
    }
}
