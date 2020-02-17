package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwEvP07 extends IVIMessage {
    private static final String TAG = "GwEvP07";
    public int cfEvDepartSet1DefrostCtr = -1;
    public int cfEvDepartSet1Enable = -1;
    public int cfEvDepartSet1Fri = -1;
    public int cfEvDepartSet1Mon = -1;
    public int cfEvDepartSet1PreCondSet = -1;
    public int cfEvDepartSet1Sat = -1;
    public int cfEvDepartSet1Sun = -1;
    public int cfEvDepartSet1TempUnit = -1;
    public int cfEvDepartSet1Thu = -1;
    public int cfEvDepartSet1Tue = -1;
    public int cfEvDepartSet1Wed = -1;
    public int cfEvDepartSet2DefrostCtr = -1;
    public int cfEvDepartSet2Enable = -1;
    public int cfEvDepartSet2Fri = -1;
    public int cfEvDepartSet2Mon = -1;
    public int cfEvDepartSet2PreCondSet = -1;
    public int cfEvDepartSet2Sat = -1;
    public int cfEvDepartSet2Sun = -1;
    public int cfEvDepartSet2TempUnit = -1;
    public int cfEvDepartSet2Thu = -1;
    public int cfEvDepartSet2Tue = -1;
    public int cfEvDepartSet2Wed = -1;
    public int crEvDepartSet1Hour = -1;
    public int crEvDepartSet1Min = -1;
    public int crEvDepartSet1TempSet = -1;
    public int crEvDepartSet2Hour = -1;
    public int crEvDepartSet2Min = -1;
    public int crEvDepartSet2TempSet = -1;

    public static final class CfEvDepartSet1DefrostCtr {
        public static final int ACTIVATE_DEFROST_MODE = 1;
        public static final int DEACTIVATE_DEFROST_MODE = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "DEACTIVATE_DEFROST_MODE";
                case 1:
                    return "ACTIVATE_DEFROST_MODE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Enable {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Fri {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Mon {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1PreCondSet {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Sat {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Sun {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1TempUnit {
        public static final int CENTIGRADE_MODE = 0;
        public static final int FAHRENHEIT_MODE = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "CENTIGRADE_MODE";
                case 1:
                    return "FAHRENHEIT_MODE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Thu {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Tue {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet1Wed {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2DefrostCtr {
        public static final int ACTIVATE_DEFROST_MODE = 1;
        public static final int DEACTIVATE_DEFROST_MODE = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "DEACTIVATE_DEFROST_MODE";
                case 1:
                    return "ACTIVATE_DEFROST_MODE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Enable {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Fri {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Mon {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2PreCondSet {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Sat {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Sun {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2TempUnit {
        public static final int CENTIGRADE_MODE = 0;
        public static final int FAHRENHEIT_MODE = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "CENTIGRADE_MODE";
                case 1:
                    return "FAHRENHEIT_MODE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Thu {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Tue {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfEvDepartSet2Wed {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public GwEvP07 setCrEvDepartSet1Min(int value) {
        this.crEvDepartSet1Min = value;
        return this;
    }

    public GwEvP07 setCrEvDepartSet1Hour(int value) {
        this.crEvDepartSet1Hour = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Enable(int value) {
        this.cfEvDepartSet1Enable = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Sun(int value) {
        this.cfEvDepartSet1Sun = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Sat(int value) {
        this.cfEvDepartSet1Sat = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Fri(int value) {
        this.cfEvDepartSet1Fri = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Thu(int value) {
        this.cfEvDepartSet1Thu = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Wed(int value) {
        this.cfEvDepartSet1Wed = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Tue(int value) {
        this.cfEvDepartSet1Tue = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1Mon(int value) {
        this.cfEvDepartSet1Mon = value;
        return this;
    }

    public GwEvP07 setCrEvDepartSet2Min(int value) {
        this.crEvDepartSet2Min = value;
        return this;
    }

    public GwEvP07 setCrEvDepartSet2Hour(int value) {
        this.crEvDepartSet2Hour = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Enable(int value) {
        this.cfEvDepartSet2Enable = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Sun(int value) {
        this.cfEvDepartSet2Sun = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Sat(int value) {
        this.cfEvDepartSet2Sat = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Fri(int value) {
        this.cfEvDepartSet2Fri = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Thu(int value) {
        this.cfEvDepartSet2Thu = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Wed(int value) {
        this.cfEvDepartSet2Wed = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Tue(int value) {
        this.cfEvDepartSet2Tue = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2Mon(int value) {
        this.cfEvDepartSet2Mon = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1TempUnit(int value) {
        this.cfEvDepartSet1TempUnit = value;
        return this;
    }

    public GwEvP07 setCrEvDepartSet1TempSet(int value) {
        this.crEvDepartSet1TempSet = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1PreCondSet(int value) {
        this.cfEvDepartSet1PreCondSet = value;
        return this;
    }

    public GwEvP07 setCrEvDepartSet2TempSet(int value) {
        this.crEvDepartSet2TempSet = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2PreCondSet(int value) {
        this.cfEvDepartSet2PreCondSet = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet1DefrostCtr(int value) {
        this.cfEvDepartSet1DefrostCtr = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2DefrostCtr(int value) {
        this.cfEvDepartSet2DefrostCtr = value;
        return this;
    }

    public GwEvP07 setCfEvDepartSet2TempUnit(int value) {
        this.cfEvDepartSet2TempUnit = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.GW_EV_P_07.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.crEvDepartSet1Min = (b[0] >>> 5) & 7;
        this.crEvDepartSet1Hour = (b[0] >>> 0) & 31;
        this.cfEvDepartSet1Enable = (b[1] >>> 7) & 1;
        this.cfEvDepartSet1Sun = (b[1] >>> 6) & 1;
        this.cfEvDepartSet1Sat = (b[1] >>> 5) & 1;
        this.cfEvDepartSet1Fri = (b[1] >>> 4) & 1;
        this.cfEvDepartSet1Thu = (b[1] >>> 3) & 1;
        this.cfEvDepartSet1Wed = (b[1] >>> 2) & 1;
        this.cfEvDepartSet1Tue = (b[1] >>> 1) & 1;
        this.cfEvDepartSet1Mon = (b[1] >>> 0) & 1;
        this.crEvDepartSet2Min = (b[2] >>> 5) & 7;
        this.crEvDepartSet2Hour = (b[2] >>> 0) & 31;
        this.cfEvDepartSet2Enable = (b[3] >>> 7) & 1;
        this.cfEvDepartSet2Sun = (b[3] >>> 6) & 1;
        this.cfEvDepartSet2Sat = (b[3] >>> 5) & 1;
        this.cfEvDepartSet2Fri = (b[3] >>> 4) & 1;
        this.cfEvDepartSet2Thu = (b[3] >>> 3) & 1;
        this.cfEvDepartSet2Wed = (b[3] >>> 2) & 1;
        this.cfEvDepartSet2Tue = (b[3] >>> 1) & 1;
        this.cfEvDepartSet2Mon = (b[3] >>> 0) & 1;
        this.cfEvDepartSet1TempUnit = (b[4] >>> 7) & 1;
        this.crEvDepartSet1TempSet = (b[4] >>> 1) & 63;
        this.cfEvDepartSet1PreCondSet = (b[4] >>> 0) & 1;
        this.crEvDepartSet2TempSet = (b[5] >>> 2) & 63;
        this.cfEvDepartSet2PreCondSet = (b[5] >>> 1) & 1;
        this.cfEvDepartSet1DefrostCtr = (b[5] >>> 0) & 1;
        this.cfEvDepartSet2DefrostCtr = (b[6] >>> 1) & 1;
        this.cfEvDepartSet2TempUnit = (b[6] >>> 0) & 1;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.crEvDepartSet1Min & 7) << 5);
        r[0] = (byte) (r[0] | ((byte) ((this.crEvDepartSet1Hour & 31) << 0)));
        r[1] = (byte) ((this.cfEvDepartSet1Enable & 1) << 7);
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Sun & 1) << 6)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Sat & 1) << 5)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Fri & 1) << 4)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Thu & 1) << 3)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Wed & 1) << 2)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Tue & 1) << 1)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfEvDepartSet1Mon & 1) << 0)));
        r[2] = (byte) ((this.crEvDepartSet2Min & 7) << 5);
        r[2] = (byte) (r[2] | ((byte) ((this.crEvDepartSet2Hour & 31) << 0)));
        r[3] = (byte) ((this.cfEvDepartSet2Enable & 1) << 7);
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Sun & 1) << 6)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Sat & 1) << 5)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Fri & 1) << 4)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Thu & 1) << 3)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Wed & 1) << 2)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Tue & 1) << 1)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfEvDepartSet2Mon & 1) << 0)));
        r[4] = (byte) ((this.cfEvDepartSet1TempUnit & 1) << 7);
        r[4] = (byte) (r[4] | ((byte) ((this.crEvDepartSet1TempSet & 63) << 1)));
        r[4] = (byte) (r[4] | ((byte) ((this.cfEvDepartSet1PreCondSet & 1) << 0)));
        r[5] = (byte) ((this.crEvDepartSet2TempSet & 63) << 2);
        r[5] = (byte) (r[5] | ((byte) ((this.cfEvDepartSet2PreCondSet & 1) << 1)));
        r[5] = (byte) (r[5] | ((byte) ((this.cfEvDepartSet1DefrostCtr & 1) << 0)));
        r[6] = (byte) ((this.cfEvDepartSet2DefrostCtr & 1) << 1);
        r[6] = (byte) (r[6] | ((byte) ((this.cfEvDepartSet2TempUnit & 1) << 0)));
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<GwEvP07(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.GW_EV_P_07.getID()));
        sbuf.append("): crEvDepartSet1Min=0x");
        sbuf.append(Integer.toHexString(this.crEvDepartSet1Min));
        sbuf.append(", crEvDepartSet1Hour=0x");
        sbuf.append(Integer.toHexString(this.crEvDepartSet1Hour));
        sbuf.append(", cfEvDepartSet1Enable=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Enable));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Enable.valueToString(this.cfEvDepartSet1Enable));
        sbuf.append("), cfEvDepartSet1Sun=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Sun));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Sun.valueToString(this.cfEvDepartSet1Sun));
        sbuf.append("), cfEvDepartSet1Sat=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Sun));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Sun.valueToString(this.cfEvDepartSet1Sun));
        sbuf.append("), cfEvDepartSet1Fri=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Fri));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Fri.valueToString(this.cfEvDepartSet1Fri));
        sbuf.append("), cfEvDepartSet1Thu=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Thu));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Thu.valueToString(this.cfEvDepartSet1Thu));
        sbuf.append("), cfEvDepartSet1Wed=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Wed));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Wed.valueToString(this.cfEvDepartSet1Wed));
        sbuf.append("), cfEvDepartSet1Tue=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Tue));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Tue.valueToString(this.cfEvDepartSet1Tue));
        sbuf.append("), cfEvDepartSet1Mon=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1Mon));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1Mon.valueToString(this.cfEvDepartSet1Mon));
        sbuf.append("), crEvDepartSet2Min=0x");
        sbuf.append(Integer.toHexString(this.crEvDepartSet2Min));
        sbuf.append(", crEvDepartSet2Hour=0x");
        sbuf.append(Integer.toHexString(this.crEvDepartSet2Hour));
        sbuf.append(", cfEvDepartSet2Enable=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Enable));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Enable.valueToString(this.cfEvDepartSet2Enable));
        sbuf.append("), cfEvDepartSet2Sun=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Sun));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Sun.valueToString(this.cfEvDepartSet2Sun));
        sbuf.append("), cfEvDepartSet2Sat=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Sat));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Sat.valueToString(this.cfEvDepartSet2Sat));
        sbuf.append("), cfEvDepartSet2Fri=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Fri));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Fri.valueToString(this.cfEvDepartSet2Fri));
        sbuf.append("), cfEvDepartSet2Thu=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Thu));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Thu.valueToString(this.cfEvDepartSet2Thu));
        sbuf.append("), cfEvDepartSet2Wed=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Wed));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Wed.valueToString(this.cfEvDepartSet2Wed));
        sbuf.append("), cfEvDepartSet2Tue=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Tue));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Tue.valueToString(this.cfEvDepartSet2Tue));
        sbuf.append("), cfEvDepartSet2Mon=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2Mon));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2Mon.valueToString(this.cfEvDepartSet2Mon));
        sbuf.append("), cfEvDepartSet1TempUnit=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1TempUnit));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1TempUnit.valueToString(this.cfEvDepartSet1TempUnit));
        sbuf.append("), crEvDepartSet1TempSet=0x");
        sbuf.append(Integer.toHexString(this.crEvDepartSet1TempSet));
        sbuf.append(", cfEvDepartSet1PreCondS=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1PreCondSet));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1PreCondSet.valueToString(this.cfEvDepartSet1PreCondSet));
        sbuf.append("), crEvDepartSet2TempSet=0x");
        sbuf.append(Integer.toHexString(this.crEvDepartSet2TempSet));
        sbuf.append(", cfEvDepartSet2PreCondS=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2PreCondSet));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2PreCondSet.valueToString(this.cfEvDepartSet2PreCondSet));
        sbuf.append("), cfEvDepartSet1DefrostCt=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet1DefrostCtr));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet1DefrostCtr.valueToString(this.cfEvDepartSet1DefrostCtr));
        sbuf.append("), cfEvDepartSet2DefrostCt=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2DefrostCtr));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2DefrostCtr.valueToString(this.cfEvDepartSet2DefrostCtr));
        sbuf.append("), cfEvDepartSet2TempUnit=0x");
        sbuf.append(Integer.toHexString(this.cfEvDepartSet2TempUnit));
        sbuf.append("(");
        sbuf.append(CfEvDepartSet2TempUnit.valueToString(this.cfEvDepartSet2TempUnit));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.crEvDepartSet1Min);
        out.writeInt(this.crEvDepartSet1Hour);
        out.writeInt(this.cfEvDepartSet1Enable);
        out.writeInt(this.cfEvDepartSet1Sun);
        out.writeInt(this.cfEvDepartSet1Sat);
        out.writeInt(this.cfEvDepartSet1Fri);
        out.writeInt(this.cfEvDepartSet1Thu);
        out.writeInt(this.cfEvDepartSet1Wed);
        out.writeInt(this.cfEvDepartSet1Tue);
        out.writeInt(this.cfEvDepartSet1Mon);
        out.writeInt(this.crEvDepartSet2Min);
        out.writeInt(this.crEvDepartSet2Hour);
        out.writeInt(this.cfEvDepartSet2Enable);
        out.writeInt(this.cfEvDepartSet2Sun);
        out.writeInt(this.cfEvDepartSet2Sat);
        out.writeInt(this.cfEvDepartSet2Fri);
        out.writeInt(this.cfEvDepartSet2Thu);
        out.writeInt(this.cfEvDepartSet2Wed);
        out.writeInt(this.cfEvDepartSet2Tue);
        out.writeInt(this.cfEvDepartSet2Mon);
        out.writeInt(this.cfEvDepartSet1TempUnit);
        out.writeInt(this.crEvDepartSet1TempSet);
        out.writeInt(this.cfEvDepartSet1PreCondSet);
        out.writeInt(this.crEvDepartSet2TempSet);
        out.writeInt(this.cfEvDepartSet2PreCondSet);
        out.writeInt(this.cfEvDepartSet1DefrostCtr);
        out.writeInt(this.cfEvDepartSet2DefrostCtr);
        out.writeInt(this.cfEvDepartSet2TempUnit);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.crEvDepartSet1Min = in.readInt();
        this.crEvDepartSet1Hour = in.readInt();
        this.cfEvDepartSet1Enable = in.readInt();
        this.cfEvDepartSet1Sun = in.readInt();
        this.cfEvDepartSet1Sat = in.readInt();
        this.cfEvDepartSet1Fri = in.readInt();
        this.cfEvDepartSet1Thu = in.readInt();
        this.cfEvDepartSet1Wed = in.readInt();
        this.cfEvDepartSet1Tue = in.readInt();
        this.cfEvDepartSet1Mon = in.readInt();
        this.crEvDepartSet2Min = in.readInt();
        this.crEvDepartSet2Hour = in.readInt();
        this.cfEvDepartSet2Enable = in.readInt();
        this.cfEvDepartSet2Sun = in.readInt();
        this.cfEvDepartSet2Sat = in.readInt();
        this.cfEvDepartSet2Fri = in.readInt();
        this.cfEvDepartSet2Thu = in.readInt();
        this.cfEvDepartSet2Wed = in.readInt();
        this.cfEvDepartSet2Tue = in.readInt();
        this.cfEvDepartSet2Mon = in.readInt();
        this.cfEvDepartSet1TempUnit = in.readInt();
        this.crEvDepartSet1TempSet = in.readInt();
        this.cfEvDepartSet1PreCondSet = in.readInt();
        this.crEvDepartSet2TempSet = in.readInt();
        this.cfEvDepartSet2PreCondSet = in.readInt();
        this.cfEvDepartSet1DefrostCtr = in.readInt();
        this.cfEvDepartSet2DefrostCtr = in.readInt();
        this.cfEvDepartSet2TempUnit = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            GwEvP07 m = (GwEvP07) iviMessage;
            if (m.crEvDepartSet1Min >= 0) {
                this.crEvDepartSet1Min = m.crEvDepartSet1Min;
            }
            if (m.crEvDepartSet1Hour >= 0) {
                this.crEvDepartSet1Hour = m.crEvDepartSet1Hour;
            }
            if (m.cfEvDepartSet1Enable >= 0) {
                this.cfEvDepartSet1Enable = m.cfEvDepartSet1Enable;
            }
            if (m.cfEvDepartSet1Sun >= 0) {
                this.cfEvDepartSet1Sun = m.cfEvDepartSet1Sun;
            }
            if (m.cfEvDepartSet1Sat >= 0) {
                this.cfEvDepartSet1Sat = m.cfEvDepartSet1Sat;
            }
            if (m.cfEvDepartSet1Fri >= 0) {
                this.cfEvDepartSet1Fri = m.cfEvDepartSet1Fri;
            }
            if (m.cfEvDepartSet1Thu >= 0) {
                this.cfEvDepartSet1Thu = m.cfEvDepartSet1Thu;
            }
            if (m.cfEvDepartSet1Wed >= 0) {
                this.cfEvDepartSet1Wed = m.cfEvDepartSet1Wed;
            }
            if (m.cfEvDepartSet1Tue >= 0) {
                this.cfEvDepartSet1Tue = m.cfEvDepartSet1Tue;
            }
            if (m.cfEvDepartSet1Mon >= 0) {
                this.cfEvDepartSet1Mon = m.cfEvDepartSet1Mon;
            }
            if (m.crEvDepartSet2Min >= 0) {
                this.crEvDepartSet2Min = m.crEvDepartSet2Min;
            }
            if (m.crEvDepartSet2Hour >= 0) {
                this.crEvDepartSet2Hour = m.crEvDepartSet2Hour;
            }
            if (m.cfEvDepartSet2Enable >= 0) {
                this.cfEvDepartSet2Enable = m.cfEvDepartSet2Enable;
            }
            if (m.cfEvDepartSet2Sun >= 0) {
                this.cfEvDepartSet2Sun = m.cfEvDepartSet2Sun;
            }
            if (m.cfEvDepartSet2Sat >= 0) {
                this.cfEvDepartSet2Sat = m.cfEvDepartSet2Sat;
            }
            if (m.cfEvDepartSet2Fri >= 0) {
                this.cfEvDepartSet2Fri = m.cfEvDepartSet2Fri;
            }
            if (m.cfEvDepartSet2Thu >= 0) {
                this.cfEvDepartSet2Thu = m.cfEvDepartSet2Thu;
            }
            if (m.cfEvDepartSet2Wed >= 0) {
                this.cfEvDepartSet2Wed = m.cfEvDepartSet2Wed;
            }
            if (m.cfEvDepartSet2Tue >= 0) {
                this.cfEvDepartSet2Tue = m.cfEvDepartSet2Tue;
            }
            if (m.cfEvDepartSet2Mon >= 0) {
                this.cfEvDepartSet2Mon = m.cfEvDepartSet2Mon;
            }
            if (m.cfEvDepartSet1TempUnit >= 0) {
                this.cfEvDepartSet1TempUnit = m.cfEvDepartSet1TempUnit;
            }
            if (m.crEvDepartSet1TempSet >= 0) {
                this.crEvDepartSet1TempSet = m.crEvDepartSet1TempSet;
            }
            if (m.cfEvDepartSet1PreCondSet >= 0) {
                this.cfEvDepartSet1PreCondSet = m.cfEvDepartSet1PreCondSet;
            }
            if (m.crEvDepartSet2TempSet >= 0) {
                this.crEvDepartSet2TempSet = m.crEvDepartSet2TempSet;
            }
            if (m.cfEvDepartSet2PreCondSet >= 0) {
                this.cfEvDepartSet2PreCondSet = m.cfEvDepartSet2PreCondSet;
            }
            if (m.cfEvDepartSet1DefrostCtr >= 0) {
                this.cfEvDepartSet1DefrostCtr = m.cfEvDepartSet1DefrostCtr;
            }
            if (m.cfEvDepartSet2DefrostCtr >= 0) {
                this.cfEvDepartSet2DefrostCtr = m.cfEvDepartSet2DefrostCtr;
            }
            if (m.cfEvDepartSet2TempUnit >= 0) {
                this.cfEvDepartSet2TempUnit = m.cfEvDepartSet2TempUnit;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.crEvDepartSet1Min = 0;
        this.crEvDepartSet1Hour = 0;
        this.cfEvDepartSet1Enable = 0;
        this.cfEvDepartSet1Sun = 0;
        this.cfEvDepartSet1Sat = 0;
        this.cfEvDepartSet1Fri = 0;
        this.cfEvDepartSet1Thu = 0;
        this.cfEvDepartSet1Wed = 0;
        this.cfEvDepartSet1Tue = 0;
        this.cfEvDepartSet1Mon = 0;
        this.crEvDepartSet2Min = 0;
        this.crEvDepartSet2Hour = 0;
        this.cfEvDepartSet2Enable = 0;
        this.cfEvDepartSet2Sun = 0;
        this.cfEvDepartSet2Sat = 0;
        this.cfEvDepartSet2Fri = 0;
        this.cfEvDepartSet2Thu = 0;
        this.cfEvDepartSet2Wed = 0;
        this.cfEvDepartSet2Tue = 0;
        this.cfEvDepartSet2Mon = 0;
        this.cfEvDepartSet1TempUnit = 0;
        this.crEvDepartSet1TempSet = 0;
        this.cfEvDepartSet1PreCondSet = 0;
        this.crEvDepartSet2TempSet = 0;
        this.cfEvDepartSet2PreCondSet = 0;
        this.cfEvDepartSet1DefrostCtr = 0;
        this.cfEvDepartSet2DefrostCtr = 0;
        this.cfEvDepartSet2TempUnit = 0;
    }
}
