package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuGwP02 extends IVIMessage {
    public int cfTmuProgCharSet1 = -1;
    public int cfTmuProgCharSet1Fri = -1;
    public int cfTmuProgCharSet1Mon = -1;
    public int cfTmuProgCharSet1Sat = -1;
    public int cfTmuProgCharSet1StopOpt = -1;
    public int cfTmuProgCharSet1Sun = -1;
    public int cfTmuProgCharSet1Thu = -1;
    public int cfTmuProgCharSet1Tue = -1;
    public int cfTmuProgCharSet1Wed = -1;
    public int cfTmuProgCharSet2 = -1;
    public int cfTmuProgCharSet2Fri = -1;
    public int cfTmuProgCharSet2Mon = -1;
    public int cfTmuProgCharSet2Sat = -1;
    public int cfTmuProgCharSet2StopOpt = -1;
    public int cfTmuProgCharSet2Sun = -1;
    public int cfTmuProgCharSet2Thu = -1;
    public int cfTmuProgCharSet2Tue = -1;
    public int cfTmuProgCharSet2Wed = -1;
    public int crTmuProgCharSet1StartHour = -1;
    public int crTmuProgCharSet1StartMin = -1;
    public int crTmuProgCharSet1StopData = -1;
    public int crTmuProgCharSet1StopHour = -1;
    public int crTmuProgCharSet1StopMin = -1;
    public int crTmuProgCharSet2StartHour = -1;
    public int crTmuProgCharSet2StartMin = -1;
    public int crTmuProgCharSet2StopData = -1;
    public int crTmuProgCharSet2StopHour = -1;
    public int crTmuProgCharSet2StopMin = -1;

    public static final class CfTmuProgCharSet1 {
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

    public static final class CfTmuProgCharSet1Fri {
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

    public static final class CfTmuProgCharSet1Mon {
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

    public static final class CfTmuProgCharSet1Sat {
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

    public static final class CfTmuProgCharSet1StopOpt {
        public static final int NONE = 3;
        public static final int POWER_BASED = 2;
        public static final int SOC_BASED = 1;
        public static final int TIME_BASED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "TIME_BASED";
                case 1:
                    return "SOC_BASED";
                case 2:
                    return "POWER_BASED";
                case 3:
                    return "NONE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuProgCharSet1Sun {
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

    public static final class CfTmuProgCharSet1Thu {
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

    public static final class CfTmuProgCharSet1Tue {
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

    public static final class CfTmuProgCharSet1Wed {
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

    public static final class CfTmuProgCharSet2 {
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

    public static final class CfTmuProgCharSet2Fri {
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

    public static final class CfTmuProgCharSet2Mon {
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

    public static final class CfTmuProgCharSet2Sat {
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

    public static final class CfTmuProgCharSet2StopOpt {
        public static final int NONE = 3;
        public static final int POWER_BASED = 2;
        public static final int SOC_BASED = 1;
        public static final int TIME_BASED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "TIME_BASED";
                case 1:
                    return "SOC_BASED";
                case 2:
                    return "POWER_BASED";
                case 3:
                    return "NONE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuProgCharSet2Sun {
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

    public static final class CfTmuProgCharSet2Thu {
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

    public static final class CfTmuProgCharSet2Tue {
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

    public static final class CfTmuProgCharSet2Wed {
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
        bArr[0] = (byte) ((this.crTmuProgCharSet1StartMin & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.crTmuProgCharSet1StartHour & 31) << 0)));
        bArr[1] = (byte) ((this.crTmuProgCharSet1StopMin & 7) << 5);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.crTmuProgCharSet1StopHour & 31) << 0)));
        bArr[2] = (byte) ((this.crTmuProgCharSet1StopData & 63) << 2);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.cfTmuProgCharSet1StopOpt & 3) << 0)));
        bArr[3] = (byte) ((this.cfTmuProgCharSet1 & 1) << 7);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Sun & 1) << 6)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Sat & 1) << 5)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Fri & 1) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Thu & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Wed & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Tue & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuProgCharSet1Mon & 1) << 0)));
        bArr[4] = (byte) ((this.crTmuProgCharSet2StartMin & 7) << 5);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.crTmuProgCharSet2StartHour & 31) << 0)));
        bArr[5] = (byte) ((this.crTmuProgCharSet2StopMin & 7) << 5);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.crTmuProgCharSet2StopHour & 31) << 0)));
        bArr[6] = (byte) ((this.crTmuProgCharSet2StopData & 63) << 2);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.cfTmuProgCharSet2StopOpt & 3) << 0)));
        bArr[7] = (byte) ((this.cfTmuProgCharSet2 & 1) << 7);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Sun & 1) << 6)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Sat & 1) << 5)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Fri & 1) << 4)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Thu & 1) << 3)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Wed & 1) << 2)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Tue & 1) << 1)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfTmuProgCharSet2Mon & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_GW_P_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.crTmuProgCharSet1StartMin = 0;
        this.crTmuProgCharSet1StartHour = 0;
        this.crTmuProgCharSet1StopMin = 0;
        this.crTmuProgCharSet1StopHour = 0;
        this.crTmuProgCharSet1StopData = 0;
        this.cfTmuProgCharSet1StopOpt = 0;
        this.cfTmuProgCharSet1 = 0;
        this.cfTmuProgCharSet1Sun = 0;
        this.cfTmuProgCharSet1Sat = 0;
        this.cfTmuProgCharSet1Fri = 0;
        this.cfTmuProgCharSet1Thu = 0;
        this.cfTmuProgCharSet1Wed = 0;
        this.cfTmuProgCharSet1Tue = 0;
        this.cfTmuProgCharSet1Mon = 0;
        this.crTmuProgCharSet2StartMin = 0;
        this.crTmuProgCharSet2StartHour = 0;
        this.crTmuProgCharSet2StopMin = 0;
        this.crTmuProgCharSet2StopHour = 0;
        this.crTmuProgCharSet2StopData = 0;
        this.cfTmuProgCharSet2StopOpt = 0;
        this.cfTmuProgCharSet2 = 0;
        this.cfTmuProgCharSet2Sun = 0;
        this.cfTmuProgCharSet2Sat = 0;
        this.cfTmuProgCharSet2Fri = 0;
        this.cfTmuProgCharSet2Thu = 0;
        this.cfTmuProgCharSet2Wed = 0;
        this.cfTmuProgCharSet2Tue = 0;
        this.cfTmuProgCharSet2Mon = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuGwP02", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.crTmuProgCharSet1StartMin = (bArr[0] >>> 5) & 7;
        this.crTmuProgCharSet1StartHour = (bArr[0] >>> 0) & 31;
        this.crTmuProgCharSet1StopMin = (bArr[1] >>> 5) & 7;
        this.crTmuProgCharSet1StopHour = (bArr[1] >>> 0) & 31;
        this.crTmuProgCharSet1StopData = (bArr[2] >>> 2) & 63;
        this.cfTmuProgCharSet1StopOpt = (bArr[2] >>> 0) & 3;
        this.cfTmuProgCharSet1 = (bArr[3] >>> 7) & 1;
        this.cfTmuProgCharSet1Sun = (bArr[3] >>> 6) & 1;
        this.cfTmuProgCharSet1Sat = (bArr[3] >>> 5) & 1;
        this.cfTmuProgCharSet1Fri = (bArr[3] >>> 4) & 1;
        this.cfTmuProgCharSet1Thu = (bArr[3] >>> 3) & 1;
        this.cfTmuProgCharSet1Wed = (bArr[3] >>> 2) & 1;
        this.cfTmuProgCharSet1Tue = (bArr[3] >>> 1) & 1;
        this.cfTmuProgCharSet1Mon = (bArr[3] >>> 0) & 1;
        this.crTmuProgCharSet2StartMin = (bArr[4] >>> 5) & 7;
        this.crTmuProgCharSet2StartHour = (bArr[4] >>> 0) & 31;
        this.crTmuProgCharSet2StopMin = (bArr[5] >>> 5) & 7;
        this.crTmuProgCharSet2StopHour = (bArr[5] >>> 0) & 31;
        this.crTmuProgCharSet2StopData = (bArr[6] >>> 2) & 63;
        this.cfTmuProgCharSet2StopOpt = (bArr[6] >>> 0) & 3;
        this.cfTmuProgCharSet2 = (bArr[7] >>> 7) & 1;
        this.cfTmuProgCharSet2Sun = (bArr[7] >>> 6) & 1;
        this.cfTmuProgCharSet2Sat = (bArr[7] >>> 5) & 1;
        this.cfTmuProgCharSet2Fri = (bArr[7] >>> 4) & 1;
        this.cfTmuProgCharSet2Thu = (bArr[7] >>> 3) & 1;
        this.cfTmuProgCharSet2Wed = (bArr[7] >>> 2) & 1;
        this.cfTmuProgCharSet2Tue = (bArr[7] >>> 1) & 1;
        this.cfTmuProgCharSet2Mon = (bArr[7] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.crTmuProgCharSet1StartMin = parcel.readInt();
        this.crTmuProgCharSet1StartHour = parcel.readInt();
        this.crTmuProgCharSet1StopMin = parcel.readInt();
        this.crTmuProgCharSet1StopHour = parcel.readInt();
        this.crTmuProgCharSet1StopData = parcel.readInt();
        this.cfTmuProgCharSet1StopOpt = parcel.readInt();
        this.cfTmuProgCharSet1 = parcel.readInt();
        this.cfTmuProgCharSet1Sun = parcel.readInt();
        this.cfTmuProgCharSet1Sat = parcel.readInt();
        this.cfTmuProgCharSet1Fri = parcel.readInt();
        this.cfTmuProgCharSet1Thu = parcel.readInt();
        this.cfTmuProgCharSet1Wed = parcel.readInt();
        this.cfTmuProgCharSet1Tue = parcel.readInt();
        this.cfTmuProgCharSet1Mon = parcel.readInt();
        this.crTmuProgCharSet2StartMin = parcel.readInt();
        this.crTmuProgCharSet2StartHour = parcel.readInt();
        this.crTmuProgCharSet2StopMin = parcel.readInt();
        this.crTmuProgCharSet2StopHour = parcel.readInt();
        this.crTmuProgCharSet2StopData = parcel.readInt();
        this.cfTmuProgCharSet2StopOpt = parcel.readInt();
        this.cfTmuProgCharSet2 = parcel.readInt();
        this.cfTmuProgCharSet2Sun = parcel.readInt();
        this.cfTmuProgCharSet2Sat = parcel.readInt();
        this.cfTmuProgCharSet2Fri = parcel.readInt();
        this.cfTmuProgCharSet2Thu = parcel.readInt();
        this.cfTmuProgCharSet2Wed = parcel.readInt();
        this.cfTmuProgCharSet2Tue = parcel.readInt();
        this.cfTmuProgCharSet2Mon = parcel.readInt();
    }

    public HuGwP02 setCfTmuProgCharSet1(int i) {
        this.cfTmuProgCharSet1 = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Fri(int i) {
        this.cfTmuProgCharSet1Fri = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Mon(int i) {
        this.cfTmuProgCharSet1Mon = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Sat(int i) {
        this.cfTmuProgCharSet1Sat = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1StopOpt(int i) {
        this.cfTmuProgCharSet1StopOpt = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Sun(int i) {
        this.cfTmuProgCharSet1Sun = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Thu(int i) {
        this.cfTmuProgCharSet1Thu = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Tue(int i) {
        this.cfTmuProgCharSet1Tue = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet1Wed(int i) {
        this.cfTmuProgCharSet1Wed = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2(int i) {
        this.cfTmuProgCharSet2 = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Fri(int i) {
        this.cfTmuProgCharSet2Fri = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Mon(int i) {
        this.cfTmuProgCharSet2Mon = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Sat(int i) {
        this.cfTmuProgCharSet2Sat = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2StopOpt(int i) {
        this.cfTmuProgCharSet2StopOpt = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Sun(int i) {
        this.cfTmuProgCharSet2Sun = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Thu(int i) {
        this.cfTmuProgCharSet2Thu = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Tue(int i) {
        this.cfTmuProgCharSet2Tue = i;
        return this;
    }

    public HuGwP02 setCfTmuProgCharSet2Wed(int i) {
        this.cfTmuProgCharSet2Wed = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet1StartHour(int i) {
        this.crTmuProgCharSet1StartHour = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet1StartMin(int i) {
        this.crTmuProgCharSet1StartMin = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet1StopData(int i) {
        this.crTmuProgCharSet1StopData = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet1StopHour(int i) {
        this.crTmuProgCharSet1StopHour = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet1StopMin(int i) {
        this.crTmuProgCharSet1StopMin = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet2StartHour(int i) {
        this.crTmuProgCharSet2StartHour = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet2StartMin(int i) {
        this.crTmuProgCharSet2StartMin = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet2StopData(int i) {
        this.crTmuProgCharSet2StopData = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet2StopHour(int i) {
        this.crTmuProgCharSet2StopHour = i;
        return this;
    }

    public HuGwP02 setCrTmuProgCharSet2StopMin(int i) {
        this.crTmuProgCharSet2StopMin = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuGwP02(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_GW_P_02.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("crTmuProgCharSet1StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet1StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet1StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet1StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet1StopMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet1StopMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet1StopHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet1StopHour));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet1StopData=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet1StopData));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1StopOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1StopOpt));
        stringBuffer.append("(" + CfTmuProgCharSet1StopOpt.valueToString(this.cfTmuProgCharSet1StopOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1));
        stringBuffer.append("(" + CfTmuProgCharSet1.valueToString(this.cfTmuProgCharSet1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Sun));
        stringBuffer.append("(" + CfTmuProgCharSet1Sun.valueToString(this.cfTmuProgCharSet1Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Sat));
        stringBuffer.append("(" + CfTmuProgCharSet1Sat.valueToString(this.cfTmuProgCharSet1Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Fri));
        stringBuffer.append("(" + CfTmuProgCharSet1Fri.valueToString(this.cfTmuProgCharSet1Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Thu));
        stringBuffer.append("(" + CfTmuProgCharSet1Thu.valueToString(this.cfTmuProgCharSet1Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Wed));
        stringBuffer.append("(" + CfTmuProgCharSet1Wed.valueToString(this.cfTmuProgCharSet1Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Tue));
        stringBuffer.append("(" + CfTmuProgCharSet1Tue.valueToString(this.cfTmuProgCharSet1Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet1Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet1Mon));
        stringBuffer.append("(" + CfTmuProgCharSet1Mon.valueToString(this.cfTmuProgCharSet1Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet2StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet2StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet2StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet2StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet2StopMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet2StopMin));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet2StopHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet2StopHour));
        stringBuffer.append(", ");
        stringBuffer.append("crTmuProgCharSet2StopData=");
        stringBuffer.append("0x" + Integer.toHexString(this.crTmuProgCharSet2StopData));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2StopOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2StopOpt));
        stringBuffer.append("(" + CfTmuProgCharSet2StopOpt.valueToString(this.cfTmuProgCharSet2StopOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2));
        stringBuffer.append("(" + CfTmuProgCharSet2.valueToString(this.cfTmuProgCharSet2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Sun));
        stringBuffer.append("(" + CfTmuProgCharSet2Sun.valueToString(this.cfTmuProgCharSet2Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Sat));
        stringBuffer.append("(" + CfTmuProgCharSet2Sat.valueToString(this.cfTmuProgCharSet2Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Fri));
        stringBuffer.append("(" + CfTmuProgCharSet2Fri.valueToString(this.cfTmuProgCharSet2Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Thu));
        stringBuffer.append("(" + CfTmuProgCharSet2Thu.valueToString(this.cfTmuProgCharSet2Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Wed));
        stringBuffer.append("(" + CfTmuProgCharSet2Wed.valueToString(this.cfTmuProgCharSet2Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Tue));
        stringBuffer.append("(" + CfTmuProgCharSet2Tue.valueToString(this.cfTmuProgCharSet2Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuProgCharSet2Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuProgCharSet2Mon));
        stringBuffer.append("(" + CfTmuProgCharSet2Mon.valueToString(this.cfTmuProgCharSet2Mon) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuGwP02 huGwP02 = (HuGwP02) iVIMessage;
            if (huGwP02.crTmuProgCharSet1StartMin >= 0) {
                this.crTmuProgCharSet1StartMin = huGwP02.crTmuProgCharSet1StartMin;
            }
            if (huGwP02.crTmuProgCharSet1StartHour >= 0) {
                this.crTmuProgCharSet1StartHour = huGwP02.crTmuProgCharSet1StartHour;
            }
            if (huGwP02.crTmuProgCharSet1StopMin >= 0) {
                this.crTmuProgCharSet1StopMin = huGwP02.crTmuProgCharSet1StopMin;
            }
            if (huGwP02.crTmuProgCharSet1StopHour >= 0) {
                this.crTmuProgCharSet1StopHour = huGwP02.crTmuProgCharSet1StopHour;
            }
            if (huGwP02.crTmuProgCharSet1StopData >= 0) {
                this.crTmuProgCharSet1StopData = huGwP02.crTmuProgCharSet1StopData;
            }
            if (huGwP02.cfTmuProgCharSet1StopOpt >= 0) {
                this.cfTmuProgCharSet1StopOpt = huGwP02.cfTmuProgCharSet1StopOpt;
            }
            if (huGwP02.cfTmuProgCharSet1 >= 0) {
                this.cfTmuProgCharSet1 = huGwP02.cfTmuProgCharSet1;
            }
            if (huGwP02.cfTmuProgCharSet1Sun >= 0) {
                this.cfTmuProgCharSet1Sun = huGwP02.cfTmuProgCharSet1Sun;
            }
            if (huGwP02.cfTmuProgCharSet1Sat >= 0) {
                this.cfTmuProgCharSet1Sat = huGwP02.cfTmuProgCharSet1Sat;
            }
            if (huGwP02.cfTmuProgCharSet1Fri >= 0) {
                this.cfTmuProgCharSet1Fri = huGwP02.cfTmuProgCharSet1Fri;
            }
            if (huGwP02.cfTmuProgCharSet1Thu >= 0) {
                this.cfTmuProgCharSet1Thu = huGwP02.cfTmuProgCharSet1Thu;
            }
            if (huGwP02.cfTmuProgCharSet1Wed >= 0) {
                this.cfTmuProgCharSet1Wed = huGwP02.cfTmuProgCharSet1Wed;
            }
            if (huGwP02.cfTmuProgCharSet1Tue >= 0) {
                this.cfTmuProgCharSet1Tue = huGwP02.cfTmuProgCharSet1Tue;
            }
            if (huGwP02.cfTmuProgCharSet1Mon >= 0) {
                this.cfTmuProgCharSet1Mon = huGwP02.cfTmuProgCharSet1Mon;
            }
            if (huGwP02.crTmuProgCharSet2StartMin >= 0) {
                this.crTmuProgCharSet2StartMin = huGwP02.crTmuProgCharSet2StartMin;
            }
            if (huGwP02.crTmuProgCharSet2StartHour >= 0) {
                this.crTmuProgCharSet2StartHour = huGwP02.crTmuProgCharSet2StartHour;
            }
            if (huGwP02.crTmuProgCharSet2StopMin >= 0) {
                this.crTmuProgCharSet2StopMin = huGwP02.crTmuProgCharSet2StopMin;
            }
            if (huGwP02.crTmuProgCharSet2StopHour >= 0) {
                this.crTmuProgCharSet2StopHour = huGwP02.crTmuProgCharSet2StopHour;
            }
            if (huGwP02.crTmuProgCharSet2StopData >= 0) {
                this.crTmuProgCharSet2StopData = huGwP02.crTmuProgCharSet2StopData;
            }
            if (huGwP02.cfTmuProgCharSet2StopOpt >= 0) {
                this.cfTmuProgCharSet2StopOpt = huGwP02.cfTmuProgCharSet2StopOpt;
            }
            if (huGwP02.cfTmuProgCharSet2 >= 0) {
                this.cfTmuProgCharSet2 = huGwP02.cfTmuProgCharSet2;
            }
            if (huGwP02.cfTmuProgCharSet2Sun >= 0) {
                this.cfTmuProgCharSet2Sun = huGwP02.cfTmuProgCharSet2Sun;
            }
            if (huGwP02.cfTmuProgCharSet2Sat >= 0) {
                this.cfTmuProgCharSet2Sat = huGwP02.cfTmuProgCharSet2Sat;
            }
            if (huGwP02.cfTmuProgCharSet2Fri >= 0) {
                this.cfTmuProgCharSet2Fri = huGwP02.cfTmuProgCharSet2Fri;
            }
            if (huGwP02.cfTmuProgCharSet2Thu >= 0) {
                this.cfTmuProgCharSet2Thu = huGwP02.cfTmuProgCharSet2Thu;
            }
            if (huGwP02.cfTmuProgCharSet2Wed >= 0) {
                this.cfTmuProgCharSet2Wed = huGwP02.cfTmuProgCharSet2Wed;
            }
            if (huGwP02.cfTmuProgCharSet2Tue >= 0) {
                this.cfTmuProgCharSet2Tue = huGwP02.cfTmuProgCharSet2Tue;
            }
            if (huGwP02.cfTmuProgCharSet2Mon >= 0) {
                this.cfTmuProgCharSet2Mon = huGwP02.cfTmuProgCharSet2Mon;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.crTmuProgCharSet1StartMin);
        parcel.writeInt(this.crTmuProgCharSet1StartHour);
        parcel.writeInt(this.crTmuProgCharSet1StopMin);
        parcel.writeInt(this.crTmuProgCharSet1StopHour);
        parcel.writeInt(this.crTmuProgCharSet1StopData);
        parcel.writeInt(this.cfTmuProgCharSet1StopOpt);
        parcel.writeInt(this.cfTmuProgCharSet1);
        parcel.writeInt(this.cfTmuProgCharSet1Sun);
        parcel.writeInt(this.cfTmuProgCharSet1Sat);
        parcel.writeInt(this.cfTmuProgCharSet1Fri);
        parcel.writeInt(this.cfTmuProgCharSet1Thu);
        parcel.writeInt(this.cfTmuProgCharSet1Wed);
        parcel.writeInt(this.cfTmuProgCharSet1Tue);
        parcel.writeInt(this.cfTmuProgCharSet1Mon);
        parcel.writeInt(this.crTmuProgCharSet2StartMin);
        parcel.writeInt(this.crTmuProgCharSet2StartHour);
        parcel.writeInt(this.crTmuProgCharSet2StopMin);
        parcel.writeInt(this.crTmuProgCharSet2StopHour);
        parcel.writeInt(this.crTmuProgCharSet2StopData);
        parcel.writeInt(this.cfTmuProgCharSet2StopOpt);
        parcel.writeInt(this.cfTmuProgCharSet2);
        parcel.writeInt(this.cfTmuProgCharSet2Sun);
        parcel.writeInt(this.cfTmuProgCharSet2Sat);
        parcel.writeInt(this.cfTmuProgCharSet2Fri);
        parcel.writeInt(this.cfTmuProgCharSet2Thu);
        parcel.writeInt(this.cfTmuProgCharSet2Wed);
        parcel.writeInt(this.cfTmuProgCharSet2Tue);
        parcel.writeInt(this.cfTmuProgCharSet2Mon);
    }
}
