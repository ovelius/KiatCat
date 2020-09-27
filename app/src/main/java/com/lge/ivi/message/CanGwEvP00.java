package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanGwEvP00 extends IVIMessage {
    public int cfVcuDefrostCtr1 = -1;
    public int cfVcuDefrostCtr2 = -1;
    public int cfVcuPreConSet1 = -1;
    public int cfVcuPreConSet1Fri = -1;
    public int cfVcuPreConSet1Mon = -1;
    public int cfVcuPreConSet1Sat = -1;
    public int cfVcuPreConSet1Sun = -1;
    public int cfVcuPreConSet1Thu = -1;
    public int cfVcuPreConSet1Tue = -1;
    public int cfVcuPreConSet1Wed = -1;
    public int cfVcuPreConSet2 = -1;
    public int cfVcuPreConSet2Fri = -1;
    public int cfVcuPreConSet2Mon = -1;
    public int cfVcuPreConSet2Sat = -1;
    public int cfVcuPreConSet2Sun = -1;
    public int cfVcuPreConSet2Thu = -1;
    public int cfVcuPreConSet2Tue = -1;
    public int cfVcuPreConSet2Wed = -1;
    public int cfVcuTempMd1 = -1;
    public int cfVcuTempMd2 = -1;
    public int crVcuPreConSet1Hour = -1;
    public int crVcuPreConSet1Min = -1;
    public int crVcuPreConSet2Hour = -1;
    public int crVcuPreConSet2Min = -1;
    public int crVcuTempSet1 = -1;
    public int crVcuTempSet2 = -1;

    public static final class CfVcuDefrostCtr1 {
        public static final int ACTIVATE = 1;
        public static final int DEACTIVATE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATE";
                case 1:
                    return "ACTIVATE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfVcuDefrostCtr2 {
        public static final int ACTIVATE = 1;
        public static final int DEACTIVATE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATE";
                case 1:
                    return "ACTIVATE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfVcuPreConSet1 {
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

    public static final class CfVcuPreConSet1Fri {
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

    public static final class CfVcuPreConSet1Mon {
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

    public static final class CfVcuPreConSet1Sat {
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

    public static final class CfVcuPreConSet1Sun {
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

    public static final class CfVcuPreConSet1Thu {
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

    public static final class CfVcuPreConSet1Tue {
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

    public static final class CfVcuPreConSet1Wed {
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

    public static final class CfVcuPreConSet2 {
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

    public static final class CfVcuPreConSet2Fri {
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

    public static final class CfVcuPreConSet2Mon {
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

    public static final class CfVcuPreConSet2Sat {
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

    public static final class CfVcuPreConSet2Sun {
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

    public static final class CfVcuPreConSet2Thu {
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

    public static final class CfVcuPreConSet2Tue {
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

    public static final class CfVcuPreConSet2Wed {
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

    public static final class CfVcuTempMd1 {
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

    public static final class CfVcuTempMd2 {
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
        bArr[0] = (byte) ((this.cfVcuPreConSet1 & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Mon & 1) << 6)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Tue & 1) << 5)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Wed & 1) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Thu & 1) << 3)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Fri & 1) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Sat & 1) << 1)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfVcuPreConSet1Sun & 1) << 0)));
        bArr[1] = (byte) ((this.crVcuPreConSet1Hour & 31) << 3);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.crVcuPreConSet1Min & 7) << 0)));
        bArr[2] = (byte) ((this.cfVcuTempMd1 & 1) << 7);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.crVcuTempSet1 & 63) << 1)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.cfVcuDefrostCtr1 & 1) << 0)));
        bArr[3] = (byte) ((this.cfVcuPreConSet2 & 1) << 7);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Mon & 1) << 6)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Tue & 1) << 5)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Wed & 1) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Thu & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Fri & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Sat & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfVcuPreConSet2Sun & 1) << 0)));
        bArr[4] = (byte) ((this.crVcuPreConSet2Hour & 31) << 3);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.crVcuPreConSet2Min & 7) << 0)));
        bArr[5] = (byte) ((this.cfVcuTempMd2 & 1) << 7);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.crVcuTempSet2 & 63) << 1)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.cfVcuDefrostCtr2 & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_GW_EV_P_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfVcuPreConSet1 = 0;
        this.cfVcuPreConSet1Mon = 0;
        this.cfVcuPreConSet1Tue = 0;
        this.cfVcuPreConSet1Wed = 0;
        this.cfVcuPreConSet1Thu = 0;
        this.cfVcuPreConSet1Fri = 0;
        this.cfVcuPreConSet1Sat = 0;
        this.cfVcuPreConSet1Sun = 0;
        this.crVcuPreConSet1Hour = 0;
        this.crVcuPreConSet1Min = 0;
        this.cfVcuTempMd1 = 0;
        this.crVcuTempSet1 = 0;
        this.cfVcuDefrostCtr1 = 0;
        this.cfVcuPreConSet2 = 0;
        this.cfVcuPreConSet2Mon = 0;
        this.cfVcuPreConSet2Tue = 0;
        this.cfVcuPreConSet2Wed = 0;
        this.cfVcuPreConSet2Thu = 0;
        this.cfVcuPreConSet2Fri = 0;
        this.cfVcuPreConSet2Sat = 0;
        this.cfVcuPreConSet2Sun = 0;
        this.crVcuPreConSet2Hour = 0;
        this.crVcuPreConSet2Min = 0;
        this.cfVcuTempMd2 = 0;
        this.crVcuTempSet2 = 0;
        this.cfVcuDefrostCtr2 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanGwEvP00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfVcuPreConSet1 = (bArr[0] >>> 7) & 1;
        this.cfVcuPreConSet1Mon = (bArr[0] >>> 6) & 1;
        this.cfVcuPreConSet1Tue = (bArr[0] >>> 5) & 1;
        this.cfVcuPreConSet1Wed = (bArr[0] >>> 4) & 1;
        this.cfVcuPreConSet1Thu = (bArr[0] >>> 3) & 1;
        this.cfVcuPreConSet1Fri = (bArr[0] >>> 2) & 1;
        this.cfVcuPreConSet1Sat = (bArr[0] >>> 1) & 1;
        this.cfVcuPreConSet1Sun = (bArr[0] >>> 0) & 1;
        this.crVcuPreConSet1Hour = (bArr[1] >>> 3) & 31;
        this.crVcuPreConSet1Min = (bArr[1] >>> 0) & 7;
        this.cfVcuTempMd1 = (bArr[2] >>> 7) & 1;
        this.crVcuTempSet1 = (bArr[2] >>> 1) & 63;
        this.cfVcuDefrostCtr1 = (bArr[2] >>> 0) & 1;
        this.cfVcuPreConSet2 = (bArr[3] >>> 7) & 1;
        this.cfVcuPreConSet2Mon = (bArr[3] >>> 6) & 1;
        this.cfVcuPreConSet2Tue = (bArr[3] >>> 5) & 1;
        this.cfVcuPreConSet2Wed = (bArr[3] >>> 4) & 1;
        this.cfVcuPreConSet2Thu = (bArr[3] >>> 3) & 1;
        this.cfVcuPreConSet2Fri = (bArr[3] >>> 2) & 1;
        this.cfVcuPreConSet2Sat = (bArr[3] >>> 1) & 1;
        this.cfVcuPreConSet2Sun = (bArr[3] >>> 0) & 1;
        this.crVcuPreConSet2Hour = (bArr[4] >>> 3) & 31;
        this.crVcuPreConSet2Min = (bArr[4] >>> 0) & 7;
        this.cfVcuTempMd2 = (bArr[5] >>> 7) & 1;
        this.crVcuTempSet2 = (bArr[5] >>> 1) & 63;
        this.cfVcuDefrostCtr2 = (bArr[5] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfVcuPreConSet1 = parcel.readInt();
        this.cfVcuPreConSet1Mon = parcel.readInt();
        this.cfVcuPreConSet1Tue = parcel.readInt();
        this.cfVcuPreConSet1Wed = parcel.readInt();
        this.cfVcuPreConSet1Thu = parcel.readInt();
        this.cfVcuPreConSet1Fri = parcel.readInt();
        this.cfVcuPreConSet1Sat = parcel.readInt();
        this.cfVcuPreConSet1Sun = parcel.readInt();
        this.crVcuPreConSet1Hour = parcel.readInt();
        this.crVcuPreConSet1Min = parcel.readInt();
        this.cfVcuTempMd1 = parcel.readInt();
        this.crVcuTempSet1 = parcel.readInt();
        this.cfVcuDefrostCtr1 = parcel.readInt();
        this.cfVcuPreConSet2 = parcel.readInt();
        this.cfVcuPreConSet2Mon = parcel.readInt();
        this.cfVcuPreConSet2Tue = parcel.readInt();
        this.cfVcuPreConSet2Wed = parcel.readInt();
        this.cfVcuPreConSet2Thu = parcel.readInt();
        this.cfVcuPreConSet2Fri = parcel.readInt();
        this.cfVcuPreConSet2Sat = parcel.readInt();
        this.cfVcuPreConSet2Sun = parcel.readInt();
        this.crVcuPreConSet2Hour = parcel.readInt();
        this.crVcuPreConSet2Min = parcel.readInt();
        this.cfVcuTempMd2 = parcel.readInt();
        this.crVcuTempSet2 = parcel.readInt();
        this.cfVcuDefrostCtr2 = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanGwEvP00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_GW_EV_P_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfVcuPreConSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1));
        stringBuffer.append("(" + CfVcuPreConSet1.valueToString(this.cfVcuPreConSet1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Mon));
        stringBuffer.append("(" + CfVcuPreConSet1Mon.valueToString(this.cfVcuPreConSet1Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Tue));
        stringBuffer.append("(" + CfVcuPreConSet1Tue.valueToString(this.cfVcuPreConSet1Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Wed));
        stringBuffer.append("(" + CfVcuPreConSet1Wed.valueToString(this.cfVcuPreConSet1Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Thu));
        stringBuffer.append("(" + CfVcuPreConSet1Thu.valueToString(this.cfVcuPreConSet1Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Fri));
        stringBuffer.append("(" + CfVcuPreConSet1Fri.valueToString(this.cfVcuPreConSet1Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Sat));
        stringBuffer.append("(" + CfVcuPreConSet1Sat.valueToString(this.cfVcuPreConSet1Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet1Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet1Sun));
        stringBuffer.append("(" + CfVcuPreConSet1Sun.valueToString(this.cfVcuPreConSet1Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crVcuPreConSet1Hour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuPreConSet1Hour));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuPreConSet1Min=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuPreConSet1Min));
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuTempMd1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuTempMd1));
        stringBuffer.append("(" + CfVcuTempMd1.valueToString(this.cfVcuTempMd1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crVcuTempSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuTempSet1));
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuDefrostCtr1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuDefrostCtr1));
        stringBuffer.append("(" + CfVcuDefrostCtr1.valueToString(this.cfVcuDefrostCtr1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2));
        stringBuffer.append("(" + CfVcuPreConSet2.valueToString(this.cfVcuPreConSet2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Mon));
        stringBuffer.append("(" + CfVcuPreConSet2Mon.valueToString(this.cfVcuPreConSet2Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Tue));
        stringBuffer.append("(" + CfVcuPreConSet2Tue.valueToString(this.cfVcuPreConSet2Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Wed));
        stringBuffer.append("(" + CfVcuPreConSet2Wed.valueToString(this.cfVcuPreConSet2Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Thu));
        stringBuffer.append("(" + CfVcuPreConSet2Thu.valueToString(this.cfVcuPreConSet2Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Fri));
        stringBuffer.append("(" + CfVcuPreConSet2Fri.valueToString(this.cfVcuPreConSet2Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Sat));
        stringBuffer.append("(" + CfVcuPreConSet2Sat.valueToString(this.cfVcuPreConSet2Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuPreConSet2Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuPreConSet2Sun));
        stringBuffer.append("(" + CfVcuPreConSet2Sun.valueToString(this.cfVcuPreConSet2Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crVcuPreConSet2Hour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuPreConSet2Hour));
        stringBuffer.append(", ");
        stringBuffer.append("crVcuPreConSet2Min=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuPreConSet2Min));
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuTempMd2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuTempMd2));
        stringBuffer.append("(" + CfVcuTempMd2.valueToString(this.cfVcuTempMd2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crVcuTempSet2=");
        stringBuffer.append("0x" + Integer.toHexString(this.crVcuTempSet2));
        stringBuffer.append(", ");
        stringBuffer.append("cfVcuDefrostCtr2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfVcuDefrostCtr2));
        stringBuffer.append("(" + CfVcuDefrostCtr2.valueToString(this.cfVcuDefrostCtr2) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanGwEvP00 canGwEvP00 = (CanGwEvP00) iVIMessage;
            if (canGwEvP00.cfVcuPreConSet1 >= 0) {
                this.cfVcuPreConSet1 = canGwEvP00.cfVcuPreConSet1;
            }
            if (canGwEvP00.cfVcuPreConSet1Mon >= 0) {
                this.cfVcuPreConSet1Mon = canGwEvP00.cfVcuPreConSet1Mon;
            }
            if (canGwEvP00.cfVcuPreConSet1Tue >= 0) {
                this.cfVcuPreConSet1Tue = canGwEvP00.cfVcuPreConSet1Tue;
            }
            if (canGwEvP00.cfVcuPreConSet1Wed >= 0) {
                this.cfVcuPreConSet1Wed = canGwEvP00.cfVcuPreConSet1Wed;
            }
            if (canGwEvP00.cfVcuPreConSet1Thu >= 0) {
                this.cfVcuPreConSet1Thu = canGwEvP00.cfVcuPreConSet1Thu;
            }
            if (canGwEvP00.cfVcuPreConSet1Fri >= 0) {
                this.cfVcuPreConSet1Fri = canGwEvP00.cfVcuPreConSet1Fri;
            }
            if (canGwEvP00.cfVcuPreConSet1Sat >= 0) {
                this.cfVcuPreConSet1Sat = canGwEvP00.cfVcuPreConSet1Sat;
            }
            if (canGwEvP00.cfVcuPreConSet1Sun >= 0) {
                this.cfVcuPreConSet1Sun = canGwEvP00.cfVcuPreConSet1Sun;
            }
            if (canGwEvP00.crVcuPreConSet1Hour >= 0) {
                this.crVcuPreConSet1Hour = canGwEvP00.crVcuPreConSet1Hour;
            }
            if (canGwEvP00.crVcuPreConSet1Min >= 0) {
                this.crVcuPreConSet1Min = canGwEvP00.crVcuPreConSet1Min;
            }
            if (canGwEvP00.cfVcuTempMd1 >= 0) {
                this.cfVcuTempMd1 = canGwEvP00.cfVcuTempMd1;
            }
            if (canGwEvP00.crVcuTempSet1 >= 0) {
                this.crVcuTempSet1 = canGwEvP00.crVcuTempSet1;
            }
            if (canGwEvP00.cfVcuDefrostCtr1 >= 0) {
                this.cfVcuDefrostCtr1 = canGwEvP00.cfVcuDefrostCtr1;
            }
            if (canGwEvP00.cfVcuPreConSet2 >= 0) {
                this.cfVcuPreConSet2 = canGwEvP00.cfVcuPreConSet2;
            }
            if (canGwEvP00.cfVcuPreConSet2Mon >= 0) {
                this.cfVcuPreConSet2Mon = canGwEvP00.cfVcuPreConSet2Mon;
            }
            if (canGwEvP00.cfVcuPreConSet2Tue >= 0) {
                this.cfVcuPreConSet2Tue = canGwEvP00.cfVcuPreConSet2Tue;
            }
            if (canGwEvP00.cfVcuPreConSet2Wed >= 0) {
                this.cfVcuPreConSet2Wed = canGwEvP00.cfVcuPreConSet2Wed;
            }
            if (canGwEvP00.cfVcuPreConSet2Thu >= 0) {
                this.cfVcuPreConSet2Thu = canGwEvP00.cfVcuPreConSet2Thu;
            }
            if (canGwEvP00.cfVcuPreConSet2Fri >= 0) {
                this.cfVcuPreConSet2Fri = canGwEvP00.cfVcuPreConSet2Fri;
            }
            if (canGwEvP00.cfVcuPreConSet2Sat >= 0) {
                this.cfVcuPreConSet2Sat = canGwEvP00.cfVcuPreConSet2Sat;
            }
            if (canGwEvP00.cfVcuPreConSet2Sun >= 0) {
                this.cfVcuPreConSet2Sun = canGwEvP00.cfVcuPreConSet2Sun;
            }
            if (canGwEvP00.crVcuPreConSet2Hour >= 0) {
                this.crVcuPreConSet2Hour = canGwEvP00.crVcuPreConSet2Hour;
            }
            if (canGwEvP00.crVcuPreConSet2Min >= 0) {
                this.crVcuPreConSet2Min = canGwEvP00.crVcuPreConSet2Min;
            }
            if (canGwEvP00.cfVcuTempMd2 >= 0) {
                this.cfVcuTempMd2 = canGwEvP00.cfVcuTempMd2;
            }
            if (canGwEvP00.crVcuTempSet2 >= 0) {
                this.crVcuTempSet2 = canGwEvP00.crVcuTempSet2;
            }
            if (canGwEvP00.cfVcuDefrostCtr2 >= 0) {
                this.cfVcuDefrostCtr2 = canGwEvP00.cfVcuDefrostCtr2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfVcuPreConSet1);
        parcel.writeInt(this.cfVcuPreConSet1Mon);
        parcel.writeInt(this.cfVcuPreConSet1Tue);
        parcel.writeInt(this.cfVcuPreConSet1Wed);
        parcel.writeInt(this.cfVcuPreConSet1Thu);
        parcel.writeInt(this.cfVcuPreConSet1Fri);
        parcel.writeInt(this.cfVcuPreConSet1Sat);
        parcel.writeInt(this.cfVcuPreConSet1Sun);
        parcel.writeInt(this.crVcuPreConSet1Hour);
        parcel.writeInt(this.crVcuPreConSet1Min);
        parcel.writeInt(this.cfVcuTempMd1);
        parcel.writeInt(this.crVcuTempSet1);
        parcel.writeInt(this.cfVcuDefrostCtr1);
        parcel.writeInt(this.cfVcuPreConSet2);
        parcel.writeInt(this.cfVcuPreConSet2Mon);
        parcel.writeInt(this.cfVcuPreConSet2Tue);
        parcel.writeInt(this.cfVcuPreConSet2Wed);
        parcel.writeInt(this.cfVcuPreConSet2Thu);
        parcel.writeInt(this.cfVcuPreConSet2Fri);
        parcel.writeInt(this.cfVcuPreConSet2Sat);
        parcel.writeInt(this.cfVcuPreConSet2Sun);
        parcel.writeInt(this.crVcuPreConSet2Hour);
        parcel.writeInt(this.crVcuPreConSet2Min);
        parcel.writeInt(this.cfVcuTempMd2);
        parcel.writeInt(this.crVcuTempSet2);
        parcel.writeInt(this.cfVcuDefrostCtr2);
    }
}
