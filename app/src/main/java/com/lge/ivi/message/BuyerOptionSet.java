package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class BuyerOptionSet extends IVIMessage {
    public int buyer = -1;
    public int carOption = -1;
    public int carType = -1;

    public static final class Buyer {
        public static final int DEFAULT = 255;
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
                case 255:
                    return "DEFAULT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CarOption {
        public static final int DEFALUT = 255;
        public static final int DOOR_3 = 3;
        public static final int DOOR_4 = 4;
        public static final int DOOR_5 = 5;

        /* renamed from: FC */
        public static final int f522FC = 7;

        /* renamed from: FL */
        public static final int f523FL = 8;
        public static final int OPTION_DEFAULT = 1;

        /* renamed from: PE */
        public static final int f524PE = 9;
        public static final int SEDAN = 2;
        public static final int VAN = 10;
        public static final int WAGON = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "OPTION_DEFAULT";
                case 2:
                    return "SEDAN";
                case 3:
                    return "DOOR_3";
                case 4:
                    return "DOOR_4";
                case 5:
                    return "DOOR_5";
                case 6:
                    return "WAGON";
                case 7:
                    return "FC";
                case 8:
                    return "FL";
                case 9:
                    return "PE";
                case 10:
                    return "VAN";
                case 255:
                    return "DEFALUT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CarType {

        /* renamed from: AD */
        public static final int f525AD = 2;
        public static final int AE_EV = 32;
        public static final int AE_HEV = 4;
        public static final int AE_PHEV = 20;
        public static final int DEFAULT = 255;
        public static final int DE_EV = 33;
        public static final int DE_HEV = 19;
        public static final int DE_PHEV = 22;

        /* renamed from: JF */
        public static final int f526JF = 0;
        public static final int JF_HEV = 5;
        public static final int JF_PHEV = 21;

        /* renamed from: LF */
        public static final int f527LF = 18;

        /* renamed from: PD */
        public static final int f528PD = 24;

        /* renamed from: QL */
        public static final int f529QL = 1;

        /* renamed from: TQ */
        public static final int f530TQ = 17;

        /* renamed from: YB */
        public static final int f531YB = 23;

        /* renamed from: YD */
        public static final int f532YD = 3;

        /* renamed from: YG */
        public static final int f533YG = 16;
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
        return new byte[]{(byte) (this.buyer & 255), (byte) (this.carType & 255), (byte) (this.carOption & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.BUYER_OPTION_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.buyer = 0;
        this.carType = 0;
        this.carOption = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 3) {
            Log.e("BuyerOptionSet", "Invalid data size. Expects 3, but " + bArr.length + " is given");
            return false;
        }
        this.buyer = (bArr[0] >>> 0) & 255;
        this.carType = (bArr[1] >>> 0) & 255;
        this.carOption = (bArr[2] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.buyer = parcel.readInt();
        this.carType = parcel.readInt();
        this.carOption = parcel.readInt();
    }

    public BuyerOptionSet setBuyer(int i) {
        this.buyer = i;
        return this;
    }

    public BuyerOptionSet setCarOption(int i) {
        this.carOption = i;
        return this;
    }

    public BuyerOptionSet setCarType(int i) {
        this.carType = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<BuyerOptionSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.BUYER_OPTION_SET.getID()));
        stringBuffer.append("): ");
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
        stringBuffer.append("(" + CarOption.valueToString(this.carOption) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            BuyerOptionSet buyerOptionSet = (BuyerOptionSet) iVIMessage;
            if (buyerOptionSet.buyer >= 0) {
                this.buyer = buyerOptionSet.buyer;
            }
            if (buyerOptionSet.carType >= 0) {
                this.carType = buyerOptionSet.carType;
            }
            if (buyerOptionSet.carOption >= 0) {
                this.carOption = buyerOptionSet.carOption;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.buyer);
        parcel.writeInt(this.carType);
        parcel.writeInt(this.carOption);
    }
}
