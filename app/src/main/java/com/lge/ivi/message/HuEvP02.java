package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuEvP02 extends IVIMessage {
    private static final String TAG = "HuEvP02";
    public int cfHuDepartSet1DefrostCtr = -1;
    public int cfHuDepartSet1Enable = -1;
    public int cfHuDepartSet1Fri = -1;
    public int cfHuDepartSet1Mon = -1;
    public int cfHuDepartSet1PreCondSet = -1;
    public int cfHuDepartSet1Sat = -1;
    public int cfHuDepartSet1Sun = -1;
    public int cfHuDepartSet1TempUnit = -1;
    public int cfHuDepartSet1Thu = -1;
    public int cfHuDepartSet1Tue = -1;
    public int cfHuDepartSet1Wed = -1;
    public int cfHuDepartSet2DefrostCtr = -1;
    public int cfHuDepartSet2Enable = -1;
    public int cfHuDepartSet2Fri = -1;
    public int cfHuDepartSet2Mon = -1;
    public int cfHuDepartSet2PreCondSet = -1;
    public int cfHuDepartSet2Sat = -1;
    public int cfHuDepartSet2Sun = -1;
    public int cfHuDepartSet2TempUnit = -1;
    public int cfHuDepartSet2Thu = -1;
    public int cfHuDepartSet2Tue = -1;
    public int cfHuDepartSet2Wed = -1;
    public int crHuDepartSet1Hour = -1;
    public int crHuDepartSet1Min = -1;
    public int crHuDepartSet1TempSet = -1;
    public int crHuDepartSet2Hour = -1;
    public int crHuDepartSet2Min = -1;
    public int crHuDepartSet2TempSet = -1;

    public static final class CfHuDepartSet1DefrostCtr {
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

    public static final class CfHuDepartSet1Enable {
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

    public static final class CfHuDepartSet1Fri {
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

    public static final class CfHuDepartSet1Mon {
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

    public static final class CfHuDepartSet1PreCondSet {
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

    public static final class CfHuDepartSet1Sat {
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

    public static final class CfHuDepartSet1Sun {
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

    public static final class CfHuDepartSet1TempUnit {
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

    public static final class CfHuDepartSet1Thu {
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

    public static final class CfHuDepartSet1Tue {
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

    public static final class CfHuDepartSet1Wed {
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

    public static final class CfHuDepartSet2DefrostCtr {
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

    public static final class CfHuDepartSet2Enable {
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

    public static final class CfHuDepartSet2Fri {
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

    public static final class CfHuDepartSet2Mon {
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

    public static final class CfHuDepartSet2PreCondSet {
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

    public static final class CfHuDepartSet2Sat {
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

    public static final class CfHuDepartSet2Sun {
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

    public static final class CfHuDepartSet2TempUnit {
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

    public static final class CfHuDepartSet2Thu {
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

    public static final class CfHuDepartSet2Tue {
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

    public static final class CfHuDepartSet2Wed {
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

    public HuEvP02 setCrHuDepartSet1Min(int value) {
        this.crHuDepartSet1Min = value;
        return this;
    }

    public HuEvP02 setCrHuDepartSet1Hour(int value) {
        this.crHuDepartSet1Hour = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Enable(int value) {
        this.cfHuDepartSet1Enable = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Sun(int value) {
        this.cfHuDepartSet1Sun = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Sat(int value) {
        this.cfHuDepartSet1Sat = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Fri(int value) {
        this.cfHuDepartSet1Fri = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Thu(int value) {
        this.cfHuDepartSet1Thu = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Wed(int value) {
        this.cfHuDepartSet1Wed = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Tue(int value) {
        this.cfHuDepartSet1Tue = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1Mon(int value) {
        this.cfHuDepartSet1Mon = value;
        return this;
    }

    public HuEvP02 setCrHuDepartSet2Min(int value) {
        this.crHuDepartSet2Min = value;
        return this;
    }

    public HuEvP02 setCrHuDepartSet2Hour(int value) {
        this.crHuDepartSet2Hour = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Enable(int value) {
        this.cfHuDepartSet2Enable = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Sun(int value) {
        this.cfHuDepartSet2Sun = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Sat(int value) {
        this.cfHuDepartSet2Sat = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Fri(int value) {
        this.cfHuDepartSet2Fri = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Thu(int value) {
        this.cfHuDepartSet2Thu = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Wed(int value) {
        this.cfHuDepartSet2Wed = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Tue(int value) {
        this.cfHuDepartSet2Tue = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2Mon(int value) {
        this.cfHuDepartSet2Mon = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1TempUnit(int value) {
        this.cfHuDepartSet1TempUnit = value;
        return this;
    }

    public HuEvP02 setCrHuDepartSet1TempSet(int value) {
        this.crHuDepartSet1TempSet = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1PreCondSet(int value) {
        this.cfHuDepartSet1PreCondSet = value;
        return this;
    }

    public HuEvP02 setCrHuDepartSet2TempSet(int value) {
        this.crHuDepartSet2TempSet = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2PreCondSet(int value) {
        this.cfHuDepartSet2PreCondSet = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet1DefrostCtr(int value) {
        this.cfHuDepartSet1DefrostCtr = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2DefrostCtr(int value) {
        this.cfHuDepartSet2DefrostCtr = value;
        return this;
    }

    public HuEvP02 setCfHuDepartSet2TempUnit(int value) {
        this.cfHuDepartSet2TempUnit = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_EV_P_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.crHuDepartSet1Min = (b[0] >>> 5) & 7;
        this.crHuDepartSet1Hour = (b[0] >>> 0) & 31;
        this.cfHuDepartSet1Enable = (b[1] >>> 7) & 1;
        this.cfHuDepartSet1Sun = (b[1] >>> 6) & 1;
        this.cfHuDepartSet1Sat = (b[1] >>> 5) & 1;
        this.cfHuDepartSet1Fri = (b[1] >>> 4) & 1;
        this.cfHuDepartSet1Thu = (b[1] >>> 3) & 1;
        this.cfHuDepartSet1Wed = (b[1] >>> 2) & 1;
        this.cfHuDepartSet1Tue = (b[1] >>> 1) & 1;
        this.cfHuDepartSet1Mon = (b[1] >>> 0) & 1;
        this.crHuDepartSet2Min = (b[2] >>> 5) & 7;
        this.crHuDepartSet2Hour = (b[2] >>> 0) & 31;
        this.cfHuDepartSet2Enable = (b[3] >>> 7) & 1;
        this.cfHuDepartSet2Sun = (b[3] >>> 6) & 1;
        this.cfHuDepartSet2Sat = (b[3] >>> 5) & 1;
        this.cfHuDepartSet2Fri = (b[3] >>> 4) & 1;
        this.cfHuDepartSet2Thu = (b[3] >>> 3) & 1;
        this.cfHuDepartSet2Wed = (b[3] >>> 2) & 1;
        this.cfHuDepartSet2Tue = (b[3] >>> 1) & 1;
        this.cfHuDepartSet2Mon = (b[3] >>> 0) & 1;
        this.cfHuDepartSet1TempUnit = (b[4] >>> 7) & 1;
        this.crHuDepartSet1TempSet = (b[4] >>> 1) & 63;
        this.cfHuDepartSet1PreCondSet = (b[4] >>> 0) & 1;
        this.crHuDepartSet2TempSet = (b[5] >>> 2) & 63;
        this.cfHuDepartSet2PreCondSet = (b[5] >>> 1) & 1;
        this.cfHuDepartSet1DefrostCtr = (b[5] >>> 0) & 1;
        this.cfHuDepartSet2DefrostCtr = (b[6] >>> 1) & 1;
        this.cfHuDepartSet2TempUnit = (b[6] >>> 0) & 1;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.crHuDepartSet1Min & 7) << 5);
        r[0] = (byte) (r[0] | ((byte) ((this.crHuDepartSet1Hour & 31) << 0)));
        r[1] = (byte) ((this.cfHuDepartSet1Enable & 1) << 7);
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Sun & 1) << 6)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Sat & 1) << 5)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Fri & 1) << 4)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Thu & 1) << 3)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Wed & 1) << 2)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Tue & 1) << 1)));
        r[1] = (byte) (r[1] | ((byte) ((this.cfHuDepartSet1Mon & 1) << 0)));
        r[2] = (byte) ((this.crHuDepartSet2Min & 7) << 5);
        r[2] = (byte) (r[2] | ((byte) ((this.crHuDepartSet2Hour & 31) << 0)));
        r[3] = (byte) ((this.cfHuDepartSet2Enable & 1) << 7);
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Sun & 1) << 6)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Sat & 1) << 5)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Fri & 1) << 4)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Thu & 1) << 3)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Wed & 1) << 2)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Tue & 1) << 1)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfHuDepartSet2Mon & 1) << 0)));
        r[4] = (byte) ((this.cfHuDepartSet1TempUnit & 1) << 7);
        r[4] = (byte) (r[4] | ((byte) ((this.crHuDepartSet1TempSet & 63) << 1)));
        r[4] = (byte) (r[4] | ((byte) ((this.cfHuDepartSet1PreCondSet & 1) << 0)));
        r[5] = (byte) ((this.crHuDepartSet2TempSet & 63) << 2);
        r[5] = (byte) (r[5] | ((byte) ((this.cfHuDepartSet2PreCondSet & 1) << 1)));
        r[5] = (byte) (r[5] | ((byte) ((this.cfHuDepartSet1DefrostCtr & 1) << 0)));
        r[6] = (byte) ((this.cfHuDepartSet2DefrostCtr & 1) << 1);
        r[6] = (byte) (r[6] | ((byte) ((this.cfHuDepartSet2TempUnit & 1) << 0)));
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<HuEvP02(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.HU_EV_P_02.getID()));
        sbuf.append("): crHuDepartSet1Min=0x");
        sbuf.append(Integer.toHexString(this.crHuDepartSet1Min));
        sbuf.append(", crHuDepartSet1Hour=0x");
        sbuf.append(Integer.toHexString(this.crHuDepartSet1Hour));
        sbuf.append(", cfHuDepartSet1Enable=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Enable));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Enable.valueToString(this.cfHuDepartSet1Enable));
        sbuf.append("), cfHuDepartSet1Sun=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Sun));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Sun.valueToString(this.cfHuDepartSet1Sun));
        sbuf.append("), cfHuDepartSet1Sat=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Sat));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Sat.valueToString(this.cfHuDepartSet1Sat));
        sbuf.append("), cfHuDepartSet1Fri=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Fri));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Fri.valueToString(this.cfHuDepartSet1Fri));
        sbuf.append("), cfHuDepartSet1Thu=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Thu));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Thu.valueToString(this.cfHuDepartSet1Thu));
        sbuf.append("), cfHuDepartSet1Wed=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Wed));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Wed.valueToString(this.cfHuDepartSet1Wed));
        sbuf.append("), cfHuDepartSet1Tue=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Tue));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Tue.valueToString(this.cfHuDepartSet1Tue));
        sbuf.append("), cfHuDepartSet1Mon=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1Mon));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1Mon.valueToString(this.cfHuDepartSet1Mon));
        sbuf.append("), crHuDepartSet2Min=0x");
        sbuf.append(Integer.toHexString(this.crHuDepartSet2Min));
        sbuf.append(", crHuDepartSet2Hour=0x");
        sbuf.append(Integer.toHexString(this.crHuDepartSet2Hour));
        sbuf.append(", cfHuDepartSet2Enable=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Enable));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Enable.valueToString(this.cfHuDepartSet2Enable));
        sbuf.append("), cfHuDepartSet2Sun=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Sun));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Sun.valueToString(this.cfHuDepartSet2Sun));
        sbuf.append("), cfHuDepartSet2Sat=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Sat));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Sat.valueToString(this.cfHuDepartSet2Sat));
        sbuf.append("), cfHuDepartSet2Fri=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Fri));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Fri.valueToString(this.cfHuDepartSet2Fri));
        sbuf.append("), cfHuDepartSet2Thu=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Thu));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Thu.valueToString(this.cfHuDepartSet2Thu));
        sbuf.append("), cfHuDepartSet2Wed=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Wed));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Wed.valueToString(this.cfHuDepartSet2Wed));
        sbuf.append("), cfHuDepartSet2Tue=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Tue));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Tue.valueToString(this.cfHuDepartSet2Tue));
        sbuf.append("), cfHuDepartSet2Mon=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2Mon));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2Mon.valueToString(this.cfHuDepartSet2Mon));
        sbuf.append("), cfHuDepartSet1TempUnit=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1TempUnit));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1TempUnit.valueToString(this.cfHuDepartSet1TempUnit));
        sbuf.append("), crHuDepartSet1TempSet=0x");
        sbuf.append(Integer.toHexString(this.crHuDepartSet1TempSet));
        sbuf.append(", cfHuDepartSet1PreCondSet=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1PreCondSet));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1PreCondSet.valueToString(this.cfHuDepartSet1PreCondSet));
        sbuf.append("), crHuDepartSet2TempSet=0x");
        sbuf.append(Integer.toHexString(this.crHuDepartSet2TempSet));
        sbuf.append(", cfHuDepartSet2PreCondSet=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2PreCondSet));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2PreCondSet.valueToString(this.cfHuDepartSet2PreCondSet));
        sbuf.append("), cfHuDepartSet1DefrostCtr=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet1DefrostCtr));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet1DefrostCtr.valueToString(this.cfHuDepartSet1DefrostCtr));
        sbuf.append("), cfHuDepartSet2DefrostCtr=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2DefrostCtr));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2DefrostCtr.valueToString(this.cfHuDepartSet2DefrostCtr));
        sbuf.append("), cfHuDepartSet2TempUnit=0x");
        sbuf.append(Integer.toHexString(this.cfHuDepartSet2TempUnit));
        sbuf.append("(");
        sbuf.append(CfHuDepartSet2TempUnit.valueToString(this.cfHuDepartSet2TempUnit));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.crHuDepartSet1Min);
        out.writeInt(this.crHuDepartSet1Hour);
        out.writeInt(this.cfHuDepartSet1Enable);
        out.writeInt(this.cfHuDepartSet1Sun);
        out.writeInt(this.cfHuDepartSet1Sat);
        out.writeInt(this.cfHuDepartSet1Fri);
        out.writeInt(this.cfHuDepartSet1Thu);
        out.writeInt(this.cfHuDepartSet1Wed);
        out.writeInt(this.cfHuDepartSet1Tue);
        out.writeInt(this.cfHuDepartSet1Mon);
        out.writeInt(this.crHuDepartSet2Min);
        out.writeInt(this.crHuDepartSet2Hour);
        out.writeInt(this.cfHuDepartSet2Enable);
        out.writeInt(this.cfHuDepartSet2Sun);
        out.writeInt(this.cfHuDepartSet2Sat);
        out.writeInt(this.cfHuDepartSet2Fri);
        out.writeInt(this.cfHuDepartSet2Thu);
        out.writeInt(this.cfHuDepartSet2Wed);
        out.writeInt(this.cfHuDepartSet2Tue);
        out.writeInt(this.cfHuDepartSet2Mon);
        out.writeInt(this.cfHuDepartSet1TempUnit);
        out.writeInt(this.crHuDepartSet1TempSet);
        out.writeInt(this.cfHuDepartSet1PreCondSet);
        out.writeInt(this.crHuDepartSet2TempSet);
        out.writeInt(this.cfHuDepartSet2PreCondSet);
        out.writeInt(this.cfHuDepartSet1DefrostCtr);
        out.writeInt(this.cfHuDepartSet2DefrostCtr);
        out.writeInt(this.cfHuDepartSet2TempUnit);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.crHuDepartSet1Min = in.readInt();
        this.crHuDepartSet1Hour = in.readInt();
        this.cfHuDepartSet1Enable = in.readInt();
        this.cfHuDepartSet1Sun = in.readInt();
        this.cfHuDepartSet1Sat = in.readInt();
        this.cfHuDepartSet1Fri = in.readInt();
        this.cfHuDepartSet1Thu = in.readInt();
        this.cfHuDepartSet1Wed = in.readInt();
        this.cfHuDepartSet1Tue = in.readInt();
        this.cfHuDepartSet1Mon = in.readInt();
        this.crHuDepartSet2Min = in.readInt();
        this.crHuDepartSet2Hour = in.readInt();
        this.cfHuDepartSet2Enable = in.readInt();
        this.cfHuDepartSet2Sun = in.readInt();
        this.cfHuDepartSet2Sat = in.readInt();
        this.cfHuDepartSet2Fri = in.readInt();
        this.cfHuDepartSet2Thu = in.readInt();
        this.cfHuDepartSet2Wed = in.readInt();
        this.cfHuDepartSet2Tue = in.readInt();
        this.cfHuDepartSet2Mon = in.readInt();
        this.cfHuDepartSet1TempUnit = in.readInt();
        this.crHuDepartSet1TempSet = in.readInt();
        this.cfHuDepartSet1PreCondSet = in.readInt();
        this.crHuDepartSet2TempSet = in.readInt();
        this.cfHuDepartSet2PreCondSet = in.readInt();
        this.cfHuDepartSet1DefrostCtr = in.readInt();
        this.cfHuDepartSet2DefrostCtr = in.readInt();
        this.cfHuDepartSet2TempUnit = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            HuEvP02 m = (HuEvP02) iviMessage;
            if (m.crHuDepartSet1Min >= 0) {
                this.crHuDepartSet1Min = m.crHuDepartSet1Min;
            }
            if (m.crHuDepartSet1Hour >= 0) {
                this.crHuDepartSet1Hour = m.crHuDepartSet1Hour;
            }
            if (m.cfHuDepartSet1Enable >= 0) {
                this.cfHuDepartSet1Enable = m.cfHuDepartSet1Enable;
            }
            if (m.cfHuDepartSet1Sun >= 0) {
                this.cfHuDepartSet1Sun = m.cfHuDepartSet1Sun;
            }
            if (m.cfHuDepartSet1Sat >= 0) {
                this.cfHuDepartSet1Sat = m.cfHuDepartSet1Sat;
            }
            if (m.cfHuDepartSet1Fri >= 0) {
                this.cfHuDepartSet1Fri = m.cfHuDepartSet1Fri;
            }
            if (m.cfHuDepartSet1Thu >= 0) {
                this.cfHuDepartSet1Thu = m.cfHuDepartSet1Thu;
            }
            if (m.cfHuDepartSet1Wed >= 0) {
                this.cfHuDepartSet1Wed = m.cfHuDepartSet1Wed;
            }
            if (m.cfHuDepartSet1Tue >= 0) {
                this.cfHuDepartSet1Tue = m.cfHuDepartSet1Tue;
            }
            if (m.cfHuDepartSet1Mon >= 0) {
                this.cfHuDepartSet1Mon = m.cfHuDepartSet1Mon;
            }
            if (m.crHuDepartSet2Min >= 0) {
                this.crHuDepartSet2Min = m.crHuDepartSet2Min;
            }
            if (m.crHuDepartSet2Hour >= 0) {
                this.crHuDepartSet2Hour = m.crHuDepartSet2Hour;
            }
            if (m.cfHuDepartSet2Enable >= 0) {
                this.cfHuDepartSet2Enable = m.cfHuDepartSet2Enable;
            }
            if (m.cfHuDepartSet2Sun >= 0) {
                this.cfHuDepartSet2Sun = m.cfHuDepartSet2Sun;
            }
            if (m.cfHuDepartSet2Sat >= 0) {
                this.cfHuDepartSet2Sat = m.cfHuDepartSet2Sat;
            }
            if (m.cfHuDepartSet2Fri >= 0) {
                this.cfHuDepartSet2Fri = m.cfHuDepartSet2Fri;
            }
            if (m.cfHuDepartSet2Thu >= 0) {
                this.cfHuDepartSet2Thu = m.cfHuDepartSet2Thu;
            }
            if (m.cfHuDepartSet2Wed >= 0) {
                this.cfHuDepartSet2Wed = m.cfHuDepartSet2Wed;
            }
            if (m.cfHuDepartSet2Tue >= 0) {
                this.cfHuDepartSet2Tue = m.cfHuDepartSet2Tue;
            }
            if (m.cfHuDepartSet2Mon >= 0) {
                this.cfHuDepartSet2Mon = m.cfHuDepartSet2Mon;
            }
            if (m.cfHuDepartSet1TempUnit >= 0) {
                this.cfHuDepartSet1TempUnit = m.cfHuDepartSet1TempUnit;
            }
            if (m.crHuDepartSet1TempSet >= 0) {
                this.crHuDepartSet1TempSet = m.crHuDepartSet1TempSet;
            }
            if (m.cfHuDepartSet1PreCondSet >= 0) {
                this.cfHuDepartSet1PreCondSet = m.cfHuDepartSet1PreCondSet;
            }
            if (m.crHuDepartSet2TempSet >= 0) {
                this.crHuDepartSet2TempSet = m.crHuDepartSet2TempSet;
            }
            if (m.cfHuDepartSet2PreCondSet >= 0) {
                this.cfHuDepartSet2PreCondSet = m.cfHuDepartSet2PreCondSet;
            }
            if (m.cfHuDepartSet1DefrostCtr >= 0) {
                this.cfHuDepartSet1DefrostCtr = m.cfHuDepartSet1DefrostCtr;
            }
            if (m.cfHuDepartSet2DefrostCtr >= 0) {
                this.cfHuDepartSet2DefrostCtr = m.cfHuDepartSet2DefrostCtr;
            }
            if (m.cfHuDepartSet2TempUnit >= 0) {
                this.cfHuDepartSet2TempUnit = m.cfHuDepartSet2TempUnit;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.crHuDepartSet1Min = 0;
        this.crHuDepartSet1Hour = 0;
        this.cfHuDepartSet1Enable = 0;
        this.cfHuDepartSet1Sun = 0;
        this.cfHuDepartSet1Sat = 0;
        this.cfHuDepartSet1Fri = 0;
        this.cfHuDepartSet1Thu = 0;
        this.cfHuDepartSet1Wed = 0;
        this.cfHuDepartSet1Tue = 0;
        this.cfHuDepartSet1Mon = 0;
        this.crHuDepartSet2Min = 0;
        this.crHuDepartSet2Hour = 0;
        this.cfHuDepartSet2Enable = 0;
        this.cfHuDepartSet2Sun = 0;
        this.cfHuDepartSet2Sat = 0;
        this.cfHuDepartSet2Fri = 0;
        this.cfHuDepartSet2Thu = 0;
        this.cfHuDepartSet2Wed = 0;
        this.cfHuDepartSet2Tue = 0;
        this.cfHuDepartSet2Mon = 0;
        this.cfHuDepartSet1TempUnit = 0;
        this.crHuDepartSet1TempSet = 0;
        this.cfHuDepartSet1PreCondSet = 0;
        this.crHuDepartSet2TempSet = 0;
        this.cfHuDepartSet2PreCondSet = 0;
        this.cfHuDepartSet1DefrostCtr = 0;
        this.cfHuDepartSet2DefrostCtr = 0;
        this.cfHuDepartSet2TempUnit = 0;
    }
}
