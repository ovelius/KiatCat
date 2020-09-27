package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuEvP01 extends IVIMessage {
    private static final String TAG = "HuEvP01";
    public int crHuChgCtrMode = -1;
    public int crHuEconEndHrWeekDay = -1;
    public int crHuEconEndHrWeekEnd = -1;
    public int crHuEconEndMinWeekDay = -1;
    public int crHuEconEndMinWeekEnd = -1;
    public int crHuEconStHrWeekDay = -1;
    public int crHuEconStHrWeekEnd = -1;
    public int crHuEconStMinWeekDay = -1;
    public int crHuEconStMinWeekEnd = -1;

    public static final class CrHuChgCtrMode {
        public static final int MANUAL = 0;
        public static final int PROGCHG_ECON = 2;
        public static final int PROGCHG_ECONONLY = 3;
        public static final int PROGCHG_NONECON = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "MANUAL";
                case 1:
                    return "PROGCHG_NONECON";
                case 2:
                    return "PROGCHG_ECON";
                case 3:
                    return "PROGCHG_ECONONLY";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public HuEvP01 setCrHuEconStMinWeekDay(int value) {
        this.crHuEconStMinWeekDay = value;
        return this;
    }

    public HuEvP01 setCrHuEconStHrWeekDay(int value) {
        this.crHuEconStHrWeekDay = value;
        return this;
    }

    public HuEvP01 setCrHuEconEndMinWeekDay(int value) {
        this.crHuEconEndMinWeekDay = value;
        return this;
    }

    public HuEvP01 setCrHuEconEndHrWeekDay(int value) {
        this.crHuEconEndHrWeekDay = value;
        return this;
    }

    public HuEvP01 setCrHuEconStMinWeekEnd(int value) {
        this.crHuEconStMinWeekEnd = value;
        return this;
    }

    public HuEvP01 setCrHuEconStHrWeekEnd(int value) {
        this.crHuEconStHrWeekEnd = value;
        return this;
    }

    public HuEvP01 setCrHuEconEndMinWeekEnd(int value) {
        this.crHuEconEndMinWeekEnd = value;
        return this;
    }

    public HuEvP01 setCrHuEconEndHrWeekEnd(int value) {
        this.crHuEconEndHrWeekEnd = value;
        return this;
    }

    public HuEvP01 setCrHuChgCtrMode(int value) {
        this.crHuChgCtrMode = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_EV_P_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.crHuEconStMinWeekDay = (b[0] >>> 5) & 7;
        this.crHuEconStHrWeekDay = (b[0] >>> 0) & 31;
        this.crHuEconEndMinWeekDay = (b[1] >>> 5) & 7;
        this.crHuEconEndHrWeekDay = (b[1] >>> 0) & 31;
        this.crHuEconStMinWeekEnd = (b[2] >>> 5) & 7;
        this.crHuEconStHrWeekEnd = (b[2] >>> 0) & 31;
        this.crHuEconEndMinWeekEnd = (b[3] >>> 5) & 7;
        this.crHuEconEndHrWeekEnd = (b[3] >>> 0) & 31;
        this.crHuChgCtrMode = (b[4] >>> 0) & 3;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.crHuEconStMinWeekDay & 7) << 5);
        r[0] = (byte) (r[0] | ((byte) ((this.crHuEconStHrWeekDay & 31) << 0)));
        r[1] = (byte) ((this.crHuEconEndMinWeekDay & 7) << 5);
        r[1] = (byte) (r[1] | ((byte) ((this.crHuEconEndHrWeekDay & 31) << 0)));
        r[2] = (byte) ((this.crHuEconStMinWeekEnd & 7) << 5);
        r[2] = (byte) (r[2] | ((byte) ((this.crHuEconStHrWeekEnd & 31) << 0)));
        r[3] = (byte) ((this.crHuEconEndMinWeekEnd & 7) << 5);
        r[3] = (byte) (r[3] | ((byte) ((this.crHuEconEndHrWeekEnd & 31) << 0)));
        r[4] = (byte) ((this.crHuChgCtrMode & 3) << 0);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<HuEvP01(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.HU_EV_P_01.getID()));
        sbuf.append("): crHuEconStMinWeekDay=0x");
        sbuf.append(Integer.toHexString(this.crHuEconStMinWeekDay));
        sbuf.append(", crHuEconStHrWeekDay=0x");
        sbuf.append(Integer.toHexString(this.crHuEconStHrWeekDay));
        sbuf.append(", crHuEconEndMinWeekDay=0x");
        sbuf.append(Integer.toHexString(this.crHuEconEndMinWeekDay));
        sbuf.append(", crHuEconEndHrWeekDay=0x");
        sbuf.append(Integer.toHexString(this.crHuEconEndHrWeekDay));
        sbuf.append(", crHuEconStMinWeekEnd=0x");
        sbuf.append(Integer.toHexString(this.crHuEconStMinWeekEnd));
        sbuf.append(", crHuEconStHrWeekEnd=0x");
        sbuf.append(Integer.toHexString(this.crHuEconStHrWeekEnd));
        sbuf.append(", crHuEconStHrWeekEnd=0x");
        sbuf.append(Integer.toHexString(this.crHuEconEndMinWeekEnd));
        sbuf.append(", crHuEconEndMinWeekEnd=0x");
        sbuf.append(Integer.toHexString(this.crHuEconEndHrWeekEnd));
        sbuf.append(", crHuEconEndHrWeekEnd=0x");
        sbuf.append(Integer.toHexString(this.crHuChgCtrMode));
        sbuf.append("(");
        sbuf.append(CrHuChgCtrMode.valueToString(this.crHuChgCtrMode));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.crHuEconStMinWeekDay);
        out.writeInt(this.crHuEconStHrWeekDay);
        out.writeInt(this.crHuEconEndMinWeekDay);
        out.writeInt(this.crHuEconEndHrWeekDay);
        out.writeInt(this.crHuEconStMinWeekEnd);
        out.writeInt(this.crHuEconStHrWeekEnd);
        out.writeInt(this.crHuEconEndMinWeekEnd);
        out.writeInt(this.crHuEconEndHrWeekEnd);
        out.writeInt(this.crHuChgCtrMode);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.crHuEconStMinWeekDay = in.readInt();
        this.crHuEconStHrWeekDay = in.readInt();
        this.crHuEconEndMinWeekDay = in.readInt();
        this.crHuEconEndHrWeekDay = in.readInt();
        this.crHuEconStMinWeekEnd = in.readInt();
        this.crHuEconStHrWeekEnd = in.readInt();
        this.crHuEconEndMinWeekEnd = in.readInt();
        this.crHuEconEndHrWeekEnd = in.readInt();
        this.crHuChgCtrMode = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            HuEvP01 m = (HuEvP01) iviMessage;
            if (m.crHuEconStMinWeekDay >= 0) {
                this.crHuEconStMinWeekDay = m.crHuEconStMinWeekDay;
            }
            if (m.crHuEconStHrWeekDay >= 0) {
                this.crHuEconStHrWeekDay = m.crHuEconStHrWeekDay;
            }
            if (m.crHuEconEndMinWeekDay >= 0) {
                this.crHuEconEndMinWeekDay = m.crHuEconEndMinWeekDay;
            }
            if (m.crHuEconEndHrWeekDay >= 0) {
                this.crHuEconEndHrWeekDay = m.crHuEconEndHrWeekDay;
            }
            if (m.crHuEconStMinWeekEnd >= 0) {
                this.crHuEconStMinWeekEnd = m.crHuEconStMinWeekEnd;
            }
            if (m.crHuEconStHrWeekEnd >= 0) {
                this.crHuEconStHrWeekEnd = m.crHuEconStHrWeekEnd;
            }
            if (m.crHuEconEndMinWeekEnd >= 0) {
                this.crHuEconEndMinWeekEnd = m.crHuEconEndMinWeekEnd;
            }
            if (m.crHuEconEndHrWeekEnd >= 0) {
                this.crHuEconEndHrWeekEnd = m.crHuEconEndHrWeekEnd;
            }
            if (m.crHuChgCtrMode >= 0) {
                this.crHuChgCtrMode = m.crHuChgCtrMode;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.crHuEconStMinWeekDay = 0;
        this.crHuEconStHrWeekDay = 0;
        this.crHuEconEndMinWeekDay = 0;
        this.crHuEconEndHrWeekDay = 0;
        this.crHuEconStMinWeekEnd = 0;
        this.crHuEconStHrWeekEnd = 0;
        this.crHuEconEndMinWeekEnd = 0;
        this.crHuEconEndHrWeekEnd = 0;
        this.crHuChgCtrMode = 0;
    }
}
