package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe07Evt extends IVIMessage {
    public int nvBarGraph100Level = -1;
    public int nvCharge = -1;
    public int nvChargeUnit = -1;
    public int nvDisplayTg = -1;
    public int nvDsAccidentBlack = -1;
    public int nvDsCurve = -1;
    public int nvDsDownhill = -1;
    public int nvDsFallingRocks = -1;
    public int nvDsFog = -1;
    public int nvDsMerge = -1;
    public int nvDsRailCross = -1;
    public int nvDsRoadKill = -1;
    public int nvDsSchoolZone = -1;
    public int nvDsSpeedBump = -1;

    public static final class NvBarGraph100Level {
        public static final int INVALID = 255;
        public static final int NOT_DISPLAYED = 254;

        public static String valueToString(int i) {
            switch (i) {
                case 254:
                    return "NOT_DISPLAYED";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvCharge {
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

    public static final class NvChargeUnit {
        public static final int AUD = 6;
        public static final int CAD = 7;
        public static final int CNY = 5;
        public static final int EUR = 4;
        public static final int INVALID = 15;
        public static final int JPY = 3;
        public static final int KRW = 1;
        public static final int NZD = 8;
        public static final int OFF = 0;
        public static final int USD = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "KRW";
                case 2:
                    return "USD";
                case 3:
                    return "JPY";
                case 4:
                    return "EUR";
                case 5:
                    return "CNY";
                case 6:
                    return "AUD";
                case 7:
                    return "CAD";
                case 8:
                    return "NZD";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDisplayTg {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f563ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public  static final class NvDsAccidentBlack {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f564ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsCurve {
        public static final int INVALID = 15;
        public static final int LEFT = 2;
        public static final int LEFT_CURVE_CONTINUOUSLY = 4;
        public static final int OFF = 0;
        public static final int RIGHT = 1;
        public static final int RIGHT_CURVE_CONTINUOUSLY = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "RIGHT";
                case 2:
                    return "LEFT";
                case 3:
                    return "RIGHT_CURVE_CONTINUOUSLY";
                case 4:
                    return "LEFT_CURVE_CONTINUOUSLY";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsDownhill {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f565ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsFallingRocks {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f566ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsFog {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f567ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsMerge {
        public static final int INVALID = 15;
        public static final int LEFT = 2;
        public static final int OFF = 0;
        public static final int RIGHT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "RIGHT";
                case 2:
                    return "LEFT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsRailCross {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f568ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsRoadKill {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f569ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsSchoolZone {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f570ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NvDsSpeedBump {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f571ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.nvDsMerge & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.nvDsCurve & 15) << 0)));
        bArr[1] = (byte) ((this.nvDsAccidentBlack & 3) << 6);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.nvDsSchoolZone & 3) << 4)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.nvDsFallingRocks & 3) << 2)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.nvDsRailCross & 3) << 0)));
        bArr[2] = (byte) ((this.nvDsFog & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.nvDsDownhill & 3) << 4)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.nvDsRoadKill & 3) << 2)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.nvDsSpeedBump & 3) << 0)));
        bArr[3] = (byte) ((this.nvDisplayTg & 3) << 6);
        bArr[4] = (byte) ((this.nvCharge >>> 8) & 255);
        bArr[5] = (byte) (((this.nvCharge >>> 0) & 255) << 0);
        bArr[6] = (byte) (this.nvChargeUnit & 255);
        bArr[7] = (byte) (this.nvBarGraph100Level & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_07_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.nvDsMerge = 15;
        this.nvDsCurve = 15;
        this.nvDsAccidentBlack = 3;
        this.nvDsSchoolZone = 3;
        this.nvDsFallingRocks = 3;
        this.nvDsRailCross = 3;
        this.nvDsFog = 3;
        this.nvDsDownhill = 3;
        this.nvDsRoadKill = 3;
        this.nvDsSpeedBump = 3;
        this.nvDisplayTg = 3;
        this.nvCharge = 65535;
        this.nvChargeUnit = 15;
        this.nvBarGraph100Level = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe07Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.nvDsMerge = (bArr[0] >>> 4) & 15;
        this.nvDsCurve = (bArr[0] >>> 0) & 15;
        this.nvDsAccidentBlack = (bArr[1] >>> 6) & 3;
        this.nvDsSchoolZone = (bArr[1] >>> 4) & 3;
        this.nvDsFallingRocks = (bArr[1] >>> 2) & 3;
        this.nvDsRailCross = (bArr[1] >>> 0) & 3;
        this.nvDsFog = (bArr[2] >>> 6) & 3;
        this.nvDsDownhill = (bArr[2] >>> 4) & 3;
        this.nvDsRoadKill = (bArr[2] >>> 2) & 3;
        this.nvDsSpeedBump = (bArr[2] >>> 0) & 3;
        this.nvDisplayTg = (bArr[3] >>> 6) & 3;
        this.nvCharge = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.nvChargeUnit = (bArr[6] >>> 0) & 255;
        this.nvBarGraph100Level = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.nvDsMerge = parcel.readInt();
        this.nvDsCurve = parcel.readInt();
        this.nvDsAccidentBlack = parcel.readInt();
        this.nvDsSchoolZone = parcel.readInt();
        this.nvDsFallingRocks = parcel.readInt();
        this.nvDsRailCross = parcel.readInt();
        this.nvDsFog = parcel.readInt();
        this.nvDsDownhill = parcel.readInt();
        this.nvDsRoadKill = parcel.readInt();
        this.nvDsSpeedBump = parcel.readInt();
        this.nvDisplayTg = parcel.readInt();
        this.nvCharge = parcel.readInt();
        this.nvChargeUnit = parcel.readInt();
        this.nvBarGraph100Level = parcel.readInt();
    }

    public CanCluPe07Evt setNvBarGraph100Level(int i) {
        this.nvBarGraph100Level = i;
        return this;
    }

    public CanCluPe07Evt setNvCharge(int i) {
        this.nvCharge = i;
        return this;
    }

    public CanCluPe07Evt setNvChargeUnit(int i) {
        this.nvChargeUnit = i;
        return this;
    }

    public CanCluPe07Evt setNvDisplayTg(int i) {
        this.nvDisplayTg = i;
        return this;
    }

    public CanCluPe07Evt setNvDsAccidentBlack(int i) {
        this.nvDsAccidentBlack = i;
        return this;
    }

    public CanCluPe07Evt setNvDsCurve(int i) {
        this.nvDsCurve = i;
        return this;
    }

    public CanCluPe07Evt setNvDsDownhill(int i) {
        this.nvDsDownhill = i;
        return this;
    }

    public CanCluPe07Evt setNvDsFallingRocks(int i) {
        this.nvDsFallingRocks = i;
        return this;
    }

    public CanCluPe07Evt setNvDsFog(int i) {
        this.nvDsFog = i;
        return this;
    }

    public CanCluPe07Evt setNvDsMerge(int i) {
        this.nvDsMerge = i;
        return this;
    }

    public CanCluPe07Evt setNvDsRailCross(int i) {
        this.nvDsRailCross = i;
        return this;
    }

    public CanCluPe07Evt setNvDsRoadKill(int i) {
        this.nvDsRoadKill = i;
        return this;
    }

    public CanCluPe07Evt setNvDsSchoolZone(int i) {
        this.nvDsSchoolZone = i;
        return this;
    }

    public CanCluPe07Evt setNvDsSpeedBump(int i) {
        this.nvDsSpeedBump = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe07Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_07_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("nvDsMerge=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsMerge));
        stringBuffer.append("(" + NvDsMerge.valueToString(this.nvDsMerge) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsCurve=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsCurve));
        stringBuffer.append("(" + NvDsCurve.valueToString(this.nvDsCurve) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsAccidentBlack=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsAccidentBlack));
        stringBuffer.append("(" + NvDsAccidentBlack.valueToString(this.nvDsAccidentBlack) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsSchoolZone=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsSchoolZone));
        stringBuffer.append("(" + NvDsSchoolZone.valueToString(this.nvDsSchoolZone) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsFallingRocks=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsFallingRocks));
        stringBuffer.append("(" + NvDsFallingRocks.valueToString(this.nvDsFallingRocks) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsRailCross=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsRailCross));
        stringBuffer.append("(" + NvDsRailCross.valueToString(this.nvDsRailCross) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsFog=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsFog));
        stringBuffer.append("(" + NvDsFog.valueToString(this.nvDsFog) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsDownhill=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsDownhill));
        stringBuffer.append("(" + NvDsDownhill.valueToString(this.nvDsDownhill) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsRoadKill=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsRoadKill));
        stringBuffer.append("(" + NvDsRoadKill.valueToString(this.nvDsRoadKill) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDsSpeedBump=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDsSpeedBump));
        stringBuffer.append("(" + NvDsSpeedBump.valueToString(this.nvDsSpeedBump) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvDisplayTg=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvDisplayTg));
        stringBuffer.append("(" + NvDisplayTg.valueToString(this.nvDisplayTg) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvCharge=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvCharge));
        stringBuffer.append("(" + NvCharge.valueToString(this.nvCharge) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvChargeUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvChargeUnit));
        stringBuffer.append("(" + NvChargeUnit.valueToString(this.nvChargeUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nvBarGraph100Level=");
        stringBuffer.append("0x" + Integer.toHexString(this.nvBarGraph100Level));
        stringBuffer.append("(" + NvBarGraph100Level.valueToString(this.nvBarGraph100Level) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe07Evt canCluPe07Evt = (CanCluPe07Evt) iVIMessage;
            if (canCluPe07Evt.nvDsMerge >= 0) {
                this.nvDsMerge = canCluPe07Evt.nvDsMerge;
            }
            if (canCluPe07Evt.nvDsCurve >= 0) {
                this.nvDsCurve = canCluPe07Evt.nvDsCurve;
            }
            if (canCluPe07Evt.nvDsAccidentBlack >= 0) {
                this.nvDsAccidentBlack = canCluPe07Evt.nvDsAccidentBlack;
            }
            if (canCluPe07Evt.nvDsSchoolZone >= 0) {
                this.nvDsSchoolZone = canCluPe07Evt.nvDsSchoolZone;
            }
            if (canCluPe07Evt.nvDsFallingRocks >= 0) {
                this.nvDsFallingRocks = canCluPe07Evt.nvDsFallingRocks;
            }
            if (canCluPe07Evt.nvDsRailCross >= 0) {
                this.nvDsRailCross = canCluPe07Evt.nvDsRailCross;
            }
            if (canCluPe07Evt.nvDsFog >= 0) {
                this.nvDsFog = canCluPe07Evt.nvDsFog;
            }
            if (canCluPe07Evt.nvDsDownhill >= 0) {
                this.nvDsDownhill = canCluPe07Evt.nvDsDownhill;
            }
            if (canCluPe07Evt.nvDsRoadKill >= 0) {
                this.nvDsRoadKill = canCluPe07Evt.nvDsRoadKill;
            }
            if (canCluPe07Evt.nvDsSpeedBump >= 0) {
                this.nvDsSpeedBump = canCluPe07Evt.nvDsSpeedBump;
            }
            if (canCluPe07Evt.nvDisplayTg >= 0) {
                this.nvDisplayTg = canCluPe07Evt.nvDisplayTg;
            }
            if (canCluPe07Evt.nvCharge >= 0) {
                this.nvCharge = canCluPe07Evt.nvCharge;
            }
            if (canCluPe07Evt.nvChargeUnit >= 0) {
                this.nvChargeUnit = canCluPe07Evt.nvChargeUnit;
            }
            if (canCluPe07Evt.nvBarGraph100Level >= 0) {
                this.nvBarGraph100Level = canCluPe07Evt.nvBarGraph100Level;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.nvDsMerge);
        parcel.writeInt(this.nvDsCurve);
        parcel.writeInt(this.nvDsAccidentBlack);
        parcel.writeInt(this.nvDsSchoolZone);
        parcel.writeInt(this.nvDsFallingRocks);
        parcel.writeInt(this.nvDsRailCross);
        parcel.writeInt(this.nvDsFog);
        parcel.writeInt(this.nvDsDownhill);
        parcel.writeInt(this.nvDsRoadKill);
        parcel.writeInt(this.nvDsSpeedBump);
        parcel.writeInt(this.nvDisplayTg);
        parcel.writeInt(this.nvCharge);
        parcel.writeInt(this.nvChargeUnit);
        parcel.writeInt(this.nvBarGraph100Level);
    }
}
