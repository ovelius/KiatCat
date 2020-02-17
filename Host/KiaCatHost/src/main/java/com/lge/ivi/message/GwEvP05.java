package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwEvP05 extends IVIMessage {
    private static final String TAG = "GwEvP05";
    public int cfBmsFstCha = -1;
    public int cfBmsFstEvseFltAlram = -1;
    public int cfVcuDteOff = -1;
    public int crBmsQcChgRemainedTimeMin = -1;
    public int crDatcAcnCompPwrConW = -1;
    public int crLdcPwrMonW = -1;
    public int crMcuMotPwrAvnKw = -1;
    public int crVcuDistEmptyAddKm = -1;
    public int crVcuDistEmptyKm = -1;

    public static final class CfBmsFstCha {
        public static final int FAST_CHARGING = 1;
        public static final int NONE = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "FAST CHARGING";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfBmsFstEvseFltAlram {
        public static final int ALRAMING_BY_QCS_FAULT = 1;
        public static final int NORMAL = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NORMAL";
                case 2:
                    return "ALRAMING_BY_QCS_FAULT";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfVcuDteOff {
        public static final int DTE_OFF = 1;
        public static final int NONE = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "DTE OFF";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public GwEvP05 setCrLdcPwrMonW(int value) {
        this.crLdcPwrMonW = value;
        return this;
    }

    public GwEvP05 setCrMcuMotPwrAvnKw(int value) {
        this.crMcuMotPwrAvnKw = value;
        return this;
    }

    public GwEvP05 setCrVcuDistEmptyAddKm(int value) {
        this.crVcuDistEmptyAddKm = value;
        return this;
    }

    public GwEvP05 setCrBmsQcChgRemainedTimeMin(int value) {
        this.crBmsQcChgRemainedTimeMin = value;
        return this;
    }

    public GwEvP05 setCfVcuDteOff(int value) {
        this.cfVcuDteOff = value;
        return this;
    }

    public GwEvP05 setCfBmsFstCha(int value) {
        this.cfBmsFstCha = value;
        return this;
    }

    public GwEvP05 setCfBmsFstEvseFltAlram(int value) {
        this.cfBmsFstEvseFltAlram = value;
        return this;
    }

    public GwEvP05 setCrDatcAcnCompPwrConW(int value) {
        this.crDatcAcnCompPwrConW = value;
        return this;
    }

    public GwEvP05 setCrVcuDistEmptyKm(int value) {
        this.crVcuDistEmptyKm = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.GW_EV_P_05.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.crLdcPwrMonW = (b[0] >>> 0) & 255;
        this.crMcuMotPwrAvnKw = (b[1] >>> 0) & 255;
        this.crVcuDistEmptyAddKm = (b[2] >>> 0) & 255;
        this.crBmsQcChgRemainedTimeMin = (((b[3] >>> 0) & 255) << 8) | (((b[4] >>> 0) & 255) << 0);
        this.cfVcuDteOff = (b[5] >>> 7) & 1;
        this.cfBmsFstCha = (b[5] >>> 6) & 1;
        this.cfBmsFstEvseFltAlram = (b[5] >>> 5) & 1;
        this.crDatcAcnCompPwrConW = (((b[5] >>> 0) & 31) << 5) | (((b[6] >>> 3) & 31) << 0);
        this.crVcuDistEmptyKm = (((b[6] >>> 0) & 7) << 8) | (((b[7] >>> 0) & 255) << 0);
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.crLdcPwrMonW & 255) << 0);
        r[1] = (byte) ((this.crMcuMotPwrAvnKw & 255) << 0);
        r[2] = (byte) ((this.crVcuDistEmptyAddKm & 255) << 0);
        r[3] = (byte) ((this.crBmsQcChgRemainedTimeMin >>> 8) & 255);
        r[4] = (byte) ((this.crBmsQcChgRemainedTimeMin & 255) << 0);
        r[5] = (byte) ((this.cfVcuDteOff & 1) << 7);
        r[5] = (byte) (r[5] | ((byte) ((this.cfBmsFstCha & 1) << 6)));
        r[5] = (byte) (r[5] | ((byte) ((this.cfBmsFstEvseFltAlram & 1) << 5)));
        r[5] = (byte) (r[5] | ((byte) (((this.crDatcAcnCompPwrConW >>> 5) & 31) << 0)));
        r[6] = (byte) (((this.crDatcAcnCompPwrConW >>> 0) & 31) << 3);
        r[6] = (byte) (r[6] | ((byte) (((this.crVcuDistEmptyKm >>> 8) & 7) << 0)));
        r[7] = (byte) (((this.crVcuDistEmptyKm >>> 0) & 255) << 0);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<GwEvP05(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.GW_EV_P_05.getID()));
        sbuf.append("): crLdcPwrMonW=0x");
        sbuf.append(Integer.toHexString(this.crLdcPwrMonW));
        sbuf.append(", crMcuMotPwrAvnKw=0x");
        sbuf.append(Integer.toHexString(this.crMcuMotPwrAvnKw));
        sbuf.append(", crVcuDistEmptyAddKm=0x");
        sbuf.append(Integer.toHexString(this.crVcuDistEmptyAddKm));
        sbuf.append(", crBmsQcChgRemainedTimeMin=0x");
        sbuf.append(Integer.toHexString(this.crBmsQcChgRemainedTimeMin));
        sbuf.append(", cfBmsStdCha=0x");
        sbuf.append(Integer.toHexString(this.cfVcuDteOff));
        sbuf.append("(");
        sbuf.append(CfVcuDteOff.valueToString(this.cfVcuDteOff));
        sbuf.append("), cfBmsStdCha120V=0x");
        sbuf.append(Integer.toHexString(this.cfBmsFstCha));
        sbuf.append("(");
        sbuf.append(CfBmsFstCha.valueToString(this.cfBmsFstCha));
        sbuf.append("), cfBmsFlt=0x");
        sbuf.append(Integer.toHexString(this.cfBmsFstEvseFltAlram));
        sbuf.append("(");
        sbuf.append(CfBmsFstEvseFltAlram.valueToString(this.cfBmsFstEvseFltAlram));
        sbuf.append("), crDatcAcnCompPwrConW=0x");
        sbuf.append(Integer.toHexString(this.crDatcAcnCompPwrConW));
        sbuf.append(", crVcuDistEmptyKm=0x");
        sbuf.append(Integer.toHexString(this.crVcuDistEmptyKm));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.crLdcPwrMonW);
        out.writeInt(this.crMcuMotPwrAvnKw);
        out.writeInt(this.crVcuDistEmptyAddKm);
        out.writeInt(this.crBmsQcChgRemainedTimeMin);
        out.writeInt(this.cfVcuDteOff);
        out.writeInt(this.cfBmsFstCha);
        out.writeInt(this.cfBmsFstEvseFltAlram);
        out.writeInt(this.crDatcAcnCompPwrConW);
        out.writeInt(this.crVcuDistEmptyKm);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.crLdcPwrMonW = in.readInt();
        this.crMcuMotPwrAvnKw = in.readInt();
        this.crVcuDistEmptyAddKm = in.readInt();
        this.crBmsQcChgRemainedTimeMin = in.readInt();
        this.cfVcuDteOff = in.readInt();
        this.cfBmsFstCha = in.readInt();
        this.cfBmsFstEvseFltAlram = in.readInt();
        this.crDatcAcnCompPwrConW = in.readInt();
        this.crVcuDistEmptyKm = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            GwEvP05 m = (GwEvP05) iviMessage;
            if (m.crLdcPwrMonW >= 0) {
                this.crLdcPwrMonW = m.crLdcPwrMonW;
            }
            if (m.crMcuMotPwrAvnKw >= 0) {
                this.crMcuMotPwrAvnKw = m.crMcuMotPwrAvnKw;
            }
            if (m.crVcuDistEmptyAddKm >= 0) {
                this.crVcuDistEmptyAddKm = m.crVcuDistEmptyAddKm;
            }
            if (m.crBmsQcChgRemainedTimeMin >= 0) {
                this.crBmsQcChgRemainedTimeMin = m.crBmsQcChgRemainedTimeMin;
            }
            if (m.cfVcuDteOff >= 0) {
                this.cfVcuDteOff = m.cfVcuDteOff;
            }
            if (m.cfBmsFstCha >= 0) {
                this.cfBmsFstCha = m.cfBmsFstCha;
            }
            if (m.cfBmsFstEvseFltAlram >= 0) {
                this.cfBmsFstEvseFltAlram = m.cfBmsFstEvseFltAlram;
            }
            if (m.crDatcAcnCompPwrConW >= 0) {
                this.crDatcAcnCompPwrConW = m.crDatcAcnCompPwrConW;
            }
            if (m.crVcuDistEmptyKm >= 0) {
                this.crVcuDistEmptyKm = m.crVcuDistEmptyKm;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.crLdcPwrMonW = 0;
        this.crMcuMotPwrAvnKw = 0;
        this.crVcuDistEmptyAddKm = 0;
        this.crBmsQcChgRemainedTimeMin = 0;
        this.cfVcuDteOff = 0;
        this.cfBmsFstCha = 0;
        this.cfBmsFstEvseFltAlram = 0;
        this.crDatcAcnCompPwrConW = 0;
        this.crVcuDistEmptyKm = 0;
    }
}
