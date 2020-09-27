package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuEvP00 extends IVIMessage {
    private static final String TAG = "HuEvP00";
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

    public static final class CfTmuProgCharSet1Fri {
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

    public static final class CfTmuProgCharSet1Mon {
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

    public static final class CfTmuProgCharSet1Sat {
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

    public static final class CfTmuProgCharSet1StopOpt {
        public static final int NONE = 3;
        public static final int POWER_BASED = 2;
        public static final int SOC_BASED = 1;
        public static final int TIME_BASED = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "TIME BASED";
                case 1:
                    return "SOC BASED";
                case 2:
                    return "POWER BASED";
                case 3:
                    return "NONE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfTmuProgCharSet1Sun {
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

    public static final class CfTmuProgCharSet1Thu {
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

    public static final class CfTmuProgCharSet1Tue {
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

    public static final class CfTmuProgCharSet1Wed {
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

    public static final class CfTmuProgCharSet2 {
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

    public static final class CfTmuProgCharSet2Fri {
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

    public static final class CfTmuProgCharSet2Mon {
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

    public static final class CfTmuProgCharSet2Sat {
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

    public static final class CfTmuProgCharSet2StopOpt {
        public static final int NONE = 3;
        public static final int POWER_BASED = 2;
        public static final int SOC_BASED = 1;
        public static final int TIME_BASED = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "TIME BASED";
                case 1:
                    return "SOC BASED";
                case 2:
                    return "POWER BASED";
                case 3:
                    return "NONE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfTmuProgCharSet2Sun {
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

    public static final class CfTmuProgCharSet2Thu {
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

    public static final class CfTmuProgCharSet2Tue {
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

    public static final class CfTmuProgCharSet2Wed {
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

    public HuEvP00 setCrTmuProgCharSet1StartMin(int value) {
        this.crTmuProgCharSet1StartMin = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet1StartHour(int value) {
        this.crTmuProgCharSet1StartHour = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet1StopMin(int value) {
        this.crTmuProgCharSet1StopMin = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet1StoptHour(int value) {
        this.crTmuProgCharSet1StopHour = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet1StopData(int value) {
        this.crTmuProgCharSet1StopData = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1StopOpt(int value) {
        this.cfTmuProgCharSet1StopOpt = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1(int value) {
        this.cfTmuProgCharSet1 = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Sun(int value) {
        this.cfTmuProgCharSet1Sun = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Sat(int value) {
        this.cfTmuProgCharSet1Sat = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Fri(int value) {
        this.cfTmuProgCharSet1Fri = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Thu(int value) {
        this.cfTmuProgCharSet1Thu = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Wed(int value) {
        this.cfTmuProgCharSet1Wed = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Tue(int value) {
        this.cfTmuProgCharSet1Tue = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet1Mon(int value) {
        this.cfTmuProgCharSet1Mon = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet2StartMin(int value) {
        this.crTmuProgCharSet2StartMin = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet2StartHour(int value) {
        this.crTmuProgCharSet2StartHour = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet2StopMin(int value) {
        this.crTmuProgCharSet2StopMin = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet2StopHour(int value) {
        this.crTmuProgCharSet2StopHour = value;
        return this;
    }

    public HuEvP00 setCrTmuProgCharSet2StopData(int value) {
        this.crTmuProgCharSet2StopData = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2StopOpt(int value) {
        this.cfTmuProgCharSet2StopOpt = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2(int value) {
        this.cfTmuProgCharSet2 = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Sun(int value) {
        this.cfTmuProgCharSet2Sun = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Sat(int value) {
        this.cfTmuProgCharSet2Sat = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Fri(int value) {
        this.cfTmuProgCharSet2Fri = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Thu(int value) {
        this.cfTmuProgCharSet2Thu = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Wed(int value) {
        this.cfTmuProgCharSet2Wed = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Tue(int value) {
        this.cfTmuProgCharSet2Tue = value;
        return this;
    }

    public HuEvP00 setCfTmuProgCharSet2Mon(int value) {
        this.cfTmuProgCharSet2Mon = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_EV_P_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.crTmuProgCharSet1StartMin = (b[0] >>> 5) & 7;
        this.crTmuProgCharSet1StartHour = (b[0] >>> 0) & 31;
        this.crTmuProgCharSet1StopMin = (b[1] >>> 5) & 7;
        this.crTmuProgCharSet1StopHour = (b[1] >>> 0) & 31;
        this.crTmuProgCharSet1StopData = (b[2] >>> 2) & 63;
        this.cfTmuProgCharSet1StopOpt = (b[2] >>> 0) & 3;
        this.cfTmuProgCharSet1 = (b[3] >>> 7) & 1;
        this.cfTmuProgCharSet1Sun = (b[3] >>> 6) & 1;
        this.cfTmuProgCharSet1Sat = (b[3] >>> 5) & 1;
        this.cfTmuProgCharSet1Fri = (b[3] >>> 4) & 1;
        this.cfTmuProgCharSet1Thu = (b[3] >>> 3) & 1;
        this.cfTmuProgCharSet1Wed = (b[3] >>> 2) & 1;
        this.cfTmuProgCharSet1Tue = (b[3] >>> 1) & 1;
        this.cfTmuProgCharSet1Mon = (b[3] >>> 0) & 1;
        this.crTmuProgCharSet2StartMin = (b[4] >>> 5) & 7;
        this.crTmuProgCharSet2StartHour = (b[4] >>> 0) & 31;
        this.crTmuProgCharSet2StopMin = (b[5] >>> 5) & 7;
        this.crTmuProgCharSet2StopHour = (b[5] >>> 0) & 31;
        this.crTmuProgCharSet2StopData = (b[6] >>> 2) & 63;
        this.cfTmuProgCharSet2StopOpt = (b[6] >>> 0) & 3;
        this.cfTmuProgCharSet2 = (b[7] >>> 7) & 1;
        this.cfTmuProgCharSet2Sun = (b[7] >>> 6) & 1;
        this.cfTmuProgCharSet2Sat = (b[7] >>> 5) & 1;
        this.cfTmuProgCharSet2Fri = (b[7] >>> 4) & 1;
        this.cfTmuProgCharSet2Thu = (b[7] >>> 3) & 1;
        this.cfTmuProgCharSet2Wed = (b[7] >>> 2) & 1;
        this.cfTmuProgCharSet2Tue = (b[7] >>> 1) & 1;
        this.cfTmuProgCharSet2Mon = (b[7] >>> 0) & 1;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.crTmuProgCharSet1StartMin & 7) << 5);
        r[0] = (byte) (r[0] | ((byte) ((this.crTmuProgCharSet1StartHour & 31) << 0)));
        r[1] = (byte) ((this.crTmuProgCharSet1StopMin & 7) << 5);
        r[1] = (byte) (r[1] | ((byte) ((this.crTmuProgCharSet1StopHour & 31) << 0)));
        r[2] = (byte) ((this.crTmuProgCharSet1StopData & 63) << 2);
        r[2] = (byte) (r[2] | ((byte) ((this.cfTmuProgCharSet1StopOpt & 3) << 0)));
        r[3] = (byte) ((this.cfTmuProgCharSet1 & 1) << 7);
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Sun & 1) << 6)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Sat & 1) << 5)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Fri & 1) << 4)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Thu & 1) << 3)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Wed & 1) << 2)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Tue & 1) << 1)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfTmuProgCharSet1Mon & 1) << 0)));
        r[4] = (byte) ((this.crTmuProgCharSet2StartMin & 7) << 5);
        r[4] = (byte) (r[4] | ((byte) ((this.crTmuProgCharSet2StartHour & 31) << 0)));
        r[5] = (byte) ((this.crTmuProgCharSet2StopMin & 7) << 5);
        r[5] = (byte) (r[5] | ((byte) ((this.crTmuProgCharSet2StopHour & 31) << 0)));
        r[6] = (byte) ((this.crTmuProgCharSet2StopData & 63) << 2);
        r[6] = (byte) (r[6] | ((byte) ((this.cfTmuProgCharSet2StopOpt & 3) << 0)));
        r[7] = (byte) ((this.cfTmuProgCharSet2 & 1) << 7);
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Sun & 1) << 6)));
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Sat & 1) << 5)));
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Fri & 1) << 4)));
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Thu & 1) << 3)));
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Wed & 1) << 2)));
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Tue & 1) << 1)));
        r[7] = (byte) (r[7] | ((byte) ((this.cfTmuProgCharSet2Mon & 1) << 0)));
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<HuEvP00(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.HU_EV_P_00.getID()));
        sbuf.append("): crTmuProgCharSet1StartMin=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet1StartMin));
        sbuf.append(", crTmuProgCharSet1StartHour=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet1StartHour));
        sbuf.append(", crTmuProgCharSet1StopMin=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet1StopMin));
        sbuf.append(", crTmuProgCharSet1StopHour=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet1StopHour));
        sbuf.append(", crTmuProgCharSet1StopData=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet1StopData));
        sbuf.append(", cfTmuProgCharSet1StopOpt=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1StopOpt));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1StopOpt.valueToString(this.cfTmuProgCharSet1StopOpt));
        sbuf.append("), cfTmuProgCharSet1=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1.valueToString(this.cfTmuProgCharSet1));
        sbuf.append("), cfTmuProgCharSet1Sun=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Sun));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Sun.valueToString(this.cfTmuProgCharSet1Sun));
        sbuf.append("), cfTmuProgCharSet1Sat=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Sat));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Sat.valueToString(this.cfTmuProgCharSet1Sat));
        sbuf.append("), cfTmuProgCharSet1Fri=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Fri));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Fri.valueToString(this.cfTmuProgCharSet1Fri));
        sbuf.append("), cfTmuProgCharSet1Thu=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Thu));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Thu.valueToString(this.cfTmuProgCharSet1Thu));
        sbuf.append("), cfTmuProgCharSet1Wed=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Wed));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Wed.valueToString(this.cfTmuProgCharSet1Wed));
        sbuf.append("), cfTmuProgCharSet1Tue=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Tue));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Tue.valueToString(this.cfTmuProgCharSet1Tue));
        sbuf.append("), cfTmuProgCharSet1Mon=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet1Mon));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet1Mon.valueToString(this.cfTmuProgCharSet1Mon));
        sbuf.append("), crTmuProgCharSet2StartMin=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet2StartMin));
        sbuf.append(", crTmuProgCharSet2StartHour=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet2StartHour));
        sbuf.append(", crTmuProgCharSet2StopMin=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet2StopMin));
        sbuf.append(", crTmuProgCharSet2StopHour=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet2StopHour));
        sbuf.append(", crTmuProgCharSet2StopData=0x");
        sbuf.append(Integer.toHexString(this.crTmuProgCharSet2StopData));
        sbuf.append(", cfTmuProgCharSet2StopOpt=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2StopOpt));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2StopOpt.valueToString(this.cfTmuProgCharSet2StopOpt));
        sbuf.append("), cfTmuProgCharSet2=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2.valueToString(this.cfTmuProgCharSet2));
        sbuf.append("), cfTmuProgCharSet2Sun=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Sun));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Sun.valueToString(this.cfTmuProgCharSet2Sun));
        sbuf.append("), cfTmuProgCharSet2Sat=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Sat));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Sat.valueToString(this.cfTmuProgCharSet2Sat));
        sbuf.append("), cfTmuProgCharSet2Fri=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Fri));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Fri.valueToString(this.cfTmuProgCharSet2Fri));
        sbuf.append("), cfTmuProgCharSet2Thu=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Thu));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Thu.valueToString(this.cfTmuProgCharSet2Thu));
        sbuf.append("), cfTmuProgCharSet2Wed=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Wed));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Wed.valueToString(this.cfTmuProgCharSet2Wed));
        sbuf.append("), cfTmuProgCharSet2Tue=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Tue));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Tue.valueToString(this.cfTmuProgCharSet2Tue));
        sbuf.append("), cfTmuProgCharSet2Mon=0x");
        sbuf.append(Integer.toHexString(this.cfTmuProgCharSet2Mon));
        sbuf.append("(");
        sbuf.append(CfTmuProgCharSet2Mon.valueToString(this.cfTmuProgCharSet2Mon));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.crTmuProgCharSet1StartMin);
        out.writeInt(this.crTmuProgCharSet1StartHour);
        out.writeInt(this.crTmuProgCharSet1StopMin);
        out.writeInt(this.crTmuProgCharSet1StopHour);
        out.writeInt(this.crTmuProgCharSet1StopData);
        out.writeInt(this.cfTmuProgCharSet1StopOpt);
        out.writeInt(this.cfTmuProgCharSet1);
        out.writeInt(this.cfTmuProgCharSet1Sun);
        out.writeInt(this.cfTmuProgCharSet1Sat);
        out.writeInt(this.cfTmuProgCharSet1Fri);
        out.writeInt(this.cfTmuProgCharSet1Thu);
        out.writeInt(this.cfTmuProgCharSet1Wed);
        out.writeInt(this.cfTmuProgCharSet1Tue);
        out.writeInt(this.cfTmuProgCharSet1Mon);
        out.writeInt(this.crTmuProgCharSet2StartMin);
        out.writeInt(this.crTmuProgCharSet2StartHour);
        out.writeInt(this.crTmuProgCharSet2StopMin);
        out.writeInt(this.crTmuProgCharSet2StopHour);
        out.writeInt(this.crTmuProgCharSet2StopData);
        out.writeInt(this.cfTmuProgCharSet2StopOpt);
        out.writeInt(this.cfTmuProgCharSet2);
        out.writeInt(this.cfTmuProgCharSet2Sun);
        out.writeInt(this.cfTmuProgCharSet2Sat);
        out.writeInt(this.cfTmuProgCharSet2Fri);
        out.writeInt(this.cfTmuProgCharSet2Thu);
        out.writeInt(this.cfTmuProgCharSet2Wed);
        out.writeInt(this.cfTmuProgCharSet2Tue);
        out.writeInt(this.cfTmuProgCharSet2Mon);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.crTmuProgCharSet1StartMin = in.readInt();
        this.crTmuProgCharSet1StartHour = in.readInt();
        this.crTmuProgCharSet1StopMin = in.readInt();
        this.crTmuProgCharSet1StopHour = in.readInt();
        this.crTmuProgCharSet1StopData = in.readInt();
        this.cfTmuProgCharSet1StopOpt = in.readInt();
        this.cfTmuProgCharSet1 = in.readInt();
        this.cfTmuProgCharSet1Sun = in.readInt();
        this.cfTmuProgCharSet1Sat = in.readInt();
        this.cfTmuProgCharSet1Fri = in.readInt();
        this.cfTmuProgCharSet1Thu = in.readInt();
        this.cfTmuProgCharSet1Wed = in.readInt();
        this.cfTmuProgCharSet1Tue = in.readInt();
        this.cfTmuProgCharSet1Mon = in.readInt();
        this.crTmuProgCharSet2StartMin = in.readInt();
        this.crTmuProgCharSet2StartHour = in.readInt();
        this.crTmuProgCharSet2StopMin = in.readInt();
        this.crTmuProgCharSet2StopHour = in.readInt();
        this.crTmuProgCharSet2StopData = in.readInt();
        this.cfTmuProgCharSet2StopOpt = in.readInt();
        this.cfTmuProgCharSet2 = in.readInt();
        this.cfTmuProgCharSet2Sun = in.readInt();
        this.cfTmuProgCharSet2Sat = in.readInt();
        this.cfTmuProgCharSet2Fri = in.readInt();
        this.cfTmuProgCharSet2Thu = in.readInt();
        this.cfTmuProgCharSet2Wed = in.readInt();
        this.cfTmuProgCharSet2Tue = in.readInt();
        this.cfTmuProgCharSet2Mon = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            HuEvP00 m = (HuEvP00) iviMessage;
            if (m.crTmuProgCharSet1StartMin >= 0) {
                this.crTmuProgCharSet1StartMin = m.crTmuProgCharSet1StartMin;
            }
            if (m.crTmuProgCharSet1StartHour >= 0) {
                this.crTmuProgCharSet1StartHour = m.crTmuProgCharSet1StartHour;
            }
            if (m.crTmuProgCharSet1StopMin >= 0) {
                this.crTmuProgCharSet1StopMin = m.crTmuProgCharSet1StopMin;
            }
            if (m.crTmuProgCharSet1StopHour >= 0) {
                this.crTmuProgCharSet1StopHour = m.crTmuProgCharSet1StopHour;
            }
            if (m.crTmuProgCharSet1StopData >= 0) {
                this.crTmuProgCharSet1StopData = m.crTmuProgCharSet1StopData;
            }
            if (m.cfTmuProgCharSet1StopOpt >= 0) {
                this.cfTmuProgCharSet1StopOpt = m.cfTmuProgCharSet1StopOpt;
            }
            if (m.cfTmuProgCharSet1 >= 0) {
                this.cfTmuProgCharSet1 = m.cfTmuProgCharSet1;
            }
            if (m.cfTmuProgCharSet1Sun >= 0) {
                this.cfTmuProgCharSet1Sun = m.cfTmuProgCharSet1Sun;
            }
            if (m.cfTmuProgCharSet1Sat >= 0) {
                this.cfTmuProgCharSet1Sat = m.cfTmuProgCharSet1Sat;
            }
            if (m.cfTmuProgCharSet1Fri >= 0) {
                this.cfTmuProgCharSet1Fri = m.cfTmuProgCharSet1Fri;
            }
            if (m.cfTmuProgCharSet1Thu >= 0) {
                this.cfTmuProgCharSet1Thu = m.cfTmuProgCharSet1Thu;
            }
            if (m.cfTmuProgCharSet1Wed >= 0) {
                this.cfTmuProgCharSet1Wed = m.cfTmuProgCharSet1Wed;
            }
            if (m.cfTmuProgCharSet1Tue >= 0) {
                this.cfTmuProgCharSet1Tue = m.cfTmuProgCharSet1Tue;
            }
            if (m.cfTmuProgCharSet1Mon >= 0) {
                this.cfTmuProgCharSet1Mon = m.cfTmuProgCharSet1Mon;
            }
            if (m.crTmuProgCharSet2StartMin >= 0) {
                this.crTmuProgCharSet2StartMin = m.crTmuProgCharSet2StartMin;
            }
            if (m.crTmuProgCharSet2StartHour >= 0) {
                this.crTmuProgCharSet2StartHour = m.crTmuProgCharSet2StartHour;
            }
            if (m.crTmuProgCharSet2StopMin >= 0) {
                this.crTmuProgCharSet2StopMin = m.crTmuProgCharSet2StopMin;
            }
            if (m.crTmuProgCharSet2StopHour >= 0) {
                this.crTmuProgCharSet2StopHour = m.crTmuProgCharSet2StopHour;
            }
            if (m.crTmuProgCharSet2StopData >= 0) {
                this.crTmuProgCharSet2StopData = m.crTmuProgCharSet2StopData;
            }
            if (m.cfTmuProgCharSet2StopOpt >= 0) {
                this.cfTmuProgCharSet2StopOpt = m.cfTmuProgCharSet2StopOpt;
            }
            if (m.cfTmuProgCharSet2 >= 0) {
                this.cfTmuProgCharSet2 = m.cfTmuProgCharSet2;
            }
            if (m.cfTmuProgCharSet2Sun >= 0) {
                this.cfTmuProgCharSet2Sun = m.cfTmuProgCharSet2Sun;
            }
            if (m.cfTmuProgCharSet2Sat >= 0) {
                this.cfTmuProgCharSet2Sat = m.cfTmuProgCharSet2Sat;
            }
            if (m.cfTmuProgCharSet2Fri >= 0) {
                this.cfTmuProgCharSet2Fri = m.cfTmuProgCharSet2Fri;
            }
            if (m.cfTmuProgCharSet2Thu >= 0) {
                this.cfTmuProgCharSet2Thu = m.cfTmuProgCharSet2Thu;
            }
            if (m.cfTmuProgCharSet2Wed >= 0) {
                this.cfTmuProgCharSet2Wed = m.cfTmuProgCharSet2Wed;
            }
            if (m.cfTmuProgCharSet2Tue >= 0) {
                this.cfTmuProgCharSet2Tue = m.cfTmuProgCharSet2Tue;
            }
            if (m.cfTmuProgCharSet2Mon >= 0) {
                this.cfTmuProgCharSet2Mon = m.cfTmuProgCharSet2Mon;
            }
        }
        return this;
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
}
