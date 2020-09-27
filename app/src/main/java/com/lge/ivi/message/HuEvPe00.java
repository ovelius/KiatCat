package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class HuEvPe00 extends IVIMessage {
    private static final String TAG = "HuEvPe00";
    public int cEvClimateScnOnOff = -1;
    public int cEvEcoClimateLimit = -1;
    public int cEvEcoRegenrationLevel = -1;
    public int cEvMaxSpeed = -1;
    public int cEvNormalClimateLimit = -1;
    public int cEvNormalRegenrationLevel = -1;
    public int cEvSpeedLimitOnOff = -1;
    public int cEvSportClimateLimit = -1;
    public int cEvSportRegenrationLevel = -1;
    public int cfObcEvseInCurModeState = -1;
    public int cfObcIccbInCurModeState = -1;
    public int cfTmuGpsChgInCurModeState = -1;
    public int huEvGpsSchedChgAir = -1;
    public int huEvGpsSchedState = -1;
    public int huEvGpsSchedUpdateRes = -1;

    public static final class CEvClimateScnOnOff {
        public static final int ClIMATE_SCREEN_ON = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "ClIMATE SCREEN ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvEcoClimateLimit {
        public static final int CLIMATE_LIMIT_ON = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "CLIMATE LIMIT ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvEcoRegenrationLevel {
        public static final int INVALID = 3;
        public static final int LOW = 1;
        public static final int OFF = 0;
        public static final int STANDARD = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "LOW";
                case 2:
                    return "STANDARD";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvNormalClimateLimit {
        public static final int CLIMATE_LIMIT_ON = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "CLIMATE LIMIT ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvNormalRegenrationLevel {
        public static final int INVALID = 3;
        public static final int LOW = 1;
        public static final int OFF = 0;
        public static final int STANDARD = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "LOW";
                case 2:
                    return "STANDARD";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvSpeedLimitOnOff {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f280ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return MetaInfo.EXTRA_DISP_TYPE_ON;
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvSportClimateLimit {
        public static final int CLIMATE_LIMIT_ON = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "CLIMATE LIMIT ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CEvSportRegenrationLevel {
        public static final int INVALID = 3;
        public static final int LOW = 1;
        public static final int OFF = 0;
        public static final int STANDARD = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return "LOW";
                case 2:
                    return "STANDARD";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfObcEvseInCurModeState {
        public static final int DECREASING = 1;
        public static final int INVALID = 3;
        public static final int MAX = 0;
        public static final int MIN = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "MAX";
                case 1:
                    return "DECREASING";
                case 2:
                    return "MIN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfObcIccbInCurModeState {
        public static final int DECREASING = 1;
        public static final int INVALID = 3;
        public static final int MAX = 0;
        public static final int MIN = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "MAX";
                case 1:
                    return "DECREASING";
                case 2:
                    return "MIN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class CfTmuGpsChgInCurModeState {
        public static final int DECREASING = 1;
        public static final int INVALID = 3;
        public static final int MAX = 0;
        public static final int MIN = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "MAX";
                case 1:
                    return "DECREASING";
                case 2:
                    return "MIN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class HuEvGpsSchedChgAir {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f281ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return MetaInfo.EXTRA_DISP_TYPE_ON;
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class HuEvGpsSchedState {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f282ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return MetaInfo.EXTRA_DISP_TYPE_ON;
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class HuEvGpsSchedUpdateRes {
        public static final int INVALID = 3;
        public static final int MATCHING = 1;
        public static final int NON_MATCHING = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NON_MATCHING";
                case 1:
                    return "MATCHING";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public HuEvPe00 setCEvEcoClimateLimit(int value) {
        this.cEvEcoClimateLimit = value;
        return this;
    }

    public HuEvPe00 setCEvSportClimateLimit(int value) {
        this.cEvSportClimateLimit = value;
        return this;
    }

    public HuEvPe00 setCEvNormalClimateLimit(int value) {
        this.cEvNormalClimateLimit = value;
        return this;
    }

    public HuEvPe00 setCEvSpeedLimitOnOff(int value) {
        this.cEvSpeedLimitOnOff = value;
        return this;
    }

    public HuEvPe00 setCEvClimateScnOnOff(int value) {
        this.cEvClimateScnOnOff = value;
        return this;
    }

    public HuEvPe00 setCEvEcoRegenrationLevel(int value) {
        this.cEvEcoRegenrationLevel = value;
        return this;
    }

    public HuEvPe00 setCEvSportRegenrationLevel(int value) {
        this.cEvSportRegenrationLevel = value;
        return this;
    }

    public HuEvPe00 setCEvNormalRegenrationLevel(int value) {
        this.cEvNormalRegenrationLevel = value;
        return this;
    }

    public HuEvPe00 setCEvMaxSpeed(int value) {
        this.cEvMaxSpeed = value;
        return this;
    }

    public HuEvPe00 setCfObcEvseInCurModeState(int value) {
        this.cfObcEvseInCurModeState = value;
        return this;
    }

    public HuEvPe00 setCfObcIccbInCurModeState(int value) {
        this.cfObcIccbInCurModeState = value;
        return this;
    }

    public HuEvPe00 setHuEvGpsSchedUpdateRes(int value) {
        this.huEvGpsSchedUpdateRes = value;
        return this;
    }

    public HuEvPe00 setHuEvGpsSchedState(int value) {
        this.huEvGpsSchedState = value;
        return this;
    }

    public HuEvPe00 setCfTmuGpsChgInCurModeState(int value) {
        this.cfTmuGpsChgInCurModeState = value;
        return this;
    }

    public HuEvPe00 setHuEvGpsSchedChgAir(int value) {
        this.huEvGpsSchedChgAir = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_EV_PE_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.cEvEcoClimateLimit = (b[0] >>> 6) & 3;
        this.cEvSportClimateLimit = (b[0] >>> 4) & 3;
        this.cEvNormalClimateLimit = (b[0] >>> 2) & 3;
        this.cEvSpeedLimitOnOff = (b[0] >>> 0) & 3;
        this.cEvClimateScnOnOff = (b[1] >>> 6) & 3;
        this.cEvEcoRegenrationLevel = (b[1] >>> 4) & 3;
        this.cEvSportRegenrationLevel = (b[1] >>> 2) & 3;
        this.cEvNormalRegenrationLevel = (b[1] >>> 0) & 3;
        this.cEvMaxSpeed = (b[2] >>> 0) & 255;
        this.huEvGpsSchedChgAir = (b[3] >>> 6) & 3;
        this.huEvGpsSchedState = (b[3] >>> 4) & 3;
        this.cfObcEvseInCurModeState = (b[3] >>> 2) & 3;
        this.cfObcIccbInCurModeState = (b[3] >>> 0) & 3;
        this.cfTmuGpsChgInCurModeState = (b[4] >>> 0) & 3;
        this.huEvGpsSchedUpdateRes = (b[4] >>> 2) & 3;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.cEvEcoClimateLimit & 3) << 6);
        r[0] = (byte) (r[0] | ((byte) ((this.cEvSportClimateLimit & 3) << 4)));
        r[0] = (byte) (r[0] | ((byte) ((this.cEvNormalClimateLimit & 3) << 2)));
        r[0] = (byte) (r[0] | ((byte) ((this.cEvSpeedLimitOnOff & 3) << 0)));
        r[1] = (byte) ((this.cEvClimateScnOnOff & 3) << 6);
        r[1] = (byte) (r[1] | ((byte) ((this.cEvEcoRegenrationLevel & 3) << 4)));
        r[1] = (byte) (r[1] | ((byte) ((this.cEvSportRegenrationLevel & 3) << 2)));
        r[1] = (byte) (r[1] | ((byte) ((this.cEvNormalRegenrationLevel & 3) << 0)));
        r[2] = (byte) ((this.cEvMaxSpeed & 255) << 0);
        r[3] = (byte) ((this.huEvGpsSchedChgAir & 3) << 6);
        r[3] = (byte) (r[3] | ((byte) ((this.huEvGpsSchedState & 3) << 4)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfObcEvseInCurModeState & 3) << 2)));
        r[3] = (byte) (r[3] | ((byte) ((this.cfObcIccbInCurModeState & 3) << 0)));
        r[4] = (byte) ((this.cfTmuGpsChgInCurModeState & 3) << 0);
        r[4] = (byte) (r[4] | ((byte) ((this.huEvGpsSchedUpdateRes & 3) << 2)));
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<HuEvPe00(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.HU_EV_PE_00.getID()));
        sbuf.append("): cEvEcoClimateLimit=0x");
        sbuf.append(Integer.toHexString(this.cEvEcoClimateLimit));
        sbuf.append("(");
        sbuf.append(CEvEcoClimateLimit.valueToString(this.cEvEcoClimateLimit));
        sbuf.append("), cEvSportClimateLimit=0x");
        sbuf.append(Integer.toHexString(this.cEvSportClimateLimit));
        sbuf.append("(");
        sbuf.append(CEvSportClimateLimit.valueToString(this.cEvSportClimateLimit));
        sbuf.append("), cEvNormalClimateLimit=0x");
        sbuf.append(Integer.toHexString(this.cEvNormalClimateLimit));
        sbuf.append("(");
        sbuf.append(CEvNormalClimateLimit.valueToString(this.cEvNormalClimateLimit));
        sbuf.append("), cEvSpeedLimitOnOff=0x");
        sbuf.append(Integer.toHexString(this.cEvSpeedLimitOnOff));
        sbuf.append("(");
        sbuf.append(CEvSpeedLimitOnOff.valueToString(this.cEvSpeedLimitOnOff));
        sbuf.append("), cEvClimateScnOnOff=0x");
        sbuf.append(Integer.toHexString(this.cEvClimateScnOnOff));
        sbuf.append("(");
        sbuf.append(CEvClimateScnOnOff.valueToString(this.cEvClimateScnOnOff));
        sbuf.append("), cEvEcoRegenrationLevel=0x");
        sbuf.append(Integer.toHexString(this.cEvEcoRegenrationLevel));
        sbuf.append("(");
        sbuf.append(CEvEcoRegenrationLevel.valueToString(this.cEvEcoRegenrationLevel));
        sbuf.append("), cEvSportRegenrationLevel=0x");
        sbuf.append(Integer.toHexString(this.cEvSportRegenrationLevel));
        sbuf.append("(");
        sbuf.append(CEvSportRegenrationLevel.valueToString(this.cEvSportRegenrationLevel));
        sbuf.append("), cfTmuSepzoneDisp=0x");
        sbuf.append(Integer.toHexString(this.cEvNormalRegenrationLevel));
        sbuf.append("(");
        sbuf.append(CEvNormalRegenrationLevel.valueToString(this.cEvNormalRegenrationLevel));
        sbuf.append("), cEvMaxSpeed=0x");
        sbuf.append(Integer.toHexString(this.cEvMaxSpeed));
        sbuf.append(", cfObcEvseInCurModeState=0x");
        sbuf.append(Integer.toHexString(this.cfObcEvseInCurModeState));
        sbuf.append("(");
        sbuf.append(CfObcEvseInCurModeState.valueToString(this.cfObcEvseInCurModeState));
        sbuf.append("), cfObcIccbInCurModeState=0x");
        sbuf.append(Integer.toHexString(this.cfObcIccbInCurModeState));
        sbuf.append("(");
        sbuf.append(CfObcIccbInCurModeState.valueToString(this.cfObcIccbInCurModeState));
        sbuf.append("), huEvGpsSchedChgAir=0x");
        sbuf.append(Integer.toHexString(this.huEvGpsSchedChgAir));
        sbuf.append("(");
        sbuf.append(HuEvGpsSchedChgAir.valueToString(this.huEvGpsSchedChgAir));
        sbuf.append("), huEvGpsSchedState=0x");
        sbuf.append(Integer.toHexString(this.huEvGpsSchedState));
        sbuf.append("(");
        sbuf.append(HuEvGpsSchedState.valueToString(this.huEvGpsSchedState));
        sbuf.append("), cfTmuGpsChgInCurModeState=0x");
        sbuf.append(Integer.toHexString(this.cfTmuGpsChgInCurModeState));
        sbuf.append("(");
        sbuf.append(CfTmuGpsChgInCurModeState.valueToString(this.cfTmuGpsChgInCurModeState));
        sbuf.append("), huEvGpsSchedUpdateRes=0x");
        sbuf.append(Integer.toHexString(this.huEvGpsSchedUpdateRes));
        sbuf.append("(");
        sbuf.append(HuEvGpsSchedUpdateRes.valueToString(this.huEvGpsSchedUpdateRes));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.cEvEcoClimateLimit);
        out.writeInt(this.cEvSportClimateLimit);
        out.writeInt(this.cEvNormalClimateLimit);
        out.writeInt(this.cEvSpeedLimitOnOff);
        out.writeInt(this.cEvClimateScnOnOff);
        out.writeInt(this.cEvEcoRegenrationLevel);
        out.writeInt(this.cEvSportRegenrationLevel);
        out.writeInt(this.cEvNormalRegenrationLevel);
        out.writeInt(this.cEvMaxSpeed);
        out.writeInt(this.huEvGpsSchedChgAir);
        out.writeInt(this.huEvGpsSchedState);
        out.writeInt(this.cfObcEvseInCurModeState);
        out.writeInt(this.cfObcIccbInCurModeState);
        out.writeInt(this.cfTmuGpsChgInCurModeState);
        out.writeInt(this.huEvGpsSchedUpdateRes);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.cEvEcoClimateLimit = in.readInt();
        this.cEvSportClimateLimit = in.readInt();
        this.cEvNormalClimateLimit = in.readInt();
        this.cEvSpeedLimitOnOff = in.readInt();
        this.cEvClimateScnOnOff = in.readInt();
        this.cEvEcoRegenrationLevel = in.readInt();
        this.cEvSportRegenrationLevel = in.readInt();
        this.cEvNormalRegenrationLevel = in.readInt();
        this.cEvMaxSpeed = in.readInt();
        this.huEvGpsSchedChgAir = in.readInt();
        this.huEvGpsSchedState = in.readInt();
        this.cfObcEvseInCurModeState = in.readInt();
        this.cfObcIccbInCurModeState = in.readInt();
        this.cfTmuGpsChgInCurModeState = in.readInt();
        this.huEvGpsSchedUpdateRes = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            HuEvPe00 m = (HuEvPe00) iviMessage;
            if (m.cEvEcoClimateLimit >= 0) {
                this.cEvEcoClimateLimit = m.cEvEcoClimateLimit;
            }
            if (m.cEvSportClimateLimit >= 0) {
                this.cEvSportClimateLimit = m.cEvSportClimateLimit;
            }
            if (m.cEvNormalClimateLimit >= 0) {
                this.cEvNormalClimateLimit = m.cEvNormalClimateLimit;
            }
            if (m.cEvSpeedLimitOnOff >= 0) {
                this.cEvSpeedLimitOnOff = m.cEvSpeedLimitOnOff;
            }
            if (m.cEvClimateScnOnOff >= 0) {
                this.cEvClimateScnOnOff = m.cEvClimateScnOnOff;
            }
            if (m.cEvEcoRegenrationLevel >= 0) {
                this.cEvEcoRegenrationLevel = m.cEvEcoRegenrationLevel;
            }
            if (m.cEvSportRegenrationLevel >= 0) {
                this.cEvSportRegenrationLevel = m.cEvSportRegenrationLevel;
            }
            if (m.cEvNormalRegenrationLevel >= 0) {
                this.cEvNormalRegenrationLevel = m.cEvNormalRegenrationLevel;
            }
            if (m.cEvMaxSpeed >= 0) {
                this.cEvMaxSpeed = m.cEvMaxSpeed;
            }
            if (m.huEvGpsSchedChgAir >= 0) {
                this.huEvGpsSchedChgAir = m.huEvGpsSchedChgAir;
            }
            if (m.huEvGpsSchedState >= 0) {
                this.huEvGpsSchedState = m.huEvGpsSchedState;
            }
            if (m.cfObcEvseInCurModeState >= 0) {
                this.cfObcEvseInCurModeState = m.cfObcEvseInCurModeState;
            }
            if (m.cfObcIccbInCurModeState >= 0) {
                this.cfObcIccbInCurModeState = m.cfObcIccbInCurModeState;
            }
            if (m.cfTmuGpsChgInCurModeState >= 0) {
                this.cfTmuGpsChgInCurModeState = m.cfTmuGpsChgInCurModeState;
            }
            if (m.huEvGpsSchedUpdateRes >= 0) {
                this.huEvGpsSchedUpdateRes = m.huEvGpsSchedUpdateRes;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.cEvEcoClimateLimit = 3;
        this.cEvSportClimateLimit = 3;
        this.cEvNormalClimateLimit = 3;
        this.cEvSpeedLimitOnOff = 3;
        this.cEvClimateScnOnOff = 3;
        this.cEvEcoRegenrationLevel = 3;
        this.cEvSportRegenrationLevel = 3;
        this.cEvNormalRegenrationLevel = 3;
        this.cEvMaxSpeed = 255;
        this.huEvGpsSchedChgAir = 3;
        this.huEvGpsSchedState = 3;
        this.cfObcEvseInCurModeState = 3;
        this.cfObcIccbInCurModeState = 3;
        this.cfTmuGpsChgInCurModeState = 3;
        this.huEvGpsSchedUpdateRes = 3;
    }
}
