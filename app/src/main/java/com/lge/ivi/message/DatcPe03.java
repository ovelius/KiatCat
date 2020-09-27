package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DatcPe03 extends IVIMessage {
    public int datcAcDisp = -1;
    public int datcAdsDisp = -1;
    public int datcAqsDisp = -1;
    public int datcAutoDefogBlink = -1;
    public int datcAutoDisp = -1;
    public int datcBeepReq = -1;
    public int datcChangeReqDisp = -1;
    public int datcClimateScnDisp = -1;
    public int datcCo2Warning = -1;
    public int datcDriverOnlyDisp = -1;
    public int datcDualDisp = -1;
    public int datcFrDefLed = -1;
    public int datcIntakeDisp = -1;
    public int datcIonClean = -1;
    public int datcMainBlowerDisp = -1;
    public int datcModeDisp = -1;
    public int datcOffDisp = -1;
    public int datcOpSts = -1;
    public int datcPsModeDisp = -1;
    public int datcRearManual = -1;
    public int datcSmartVentDisp = -1;
    public int datcSubBlowerDisp = -1;
    public int datcTempUnit = -1;

    public static final class DatcAcDisp {
        public static final int AC_OFF = 0;
        public static final int AC_ON = 1;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "AC_OFF";
                case 1:
                    return "AC_ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAdsDisp {
        public static final int ACTIVATED = 1;
        public static final int DEACTIVATED = 0;
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATED";
                case 1:
                    return "ACTIVATED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAqsDisp {
        public static final int AQS_OFF = 0;
        public static final int AQS_ON = 1;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "AQS_OFF";
                case 1:
                    return "AQS_ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAutoDefogBlink {
        public static final int ADS_BLINIK = 1;
        public static final int INVALID = 3;
        public static final int NOT_ACTIVE = 0;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_ACTIVE";
                case 1:
                    return "ADS_BLINIK";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAutoDisp {
        public static final int AUTO_ON = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "AUTO_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcBeepReq {
        public static final int BEEP1_OFF = 3;
        public static final int BEEP1_ON = 1;
        public static final int BEEP2_OFF = 4;
        public static final int BEEP2_ON = 2;
        public static final int BEEP_OFF = 0;
        public static final int INVALID = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "BEEP_OFF";
                case 1:
                    return "BEEP1_ON";
                case 2:
                    return "BEEP2_ON";
                case 3:
                    return "BEEP1_OFF";
                case 4:
                    return "BEEP2_OFF";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcChangeReqDisp {
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int USER_INPUT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "USER_INPUT";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcClimateScnDisp {
        public static final int ACTIVATE = 1;
        public static final int DEACTIVATE = 0;
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATE";
                case 1:
                    return "ACTIVATE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcCo2Warning {
        public static final int CO2_WARNING = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "CO2_WARNING";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcDriverOnlyDisp {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f596ON = 1;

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

    public static final class DatcDualDisp {
        public static final int DUAL_ON = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "DUAL_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcFrDefLed {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f597ON = 1;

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

    public static final class DatcIntakeDisp {
        public static final int INVALID = 3;
        public static final int REC_OFF = 0;
        public static final int REC_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "REC_OFF";
                case 1:
                    return "REC_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcIonClean {
        public static final int CLEAN = 1;
        public static final int INVALID = 3;
        public static final int ION = 2;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "CLEAN";
                case 2:
                    return "ION";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcMainBlowerDisp {
        public static final int INVALID = 15;
        public static final int LEVEL0 = 1;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int LEVEL4 = 5;
        public static final int LEVEL5 = 6;
        public static final int LEVEL6 = 7;
        public static final int LEVEL7 = 8;
        public static final int LEVEL8 = 9;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL0";
                case 2:
                    return "LEVEL1";
                case 3:
                    return "LEVEL2";
                case 4:
                    return "LEVEL3";
                case 5:
                    return "LEVEL4";
                case 6:
                    return "LEVEL5";
                case 7:
                    return "LEVEL6";
                case 8:
                    return "LEVEL7";
                case 9:
                    return "LEVEL8";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcModeDisp {
        public static final int AUTO_DEFOG = 6;
        public static final int DEF = 10;
        public static final int DEFOG_FLOOR = 4;
        public static final int DEF_FLOOR = 8;
        public static final int DEF_VENT = 7;
        public static final int DEF_VENT_FLOOR = 9;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int MAX_DEFOG = 5;
        public static final int OFF = 0;
        public static final int VENT = 1;
        public static final int VENT_FLOOR = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VENT";
                case 2:
                    return "VENT_FLOOR";
                case 3:
                    return "FLOOR";
                case 4:
                    return "DEFOG_FLOOR";
                case 5:
                    return "MAX_DEFOG";
                case 6:
                    return "AUTO_DEFOG";
                case 7:
                    return "DEF_VENT";
                case 8:
                    return "DEF_FLOOR";
                case 9:
                    return "DEF_VENT_FLOOR";
                case 10:
                    return "DEF";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcOffDisp {
        public static final int INVALID = 3;
        public static final int NORMAL_DISPLAY = 1;
        public static final int OFF = 0;
        public static final int OFF_DISPLAY = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "NORMAL_DISPLAY";
                case 2:
                    return "OFF_DISPLAY";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcOpSts {
        public static final int AWS_SENSITIVE_LEVEL = 4;
        public static final int DATC_NORMAL = 1;
        public static final int DATC_OFF = 0;
        public static final int DATC_SELF_DIAGNOSIS = 3;
        public static final int DATC_SYSTEM_OFF = 2;
        public static final int INVALID = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DATC_OFF";
                case 1:
                    return "DATC_NORMAL";
                case 2:
                    return "DATC_SYSTEM_OFF";
                case 3:
                    return "DATC_SELF_DIAGNOSIS";
                case 4:
                    return "AWS_SENSITIVE_LEVEL";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcPsModeDisp {
        public static final int AUTO_DEFOG = 6;
        public static final int DEF = 10;
        public static final int DEFOG_FLOOR = 4;
        public static final int DEF_FLOOR = 8;
        public static final int DEF_VENT = 7;
        public static final int DEF_VENT_FLOOR = 9;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int MAX_DEFOG = 5;
        public static final int OFF = 0;
        public static final int VENT = 1;
        public static final int VENT_FLOOR = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VENT";
                case 2:
                    return "VENT_FLOOR";
                case 3:
                    return "FLOOR";
                case 4:
                    return "DEFOG_FLOOR";
                case 5:
                    return "MAX_DEFOG";
                case 6:
                    return "AUTO_DEFOG";
                case 7:
                    return "DEF_VENT";
                case 8:
                    return "DEF_FLOOR";
                case 9:
                    return "DEF_VENT_FLOOR";
                case 10:
                    return "DEF";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearManual {
        public static final int DISABLE = 2;
        public static final int ENABLE = 1;
        public static final int INVALID = 3;
        public static final int NULL = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NULL";
                case 1:
                    return "ENABLE";
                case 2:
                    return "DISABLE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcSmartVentDisp {
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int SMART_VENT = 1;
        public static final int SMAR_CO2_VENT = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "SMART_VENT";
                case 2:
                    return "SMAR_CO2_VENT";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcSubBlowerDisp {
        public static final int INVALID = 15;
        public static final int LEVEL0 = 1;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int LEVEL4 = 5;
        public static final int LEVEL5 = 6;
        public static final int LEVEL6 = 7;
        public static final int LEVEL7 = 8;
        public static final int LEVEL8 = 9;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL0";
                case 2:
                    return "LEVEL1";
                case 3:
                    return "LEVEL2";
                case 4:
                    return "LEVEL3";
                case 5:
                    return "LEVEL4";
                case 6:
                    return "LEVEL5";
                case 7:
                    return "LEVEL6";
                case 8:
                    return "LEVEL7";
                case 9:
                    return "LEVEL8";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcTempUnit {
        public static final int CENTIGRADE = 0;
        public static final int FAHRENHEIT = 1;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CENTIGRADE";
                case 1:
                    return "FAHRENHEIT";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.datcTempUnit & 3) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcModeDisp & 15) << 0)));
        bArr[1] = (byte) ((this.datcChangeReqDisp & 3) << 4);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.datcIntakeDisp & 3) << 2)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.datcAutoDisp & 3) << 0)));
        bArr[2] = (byte) ((this.datcClimateScnDisp & 3) << 4);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.datcAqsDisp & 3) << 2)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.datcAcDisp & 3) << 0)));
        bArr[3] = (byte) ((this.datcOpSts & 7) << 4);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.datcOffDisp & 3) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.datcDualDisp & 3) << 0)));
        bArr[4] = (byte) ((this.datcSmartVentDisp & 3) << 6);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.datcFrDefLed & 3) << 4)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.datcDriverOnlyDisp & 3) << 2)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.datcRearManual & 3) << 0)));
        bArr[5] = (byte) ((this.datcCo2Warning & 3) << 6);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.datcIonClean & 3) << 4)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.datcAdsDisp & 3) << 2)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.datcAutoDefogBlink & 3) << 0)));
        bArr[6] = (byte) ((this.datcBeepReq & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.datcSubBlowerDisp & 15) << 0)));
        bArr[7] = (byte) ((this.datcPsModeDisp & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.datcMainBlowerDisp & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DATC_PE_03.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.datcTempUnit = 3;
        this.datcModeDisp = 15;
        this.datcChangeReqDisp = 3;
        this.datcIntakeDisp = 3;
        this.datcAutoDisp = 3;
        this.datcClimateScnDisp = 3;
        this.datcAqsDisp = 3;
        this.datcAcDisp = 3;
        this.datcOpSts = 7;
        this.datcOffDisp = 3;
        this.datcDualDisp = 3;
        this.datcSmartVentDisp = 3;
        this.datcFrDefLed = 3;
        this.datcDriverOnlyDisp = 3;
        this.datcRearManual = 3;
        this.datcCo2Warning = 3;
        this.datcIonClean = 3;
        this.datcAdsDisp = 3;
        this.datcAutoDefogBlink = 3;
        this.datcBeepReq = 15;
        this.datcSubBlowerDisp = 15;
        this.datcPsModeDisp = 15;
        this.datcMainBlowerDisp = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DatcPe03", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.datcTempUnit = (bArr[0] >>> 4) & 3;
        this.datcModeDisp = (bArr[0] >>> 0) & 15;
        this.datcChangeReqDisp = (bArr[1] >>> 4) & 3;
        this.datcIntakeDisp = (bArr[1] >>> 2) & 3;
        this.datcAutoDisp = (bArr[1] >>> 0) & 3;
        this.datcClimateScnDisp = (bArr[2] >>> 4) & 3;
        this.datcAqsDisp = (bArr[2] >>> 2) & 3;
        this.datcAcDisp = (bArr[2] >>> 0) & 3;
        this.datcOpSts = (bArr[3] >>> 4) & 7;
        this.datcOffDisp = (bArr[3] >>> 2) & 3;
        this.datcDualDisp = (bArr[3] >>> 0) & 3;
        this.datcSmartVentDisp = (bArr[4] >>> 6) & 3;
        this.datcFrDefLed = (bArr[4] >>> 4) & 3;
        this.datcDriverOnlyDisp = (bArr[4] >>> 2) & 3;
        this.datcRearManual = (bArr[4] >>> 0) & 3;
        this.datcCo2Warning = (bArr[5] >>> 6) & 3;
        this.datcIonClean = (bArr[5] >>> 4) & 3;
        this.datcAdsDisp = (bArr[5] >>> 2) & 3;
        this.datcAutoDefogBlink = (bArr[5] >>> 0) & 3;
        this.datcBeepReq = (bArr[6] >>> 4) & 15;
        this.datcSubBlowerDisp = (bArr[6] >>> 0) & 15;
        this.datcPsModeDisp = (bArr[7] >>> 4) & 15;
        this.datcMainBlowerDisp = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.datcTempUnit = parcel.readInt();
        this.datcModeDisp = parcel.readInt();
        this.datcChangeReqDisp = parcel.readInt();
        this.datcIntakeDisp = parcel.readInt();
        this.datcAutoDisp = parcel.readInt();
        this.datcClimateScnDisp = parcel.readInt();
        this.datcAqsDisp = parcel.readInt();
        this.datcAcDisp = parcel.readInt();
        this.datcOpSts = parcel.readInt();
        this.datcOffDisp = parcel.readInt();
        this.datcDualDisp = parcel.readInt();
        this.datcSmartVentDisp = parcel.readInt();
        this.datcFrDefLed = parcel.readInt();
        this.datcDriverOnlyDisp = parcel.readInt();
        this.datcRearManual = parcel.readInt();
        this.datcCo2Warning = parcel.readInt();
        this.datcIonClean = parcel.readInt();
        this.datcAdsDisp = parcel.readInt();
        this.datcAutoDefogBlink = parcel.readInt();
        this.datcBeepReq = parcel.readInt();
        this.datcSubBlowerDisp = parcel.readInt();
        this.datcPsModeDisp = parcel.readInt();
        this.datcMainBlowerDisp = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DatcPe03(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DATC_PE_03.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("datcTempUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcTempUnit));
        stringBuffer.append("(" + DatcTempUnit.valueToString(this.datcTempUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcModeDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcModeDisp));
        stringBuffer.append("(" + DatcModeDisp.valueToString(this.datcModeDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcChangeReqDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcChangeReqDisp));
        stringBuffer.append("(" + DatcChangeReqDisp.valueToString(this.datcChangeReqDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcIntakeDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcIntakeDisp));
        stringBuffer.append("(" + DatcIntakeDisp.valueToString(this.datcIntakeDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAutoDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAutoDisp));
        stringBuffer.append("(" + DatcAutoDisp.valueToString(this.datcAutoDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcClimateScnDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcClimateScnDisp));
        stringBuffer.append("(" + DatcClimateScnDisp.valueToString(this.datcClimateScnDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAqsDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAqsDisp));
        stringBuffer.append("(" + DatcAqsDisp.valueToString(this.datcAqsDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAcDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAcDisp));
        stringBuffer.append("(" + DatcAcDisp.valueToString(this.datcAcDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcOpSts=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcOpSts));
        stringBuffer.append("(" + DatcOpSts.valueToString(this.datcOpSts) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcOffDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcOffDisp));
        stringBuffer.append("(" + DatcOffDisp.valueToString(this.datcOffDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcDualDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDualDisp));
        stringBuffer.append("(" + DatcDualDisp.valueToString(this.datcDualDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcSmartVentDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcSmartVentDisp));
        stringBuffer.append("(" + DatcSmartVentDisp.valueToString(this.datcSmartVentDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcFrDefLed=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcFrDefLed));
        stringBuffer.append("(" + DatcFrDefLed.valueToString(this.datcFrDefLed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcDriverOnlyDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDriverOnlyDisp));
        stringBuffer.append("(" + DatcDriverOnlyDisp.valueToString(this.datcDriverOnlyDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearManual=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearManual));
        stringBuffer.append("(" + DatcRearManual.valueToString(this.datcRearManual) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcCo2Warning=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcCo2Warning));
        stringBuffer.append("(" + DatcCo2Warning.valueToString(this.datcCo2Warning) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcIonClean=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcIonClean));
        stringBuffer.append("(" + DatcIonClean.valueToString(this.datcIonClean) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAdsDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAdsDisp));
        stringBuffer.append("(" + DatcAdsDisp.valueToString(this.datcAdsDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAutoDefogBlink=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAutoDefogBlink));
        stringBuffer.append("(" + DatcAutoDefogBlink.valueToString(this.datcAutoDefogBlink) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcBeepReq=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcBeepReq));
        stringBuffer.append("(" + DatcBeepReq.valueToString(this.datcBeepReq) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcSubBlowerDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcSubBlowerDisp));
        stringBuffer.append("(" + DatcSubBlowerDisp.valueToString(this.datcSubBlowerDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcPsModeDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPsModeDisp));
        stringBuffer.append("(" + DatcPsModeDisp.valueToString(this.datcPsModeDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcMainBlowerDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcMainBlowerDisp));
        stringBuffer.append("(" + DatcMainBlowerDisp.valueToString(this.datcMainBlowerDisp) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DatcPe03 datcPe03 = (DatcPe03) iVIMessage;
            if (datcPe03.datcTempUnit >= 0) {
                this.datcTempUnit = datcPe03.datcTempUnit;
            }
            if (datcPe03.datcModeDisp >= 0) {
                this.datcModeDisp = datcPe03.datcModeDisp;
            }
            if (datcPe03.datcChangeReqDisp >= 0) {
                this.datcChangeReqDisp = datcPe03.datcChangeReqDisp;
            }
            if (datcPe03.datcIntakeDisp >= 0) {
                this.datcIntakeDisp = datcPe03.datcIntakeDisp;
            }
            if (datcPe03.datcAutoDisp >= 0) {
                this.datcAutoDisp = datcPe03.datcAutoDisp;
            }
            if (datcPe03.datcClimateScnDisp >= 0) {
                this.datcClimateScnDisp = datcPe03.datcClimateScnDisp;
            }
            if (datcPe03.datcAqsDisp >= 0) {
                this.datcAqsDisp = datcPe03.datcAqsDisp;
            }
            if (datcPe03.datcAcDisp >= 0) {
                this.datcAcDisp = datcPe03.datcAcDisp;
            }
            if (datcPe03.datcOpSts >= 0) {
                this.datcOpSts = datcPe03.datcOpSts;
            }
            if (datcPe03.datcOffDisp >= 0) {
                this.datcOffDisp = datcPe03.datcOffDisp;
            }
            if (datcPe03.datcDualDisp >= 0) {
                this.datcDualDisp = datcPe03.datcDualDisp;
            }
            if (datcPe03.datcSmartVentDisp >= 0) {
                this.datcSmartVentDisp = datcPe03.datcSmartVentDisp;
            }
            if (datcPe03.datcFrDefLed >= 0) {
                this.datcFrDefLed = datcPe03.datcFrDefLed;
            }
            if (datcPe03.datcDriverOnlyDisp >= 0) {
                this.datcDriverOnlyDisp = datcPe03.datcDriverOnlyDisp;
            }
            if (datcPe03.datcRearManual >= 0) {
                this.datcRearManual = datcPe03.datcRearManual;
            }
            if (datcPe03.datcCo2Warning >= 0) {
                this.datcCo2Warning = datcPe03.datcCo2Warning;
            }
            if (datcPe03.datcIonClean >= 0) {
                this.datcIonClean = datcPe03.datcIonClean;
            }
            if (datcPe03.datcAdsDisp >= 0) {
                this.datcAdsDisp = datcPe03.datcAdsDisp;
            }
            if (datcPe03.datcAutoDefogBlink >= 0) {
                this.datcAutoDefogBlink = datcPe03.datcAutoDefogBlink;
            }
            if (datcPe03.datcBeepReq >= 0) {
                this.datcBeepReq = datcPe03.datcBeepReq;
            }
            if (datcPe03.datcSubBlowerDisp >= 0) {
                this.datcSubBlowerDisp = datcPe03.datcSubBlowerDisp;
            }
            if (datcPe03.datcPsModeDisp >= 0) {
                this.datcPsModeDisp = datcPe03.datcPsModeDisp;
            }
            if (datcPe03.datcMainBlowerDisp >= 0) {
                this.datcMainBlowerDisp = datcPe03.datcMainBlowerDisp;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.datcTempUnit);
        parcel.writeInt(this.datcModeDisp);
        parcel.writeInt(this.datcChangeReqDisp);
        parcel.writeInt(this.datcIntakeDisp);
        parcel.writeInt(this.datcAutoDisp);
        parcel.writeInt(this.datcClimateScnDisp);
        parcel.writeInt(this.datcAqsDisp);
        parcel.writeInt(this.datcAcDisp);
        parcel.writeInt(this.datcOpSts);
        parcel.writeInt(this.datcOffDisp);
        parcel.writeInt(this.datcDualDisp);
        parcel.writeInt(this.datcSmartVentDisp);
        parcel.writeInt(this.datcFrDefLed);
        parcel.writeInt(this.datcDriverOnlyDisp);
        parcel.writeInt(this.datcRearManual);
        parcel.writeInt(this.datcCo2Warning);
        parcel.writeInt(this.datcIonClean);
        parcel.writeInt(this.datcAdsDisp);
        parcel.writeInt(this.datcAutoDefogBlink);
        parcel.writeInt(this.datcBeepReq);
        parcel.writeInt(this.datcSubBlowerDisp);
        parcel.writeInt(this.datcPsModeDisp);
        parcel.writeInt(this.datcMainBlowerDisp);
    }
}
