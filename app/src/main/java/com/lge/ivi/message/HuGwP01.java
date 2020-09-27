package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuGwP01 extends IVIMessage {
    public int cfTmuDefrostCtr1 = -1;
    public int cfTmuDefrostCtr2 = -1;
    public int cfTmuProgConSet1 = -1;
    public int cfTmuProgConSet1Fri = -1;
    public int cfTmuProgConSet1Mon = -1;
    public int cfTmuProgConSet1Sat = -1;
    public int cfTmuProgConSet1Sun = -1;
    public int cfTmuProgConSet1Thu = -1;
    public int cfTmuProgConSet1Tue = -1;
    public int cfTmuProgConSet1Wed = -1;
    public int cfTmuProgConSet2 = -1;
    public int cfTmuProgConSet2Fri = -1;
    public int cfTmuProgConSet2Mon = -1;
    public int cfTmuProgConSet2Sat = -1;
    public int cfTmuProgConSet2Sun = -1;
    public int cfTmuProgConSet2Thu = -1;
    public int cfTmuProgConSet2Tue = -1;
    public int cfTmuProgConSet2Wed = -1;
    public int cfTmuTempMd1 = -1;
    public int cfTmuTempMd2 = -1;
    public int crTmuProgConSet1StartHour = -1;
    public int crTmuProgConSet1StartMin = -1;
    public int crTmuProgConSet2StartHour = -1;
    public int crTmuProgConSet2StartMin = -1;
    public int crTmuTempSet1 = -1;
    public int crTmuTempSet2 = -1;

    public static final class CfTmuDefrostCtr1 {
        public static final int ACTIVATE_DEFROST = 1;
        public static final int DEACTIVATE_DEFROST = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATE_DEFROST";
                case 1:
                    return "ACTIVATE_DEFROST";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuDefrostCtr2 {
        public static final int ACTIVATE_DEFROST = 1;
        public static final int DEACTIVATE_DEFROST = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATE_DEFROST";
                case 1:
                    return "ACTIVATE_DEFROST";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuProgConSet1 {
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

    public static final class CfTmuProgConSet1Fri {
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

    public static final class CfTmuProgConSet1Mon {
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

    public static final class CfTmuProgConSet1Sat {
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

    public static final class CfTmuProgConSet1Sun {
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

    public static final class CfTmuProgConSet1Thu {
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

    public static final class CfTmuProgConSet1Tue {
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

    public static final class CfTmuProgConSet1Wed {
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

    public static final class CfTmuProgConSet2 {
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

    public static final class CfTmuProgConSet2Fri {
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

    public static final class CfTmuProgConSet2Mon {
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

    public static final class CfTmuProgConSet2Sat {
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

    public static final class CfTmuProgConSet2Sun {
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

    public static final class CfTmuProgConSet2Thu {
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

    public static final class CfTmuProgConSet2Tue {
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

    public static final class CfTmuProgConSet2Wed {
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

    public static final class CfTmuTempMd1 {
        public static final int CENTIGRADE = 0;
        public static final int FAHRENHEIT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CENTIGRADE";
                case 1:
                    return "FAHRENHEIT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuTempMd2 {
        public static final int CENTIGRADE = 0;
        public static final int FAHRENHEIT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CENTIGRADE";
                case 1:
                    return "FAHRENHEIT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfTmuProgConSet1Sun & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1Sat & 1) << 6)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1Fri & 1) << 5)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1Thu & 1) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1Wed & 1) << 3)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1Tue & 1) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1Mon & 1) << 1)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuProgConSet1 & 1) << 0)));
        bArr[1] = (byte) ((this.crTmuProgConSet1StartMin & 7) << 5);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.crTmuProgConSet1StartHour & 31) << 0)));
        bArr[2] = (byte) ((this.cfTmuTempMd1 & 1) << 7);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.cfTmuDefrostCtr1 & 1) << 6)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.crTmuTempSet1 & 63) << 0)));
        bArr[3] = (byte) ((this.cfTmuProgConSet2Sun & 1) << 7);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2Sat & 1) << 6)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2Fri & 1) << 5)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2Thu & 1) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2Wed & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2Tue & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2Mon & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgConSet2 & 1) << 0)));
        bArr[4] = (byte) ((this.crTmuProgConSet2StartMin & 7) << 5);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.crTmuProgConSet2StartHour & 31) << 0)));
        bArr[5] = (byte) ((this.cfTmuTempMd2 & 1) << 7);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.cfTmuDefrostCtr2 & 1) << 6)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.crTmuTempSet2 & 63) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_GW_P_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfTmuProgConSet1Sun = 0;
        this.cfTmuProgConSet1Sat = 0;
        this.cfTmuProgConSet1Fri = 0;
        this.cfTmuProgConSet1Thu = 0;
        this.cfTmuProgConSet1Wed = 0;
        this.cfTmuProgConSet1Tue = 0;
        this.cfTmuProgConSet1Mon = 0;
        this.cfTmuProgConSet1 = 0;
        this.crTmuProgConSet1StartMin = 0;
        this.crTmuProgConSet1StartHour = 0;
        this.cfTmuTempMd1 = 0;
        this.cfTmuDefrostCtr1 = 0;
        this.crTmuTempSet1 = 0;
        this.cfTmuProgConSet2Sun = 0;
        this.cfTmuProgConSet2Sat = 0;
        this.cfTmuProgConSet2Fri = 0;
        this.cfTmuProgConSet2Thu = 0;
        this.cfTmuProgConSet2Wed = 0;
        this.cfTmuProgConSet2Tue = 0;
        this.cfTmuProgConSet2Mon = 0;
        this.cfTmuProgConSet2 = 0;
        this.crTmuProgConSet2StartMin = 0;
        this.crTmuProgConSet2StartHour = 0;
        this.cfTmuTempMd2 = 0;
        this.cfTmuDefrostCtr2 = 0;
        this.crTmuTempSet2 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuGwP01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfTmuProgConSet1Sun = (bArr[0] >>> 7) & 1;
        this.cfTmuProgConSet1Sat = (bArr[0] >>> 6) & 1;
        this.cfTmuProgConSet1Fri = (bArr[0] >>> 5) & 1;
        this.cfTmuProgConSet1Thu = (bArr[0] >>> 4) & 1;
        this.cfTmuProgConSet1Wed = (bArr[0] >>> 3) & 1;
        this.cfTmuProgConSet1Tue = (bArr[0] >>> 2) & 1;
        this.cfTmuProgConSet1Mon = (bArr[0] >>> 1) & 1;
        this.cfTmuProgConSet1 = (bArr[0] >>> 0) & 1;
        this.crTmuProgConSet1StartMin = (bArr[1] >>> 5) & 7;
        this.crTmuProgConSet1StartHour = (bArr[1] >>> 0) & 31;
        this.cfTmuTempMd1 = (bArr[2] >>> 7) & 1;
        this.cfTmuDefrostCtr1 = (bArr[2] >>> 6) & 1;
        this.crTmuTempSet1 = (bArr[2] >>> 0) & 63;
        this.cfTmuProgConSet2Sun = (bArr[3] >>> 7) & 1;
        this.cfTmuProgConSet2Sat = (bArr[3] >>> 6) & 1;
        this.cfTmuProgConSet2Fri = (bArr[3] >>> 5) & 1;
        this.cfTmuProgConSet2Thu = (bArr[3] >>> 4) & 1;
        this.cfTmuProgConSet2Wed = (bArr[3] >>> 3) & 1;
        this.cfTmuProgConSet2Tue = (bArr[3] >>> 2) & 1;
        this.cfTmuProgConSet2Mon = (bArr[3] >>> 1) & 1;
        this.cfTmuProgConSet2 = (bArr[3] >>> 0) & 1;
        this.crTmuProgConSet2StartMin = (bArr[4] >>> 5) & 7;
        this.crTmuProgConSet2StartHour = (bArr[4] >>> 0) & 31;
        this.cfTmuTempMd2 = (bArr[5] >>> 7) & 1;
        this.cfTmuDefrostCtr2 = (bArr[5] >>> 6) & 1;
        this.crTmuTempSet2 = (bArr[5] >>> 0) & 63;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfTmuProgConSet1Sun = parcel.readInt();
        this.cfTmuProgConSet1Sat = parcel.readInt();
        this.cfTmuProgConSet1Fri = parcel.readInt();
        this.cfTmuProgConSet1Thu = parcel.readInt();
        this.cfTmuProgConSet1Wed = parcel.readInt();
        this.cfTmuProgConSet1Tue = parcel.readInt();
        this.cfTmuProgConSet1Mon = parcel.readInt();
        this.cfTmuProgConSet1 = parcel.readInt();
        this.crTmuProgConSet1StartMin = parcel.readInt();
        this.crTmuProgConSet1StartHour = parcel.readInt();
        this.cfTmuTempMd1 = parcel.readInt();
        this.cfTmuDefrostCtr1 = parcel.readInt();
        this.crTmuTempSet1 = parcel.readInt();
        this.cfTmuProgConSet2Sun = parcel.readInt();
        this.cfTmuProgConSet2Sat = parcel.readInt();
        this.cfTmuProgConSet2Fri = parcel.readInt();
        this.cfTmuProgConSet2Thu = parcel.readInt();
        this.cfTmuProgConSet2Wed = parcel.readInt();
        this.cfTmuProgConSet2Tue = parcel.readInt();
        this.cfTmuProgConSet2Mon = parcel.readInt();
        this.cfTmuProgConSet2 = parcel.readInt();
        this.crTmuProgConSet2StartMin = parcel.readInt();
        this.crTmuProgConSet2StartHour = parcel.readInt();
        this.cfTmuTempMd2 = parcel.readInt();
        this.cfTmuDefrostCtr2 = parcel.readInt();
        this.crTmuTempSet2 = parcel.readInt();
    }

    public HuGwP01 setCfTmuDefrostCtr1(int i) {
        this.cfTmuDefrostCtr1 = i;
        return this;
    }

    public HuGwP01 setCfTmuDefrostCtr2(int i) {
        this.cfTmuDefrostCtr2 = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1(int i) {
        this.cfTmuProgConSet1 = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Fri(int i) {
        this.cfTmuProgConSet1Fri = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Mon(int i) {
        this.cfTmuProgConSet1Mon = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Sat(int i) {
        this.cfTmuProgConSet1Sat = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Sun(int i) {
        this.cfTmuProgConSet1Sun = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Thu(int i) {
        this.cfTmuProgConSet1Thu = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Tue(int i) {
        this.cfTmuProgConSet1Tue = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet1Wed(int i) {
        this.cfTmuProgConSet1Wed = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2(int i) {
        this.cfTmuProgConSet2 = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Fri(int i) {
        this.cfTmuProgConSet2Fri = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Mon(int i) {
        this.cfTmuProgConSet2Mon = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Sat(int i) {
        this.cfTmuProgConSet2Sat = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Sun(int i) {
        this.cfTmuProgConSet2Sun = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Thu(int i) {
        this.cfTmuProgConSet2Thu = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Tue(int i) {
        this.cfTmuProgConSet2Tue = i;
        return this;
    }

    public HuGwP01 setCfTmuProgConSet2Wed(int i) {
        this.cfTmuProgConSet2Wed = i;
        return this;
    }

    public HuGwP01 setCfTmuTempMd1(int i) {
        this.cfTmuTempMd1 = i;
        return this;
    }

    public HuGwP01 setCfTmuTempMd2(int i) {
        this.cfTmuTempMd2 = i;
        return this;
    }

    public HuGwP01 setCrTmuProgConSet1StartHour(int i) {
        this.crTmuProgConSet1StartHour = i;
        return this;
    }

    public HuGwP01 setCrTmuProgConSet1StartMin(int i) {
        this.crTmuProgConSet1StartMin = i;
        return this;
    }

    public HuGwP01 setCrTmuProgConSet2StartHour(int i) {
        this.crTmuProgConSet2StartHour = i;
        return this;
    }

    public HuGwP01 setCrTmuProgConSet2StartMin(int i) {
        this.crTmuProgConSet2StartMin = i;
        return this;
    }

    public HuGwP01 setCrTmuTempSet1(int i) {
        this.crTmuTempSet1 = i;
        return this;
    }

    public HuGwP01 setCrTmuTempSet2(int i) {
        this.crTmuTempSet2 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuGwP01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_GW_P_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfTmuProgConSet1Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Sun));
        stringBuffer.append("(" + CfTmuProgConSet1Sun.valueToString(this.cfTmuProgConSet1Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Sat));
        stringBuffer.append("(" + CfTmuProgConSet1Sat.valueToString(this.cfTmuProgConSet1Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Fri));
        stringBuffer.append("(" + CfTmuProgConSet1Fri.valueToString(this.cfTmuProgConSet1Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Thu));
        stringBuffer.append("(" + CfTmuProgConSet1Thu.valueToString(this.cfTmuProgConSet1Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Wed));
        stringBuffer.append("(" + CfTmuProgConSet1Wed.valueToString(this.cfTmuProgConSet1Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Tue));
        stringBuffer.append("(" + CfTmuProgConSet1Tue.valueToString(this.cfTmuProgConSet1Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1Mon));
        stringBuffer.append("(" + CfTmuProgConSet1Mon.valueToString(this.cfTmuProgConSet1Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet1));
        stringBuffer.append("(" + CfTmuProgConSet1.valueToString(this.cfTmuProgConSet1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgConSet1StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgConSet1StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgConSet1StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgConSet1StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuTempMd1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuTempMd1));
        stringBuffer.append("(" + CfTmuTempMd1.valueToString(this.cfTmuTempMd1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuDefrostCtr1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuDefrostCtr1));
        stringBuffer.append("(" + CfTmuDefrostCtr1.valueToString(this.cfTmuDefrostCtr1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crTmuTempSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuTempSet1));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Sun));
        stringBuffer.append("(" + CfTmuProgConSet2Sun.valueToString(this.cfTmuProgConSet2Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Sat));
        stringBuffer.append("(" + CfTmuProgConSet2Sat.valueToString(this.cfTmuProgConSet2Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Fri));
        stringBuffer.append("(" + CfTmuProgConSet2Fri.valueToString(this.cfTmuProgConSet2Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Thu));
        stringBuffer.append("(" + CfTmuProgConSet2Thu.valueToString(this.cfTmuProgConSet2Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Wed));
        stringBuffer.append("(" + CfTmuProgConSet2Wed.valueToString(this.cfTmuProgConSet2Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Tue));
        stringBuffer.append("(" + CfTmuProgConSet2Tue.valueToString(this.cfTmuProgConSet2Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2Mon));
        stringBuffer.append("(" + CfTmuProgConSet2Mon.valueToString(this.cfTmuProgConSet2Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgConSet2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgConSet2));
        stringBuffer.append("(" + CfTmuProgConSet2.valueToString(this.cfTmuProgConSet2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgConSet2StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgConSet2StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgConSet2StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgConSet2StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuTempMd2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuTempMd2));
        stringBuffer.append("(" + CfTmuTempMd2.valueToString(this.cfTmuTempMd2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuDefrostCtr2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuDefrostCtr2));
        stringBuffer.append("(" + CfTmuDefrostCtr2.valueToString(this.cfTmuDefrostCtr2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crTmuTempSet2=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuTempSet2));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuGwP01 huGwP01 = (HuGwP01) iVIMessage;
            if (huGwP01.cfTmuProgConSet1Sun >= 0) {
                this.cfTmuProgConSet1Sun = huGwP01.cfTmuProgConSet1Sun;
            }
            if (huGwP01.cfTmuProgConSet1Sat >= 0) {
                this.cfTmuProgConSet1Sat = huGwP01.cfTmuProgConSet1Sat;
            }
            if (huGwP01.cfTmuProgConSet1Fri >= 0) {
                this.cfTmuProgConSet1Fri = huGwP01.cfTmuProgConSet1Fri;
            }
            if (huGwP01.cfTmuProgConSet1Thu >= 0) {
                this.cfTmuProgConSet1Thu = huGwP01.cfTmuProgConSet1Thu;
            }
            if (huGwP01.cfTmuProgConSet1Wed >= 0) {
                this.cfTmuProgConSet1Wed = huGwP01.cfTmuProgConSet1Wed;
            }
            if (huGwP01.cfTmuProgConSet1Tue >= 0) {
                this.cfTmuProgConSet1Tue = huGwP01.cfTmuProgConSet1Tue;
            }
            if (huGwP01.cfTmuProgConSet1Mon >= 0) {
                this.cfTmuProgConSet1Mon = huGwP01.cfTmuProgConSet1Mon;
            }
            if (huGwP01.cfTmuProgConSet1 >= 0) {
                this.cfTmuProgConSet1 = huGwP01.cfTmuProgConSet1;
            }
            if (huGwP01.crTmuProgConSet1StartMin >= 0) {
                this.crTmuProgConSet1StartMin = huGwP01.crTmuProgConSet1StartMin;
            }
            if (huGwP01.crTmuProgConSet1StartHour >= 0) {
                this.crTmuProgConSet1StartHour = huGwP01.crTmuProgConSet1StartHour;
            }
            if (huGwP01.cfTmuTempMd1 >= 0) {
                this.cfTmuTempMd1 = huGwP01.cfTmuTempMd1;
            }
            if (huGwP01.cfTmuDefrostCtr1 >= 0) {
                this.cfTmuDefrostCtr1 = huGwP01.cfTmuDefrostCtr1;
            }
            if (huGwP01.crTmuTempSet1 >= 0) {
                this.crTmuTempSet1 = huGwP01.crTmuTempSet1;
            }
            if (huGwP01.cfTmuProgConSet2Sun >= 0) {
                this.cfTmuProgConSet2Sun = huGwP01.cfTmuProgConSet2Sun;
            }
            if (huGwP01.cfTmuProgConSet2Sat >= 0) {
                this.cfTmuProgConSet2Sat = huGwP01.cfTmuProgConSet2Sat;
            }
            if (huGwP01.cfTmuProgConSet2Fri >= 0) {
                this.cfTmuProgConSet2Fri = huGwP01.cfTmuProgConSet2Fri;
            }
            if (huGwP01.cfTmuProgConSet2Thu >= 0) {
                this.cfTmuProgConSet2Thu = huGwP01.cfTmuProgConSet2Thu;
            }
            if (huGwP01.cfTmuProgConSet2Wed >= 0) {
                this.cfTmuProgConSet2Wed = huGwP01.cfTmuProgConSet2Wed;
            }
            if (huGwP01.cfTmuProgConSet2Tue >= 0) {
                this.cfTmuProgConSet2Tue = huGwP01.cfTmuProgConSet2Tue;
            }
            if (huGwP01.cfTmuProgConSet2Mon >= 0) {
                this.cfTmuProgConSet2Mon = huGwP01.cfTmuProgConSet2Mon;
            }
            if (huGwP01.cfTmuProgConSet2 >= 0) {
                this.cfTmuProgConSet2 = huGwP01.cfTmuProgConSet2;
            }
            if (huGwP01.crTmuProgConSet2StartMin >= 0) {
                this.crTmuProgConSet2StartMin = huGwP01.crTmuProgConSet2StartMin;
            }
            if (huGwP01.crTmuProgConSet2StartHour >= 0) {
                this.crTmuProgConSet2StartHour = huGwP01.crTmuProgConSet2StartHour;
            }
            if (huGwP01.cfTmuTempMd2 >= 0) {
                this.cfTmuTempMd2 = huGwP01.cfTmuTempMd2;
            }
            if (huGwP01.cfTmuDefrostCtr2 >= 0) {
                this.cfTmuDefrostCtr2 = huGwP01.cfTmuDefrostCtr2;
            }
            if (huGwP01.crTmuTempSet2 >= 0) {
                this.crTmuTempSet2 = huGwP01.crTmuTempSet2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfTmuProgConSet1Sun);
        parcel.writeInt(this.cfTmuProgConSet1Sat);
        parcel.writeInt(this.cfTmuProgConSet1Fri);
        parcel.writeInt(this.cfTmuProgConSet1Thu);
        parcel.writeInt(this.cfTmuProgConSet1Wed);
        parcel.writeInt(this.cfTmuProgConSet1Tue);
        parcel.writeInt(this.cfTmuProgConSet1Mon);
        parcel.writeInt(this.cfTmuProgConSet1);
        parcel.writeInt(this.crTmuProgConSet1StartMin);
        parcel.writeInt(this.crTmuProgConSet1StartHour);
        parcel.writeInt(this.cfTmuTempMd1);
        parcel.writeInt(this.cfTmuDefrostCtr1);
        parcel.writeInt(this.crTmuTempSet1);
        parcel.writeInt(this.cfTmuProgConSet2Sun);
        parcel.writeInt(this.cfTmuProgConSet2Sat);
        parcel.writeInt(this.cfTmuProgConSet2Fri);
        parcel.writeInt(this.cfTmuProgConSet2Thu);
        parcel.writeInt(this.cfTmuProgConSet2Wed);
        parcel.writeInt(this.cfTmuProgConSet2Tue);
        parcel.writeInt(this.cfTmuProgConSet2Mon);
        parcel.writeInt(this.cfTmuProgConSet2);
        parcel.writeInt(this.crTmuProgConSet2StartMin);
        parcel.writeInt(this.crTmuProgConSet2StartHour);
        parcel.writeInt(this.cfTmuTempMd2);
        parcel.writeInt(this.cfTmuDefrostCtr2);
        parcel.writeInt(this.crTmuTempSet2);
    }
}
