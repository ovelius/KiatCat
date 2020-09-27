package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.config.ConfigurationManager;
import com.lge.ivi.eIVIMessage;

public final class CanGwIpmPe1 extends IVIMessage {
    public int cAcuCshAct = -1;
    public int cAltL = -1;
    public int cAvTail = -1;
    public int cBaState = -1;
    public int cCountryCfg = -1;
    public int cIgnsw = -1;
    public int cIntTailAct = -1;
    public int cParkingBrakeSw = -1;
    public int cPassiveAccessUnlock = -1;
    public int cRkecmd = -1;
    public int cRkecmdGen2 = -1;
    public int cSmkTeleCrankingFailRes = -1;
    public int cSmkTeleCrankingState = -1;
    public int cTailLampActivity = -1;
    public int cTmuLockFeedBack = -1;
    public int flSndWarn = -1;
    public int frSndWarn = -1;
    public int lcaIndLeft = -1;
    public int lcaIndRight = -1;
    public int rctaIndLeft = -1;
    public int rctaIndRight = -1;
    public int rearSwRseLockOnOff = -1;
    public int rlSndWarn = -1;
    public int rrSndWarn = -1;

    public static final class CAcuCshAct {
        public static final int CRASH_DETECTED = 1;
        public static final int CRASH_INACTIVE = 0;
        public static final int INVALID = 3;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CRASH_INACTIVE";
                case 1:
                    return "CRASH_DETECTED";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CAltL {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f580ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CAvTail {
        public static final int ACTIVED = 2;
        public static final int DEACTIVED = 1;
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "DEACTIVED";
                case 2:
                    return "ACTIVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CBaState {
        public static final int ACTIVED = 2;
        public static final int DEACTIVED = 1;
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "DEACTIVED";
                case 2:
                    return "ACTIVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CCountryCfg {
        public static final int AUS = 3;
        public static final int CHINA = 4;
        public static final int DOM = 0;

        /* renamed from: EU */
        public static final int f581EU = 2;
        public static final int GEN = 5;

        /* renamed from: NA */
        public static final int f582NA = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DOM";
                case 1:
                    return "NA";
                case 2:
                    return "EU";
                case 3:
                    return "AUS";
                case 4:
                    return "CHINA";
                case 5:
                    return "GEN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CIgnsw {
        public static final int ACC = 2;
        public static final int IGN = 3;
        public static final int INVALID = 7;
        public static final int KEYIN = 1;
        public static final int KEYOFF = 0;
        public static final int START = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KEYOFF";
                case 1:
                    return "KEYIN";
                case 2:
                    return "ACC";
                case 3:
                    return "IGN";
                case 4:
                    return ConfigurationManager.EXTRA_SETUP_INITIALIZE_START;
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CIntTailAct {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f583ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CParkingBrakeSw {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f584ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CPassiveAccessUnlock {
        public static final int INVALID = 7;
        public static final int NONE = 0;
        public static final int PIC_KEY_REMINDER = 3;
        public static final int UNLOCK = 1;
        public static final int UNLOCK_ONLY_DRV_DOOR = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "UNLOCK";
                case 2:
                    return "UNLOCK_ONLY_DRV_DOOR";
                case 3:
                    return "PIC_KEY_REMINDER";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CRkecmd {
        public static final int INVALID = 15;
        public static final int LOCK = 9;
        public static final int LOCK_NO1 = 1;
        public static final int LOCK_NO2 = 3;
        public static final int LOCK_NO3 = 5;
        public static final int LOCK_NO4 = 7;
        public static final int NONE = 0;
        public static final int UNLOCK = 10;
        public static final int UNLOCK_NO1 = 2;
        public static final int UNLOCK_NO2 = 4;
        public static final int UNLOCK_NO3 = 6;
        public static final int UNLOCK_NO4 = 8;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "LOCK_NO1";
                case 2:
                    return "UNLOCK_NO1";
                case 3:
                    return "LOCK_NO2";
                case 4:
                    return "UNLOCK_NO2";
                case 5:
                    return "LOCK_NO3";
                case 6:
                    return "UNLOCK_NO3";
                case 7:
                    return "LOCK_NO4";
                case 8:
                    return "UNLOCK_NO4";
                case 9:
                    return "LOCK";
                case 10:
                    return "UNLOCK";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CRkecmdGen2 {
        public static final int INVALID = 7;
        public static final int LOCK = 1;
        public static final int NONE = 0;
        public static final int PANIC = 3;
        public static final int PANIC_STOP = 4;
        public static final int RESERVED = 6;
        public static final int TRUNK = 5;
        public static final int UNLOCK = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "LOCK";
                case 2:
                    return "UNLOCK";
                case 3:
                    return "PANIC";
                case 4:
                    return "PANIC_STOP";
                case 5:
                    return "TRUNK";
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CSmkTeleCrankingFailRes {
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CSmkTeleCrankingState {
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;
        public static final int OFF = 1;

        /* renamed from: ON */
        public static final int f585ON = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "OFF";
                case 2:
                    return "ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CTailLampActivity {
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;
        public static final int OFF = 1;

        /* renamed from: ON */
        public static final int f586ON = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "OFF";
                case 2:
                    return "ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CTmuLockFeedBack {
        public static final int ALL_DOOR_LOCK = 2;
        public static final int ANY_DOOR_UNLOCK = 1;
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "ANY_DOOR_UNLOCK";
                case 2:
                    return "ALL_DOOR_LOCK";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FlSndWarn {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrSndWarn {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class LcaIndLeft {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class LcaIndRight {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RctaIndLeft {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RctaIndRight {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RearSwRseLockOnOff {
        public static final int INVALID = 3;
        public static final int LOCK_ON = 1;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LOCK_ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RlSndWarn {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RrSndWarn {
        public static final int INVALID = 3;
        public static final int NO_WARNING_ALARM = 0;
        public static final int RESERVED = 1;
        public static final int WARNING_ALARM = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_WARNING_ALARM";
                case 1:
                    return "RESERVED";
                case 2:
                    return "WARNING_ALARM";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cRkecmd & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cParkingBrakeSw & 3) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cAvTail & 3) << 0)));
        bArr[1] = (byte) ((this.cIgnsw & 7) << 4);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.cBaState & 3) << 0)));
        bArr[2] = (byte) ((this.cCountryCfg & 7) << 0);
        bArr[3] = (byte) ((this.cTmuLockFeedBack & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.rearSwRseLockOnOff & 3) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cTailLampActivity & 3) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cAltL & 3) << 0)));
        bArr[4] = (byte) ((this.cRkecmdGen2 & 7) << 5);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cSmkTeleCrankingFailRes & 3) << 2)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cSmkTeleCrankingState & 3) << 0)));
        bArr[5] = (byte) ((this.cPassiveAccessUnlock & 7) << 5);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.cIntTailAct & 3) << 2)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.cAcuCshAct & 3) << 0)));
        bArr[6] = (byte) ((this.lcaIndRight & 3) << 6);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.frSndWarn & 3) << 4)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.flSndWarn & 3) << 2)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.lcaIndLeft & 3) << 0)));
        bArr[7] = (byte) ((this.rctaIndRight & 3) << 6);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.rrSndWarn & 3) << 4)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.rlSndWarn & 3) << 2)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.rctaIndLeft & 3) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_GW_IPM_PE_1.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cRkecmd = 15;
        this.cParkingBrakeSw = 3;
        this.cAvTail = 3;
        this.cIgnsw = 7;
        this.cBaState = 3;
        this.cCountryCfg = 0;
        this.cTmuLockFeedBack = 3;
        this.rearSwRseLockOnOff = 3;
        this.cTailLampActivity = 3;
        this.cAltL = 3;
        this.cRkecmdGen2 = 7;
        this.cSmkTeleCrankingFailRes = 3;
        this.cSmkTeleCrankingState = 3;
        this.cPassiveAccessUnlock = 7;
        this.cIntTailAct = 3;
        this.cAcuCshAct = 3;
        this.lcaIndRight = 3;
        this.frSndWarn = 3;
        this.flSndWarn = 3;
        this.lcaIndLeft = 3;
        this.rctaIndRight = 3;
        this.rrSndWarn = 3;
        this.rlSndWarn = 3;
        this.rctaIndLeft = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanGwIpmPe1", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cRkecmd = (bArr[0] >>> 4) & 15;
        this.cParkingBrakeSw = (bArr[0] >>> 2) & 3;
        this.cAvTail = (bArr[0] >>> 0) & 3;
        this.cIgnsw = (bArr[1] >>> 4) & 7;
        this.cBaState = (bArr[1] >>> 0) & 3;
        this.cCountryCfg = (bArr[2] >>> 0) & 7;
        this.cTmuLockFeedBack = (bArr[3] >>> 6) & 3;
        this.rearSwRseLockOnOff = (bArr[3] >>> 4) & 3;
        this.cTailLampActivity = (bArr[3] >>> 2) & 3;
        this.cAltL = (bArr[3] >>> 0) & 3;
        this.cRkecmdGen2 = (bArr[4] >>> 5) & 7;
        this.cSmkTeleCrankingFailRes = (bArr[4] >>> 2) & 3;
        this.cSmkTeleCrankingState = (bArr[4] >>> 0) & 3;
        this.cPassiveAccessUnlock = (bArr[5] >>> 5) & 7;
        this.cIntTailAct = (bArr[5] >>> 2) & 3;
        this.cAcuCshAct = (bArr[5] >>> 0) & 3;
        this.lcaIndRight = (bArr[6] >>> 6) & 3;
        this.frSndWarn = (bArr[6] >>> 4) & 3;
        this.flSndWarn = (bArr[6] >>> 2) & 3;
        this.lcaIndLeft = (bArr[6] >>> 0) & 3;
        this.rctaIndRight = (bArr[7] >>> 6) & 3;
        this.rrSndWarn = (bArr[7] >>> 4) & 3;
        this.rlSndWarn = (bArr[7] >>> 2) & 3;
        this.rctaIndLeft = (bArr[7] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cRkecmd = parcel.readInt();
        this.cParkingBrakeSw = parcel.readInt();
        this.cAvTail = parcel.readInt();
        this.cIgnsw = parcel.readInt();
        this.cBaState = parcel.readInt();
        this.cCountryCfg = parcel.readInt();
        this.cTmuLockFeedBack = parcel.readInt();
        this.rearSwRseLockOnOff = parcel.readInt();
        this.cTailLampActivity = parcel.readInt();
        this.cAltL = parcel.readInt();
        this.cRkecmdGen2 = parcel.readInt();
        this.cSmkTeleCrankingFailRes = parcel.readInt();
        this.cSmkTeleCrankingState = parcel.readInt();
        this.cPassiveAccessUnlock = parcel.readInt();
        this.cIntTailAct = parcel.readInt();
        this.cAcuCshAct = parcel.readInt();
        this.lcaIndRight = parcel.readInt();
        this.frSndWarn = parcel.readInt();
        this.flSndWarn = parcel.readInt();
        this.lcaIndLeft = parcel.readInt();
        this.rctaIndRight = parcel.readInt();
        this.rrSndWarn = parcel.readInt();
        this.rlSndWarn = parcel.readInt();
        this.rctaIndLeft = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanGwIpmPe1(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_GW_IPM_PE_1.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cRkecmd=");
        stringBuffer.append("0x" + Integer.toHexString(this.cRkecmd));
        stringBuffer.append("(" + CRkecmd.valueToString(this.cRkecmd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cParkingBrakeSw=");
        stringBuffer.append("0x" + Integer.toHexString(this.cParkingBrakeSw));
        stringBuffer.append("(" + CParkingBrakeSw.valueToString(this.cParkingBrakeSw) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cAvTail=");
        stringBuffer.append("0x" + Integer.toHexString(this.cAvTail));
        stringBuffer.append("(" + CAvTail.valueToString(this.cAvTail) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cIgnsw=");
        stringBuffer.append("0x" + Integer.toHexString(this.cIgnsw));
        stringBuffer.append("(" + CIgnsw.valueToString(this.cIgnsw) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cBaState=");
        stringBuffer.append("0x" + Integer.toHexString(this.cBaState));
        stringBuffer.append("(" + CBaState.valueToString(this.cBaState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cCountryCfg=");
        stringBuffer.append("0x" + Integer.toHexString(this.cCountryCfg));
        stringBuffer.append("(" + CCountryCfg.valueToString(this.cCountryCfg) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cTmuLockFeedBack=");
        stringBuffer.append("0x" + Integer.toHexString(this.cTmuLockFeedBack));
        stringBuffer.append("(" + CTmuLockFeedBack.valueToString(this.cTmuLockFeedBack) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rearSwRseLockOnOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.rearSwRseLockOnOff));
        stringBuffer.append("(" + RearSwRseLockOnOff.valueToString(this.rearSwRseLockOnOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cTailLampActivity=");
        stringBuffer.append("0x" + Integer.toHexString(this.cTailLampActivity));
        stringBuffer.append("(" + CTailLampActivity.valueToString(this.cTailLampActivity) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cAltL=");
        stringBuffer.append("0x" + Integer.toHexString(this.cAltL));
        stringBuffer.append("(" + CAltL.valueToString(this.cAltL) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cRkecmdGen2=");
        stringBuffer.append("0x" + Integer.toHexString(this.cRkecmdGen2));
        stringBuffer.append("(" + CRkecmdGen2.valueToString(this.cRkecmdGen2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cSmkTeleCrankingFailRes=");
        stringBuffer.append("0x" + Integer.toHexString(this.cSmkTeleCrankingFailRes));
        stringBuffer.append("(" + CSmkTeleCrankingFailRes.valueToString(this.cSmkTeleCrankingFailRes) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cSmkTeleCrankingState=");
        stringBuffer.append("0x" + Integer.toHexString(this.cSmkTeleCrankingState));
        stringBuffer.append("(" + CSmkTeleCrankingState.valueToString(this.cSmkTeleCrankingState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cPassiveAccessUnlock=");
        stringBuffer.append("0x" + Integer.toHexString(this.cPassiveAccessUnlock));
        stringBuffer.append("(" + CPassiveAccessUnlock.valueToString(this.cPassiveAccessUnlock) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cIntTailAct=");
        stringBuffer.append("0x" + Integer.toHexString(this.cIntTailAct));
        stringBuffer.append("(" + CIntTailAct.valueToString(this.cIntTailAct) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cAcuCshAct=");
        stringBuffer.append("0x" + Integer.toHexString(this.cAcuCshAct));
        stringBuffer.append("(" + CAcuCshAct.valueToString(this.cAcuCshAct) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("lcaIndRight=");
        stringBuffer.append("0x" + Integer.toHexString(this.lcaIndRight));
        stringBuffer.append("(" + LcaIndRight.valueToString(this.lcaIndRight) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frSndWarn=");
        stringBuffer.append("0x" + Integer.toHexString(this.frSndWarn));
        stringBuffer.append("(" + FrSndWarn.valueToString(this.frSndWarn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("flSndWarn=");
        stringBuffer.append("0x" + Integer.toHexString(this.flSndWarn));
        stringBuffer.append("(" + FlSndWarn.valueToString(this.flSndWarn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("lcaIndLeft=");
        stringBuffer.append("0x" + Integer.toHexString(this.lcaIndLeft));
        stringBuffer.append("(" + LcaIndLeft.valueToString(this.lcaIndLeft) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rctaIndRight=");
        stringBuffer.append("0x" + Integer.toHexString(this.rctaIndRight));
        stringBuffer.append("(" + RctaIndRight.valueToString(this.rctaIndRight) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rrSndWarn=");
        stringBuffer.append("0x" + Integer.toHexString(this.rrSndWarn));
        stringBuffer.append("(" + RrSndWarn.valueToString(this.rrSndWarn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rlSndWarn=");
        stringBuffer.append("0x" + Integer.toHexString(this.rlSndWarn));
        stringBuffer.append("(" + RlSndWarn.valueToString(this.rlSndWarn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rctaIndLeft=");
        stringBuffer.append("0x" + Integer.toHexString(this.rctaIndLeft));
        stringBuffer.append("(" + RctaIndLeft.valueToString(this.rctaIndLeft) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanGwIpmPe1 canGwIpmPe1 = (CanGwIpmPe1) iVIMessage;
            if (canGwIpmPe1.cRkecmd >= 0) {
                this.cRkecmd = canGwIpmPe1.cRkecmd;
            }
            if (canGwIpmPe1.cParkingBrakeSw >= 0) {
                this.cParkingBrakeSw = canGwIpmPe1.cParkingBrakeSw;
            }
            if (canGwIpmPe1.cAvTail >= 0) {
                this.cAvTail = canGwIpmPe1.cAvTail;
            }
            if (canGwIpmPe1.cIgnsw >= 0) {
                this.cIgnsw = canGwIpmPe1.cIgnsw;
            }
            if (canGwIpmPe1.cBaState >= 0) {
                this.cBaState = canGwIpmPe1.cBaState;
            }
            if (canGwIpmPe1.cCountryCfg >= 0) {
                this.cCountryCfg = canGwIpmPe1.cCountryCfg;
            }
            if (canGwIpmPe1.cTmuLockFeedBack >= 0) {
                this.cTmuLockFeedBack = canGwIpmPe1.cTmuLockFeedBack;
            }
            if (canGwIpmPe1.rearSwRseLockOnOff >= 0) {
                this.rearSwRseLockOnOff = canGwIpmPe1.rearSwRseLockOnOff;
            }
            if (canGwIpmPe1.cTailLampActivity >= 0) {
                this.cTailLampActivity = canGwIpmPe1.cTailLampActivity;
            }
            if (canGwIpmPe1.cAltL >= 0) {
                this.cAltL = canGwIpmPe1.cAltL;
            }
            if (canGwIpmPe1.cRkecmdGen2 >= 0) {
                this.cRkecmdGen2 = canGwIpmPe1.cRkecmdGen2;
            }
            if (canGwIpmPe1.cSmkTeleCrankingFailRes >= 0) {
                this.cSmkTeleCrankingFailRes = canGwIpmPe1.cSmkTeleCrankingFailRes;
            }
            if (canGwIpmPe1.cSmkTeleCrankingState >= 0) {
                this.cSmkTeleCrankingState = canGwIpmPe1.cSmkTeleCrankingState;
            }
            if (canGwIpmPe1.cPassiveAccessUnlock >= 0) {
                this.cPassiveAccessUnlock = canGwIpmPe1.cPassiveAccessUnlock;
            }
            if (canGwIpmPe1.cIntTailAct >= 0) {
                this.cIntTailAct = canGwIpmPe1.cIntTailAct;
            }
            if (canGwIpmPe1.cAcuCshAct >= 0) {
                this.cAcuCshAct = canGwIpmPe1.cAcuCshAct;
            }
            if (canGwIpmPe1.lcaIndRight >= 0) {
                this.lcaIndRight = canGwIpmPe1.lcaIndRight;
            }
            if (canGwIpmPe1.frSndWarn >= 0) {
                this.frSndWarn = canGwIpmPe1.frSndWarn;
            }
            if (canGwIpmPe1.flSndWarn >= 0) {
                this.flSndWarn = canGwIpmPe1.flSndWarn;
            }
            if (canGwIpmPe1.lcaIndLeft >= 0) {
                this.lcaIndLeft = canGwIpmPe1.lcaIndLeft;
            }
            if (canGwIpmPe1.rctaIndRight >= 0) {
                this.rctaIndRight = canGwIpmPe1.rctaIndRight;
            }
            if (canGwIpmPe1.rrSndWarn >= 0) {
                this.rrSndWarn = canGwIpmPe1.rrSndWarn;
            }
            if (canGwIpmPe1.rlSndWarn >= 0) {
                this.rlSndWarn = canGwIpmPe1.rlSndWarn;
            }
            if (canGwIpmPe1.rctaIndLeft >= 0) {
                this.rctaIndLeft = canGwIpmPe1.rctaIndLeft;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cRkecmd);
        parcel.writeInt(this.cParkingBrakeSw);
        parcel.writeInt(this.cAvTail);
        parcel.writeInt(this.cIgnsw);
        parcel.writeInt(this.cBaState);
        parcel.writeInt(this.cCountryCfg);
        parcel.writeInt(this.cTmuLockFeedBack);
        parcel.writeInt(this.rearSwRseLockOnOff);
        parcel.writeInt(this.cTailLampActivity);
        parcel.writeInt(this.cAltL);
        parcel.writeInt(this.cRkecmdGen2);
        parcel.writeInt(this.cSmkTeleCrankingFailRes);
        parcel.writeInt(this.cSmkTeleCrankingState);
        parcel.writeInt(this.cPassiveAccessUnlock);
        parcel.writeInt(this.cIntTailAct);
        parcel.writeInt(this.cAcuCshAct);
        parcel.writeInt(this.lcaIndRight);
        parcel.writeInt(this.frSndWarn);
        parcel.writeInt(this.flSndWarn);
        parcel.writeInt(this.lcaIndLeft);
        parcel.writeInt(this.rctaIndRight);
        parcel.writeInt(this.rrSndWarn);
        parcel.writeInt(this.rlSndWarn);
        parcel.writeInt(this.rctaIndLeft);
    }
}
