package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviStdMetaE extends IVIMessage {
    public int metaCountryCode = -1;
    public int metaCyclicCounter = -1;
    public int metaDrivingSide = -1;
    public int metaHardwareVersion = -1;
    public int metaMajorProtocolVersion = -1;
    public int metaMapProvider = -1;
    public int metaMapVersionQuarter = -1;
    public int metaMapVersionYear = -1;
    public int metaMessageType = -1;
    public int metaMinorProtocolSubVersion = -1;
    public int metaMinorProtocolVersion = -1;
    public int metaRegionCode = -1;
    public int metaSpeedUnit = -1;

    public static final class MetaCountryCode {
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

   public static final class MetaDrivingSide {
        public static final int LEFT = 0;
        public static final int RIGHT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "LEFT";
                case 1:
                    return "RIGHT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MetaHardwareVersion {
        public static final int INVALID = 511;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 511:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MetaMapProvider {
        public static final int HMNS = 4;
        public static final int INVALID = 7;
        public static final int NAVTEQ = 1;
        public static final int TELEATLAS = 2;
        public static final int UNKNOWN = 0;
        public static final int ZENRIN = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1:
                    return "NAVTEQ";
                case 2:
                    return "TELEATLAS";
                case 3:
                    return "ZENRIN";
                case 4:
                    return "HMNS";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MetaMapVersionQuarter {

        /* renamed from: Q1 */
        public static final int f655Q1 = 0;

        /* renamed from: Q2 */
        public static final int f656Q2 = 1;

        /* renamed from: Q3 */
        public static final int f657Q3 = 2;

        /* renamed from: Q4 */
        public static final int f658Q4 = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "Q1";
                case 1:
                    return "Q2";
                case 2:
                    return "Q3";
                case 3:
                    return "Q4";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MetaMapVersionYear {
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

   public static final class MetaMessageType {
        public static final int INVALID = 7;
        public static final int META_DATA = 6;
        public static final int POSITION = 1;
        public static final int PROFILE_LONG = 5;
        public static final int PROFILE_SHORT = 4;
        public static final int RESERVED = 0;
        public static final int SEGMENT = 2;
        public static final int STUB = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 1:
                    return "POSITION";
                case 2:
                    return "SEGMENT";
                case 3:
                    return "STUB";
                case 4:
                    return "PROFILE_SHORT";
                case 5:
                    return "PROFILE_LONG";
                case 6:
                    return "META_DATA";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MetaRegionCode {
        public static final int INVALID = 32767;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case INVALID /*32767*/:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MetaSpeedUnit {
        public static final int KMH = 0;
        public static final int MPH = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KMH";
                case 1:
                    return "MPH";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.metaMessageType & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.metaMapProvider & 7) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.metaCountryCode >>> 8) & 3)));
        bArr[1] = (byte) (((this.metaCountryCode >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.metaCyclicCounter & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.metaMajorProtocolVersion & 3) << 4)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.metaMinorProtocolSubVersion & 7) << 1)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.metaHardwareVersion >>> 8) & 1)));
        bArr[3] = (byte) (((this.metaHardwareVersion >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.metaDrivingSide & 1) << 7);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.metaRegionCode >>> 8) & 127)));
        bArr[5] = (byte) (((this.metaRegionCode >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.metaMapVersionQuarter & 3) << 6);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.metaMapVersionYear & 63) << 0)));
        bArr[7] = (byte) ((this.metaSpeedUnit & 1) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.metaMinorProtocolVersion & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_STD_META_E.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.metaMessageType = 7;
        this.metaMapProvider = 7;
        this.metaCountryCode = 1023;
        this.metaCyclicCounter = 0;
        this.metaMajorProtocolVersion = 0;
        this.metaMinorProtocolSubVersion = 0;
        this.metaHardwareVersion = 511;
        this.metaDrivingSide = 0;
        this.metaRegionCode = MetaRegionCode.INVALID;
        this.metaMapVersionQuarter = 0;
        this.metaMapVersionYear = 63;
        this.metaSpeedUnit = 0;
        this.metaMinorProtocolVersion = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviStdMetaE", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.metaMessageType = (bArr[0] >>> 5) & 7;
        this.metaMapProvider = (bArr[0] >>> 2) & 7;
        this.metaCountryCode = (((bArr[0] >>> 0) & 3) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.metaCyclicCounter = (bArr[2] >>> 6) & 3;
        this.metaMajorProtocolVersion = (bArr[2] >>> 4) & 3;
        this.metaMinorProtocolSubVersion = (bArr[2] >>> 1) & 7;
        this.metaHardwareVersion = (((bArr[2] >>> 0) & 1) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.metaDrivingSide = (bArr[4] >>> 7) & 1;
        this.metaRegionCode = (((bArr[4] >>> 0) & 127) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.metaMapVersionQuarter = (bArr[6] >>> 6) & 3;
        this.metaMapVersionYear = (bArr[6] >>> 0) & 63;
        this.metaSpeedUnit = (bArr[7] >>> 4) & 1;
        this.metaMinorProtocolVersion = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.metaMessageType = parcel.readInt();
        this.metaMapProvider = parcel.readInt();
        this.metaCountryCode = parcel.readInt();
        this.metaCyclicCounter = parcel.readInt();
        this.metaMajorProtocolVersion = parcel.readInt();
        this.metaMinorProtocolSubVersion = parcel.readInt();
        this.metaHardwareVersion = parcel.readInt();
        this.metaDrivingSide = parcel.readInt();
        this.metaRegionCode = parcel.readInt();
        this.metaMapVersionQuarter = parcel.readInt();
        this.metaMapVersionYear = parcel.readInt();
        this.metaSpeedUnit = parcel.readInt();
        this.metaMinorProtocolVersion = parcel.readInt();
    }

    public HuNaviStdMetaE setMetaCountryCode(int i) {
        this.metaCountryCode = i;
        return this;
    }

    public HuNaviStdMetaE setMetaCyclicCounter(int i) {
        this.metaCyclicCounter = i;
        return this;
    }

    public HuNaviStdMetaE setMetaDrivingSide(int i) {
        this.metaDrivingSide = i;
        return this;
    }

    public HuNaviStdMetaE setMetaHardwareVersion(int i) {
        this.metaHardwareVersion = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMajorProtocolVersion(int i) {
        this.metaMajorProtocolVersion = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMapProvider(int i) {
        this.metaMapProvider = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMapVersionQuarter(int i) {
        this.metaMapVersionQuarter = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMapVersionYear(int i) {
        this.metaMapVersionYear = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMessageType(int i) {
        this.metaMessageType = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMinorProtocolSubVersion(int i) {
        this.metaMinorProtocolSubVersion = i;
        return this;
    }

    public HuNaviStdMetaE setMetaMinorProtocolVersion(int i) {
        this.metaMinorProtocolVersion = i;
        return this;
    }

    public HuNaviStdMetaE setMetaRegionCode(int i) {
        this.metaRegionCode = i;
        return this;
    }

    public HuNaviStdMetaE setMetaSpeedUnit(int i) {
        this.metaSpeedUnit = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviStdMetaE(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_STD_META_E.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("metaMessageType=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMessageType));
        stringBuffer.append("(" + MetaMessageType.valueToString(this.metaMessageType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaMapProvider=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMapProvider));
        stringBuffer.append("(" + MetaMapProvider.valueToString(this.metaMapProvider) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaCountryCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaCountryCode));
        stringBuffer.append("(" + MetaCountryCode.valueToString(this.metaCountryCode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaCyclicCounter=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaCyclicCounter));
        stringBuffer.append(", ");
        stringBuffer.append("metaMajorProtocolVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMajorProtocolVersion));
        stringBuffer.append(", ");
        stringBuffer.append("metaMinorProtocolSubVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMinorProtocolSubVersion));
        stringBuffer.append(", ");
        stringBuffer.append("metaHardwareVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaHardwareVersion));
        stringBuffer.append("(" + MetaHardwareVersion.valueToString(this.metaHardwareVersion) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaDrivingSide=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaDrivingSide));
        stringBuffer.append("(" + MetaDrivingSide.valueToString(this.metaDrivingSide) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaRegionCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaRegionCode));
        stringBuffer.append("(" + MetaRegionCode.valueToString(this.metaRegionCode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaMapVersionQuarter=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMapVersionQuarter));
        stringBuffer.append("(" + MetaMapVersionQuarter.valueToString(this.metaMapVersionQuarter) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaMapVersionYear=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMapVersionYear));
        stringBuffer.append("(" + MetaMapVersionYear.valueToString(this.metaMapVersionYear) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaSpeedUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaSpeedUnit));
        stringBuffer.append("(" + MetaSpeedUnit.valueToString(this.metaSpeedUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("metaMinorProtocolVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.metaMinorProtocolVersion));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviStdMetaE huNaviStdMetaE = (HuNaviStdMetaE) iVIMessage;
            if (huNaviStdMetaE.metaMessageType >= 0) {
                this.metaMessageType = huNaviStdMetaE.metaMessageType;
            }
            if (huNaviStdMetaE.metaMapProvider >= 0) {
                this.metaMapProvider = huNaviStdMetaE.metaMapProvider;
            }
            if (huNaviStdMetaE.metaCountryCode >= 0) {
                this.metaCountryCode = huNaviStdMetaE.metaCountryCode;
            }
            if (huNaviStdMetaE.metaCyclicCounter >= 0) {
                this.metaCyclicCounter = huNaviStdMetaE.metaCyclicCounter;
            }
            if (huNaviStdMetaE.metaMajorProtocolVersion >= 0) {
                this.metaMajorProtocolVersion = huNaviStdMetaE.metaMajorProtocolVersion;
            }
            if (huNaviStdMetaE.metaMinorProtocolSubVersion >= 0) {
                this.metaMinorProtocolSubVersion = huNaviStdMetaE.metaMinorProtocolSubVersion;
            }
            if (huNaviStdMetaE.metaHardwareVersion >= 0) {
                this.metaHardwareVersion = huNaviStdMetaE.metaHardwareVersion;
            }
            if (huNaviStdMetaE.metaDrivingSide >= 0) {
                this.metaDrivingSide = huNaviStdMetaE.metaDrivingSide;
            }
            if (huNaviStdMetaE.metaRegionCode >= 0) {
                this.metaRegionCode = huNaviStdMetaE.metaRegionCode;
            }
            if (huNaviStdMetaE.metaMapVersionQuarter >= 0) {
                this.metaMapVersionQuarter = huNaviStdMetaE.metaMapVersionQuarter;
            }
            if (huNaviStdMetaE.metaMapVersionYear >= 0) {
                this.metaMapVersionYear = huNaviStdMetaE.metaMapVersionYear;
            }
            if (huNaviStdMetaE.metaSpeedUnit >= 0) {
                this.metaSpeedUnit = huNaviStdMetaE.metaSpeedUnit;
            }
            if (huNaviStdMetaE.metaMinorProtocolVersion >= 0) {
                this.metaMinorProtocolVersion = huNaviStdMetaE.metaMinorProtocolVersion;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.metaMessageType);
        parcel.writeInt(this.metaMapProvider);
        parcel.writeInt(this.metaCountryCode);
        parcel.writeInt(this.metaCyclicCounter);
        parcel.writeInt(this.metaMajorProtocolVersion);
        parcel.writeInt(this.metaMinorProtocolSubVersion);
        parcel.writeInt(this.metaHardwareVersion);
        parcel.writeInt(this.metaDrivingSide);
        parcel.writeInt(this.metaRegionCode);
        parcel.writeInt(this.metaMapVersionQuarter);
        parcel.writeInt(this.metaMapVersionYear);
        parcel.writeInt(this.metaSpeedUnit);
        parcel.writeInt(this.metaMinorProtocolVersion);
    }
}
