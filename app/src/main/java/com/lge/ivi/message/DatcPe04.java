package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DatcPe04 extends IVIMessage {
    public int datcAqsLevelOut = -1;
    public int datcAutoDispPs = -1;
    public int datcCo2OnOffStatus = -1;
    public int datcDiagMode = -1;
    public int datcFrontBlwDispOsd = -1;
    public int datcFrontBlwDispPs = -1;
    public int datcFrontBlwDispPsOsd = -1;
    public int datcRearBlwDispOsd = -1;
    public int datcRearChangeReqDisp = -1;
    public int datcRearClimateScnDisp = -1;
    public int datcRearModeDisp = -1;
    public int datcRearModeDispOsd = -1;
    public int datcRearPsModeDisp = -1;
    public int datcRearPsModeDispOsd = -1;
    public int datcSelfDiagDisp = -1;
    public int datcVariant = -1;

    public static final class DatcAqsLevelOut {
        public static final int INVALID = 15;
        public static final int LEVEL1 = 1;
        public static final int LEVEL2 = 2;
        public static final int LEVEL3 = 3;
        public static final int LEVEL4 = 4;
        public static final int LEVEL5 = 5;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL1";
                case 2:
                    return "LEVEL2";
                case 3:
                    return "LEVEL3";
                case 4:
                    return "LEVEL4";
                case 5:
                    return "LEVEL5";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAutoDispPs {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f598ON = 1;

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

    public static final class DatcCo2OnOffStatus {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f599ON = 1;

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

    public static final class DatcDiagMode {
        public static final int DIAGNOSIS_CODE_DISPLAY = 1;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "DIAGNOSIS_CODE_DISPLAY";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcFrontBlwDispOsd {
        public static final int INVALID = 15;
        public static final int LEVEL_0 = 1;
        public static final int LEVEL_1 = 2;
        public static final int LEVEL_2 = 3;
        public static final int LEVEL_3 = 4;
        public static final int LEVEL_4 = 5;
        public static final int LEVEL_5 = 6;
        public static final int LEVEL_6 = 7;
        public static final int LEVEL_7 = 8;
        public static final int LEVEL_8 = 9;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL_0";
                case 2:
                    return "LEVEL_1";
                case 3:
                    return "LEVEL_2";
                case 4:
                    return "LEVEL_3";
                case 5:
                    return "LEVEL_4";
                case 6:
                    return "LEVEL_5";
                case 7:
                    return "LEVEL_6";
                case 8:
                    return "LEVEL_7";
                case 9:
                    return "LEVEL_8";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcFrontBlwDispPs {
        public static final int INVALID = 15;
        public static final int LEVEL_0 = 1;
        public static final int LEVEL_1 = 2;
        public static final int LEVEL_2 = 3;
        public static final int LEVEL_3 = 4;
        public static final int LEVEL_4 = 5;
        public static final int LEVEL_5 = 6;
        public static final int LEVEL_6 = 7;
        public static final int LEVEL_7 = 8;
        public static final int LEVEL_8 = 9;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL_0";
                case 2:
                    return "LEVEL_1";
                case 3:
                    return "LEVEL_2";
                case 4:
                    return "LEVEL_3";
                case 5:
                    return "LEVEL_4";
                case 6:
                    return "LEVEL_5";
                case 7:
                    return "LEVEL_6";
                case 8:
                    return "LEVEL_7";
                case 9:
                    return "LEVEL_8";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcFrontBlwDispPsOsd {
        public static final int INVALID = 15;
        public static final int LEVEL_0 = 1;
        public static final int LEVEL_1 = 2;
        public static final int LEVEL_2 = 3;
        public static final int LEVEL_3 = 4;
        public static final int LEVEL_4 = 5;
        public static final int LEVEL_5 = 6;
        public static final int LEVEL_6 = 7;
        public static final int LEVEL_7 = 8;
        public static final int LEVEL_8 = 9;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL_0";
                case 2:
                    return "LEVEL_1";
                case 3:
                    return "LEVEL_2";
                case 4:
                    return "LEVEL_3";
                case 5:
                    return "LEVEL_4";
                case 6:
                    return "LEVEL_5";
                case 7:
                    return "LEVEL_6";
                case 8:
                    return "LEVEL_7";
                case 9:
                    return "LEVEL_8";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearBlwDispOsd {
        public static final int INVALID = 15;
        public static final int LEVEL_0 = 1;
        public static final int LEVEL_1 = 2;
        public static final int LEVEL_2 = 3;
        public static final int LEVEL_3 = 4;
        public static final int LEVEL_4 = 5;
        public static final int LEVEL_5 = 6;
        public static final int LEVEL_6 = 7;
        public static final int LEVEL_7 = 8;
        public static final int LEVEL_8 = 9;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL_0";
                case 2:
                    return "LEVEL_1";
                case 3:
                    return "LEVEL_2";
                case 4:
                    return "LEVEL_3";
                case 5:
                    return "LEVEL_4";
                case 6:
                    return "LEVEL_5";
                case 7:
                    return "LEVEL_6";
                case 8:
                    return "LEVEL_7";
                case 9:
                    return "LEVEL_8";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearChangeReqDisp {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;
        public static final int USER_INPUT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "USER_INPUT";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearClimateScnDisp {
        public static final int ACTIVED = 1;
        public static final int DEACTIVED = 0;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVED";
                case 1:
                    return "ACTIVED";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearModeDisp {

        /* renamed from: BL */
        public static final int f600BL = 2;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int OFF = 0;
        public static final int VENT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VENT";
                case 2:
                    return "BL";
                case 3:
                    return "FLOOR";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearModeDispOsd {

        /* renamed from: BL */
        public static final int f601BL = 2;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int OFF = 0;
        public static final int VENT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VENT";
                case 2:
                    return "BL";
                case 3:
                    return "FLOOR";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearPsModeDisp {

        /* renamed from: BL */
        public static final int f602BL = 2;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int OFF = 0;
        public static final int VENT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VENT";
                case 2:
                    return "BL";
                case 3:
                    return "FLOOR";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearPsModeDispOsd {

        /* renamed from: BL */
        public static final int f603BL = 2;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int OFF = 0;
        public static final int VENT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "VENT";
                case 2:
                    return "BL";
                case 3:
                    return "FLOOR";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcSelfDiagDisp {
        public static final int INVALID = 255;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcVariant {
        public static final int DATC_DUAL_L = 41;
        public static final int DATC_DUAL_R = 9;
        public static final int DATC_L = 33;
        public static final int DATC_R = 1;
        public static final int DUAL_3Z_AUTO_L = 58;
        public static final int DUAL_3Z_MANUAL_L = 42;
        public static final int DUAL_3Z_MANUAL_R = 10;
        public static final int DUAL_3Z_REAR_AUTO_R = 26;
        public static final int DUAL_4Z_AUTO_L = 60;
        public static final int DUAL_4Z_MANUAL_L = 44;
        public static final int DUAL_4Z_MANUAL_R = 12;
        public static final int DUAL_4Z_REAR_AUTO_R = 28;
        public static final int FATC = 0;
        public static final int INVALID = 255;
        public static final int SINGLE_3Z_AUTO_L = 50;
        public static final int SINGLE_3Z_MANUAL_L = 34;
        public static final int SINGLE_3Z_MANUAL_R = 2;
        public static final int SINGLE_3Z_REAR_AUTO_R = 18;
        public static final int SINGLE_4Z_MANUAL_L = 36;
        public static final int SINGLE_4Z_MANUAL_R = 4;
        public static final int SINGLE_4Z_MODE_AUTO_L = 52;
        public static final int SINGLE_4Z_REAR_AUTO_R = 20;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FATC";
                case 1:
                    return "DATC_R";
                case 2:
                    return "SINGLE_3Z_MANUAL_R";
                case 4:
                    return "SINGLE_4Z_MANUAL_R";
                case 9:
                    return "DATC_DUAL_R";
                case 10:
                    return "DUAL_3Z_MANUAL_R";
                case 12:
                    return "DUAL_4Z_MANUAL_R";
                case 18:
                    return "SINGLE_3Z_REAR_AUTO_R";
                case 20:
                    return "SINGLE_4Z_REAR_AUTO_R";
                case 26:
                    return "DUAL_3Z_REAR_AUTO_R";
                case 28:
                    return "DUAL_4Z_REAR_AUTO_R";
                case 33:
                    return "DATC_L";
                case 34:
                    return "SINGLE_3Z_MANUAL_L";
                case 36:
                    return "SINGLE_4Z_MANUAL_L";
                case 41:
                    return "DATC_DUAL_L";
                case 42:
                    return "DUAL_3Z_MANUAL_L";
                case 44:
                    return "DUAL_4Z_MANUAL_L";
                case 50:
                    return "SINGLE_3Z_AUTO_L";
                case 52:
                    return "SINGLE_4Z_MODE_AUTO_L";
                case 58:
                    return "DUAL_3Z_AUTO_L";
                case 60:
                    return "DUAL_4Z_AUTO_L";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.datcCo2OnOffStatus & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcRearClimateScnDisp & 3) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcRearChangeReqDisp & 3) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcDiagMode & 3) << 0)));
        bArr[1] = (byte) (this.datcSelfDiagDisp & 255);
        bArr[2] = (byte) ((this.datcAqsLevelOut & 15) << 4);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.datcRearBlwDispOsd & 15) << 0)));
        bArr[3] = (byte) ((this.datcRearPsModeDisp & 15) << 4);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.datcRearModeDisp & 15) << 0)));
        bArr[4] = (byte) ((this.datcAutoDispPs & 3) << 6);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.datcFrontBlwDispPs & 15) << 0)));
        bArr[5] = (byte) ((this.datcRearPsModeDispOsd & 15) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.datcRearModeDispOsd & 15) << 0)));
        bArr[6] = (byte) ((this.datcFrontBlwDispPsOsd & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.datcFrontBlwDispOsd & 15) << 0)));
        bArr[7] = (byte) (this.datcVariant & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DATC_PE_04.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.datcCo2OnOffStatus = 3;
        this.datcRearClimateScnDisp = 3;
        this.datcRearChangeReqDisp = 3;
        this.datcDiagMode = 3;
        this.datcSelfDiagDisp = 255;
        this.datcAqsLevelOut = 15;
        this.datcRearBlwDispOsd = 15;
        this.datcRearPsModeDisp = 15;
        this.datcRearModeDisp = 15;
        this.datcAutoDispPs = 3;
        this.datcFrontBlwDispPs = 15;
        this.datcRearPsModeDispOsd = 15;
        this.datcRearModeDispOsd = 15;
        this.datcFrontBlwDispPsOsd = 15;
        this.datcFrontBlwDispOsd = 15;
        this.datcVariant = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DatcPe04", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.datcCo2OnOffStatus = (bArr[0] >>> 6) & 3;
        this.datcRearClimateScnDisp = (bArr[0] >>> 4) & 3;
        this.datcRearChangeReqDisp = (bArr[0] >>> 2) & 3;
        this.datcDiagMode = (bArr[0] >>> 0) & 3;
        this.datcSelfDiagDisp = (bArr[1] >>> 0) & 255;
        this.datcAqsLevelOut = (bArr[2] >>> 4) & 15;
        this.datcRearBlwDispOsd = (bArr[2] >>> 0) & 15;
        this.datcRearPsModeDisp = (bArr[3] >>> 4) & 15;
        this.datcRearModeDisp = (bArr[3] >>> 0) & 15;
        this.datcAutoDispPs = (bArr[4] >>> 6) & 3;
        this.datcFrontBlwDispPs = (bArr[4] >>> 0) & 15;
        this.datcRearPsModeDispOsd = (bArr[5] >>> 4) & 15;
        this.datcRearModeDispOsd = (bArr[5] >>> 0) & 15;
        this.datcFrontBlwDispPsOsd = (bArr[6] >>> 4) & 15;
        this.datcFrontBlwDispOsd = (bArr[6] >>> 0) & 15;
        this.datcVariant = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.datcCo2OnOffStatus = parcel.readInt();
        this.datcRearClimateScnDisp = parcel.readInt();
        this.datcRearChangeReqDisp = parcel.readInt();
        this.datcDiagMode = parcel.readInt();
        this.datcSelfDiagDisp = parcel.readInt();
        this.datcAqsLevelOut = parcel.readInt();
        this.datcRearBlwDispOsd = parcel.readInt();
        this.datcRearPsModeDisp = parcel.readInt();
        this.datcRearModeDisp = parcel.readInt();
        this.datcAutoDispPs = parcel.readInt();
        this.datcFrontBlwDispPs = parcel.readInt();
        this.datcRearPsModeDispOsd = parcel.readInt();
        this.datcRearModeDispOsd = parcel.readInt();
        this.datcFrontBlwDispPsOsd = parcel.readInt();
        this.datcFrontBlwDispOsd = parcel.readInt();
        this.datcVariant = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DatcPe04(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DATC_PE_04.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("datcCo2OnOffStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcCo2OnOffStatus));
        stringBuffer.append("(" + DatcCo2OnOffStatus.valueToString(this.datcCo2OnOffStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearClimateScnDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearClimateScnDisp));
        stringBuffer.append("(" + DatcRearClimateScnDisp.valueToString(this.datcRearClimateScnDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearChangeReqDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearChangeReqDisp));
        stringBuffer.append("(" + DatcRearChangeReqDisp.valueToString(this.datcRearChangeReqDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcDiagMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDiagMode));
        stringBuffer.append("(" + DatcDiagMode.valueToString(this.datcDiagMode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcSelfDiagDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcSelfDiagDisp));
        stringBuffer.append("(" + DatcSelfDiagDisp.valueToString(this.datcSelfDiagDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAqsLevelOut=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAqsLevelOut));
        stringBuffer.append("(" + DatcAqsLevelOut.valueToString(this.datcAqsLevelOut) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearBlwDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearBlwDispOsd));
        stringBuffer.append("(" + DatcRearBlwDispOsd.valueToString(this.datcRearBlwDispOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearPsModeDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearPsModeDisp));
        stringBuffer.append("(" + DatcRearPsModeDisp.valueToString(this.datcRearPsModeDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearModeDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearModeDisp));
        stringBuffer.append("(" + DatcRearModeDisp.valueToString(this.datcRearModeDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAutoDispPs=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAutoDispPs));
        stringBuffer.append("(" + DatcAutoDispPs.valueToString(this.datcAutoDispPs) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcFrontBlwDispPs=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcFrontBlwDispPs));
        stringBuffer.append("(" + DatcFrontBlwDispPs.valueToString(this.datcFrontBlwDispPs) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearPsModeDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearPsModeDispOsd));
        stringBuffer.append("(" + DatcRearPsModeDispOsd.valueToString(this.datcRearPsModeDispOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearModeDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearModeDispOsd));
        stringBuffer.append("(" + DatcRearModeDispOsd.valueToString(this.datcRearModeDispOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcFrontBlwDispPsOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcFrontBlwDispPsOsd));
        stringBuffer.append("(" + DatcFrontBlwDispPsOsd.valueToString(this.datcFrontBlwDispPsOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcFrontBlwDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcFrontBlwDispOsd));
        stringBuffer.append("(" + DatcFrontBlwDispOsd.valueToString(this.datcFrontBlwDispOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcVariant=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcVariant));
        stringBuffer.append("(" + DatcVariant.valueToString(this.datcVariant) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DatcPe04 datcPe04 = (DatcPe04) iVIMessage;
            if (datcPe04.datcCo2OnOffStatus >= 0) {
                this.datcCo2OnOffStatus = datcPe04.datcCo2OnOffStatus;
            }
            if (datcPe04.datcRearClimateScnDisp >= 0) {
                this.datcRearClimateScnDisp = datcPe04.datcRearClimateScnDisp;
            }
            if (datcPe04.datcRearChangeReqDisp >= 0) {
                this.datcRearChangeReqDisp = datcPe04.datcRearChangeReqDisp;
            }
            if (datcPe04.datcDiagMode >= 0) {
                this.datcDiagMode = datcPe04.datcDiagMode;
            }
            if (datcPe04.datcSelfDiagDisp >= 0) {
                this.datcSelfDiagDisp = datcPe04.datcSelfDiagDisp;
            }
            if (datcPe04.datcAqsLevelOut >= 0) {
                this.datcAqsLevelOut = datcPe04.datcAqsLevelOut;
            }
            if (datcPe04.datcRearBlwDispOsd >= 0) {
                this.datcRearBlwDispOsd = datcPe04.datcRearBlwDispOsd;
            }
            if (datcPe04.datcRearPsModeDisp >= 0) {
                this.datcRearPsModeDisp = datcPe04.datcRearPsModeDisp;
            }
            if (datcPe04.datcRearModeDisp >= 0) {
                this.datcRearModeDisp = datcPe04.datcRearModeDisp;
            }
            if (datcPe04.datcAutoDispPs >= 0) {
                this.datcAutoDispPs = datcPe04.datcAutoDispPs;
            }
            if (datcPe04.datcFrontBlwDispPs >= 0) {
                this.datcFrontBlwDispPs = datcPe04.datcFrontBlwDispPs;
            }
            if (datcPe04.datcRearPsModeDispOsd >= 0) {
                this.datcRearPsModeDispOsd = datcPe04.datcRearPsModeDispOsd;
            }
            if (datcPe04.datcRearModeDispOsd >= 0) {
                this.datcRearModeDispOsd = datcPe04.datcRearModeDispOsd;
            }
            if (datcPe04.datcFrontBlwDispPsOsd >= 0) {
                this.datcFrontBlwDispPsOsd = datcPe04.datcFrontBlwDispPsOsd;
            }
            if (datcPe04.datcFrontBlwDispOsd >= 0) {
                this.datcFrontBlwDispOsd = datcPe04.datcFrontBlwDispOsd;
            }
            if (datcPe04.datcVariant >= 0) {
                this.datcVariant = datcPe04.datcVariant;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.datcCo2OnOffStatus);
        parcel.writeInt(this.datcRearClimateScnDisp);
        parcel.writeInt(this.datcRearChangeReqDisp);
        parcel.writeInt(this.datcDiagMode);
        parcel.writeInt(this.datcSelfDiagDisp);
        parcel.writeInt(this.datcAqsLevelOut);
        parcel.writeInt(this.datcRearBlwDispOsd);
        parcel.writeInt(this.datcRearPsModeDisp);
        parcel.writeInt(this.datcRearModeDisp);
        parcel.writeInt(this.datcAutoDispPs);
        parcel.writeInt(this.datcFrontBlwDispPs);
        parcel.writeInt(this.datcRearPsModeDispOsd);
        parcel.writeInt(this.datcRearModeDispOsd);
        parcel.writeInt(this.datcFrontBlwDispPsOsd);
        parcel.writeInt(this.datcFrontBlwDispOsd);
        parcel.writeInt(this.datcVariant);
    }
}
