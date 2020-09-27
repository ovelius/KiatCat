package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluNaviE00Evt extends IVIMessage {
    public int naviSlifCountryCode = -1;
    public int naviSlifFreewayInfo = -1;
    public int naviSlifLinkClass = -1;
    public int naviSlifMapSource = -1;
    public int naviSlifSpeedLimit = -1;
    public int naviSlifSpeedUnit = -1;

    public static final class NaviSlifCountryCode {
        public static final int INVALID = 1023;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSlifFreewayInfo {
        public static final int BRANCH = 3;
        public static final int ENTRANCE = 1;
        public static final int EXIT = 2;
        public static final int INVALID = 7;
        public static final int NONE = 0;
        public static final int REST_AREA = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "ENTRANCE";
                case 2:
                    return "EXIT";
                case 3:
                    return "BRANCH";
                case 4:
                    return "REST_AREA";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSlifLinkClass {
        public static final int FREEWAY = 1;

        /* renamed from: IC */
        public static final int f534IC = 2;
        public static final int INVALID = 7;

        /* renamed from: JC */
        public static final int f535JC = 3;
        public static final int REST_AREA = 4;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1:
                    return "FREEWAY";
                case 2:
                    return "IC";
                case 3:
                    return "JC";
                case 4:
                    return "REST_AREA";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSlifMapSource {
        public static final int INVALID = 7;
        public static final int NAVTEQ = 1;
        public static final int NONE = 0;
        public static final int TOM_TOM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "NAVTEQ";
                case 2:
                    return "TOM_TOM";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSlifSpeedLimit {
        public static final int INVALID = 255;
        public static final int NONE = 0;
        public static final int UNLIMITED = 254;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 254:
                    return "UNLIMITED";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSlifSpeedUnit {
        public static final int INVALID = 3;
        public static final int KPH = 1;
        public static final int MPH = 2;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "KPH";
                case 2:
                    return "MPH";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.naviSlifLinkClass & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.naviSlifFreewayInfo & 7) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.naviSlifSpeedUnit & 3) << 0)));
        bArr[1] = (byte) (this.naviSlifSpeedLimit & 255);
        bArr[2] = (byte) ((this.naviSlifCountryCode >>> 2) & 255);
        bArr[3] = (byte) (((this.naviSlifCountryCode >>> 0) & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.naviSlifMapSource & 15) << 2)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_NAVI_E_00_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.naviSlifLinkClass = 7;
        this.naviSlifFreewayInfo = 7;
        this.naviSlifSpeedUnit = 3;
        this.naviSlifSpeedLimit = 255;
        this.naviSlifCountryCode = 1023;
        this.naviSlifMapSource = 7;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluNaviE00Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.naviSlifLinkClass = (bArr[0] >>> 5) & 7;
        this.naviSlifFreewayInfo = (bArr[0] >>> 2) & 7;
        this.naviSlifSpeedUnit = (bArr[0] >>> 0) & 3;
        this.naviSlifSpeedLimit = (bArr[1] >>> 0) & 255;
        this.naviSlifCountryCode = (((bArr[2] >>> 0) & 255) << 2) | (((bArr[3] >>> 6) & 3) << 0);
        this.naviSlifMapSource = (bArr[3] >>> 2) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.naviSlifLinkClass = parcel.readInt();
        this.naviSlifFreewayInfo = parcel.readInt();
        this.naviSlifSpeedUnit = parcel.readInt();
        this.naviSlifSpeedLimit = parcel.readInt();
        this.naviSlifCountryCode = parcel.readInt();
        this.naviSlifMapSource = parcel.readInt();
    }

    public CanCluNaviE00Evt setNaviSlifCountryCode(int i) {
        this.naviSlifCountryCode = i;
        return this;
    }

    public CanCluNaviE00Evt setNaviSlifFreewayInfo(int i) {
        this.naviSlifFreewayInfo = i;
        return this;
    }

    public CanCluNaviE00Evt setNaviSlifLinkClass(int i) {
        this.naviSlifLinkClass = i;
        return this;
    }

    public CanCluNaviE00Evt setNaviSlifMapSource(int i) {
        this.naviSlifMapSource = i;
        return this;
    }

    public CanCluNaviE00Evt setNaviSlifSpeedLimit(int i) {
        this.naviSlifSpeedLimit = i;
        return this;
    }

    public CanCluNaviE00Evt setNaviSlifSpeedUnit(int i) {
        this.naviSlifSpeedUnit = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluNaviE00Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_NAVI_E_00_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("naviSlifLinkClass=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSlifLinkClass));
        stringBuffer.append("(" + NaviSlifLinkClass.valueToString(this.naviSlifLinkClass) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSlifFreewayInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSlifFreewayInfo));
        stringBuffer.append("(" + NaviSlifFreewayInfo.valueToString(this.naviSlifFreewayInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSlifSpeedUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSlifSpeedUnit));
        stringBuffer.append("(" + NaviSlifSpeedUnit.valueToString(this.naviSlifSpeedUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSlifSpeedLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSlifSpeedLimit));
        stringBuffer.append("(" + NaviSlifSpeedLimit.valueToString(this.naviSlifSpeedLimit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSlifCountryCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSlifCountryCode));
        stringBuffer.append("(" + NaviSlifCountryCode.valueToString(this.naviSlifCountryCode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSlifMapSource=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSlifMapSource));
        stringBuffer.append("(" + NaviSlifMapSource.valueToString(this.naviSlifMapSource) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluNaviE00Evt canCluNaviE00Evt = (CanCluNaviE00Evt) iVIMessage;
            if (canCluNaviE00Evt.naviSlifLinkClass >= 0) {
                this.naviSlifLinkClass = canCluNaviE00Evt.naviSlifLinkClass;
            }
            if (canCluNaviE00Evt.naviSlifFreewayInfo >= 0) {
                this.naviSlifFreewayInfo = canCluNaviE00Evt.naviSlifFreewayInfo;
            }
            if (canCluNaviE00Evt.naviSlifSpeedUnit >= 0) {
                this.naviSlifSpeedUnit = canCluNaviE00Evt.naviSlifSpeedUnit;
            }
            if (canCluNaviE00Evt.naviSlifSpeedLimit >= 0) {
                this.naviSlifSpeedLimit = canCluNaviE00Evt.naviSlifSpeedLimit;
            }
            if (canCluNaviE00Evt.naviSlifCountryCode >= 0) {
                this.naviSlifCountryCode = canCluNaviE00Evt.naviSlifCountryCode;
            }
            if (canCluNaviE00Evt.naviSlifMapSource >= 0) {
                this.naviSlifMapSource = canCluNaviE00Evt.naviSlifMapSource;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.naviSlifLinkClass);
        parcel.writeInt(this.naviSlifFreewayInfo);
        parcel.writeInt(this.naviSlifSpeedUnit);
        parcel.writeInt(this.naviSlifSpeedLimit);
        parcel.writeInt(this.naviSlifCountryCode);
        parcel.writeInt(this.naviSlifMapSource);
    }
}
