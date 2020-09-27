package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanGwEvP01 extends IVIMessage {
    public int cfVcuProgCharSet1 = -1;
    public int cfVcuProgCharSet1Fri = -1;
    public int cfVcuProgCharSet1Mon = -1;
    public int cfVcuProgCharSet1Sat = -1;
    public int cfVcuProgCharSet1Sun = -1;
    public int cfVcuProgCharSet1Thu = -1;
    public int cfVcuProgCharSet1Tue = -1;
    public int cfVcuProgCharSet1Wed = -1;
    public int cfVcuProgCharSet2 = -1;
    public int cfVcuProgCharSet2Fri = -1;
    public int cfVcuProgCharSet2Mon = -1;
    public int cfVcuProgCharSet2Sat = -1;
    public int cfVcuProgCharSet2Sun = -1;
    public int cfVcuProgCharSet2Thu = -1;
    public int cfVcuProgCharSet2Tue = -1;
    public int cfVcuProgCharSet2Wed = -1;
    public int crVcuProgCharSet1StartHour = -1;
    public int crVcuProgCharSet1StartMin = -1;
    public int crVcuProgCharSet1StopData = -1;
    public int crVcuProgCharSet1StopHour = -1;
    public int crVcuProgCharSet1StopMin = -1;
    public int crVcuProgCharSet1StopOpt = -1;
    public int crVcuProgCharSet2StartHour = -1;
    public int crVcuProgCharSet2StartMin = -1;
    public int crVcuProgCharSet2StopData = -1;
    public int crVcuProgCharSet2StopHour = -1;
    public int crVcuProgCharSet2StopMin = -1;
    public int crVcuProgCharSet2StopOpt = -1;

    public static final class CfVcuProgCharSet1 {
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

    public static final class CfVcuProgCharSet1Fri {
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

    public static final class CfVcuProgCharSet1Mon {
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

    public static final class CfVcuProgCharSet1Sat {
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

    public static final class CfVcuProgCharSet1Sun {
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

    public static final class CfVcuProgCharSet1Thu {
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

    public static final class CfVcuProgCharSet1Tue {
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

    public static final class CfVcuProgCharSet1Wed {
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

    public static final class CfVcuProgCharSet2 {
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

    public static final class CfVcuProgCharSet2Fri {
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

    public static final class CfVcuProgCharSet2Mon {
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

    public static final class CfVcuProgCharSet2Sat {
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

    public static final class CfVcuProgCharSet2Sun {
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

    public static final class CfVcuProgCharSet2Thu {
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

    public static final class CfVcuProgCharSet2Tue {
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

    public static final class CfVcuProgCharSet2Wed {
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

    public static final class CrVcuProgCharSet1StopOpt {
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

    public static final class CrVcuProgCharSet2StopOpt {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.crVcuProgCharSet1StartMin & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.crVcuProgCharSet1StartHour & 31) << 0)));
        bArr[1] = (byte) ((this.crVcuProgCharSet1StopMin & 7) << 5);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.crVcuProgCharSet1StopHour & 31) << 0)));
        bArr[2] = (byte) ((this.crVcuProgCharSet1StopData & 63) << 2);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.crVcuProgCharSet1StopOpt & 3) << 0)));
        bArr[3] = (byte) ((this.cfVcuProgCharSet1Mon & 1) << 7);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1Tue & 1) << 6)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1Wed & 1) << 5)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1Thu & 1) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1Fri & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1Sat & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1Sun & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuProgCharSet1 & 1) << 0)));
        bArr[4] = (byte) ((this.crVcuProgCharSet2StartMin & 7) << 5);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.crVcuProgCharSet2StartHour & 31) << 0)));
        bArr[5] = (byte) ((this.crVcuProgCharSet2StopMin & 7) << 5);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.crVcuProgCharSet2StopHour & 31) << 0)));
        bArr[6] = (byte) ((this.crVcuProgCharSet2StopData & 63) << 2);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.crVcuProgCharSet2StopOpt & 3) << 0)));
        bArr[7] = (byte) ((this.cfVcuProgCharSet2Mon & 1) << 7);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2Tue & 1) << 6)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2Wed & 1) << 5)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2Thu & 1) << 4)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2Fri & 1) << 3)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2Sat & 1) << 2)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2Sun & 1) << 1)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cfVcuProgCharSet2 & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_GW_EV_P_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.crVcuProgCharSet1StartMin = 0;
        this.crVcuProgCharSet1StartHour = 0;
        this.crVcuProgCharSet1StopMin = 0;
        this.crVcuProgCharSet1StopHour = 0;
        this.crVcuProgCharSet1StopData = 0;
        this.crVcuProgCharSet1StopOpt = 0;
        this.cfVcuProgCharSet1Mon = 0;
        this.cfVcuProgCharSet1Tue = 0;
        this.cfVcuProgCharSet1Wed = 0;
        this.cfVcuProgCharSet1Thu = 0;
        this.cfVcuProgCharSet1Fri = 0;
        this.cfVcuProgCharSet1Sat = 0;
        this.cfVcuProgCharSet1Sun = 0;
        this.cfVcuProgCharSet1 = 0;
        this.crVcuProgCharSet2StartMin = 0;
        this.crVcuProgCharSet2StartHour = 0;
        this.crVcuProgCharSet2StopMin = 0;
        this.crVcuProgCharSet2StopHour = 0;
        this.crVcuProgCharSet2StopData = 0;
        this.crVcuProgCharSet2StopOpt = 0;
        this.cfVcuProgCharSet2Mon = 0;
        this.cfVcuProgCharSet2Tue = 0;
        this.cfVcuProgCharSet2Wed = 0;
        this.cfVcuProgCharSet2Thu = 0;
        this.cfVcuProgCharSet2Fri = 0;
        this.cfVcuProgCharSet2Sat = 0;
        this.cfVcuProgCharSet2Sun = 0;
        this.cfVcuProgCharSet2 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanGwEvP01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.crVcuProgCharSet1StartMin = (bArr[0] >>> 5) & 7;
        this.crVcuProgCharSet1StartHour = (bArr[0] >>> 0) & 31;
        this.crVcuProgCharSet1StopMin = (bArr[1] >>> 5) & 7;
        this.crVcuProgCharSet1StopHour = (bArr[1] >>> 0) & 31;
        this.crVcuProgCharSet1StopData = (bArr[2] >>> 2) & 63;
        this.crVcuProgCharSet1StopOpt = (bArr[2] >>> 0) & 3;
        this.cfVcuProgCharSet1Mon = (bArr[3] >>> 7) & 1;
        this.cfVcuProgCharSet1Tue = (bArr[3] >>> 6) & 1;
        this.cfVcuProgCharSet1Wed = (bArr[3] >>> 5) & 1;
        this.cfVcuProgCharSet1Thu = (bArr[3] >>> 4) & 1;
        this.cfVcuProgCharSet1Fri = (bArr[3] >>> 3) & 1;
        this.cfVcuProgCharSet1Sat = (bArr[3] >>> 2) & 1;
        this.cfVcuProgCharSet1Sun = (bArr[3] >>> 1) & 1;
        this.cfVcuProgCharSet1 = (bArr[3] >>> 0) & 1;
        this.crVcuProgCharSet2StartMin = (bArr[4] >>> 5) & 7;
        this.crVcuProgCharSet2StartHour = (bArr[4] >>> 0) & 31;
        this.crVcuProgCharSet2StopMin = (bArr[5] >>> 5) & 7;
        this.crVcuProgCharSet2StopHour = (bArr[5] >>> 0) & 31;
        this.crVcuProgCharSet2StopData = (bArr[6] >>> 2) & 63;
        this.crVcuProgCharSet2StopOpt = (bArr[6] >>> 0) & 3;
        this.cfVcuProgCharSet2Mon = (bArr[7] >>> 7) & 1;
        this.cfVcuProgCharSet2Tue = (bArr[7] >>> 6) & 1;
        this.cfVcuProgCharSet2Wed = (bArr[7] >>> 5) & 1;
        this.cfVcuProgCharSet2Thu = (bArr[7] >>> 4) & 1;
        this.cfVcuProgCharSet2Fri = (bArr[7] >>> 3) & 1;
        this.cfVcuProgCharSet2Sat = (bArr[7] >>> 2) & 1;
        this.cfVcuProgCharSet2Sun = (bArr[7] >>> 1) & 1;
        this.cfVcuProgCharSet2 = (bArr[7] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.crVcuProgCharSet1StartMin = parcel.readInt();
        this.crVcuProgCharSet1StartHour = parcel.readInt();
        this.crVcuProgCharSet1StopMin = parcel.readInt();
        this.crVcuProgCharSet1StopHour = parcel.readInt();
        this.crVcuProgCharSet1StopData = parcel.readInt();
        this.crVcuProgCharSet1StopOpt = parcel.readInt();
        this.cfVcuProgCharSet1Mon = parcel.readInt();
        this.cfVcuProgCharSet1Tue = parcel.readInt();
        this.cfVcuProgCharSet1Wed = parcel.readInt();
        this.cfVcuProgCharSet1Thu = parcel.readInt();
        this.cfVcuProgCharSet1Fri = parcel.readInt();
        this.cfVcuProgCharSet1Sat = parcel.readInt();
        this.cfVcuProgCharSet1Sun = parcel.readInt();
        this.cfVcuProgCharSet1 = parcel.readInt();
        this.crVcuProgCharSet2StartMin = parcel.readInt();
        this.crVcuProgCharSet2StartHour = parcel.readInt();
        this.crVcuProgCharSet2StopMin = parcel.readInt();
        this.crVcuProgCharSet2StopHour = parcel.readInt();
        this.crVcuProgCharSet2StopData = parcel.readInt();
        this.crVcuProgCharSet2StopOpt = parcel.readInt();
        this.cfVcuProgCharSet2Mon = parcel.readInt();
        this.cfVcuProgCharSet2Tue = parcel.readInt();
        this.cfVcuProgCharSet2Wed = parcel.readInt();
        this.cfVcuProgCharSet2Thu = parcel.readInt();
        this.cfVcuProgCharSet2Fri = parcel.readInt();
        this.cfVcuProgCharSet2Sat = parcel.readInt();
        this.cfVcuProgCharSet2Sun = parcel.readInt();
        this.cfVcuProgCharSet2 = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanGwEvP01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_GW_EV_P_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("crVcuProgCharSet1StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet1StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet1StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet1StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet1StopMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet1StopMin));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet1StopHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet1StopHour));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet1StopData=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet1StopData));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet1StopOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet1StopOpt));
        stringBuffer.append("(" + CrVcuProgCharSet1StopOpt.valueToString(this.crVcuProgCharSet1StopOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Mon));
        stringBuffer.append("(" + CfVcuProgCharSet1Mon.valueToString(this.cfVcuProgCharSet1Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Tue));
        stringBuffer.append("(" + CfVcuProgCharSet1Tue.valueToString(this.cfVcuProgCharSet1Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Wed));
        stringBuffer.append("(" + CfVcuProgCharSet1Wed.valueToString(this.cfVcuProgCharSet1Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Thu));
        stringBuffer.append("(" + CfVcuProgCharSet1Thu.valueToString(this.cfVcuProgCharSet1Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Fri));
        stringBuffer.append("(" + CfVcuProgCharSet1Fri.valueToString(this.cfVcuProgCharSet1Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Sat));
        stringBuffer.append("(" + CfVcuProgCharSet1Sat.valueToString(this.cfVcuProgCharSet1Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1Sun));
        stringBuffer.append("(" + CfVcuProgCharSet1Sun.valueToString(this.cfVcuProgCharSet1Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet1));
        stringBuffer.append("(" + CfVcuProgCharSet1.valueToString(this.cfVcuProgCharSet1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet2StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet2StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet2StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet2StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet2StopMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet2StopMin));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet2StopHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet2StopHour));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet2StopData=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet2StopData));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuProgCharSet2StopOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuProgCharSet2StopOpt));
        stringBuffer.append("(" + CrVcuProgCharSet2StopOpt.valueToString(this.crVcuProgCharSet2StopOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Mon));
        stringBuffer.append("(" + CfVcuProgCharSet2Mon.valueToString(this.cfVcuProgCharSet2Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Tue));
        stringBuffer.append("(" + CfVcuProgCharSet2Tue.valueToString(this.cfVcuProgCharSet2Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Wed));
        stringBuffer.append("(" + CfVcuProgCharSet2Wed.valueToString(this.cfVcuProgCharSet2Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Thu));
        stringBuffer.append("(" + CfVcuProgCharSet2Thu.valueToString(this.cfVcuProgCharSet2Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Fri));
        stringBuffer.append("(" + CfVcuProgCharSet2Fri.valueToString(this.cfVcuProgCharSet2Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Sat));
        stringBuffer.append("(" + CfVcuProgCharSet2Sat.valueToString(this.cfVcuProgCharSet2Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2Sun));
        stringBuffer.append("(" + CfVcuProgCharSet2Sun.valueToString(this.cfVcuProgCharSet2Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuProgCharSet2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuProgCharSet2));
        stringBuffer.append("(" + CfVcuProgCharSet2.valueToString(this.cfVcuProgCharSet2) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanGwEvP01 canGwEvP01 = (CanGwEvP01) iVIMessage;
            if (canGwEvP01.crVcuProgCharSet1StartMin >= 0) {
                this.crVcuProgCharSet1StartMin = canGwEvP01.crVcuProgCharSet1StartMin;
            }
            if (canGwEvP01.crVcuProgCharSet1StartHour >= 0) {
                this.crVcuProgCharSet1StartHour = canGwEvP01.crVcuProgCharSet1StartHour;
            }
            if (canGwEvP01.crVcuProgCharSet1StopMin >= 0) {
                this.crVcuProgCharSet1StopMin = canGwEvP01.crVcuProgCharSet1StopMin;
            }
            if (canGwEvP01.crVcuProgCharSet1StopHour >= 0) {
                this.crVcuProgCharSet1StopHour = canGwEvP01.crVcuProgCharSet1StopHour;
            }
            if (canGwEvP01.crVcuProgCharSet1StopData >= 0) {
                this.crVcuProgCharSet1StopData = canGwEvP01.crVcuProgCharSet1StopData;
            }
            if (canGwEvP01.crVcuProgCharSet1StopOpt >= 0) {
                this.crVcuProgCharSet1StopOpt = canGwEvP01.crVcuProgCharSet1StopOpt;
            }
            if (canGwEvP01.cfVcuProgCharSet1Mon >= 0) {
                this.cfVcuProgCharSet1Mon = canGwEvP01.cfVcuProgCharSet1Mon;
            }
            if (canGwEvP01.cfVcuProgCharSet1Tue >= 0) {
                this.cfVcuProgCharSet1Tue = canGwEvP01.cfVcuProgCharSet1Tue;
            }
            if (canGwEvP01.cfVcuProgCharSet1Wed >= 0) {
                this.cfVcuProgCharSet1Wed = canGwEvP01.cfVcuProgCharSet1Wed;
            }
            if (canGwEvP01.cfVcuProgCharSet1Thu >= 0) {
                this.cfVcuProgCharSet1Thu = canGwEvP01.cfVcuProgCharSet1Thu;
            }
            if (canGwEvP01.cfVcuProgCharSet1Fri >= 0) {
                this.cfVcuProgCharSet1Fri = canGwEvP01.cfVcuProgCharSet1Fri;
            }
            if (canGwEvP01.cfVcuProgCharSet1Sat >= 0) {
                this.cfVcuProgCharSet1Sat = canGwEvP01.cfVcuProgCharSet1Sat;
            }
            if (canGwEvP01.cfVcuProgCharSet1Sun >= 0) {
                this.cfVcuProgCharSet1Sun = canGwEvP01.cfVcuProgCharSet1Sun;
            }
            if (canGwEvP01.cfVcuProgCharSet1 >= 0) {
                this.cfVcuProgCharSet1 = canGwEvP01.cfVcuProgCharSet1;
            }
            if (canGwEvP01.crVcuProgCharSet2StartMin >= 0) {
                this.crVcuProgCharSet2StartMin = canGwEvP01.crVcuProgCharSet2StartMin;
            }
            if (canGwEvP01.crVcuProgCharSet2StartHour >= 0) {
                this.crVcuProgCharSet2StartHour = canGwEvP01.crVcuProgCharSet2StartHour;
            }
            if (canGwEvP01.crVcuProgCharSet2StopMin >= 0) {
                this.crVcuProgCharSet2StopMin = canGwEvP01.crVcuProgCharSet2StopMin;
            }
            if (canGwEvP01.crVcuProgCharSet2StopHour >= 0) {
                this.crVcuProgCharSet2StopHour = canGwEvP01.crVcuProgCharSet2StopHour;
            }
            if (canGwEvP01.crVcuProgCharSet2StopData >= 0) {
                this.crVcuProgCharSet2StopData = canGwEvP01.crVcuProgCharSet2StopData;
            }
            if (canGwEvP01.crVcuProgCharSet2StopOpt >= 0) {
                this.crVcuProgCharSet2StopOpt = canGwEvP01.crVcuProgCharSet2StopOpt;
            }
            if (canGwEvP01.cfVcuProgCharSet2Mon >= 0) {
                this.cfVcuProgCharSet2Mon = canGwEvP01.cfVcuProgCharSet2Mon;
            }
            if (canGwEvP01.cfVcuProgCharSet2Tue >= 0) {
                this.cfVcuProgCharSet2Tue = canGwEvP01.cfVcuProgCharSet2Tue;
            }
            if (canGwEvP01.cfVcuProgCharSet2Wed >= 0) {
                this.cfVcuProgCharSet2Wed = canGwEvP01.cfVcuProgCharSet2Wed;
            }
            if (canGwEvP01.cfVcuProgCharSet2Thu >= 0) {
                this.cfVcuProgCharSet2Thu = canGwEvP01.cfVcuProgCharSet2Thu;
            }
            if (canGwEvP01.cfVcuProgCharSet2Fri >= 0) {
                this.cfVcuProgCharSet2Fri = canGwEvP01.cfVcuProgCharSet2Fri;
            }
            if (canGwEvP01.cfVcuProgCharSet2Sat >= 0) {
                this.cfVcuProgCharSet2Sat = canGwEvP01.cfVcuProgCharSet2Sat;
            }
            if (canGwEvP01.cfVcuProgCharSet2Sun >= 0) {
                this.cfVcuProgCharSet2Sun = canGwEvP01.cfVcuProgCharSet2Sun;
            }
            if (canGwEvP01.cfVcuProgCharSet2 >= 0) {
                this.cfVcuProgCharSet2 = canGwEvP01.cfVcuProgCharSet2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.crVcuProgCharSet1StartMin);
        parcel.writeInt(this.crVcuProgCharSet1StartHour);
        parcel.writeInt(this.crVcuProgCharSet1StopMin);
        parcel.writeInt(this.crVcuProgCharSet1StopHour);
        parcel.writeInt(this.crVcuProgCharSet1StopData);
        parcel.writeInt(this.crVcuProgCharSet1StopOpt);
        parcel.writeInt(this.cfVcuProgCharSet1Mon);
        parcel.writeInt(this.cfVcuProgCharSet1Tue);
        parcel.writeInt(this.cfVcuProgCharSet1Wed);
        parcel.writeInt(this.cfVcuProgCharSet1Thu);
        parcel.writeInt(this.cfVcuProgCharSet1Fri);
        parcel.writeInt(this.cfVcuProgCharSet1Sat);
        parcel.writeInt(this.cfVcuProgCharSet1Sun);
        parcel.writeInt(this.cfVcuProgCharSet1);
        parcel.writeInt(this.crVcuProgCharSet2StartMin);
        parcel.writeInt(this.crVcuProgCharSet2StartHour);
        parcel.writeInt(this.crVcuProgCharSet2StopMin);
        parcel.writeInt(this.crVcuProgCharSet2StopHour);
        parcel.writeInt(this.crVcuProgCharSet2StopData);
        parcel.writeInt(this.crVcuProgCharSet2StopOpt);
        parcel.writeInt(this.cfVcuProgCharSet2Mon);
        parcel.writeInt(this.cfVcuProgCharSet2Tue);
        parcel.writeInt(this.cfVcuProgCharSet2Wed);
        parcel.writeInt(this.cfVcuProgCharSet2Thu);
        parcel.writeInt(this.cfVcuProgCharSet2Fri);
        parcel.writeInt(this.cfVcuProgCharSet2Sat);
        parcel.writeInt(this.cfVcuProgCharSet2Sun);
        parcel.writeInt(this.cfVcuProgCharSet2);
    }
}
