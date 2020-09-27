package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluP00Evt extends IVIMessage {
    public int nvEstAzimuth = -1;
    public int nvEstDistF = -1;
    public int nvEstDistL = -1;
    public int nvEstDistUnit = -1;
    public int nvEstHour = -1;
    public int nvEstMin = -1;
    public int nvEstPointType = -1;
    public int nvEstimTimeFormat = -1;
    public int nvEstimTimeType = -1;

    public static final class NvEstAzimuth {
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

    public static final class NvEstDistF {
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

    public static final class NvEstDistL {
        public static final int INVALID = 65535;

        public static String valueToString(int i) {
            switch (i) {
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvEstDistUnit {
        public static final int INVALID = 15;
        public static final int KILOMETER = 1;
        public static final int METER = 0;
        public static final int MILE = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "METER";
                case 1:
                    return "KILOMETER";
                case 3:
                    return "MILE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvEstHour {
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

    public static final class NvEstMin {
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

    public static final class NvEstPointType {
        public static final int DESTINATION = 0;
        public static final int INVALID = 15;
        public static final int WAYPOINT1 = 1;
        public static final int WAYPOINT2 = 2;
        public static final int WAYPOINT3 = 3;
        public static final int WAYPOINT4 = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DESTINATION";
                case 1:
                    return "WAYPOINT1";
                case 2:
                    return "WAYPOINT2";
                case 3:
                    return "WAYPOINT3";
                case 4:
                    return "WAYPOINT4";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvEstimTimeFormat {
        public static final int HOUR_12 = 1;
        public static final int HOUR_24 = 2;
        public static final int INVALID = 3;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "HOUR_12";
                case 2:
                    return "HOUR_24";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvEstimTimeType {
        public static final int ESTIMATE_TIME_OF_ARRIVAL = 1;
        public static final int INVALID = 3;
        public static final int NECESSARY_TIME = 2;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "ESTIMATE_TIME_OF_ARRIVAL";
                case 2:
                    return "NECESSARY_TIME";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.nvEstDistUnit & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.nvEstDistF & 15) << 0)));
        bArr[1] = (byte) (this.nvEstHour & 255);
        bArr[2] = (byte) (this.nvEstMin & 255);
        bArr[3] = (byte) (this.nvEstAzimuth & 255);
        bArr[4] = (byte) ((this.nvEstDistL >>> 8) & 255);
        bArr[5] = (byte) (((this.nvEstDistL >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.nvEstPointType & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.nvEstimTimeFormat & 3) << 2)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.nvEstimTimeType & 3) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_P_00_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.nvEstDistUnit = 15;
        this.nvEstDistF = 15;
        this.nvEstHour = 255;
        this.nvEstMin = 255;
        this.nvEstAzimuth = 255;
        this.nvEstDistL = 65535;
        this.nvEstPointType = 15;
        this.nvEstimTimeFormat = 3;
        this.nvEstimTimeType = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluP00Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.nvEstDistUnit = (bArr[0] >>> 4) & 15;
        this.nvEstDistF = (bArr[0] >>> 0) & 15;
        this.nvEstHour = (bArr[1] >>> 0) & 255;
        this.nvEstMin = (bArr[2] >>> 0) & 255;
        this.nvEstAzimuth = (bArr[3] >>> 0) & 255;
        this.nvEstDistL = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.nvEstPointType = (bArr[6] >>> 4) & 15;
        this.nvEstimTimeFormat = (bArr[6] >>> 2) & 3;
        this.nvEstimTimeType = (bArr[6] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.nvEstDistUnit = parcel.readInt();
        this.nvEstDistF = parcel.readInt();
        this.nvEstHour = parcel.readInt();
        this.nvEstMin = parcel.readInt();
        this.nvEstAzimuth = parcel.readInt();
        this.nvEstDistL = parcel.readInt();
        this.nvEstPointType = parcel.readInt();
        this.nvEstimTimeFormat = parcel.readInt();
        this.nvEstimTimeType = parcel.readInt();
    }

    public CanCluP00Evt setNvEstAzimuth(int i) {
        this.nvEstAzimuth = i;
        return this;
    }

    public CanCluP00Evt setNvEstDistF(int i) {
        this.nvEstDistF = i;
        return this;
    }

    public CanCluP00Evt setNvEstDistL(int i) {
        this.nvEstDistL = i;
        return this;
    }

    public CanCluP00Evt setNvEstDistUnit(int i) {
        this.nvEstDistUnit = i;
        return this;
    }

    public CanCluP00Evt setNvEstHour(int i) {
        this.nvEstHour = i;
        return this;
    }

    public CanCluP00Evt setNvEstMin(int i) {
        this.nvEstMin = i;
        return this;
    }

    public CanCluP00Evt setNvEstPointType(int i) {
        this.nvEstPointType = i;
        return this;
    }

    public CanCluP00Evt setNvEstimTimeFormat(int i) {
        this.nvEstimTimeFormat = i;
        return this;
    }

    public CanCluP00Evt setNvEstimTimeType(int i) {
        this.nvEstimTimeType = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluP00Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_P_00_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("nvEstDistUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstDistUnit));
        stringBuffer.append("(" + NvEstDistUnit.valueToString(this.nvEstDistUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstDistF=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstDistF));
        stringBuffer.append("(" + NvEstDistF.valueToString(this.nvEstDistF) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstHour));
        stringBuffer.append("(" + NvEstHour.valueToString(this.nvEstHour) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstMin));
        stringBuffer.append("(" + NvEstMin.valueToString(this.nvEstMin) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstAzimuth=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstAzimuth));
        stringBuffer.append("(" + NvEstAzimuth.valueToString(this.nvEstAzimuth) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstDistL=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstDistL));
        stringBuffer.append("(" + NvEstDistL.valueToString(this.nvEstDistL) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstPointType=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstPointType));
        stringBuffer.append("(" + NvEstPointType.valueToString(this.nvEstPointType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstimTimeFormat=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstimTimeFormat));
        stringBuffer.append("(" + NvEstimTimeFormat.valueToString(this.nvEstimTimeFormat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvEstimTimeType=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvEstimTimeType));
        stringBuffer.append("(" + NvEstimTimeType.valueToString(this.nvEstimTimeType) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluP00Evt canCluP00Evt = (CanCluP00Evt) iVIMessage;
            if (canCluP00Evt.nvEstDistUnit >= 0) {
                this.nvEstDistUnit = canCluP00Evt.nvEstDistUnit;
            }
            if (canCluP00Evt.nvEstDistF >= 0) {
                this.nvEstDistF = canCluP00Evt.nvEstDistF;
            }
            if (canCluP00Evt.nvEstHour >= 0) {
                this.nvEstHour = canCluP00Evt.nvEstHour;
            }
            if (canCluP00Evt.nvEstMin >= 0) {
                this.nvEstMin = canCluP00Evt.nvEstMin;
            }
            if (canCluP00Evt.nvEstAzimuth >= 0) {
                this.nvEstAzimuth = canCluP00Evt.nvEstAzimuth;
            }
            if (canCluP00Evt.nvEstDistL >= 0) {
                this.nvEstDistL = canCluP00Evt.nvEstDistL;
            }
            if (canCluP00Evt.nvEstPointType >= 0) {
                this.nvEstPointType = canCluP00Evt.nvEstPointType;
            }
            if (canCluP00Evt.nvEstimTimeFormat >= 0) {
                this.nvEstimTimeFormat = canCluP00Evt.nvEstimTimeFormat;
            }
            if (canCluP00Evt.nvEstimTimeType >= 0) {
                this.nvEstimTimeType = canCluP00Evt.nvEstimTimeType;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.nvEstDistUnit);
        parcel.writeInt(this.nvEstDistF);
        parcel.writeInt(this.nvEstHour);
        parcel.writeInt(this.nvEstMin);
        parcel.writeInt(this.nvEstAzimuth);
        parcel.writeInt(this.nvEstDistL);
        parcel.writeInt(this.nvEstPointType);
        parcel.writeInt(this.nvEstimTimeFormat);
        parcel.writeInt(this.nvEstimTimeType);
    }
}
