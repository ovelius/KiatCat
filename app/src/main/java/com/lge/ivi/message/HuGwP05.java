package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuGwP05 extends IVIMessage {
    public int cfTmuCurFri = -1;
    public int cfTmuCurMon = -1;
    public int cfTmuCurSat = -1;
    public int cfTmuCurSun = -1;
    public int cfTmuCurThu = -1;
    public int cfTmuCurTue = -1;
    public int cfTmuCurWed = -1;
    public int crTmuCurHour = -1;
    public int crTmuCurMin = -1;
    public int crTmuCurSec = -1;

    public static final class CfTmuCurFri {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCurMon {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCurSat {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCurSun {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCurThu {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCurTue {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCurWed {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfTmuCurSun & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuCurSat & 1) << 6)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuCurFri & 1) << 5)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuCurThu & 1) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuCurWed & 1) << 3)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuCurTue & 1) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuCurMon & 1) << 1)));
        bArr[1] = (byte) ((this.crTmuCurHour & 31) << 0);
        bArr[2] = (byte) (this.crTmuCurMin & 255);
        bArr[3] = (byte) (this.crTmuCurSec & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_GW_P_05.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfTmuCurSun = 0;
        this.cfTmuCurSat = 0;
        this.cfTmuCurFri = 0;
        this.cfTmuCurThu = 0;
        this.cfTmuCurWed = 0;
        this.cfTmuCurTue = 0;
        this.cfTmuCurMon = 0;
        this.crTmuCurHour = 0;
        this.crTmuCurMin = 0;
        this.crTmuCurSec = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuGwP05", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfTmuCurSun = (bArr[0] >>> 7) & 1;
        this.cfTmuCurSat = (bArr[0] >>> 6) & 1;
        this.cfTmuCurFri = (bArr[0] >>> 5) & 1;
        this.cfTmuCurThu = (bArr[0] >>> 4) & 1;
        this.cfTmuCurWed = (bArr[0] >>> 3) & 1;
        this.cfTmuCurTue = (bArr[0] >>> 2) & 1;
        this.cfTmuCurMon = (bArr[0] >>> 1) & 1;
        this.crTmuCurHour = (bArr[1] >>> 0) & 31;
        this.crTmuCurMin = (bArr[2] >>> 0) & 255;
        this.crTmuCurSec = (bArr[3] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfTmuCurSun = parcel.readInt();
        this.cfTmuCurSat = parcel.readInt();
        this.cfTmuCurFri = parcel.readInt();
        this.cfTmuCurThu = parcel.readInt();
        this.cfTmuCurWed = parcel.readInt();
        this.cfTmuCurTue = parcel.readInt();
        this.cfTmuCurMon = parcel.readInt();
        this.crTmuCurHour = parcel.readInt();
        this.crTmuCurMin = parcel.readInt();
        this.crTmuCurSec = parcel.readInt();
    }

    public HuGwP05 setCfTmuCurFri(int i) {
        this.cfTmuCurFri = i;
        return this;
    }

    public HuGwP05 setCfTmuCurMon(int i) {
        this.cfTmuCurMon = i;
        return this;
    }

    public HuGwP05 setCfTmuCurSat(int i) {
        this.cfTmuCurSat = i;
        return this;
    }

    public HuGwP05 setCfTmuCurSun(int i) {
        this.cfTmuCurSun = i;
        return this;
    }

    public HuGwP05 setCfTmuCurThu(int i) {
        this.cfTmuCurThu = i;
        return this;
    }

    public HuGwP05 setCfTmuCurTue(int i) {
        this.cfTmuCurTue = i;
        return this;
    }

    public HuGwP05 setCfTmuCurWed(int i) {
        this.cfTmuCurWed = i;
        return this;
    }

    public HuGwP05 setCrTmuCurHour(int i) {
        this.crTmuCurHour = i;
        return this;
    }

    public HuGwP05 setCrTmuCurMin(int i) {
        this.crTmuCurMin = i;
        return this;
    }

    public HuGwP05 setCrTmuCurSec(int i) {
        this.crTmuCurSec = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuGwP05(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_GW_P_05.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfTmuCurSun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurSun));
        stringBuffer.append("(" + CfTmuCurSun.valueToString(this.cfTmuCurSun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCurSat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurSat));
        stringBuffer.append("(" + CfTmuCurSat.valueToString(this.cfTmuCurSat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCurFri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurFri));
        stringBuffer.append("(" + CfTmuCurFri.valueToString(this.cfTmuCurFri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCurThu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurThu));
        stringBuffer.append("(" + CfTmuCurThu.valueToString(this.cfTmuCurThu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCurWed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurWed));
        stringBuffer.append("(" + CfTmuCurWed.valueToString(this.cfTmuCurWed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCurTue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurTue));
        stringBuffer.append("(" + CfTmuCurTue.valueToString(this.cfTmuCurTue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCurMon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCurMon));
        stringBuffer.append("(" + CfTmuCurMon.valueToString(this.cfTmuCurMon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crTmuCurHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuCurHour));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuCurMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuCurMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuCurSec=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuCurSec));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuGwP05 huGwP05 = (HuGwP05) iVIMessage;
            if (huGwP05.cfTmuCurSun >= 0) {
                this.cfTmuCurSun = huGwP05.cfTmuCurSun;
            }
            if (huGwP05.cfTmuCurSat >= 0) {
                this.cfTmuCurSat = huGwP05.cfTmuCurSat;
            }
            if (huGwP05.cfTmuCurFri >= 0) {
                this.cfTmuCurFri = huGwP05.cfTmuCurFri;
            }
            if (huGwP05.cfTmuCurThu >= 0) {
                this.cfTmuCurThu = huGwP05.cfTmuCurThu;
            }
            if (huGwP05.cfTmuCurWed >= 0) {
                this.cfTmuCurWed = huGwP05.cfTmuCurWed;
            }
            if (huGwP05.cfTmuCurTue >= 0) {
                this.cfTmuCurTue = huGwP05.cfTmuCurTue;
            }
            if (huGwP05.cfTmuCurMon >= 0) {
                this.cfTmuCurMon = huGwP05.cfTmuCurMon;
            }
            if (huGwP05.crTmuCurHour >= 0) {
                this.crTmuCurHour = huGwP05.crTmuCurHour;
            }
            if (huGwP05.crTmuCurMin >= 0) {
                this.crTmuCurMin = huGwP05.crTmuCurMin;
            }
            if (huGwP05.crTmuCurSec >= 0) {
                this.crTmuCurSec = huGwP05.crTmuCurSec;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfTmuCurSun);
        parcel.writeInt(this.cfTmuCurSat);
        parcel.writeInt(this.cfTmuCurFri);
        parcel.writeInt(this.cfTmuCurThu);
        parcel.writeInt(this.cfTmuCurWed);
        parcel.writeInt(this.cfTmuCurTue);
        parcel.writeInt(this.cfTmuCurMon);
        parcel.writeInt(this.crTmuCurHour);
        parcel.writeInt(this.crTmuCurMin);
        parcel.writeInt(this.crTmuCurSec);
    }
}
