package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DatcPe05 extends IVIMessage {
    public int datcAcDispOsd = -1;
    public int datcAdsOnOffStatus = -1;
    public int datcAltL = -1;
    public int datcCarInfo = -1;
    public int datcDrSeatWarmerDisp = -1;
    public int datcDrVentSeatDisp = -1;
    public int datcLowFuelWarn = -1;
    public int datcModeDispOsd = -1;
    public int datcParkingBrake = -1;
    public int datcPsModeDispOsd = -1;
    public int datcPsSeatWarmerDisp = -1;
    public int datcPsVentSeatDisp = -1;
    public int datcPwrInfo = -1;
    public int datcRearAutoDisp = -1;
    public int datcRearBlowerDisp = -1;
    public int datcRearDispCtrl = -1;
    public int datcRearDrModeDisp = -1;
    public int datcRearOffDisp = -1;
    public int datcRrDefLed = -1;
    public int datcSmartVentOnOffStatus = -1;
    public int datcSyncDisp = -1;

    public static final class DatcAcDispOsd {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f604ON = 1;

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

    public static final class DatcAdsOnOffStatus {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f605ON = 1;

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

    public static final class DatcAltL {
        public static final int INVALID = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f606ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcCarInfo {
        public static final int INVALID = 2;
        public static final int SEDAN = 1;
        public static final int WAGON = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "WAGON";
                case 1:
                    return "SEDAN";
                case 2:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcDrSeatWarmerDisp {
        public static final int INITIAL = 0;
        public static final int INVALID = 7;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int OFF = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "OFF";
                case 2:
                    return "LEVEL1";
                case 3:
                    return "LEVEL2";
                case 4:
                    return "LEVEL3";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcDrVentSeatDisp {
        public static final int INITIAL = 0;
        public static final int INVALID = 7;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int OFF = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "OFF";
                case 2:
                    return "LEVEL1";
                case 3:
                    return "LEVEL2";
                case 4:
                    return "LEVEL3";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcLowFuelWarn {
        public static final int INVALID = 3;
        public static final int LOW_FUEL_WARNING = 1;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LOW_FUEL_WARNING";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcModeDispOsd {
        public static final int AUTO_DEFOG = 6;

        /* renamed from: BL */
        public static final int f607BL = 2;
        public static final int DEF = 5;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int MIX = 4;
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
                case 4:
                    return "MIX";
                case 5:
                    return "DEF";
                case 6:
                    return "AUTO_DEFOG";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcParkingBrake {
        public static final int INVALID = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f608ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcPsModeDispOsd {
        public static final int AUTO_DEFOG = 6;

        /* renamed from: BL */
        public static final int f609BL = 2;
        public static final int DEF = 5;
        public static final int FLOOR = 3;
        public static final int INVALID = 15;
        public static final int MIX = 4;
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
                case 4:
                    return "MIX";
                case 5:
                    return "DEF";
                case 6:
                    return "AUTO_DEFOG";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcPsSeatWarmerDisp {
        public static final int INITIAL = 0;
        public static final int INVALID = 7;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int OFF = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "OFF";
                case 2:
                    return "LEVEL1";
                case 3:
                    return "LEVEL2";
                case 4:
                    return "LEVEL3";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcPsVentSeatDisp {
        public static final int INITIAL = 0;
        public static final int INVALID = 7;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int OFF = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "OFF";
                case 2:
                    return "LEVEL1";
                case 3:
                    return "LEVEL2";
                case 4:
                    return "LEVEL3";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcPwrInfo {
        public static final int IGN = 3;
        public static final int INVALID = 15;
        public static final int INVALID1 = 1;
        public static final int INVALID2 = 2;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "INVALID1";
                case 2:
                    return "INVALID2";
                case 3:
                    return "IGN";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearAutoDisp {
        public static final int AUTO_OFF = 0;
        public static final int AUTO_ON = 1;
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "AUTO_OFF";
                case 1:
                    return "AUTO_ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearBlowerDisp {
        public static final int INVALID = 15;
        public static final int LEVEL1 = 2;
        public static final int LEVEL2 = 3;
        public static final int LEVEL3 = 4;
        public static final int LEVEL4 = 5;
        public static final int LEVEL5 = 6;
        public static final int LEVEL6 = 7;
        public static final int LEVEL7 = 8;
        public static final int LEVEL8 = 9;
        public static final int LEVEL_0 = 1;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL_0";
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

    public static final class DatcRearDispCtrl {
        public static final int INITIAL = 0;
        public static final int INVALID = 15;
        public static final int REAR_DISPLAY_OFF = 2;
        public static final int REAR_DISPLAY_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "REAR_DISPLAY_ON";
                case 2:
                    return "REAR_DISPLAY_OFF";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRearDrModeDisp {

        /* renamed from: BL */
        public static final int f610BL = 2;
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

    public static final class DatcRearOffDisp {
        public static final int INVALID = 3;
        public static final int NORMAL_MODE = 1;
        public static final int OFF = 0;
        public static final int OFF_DISPLAY = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "NORMAL_MODE";
                case 2:
                    return "OFF_DISPLAY";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcRrDefLed {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f611ON = 1;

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

    public static final class DatcSmartVentOnOffStatus {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f612ON = 1;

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

    public static final class DatcSyncDisp {
        public static final int INITIAL = 0;
        public static final int INVALID = 15;
        public static final int SYNC_OFF = 2;
        public static final int SYNC_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INITIAL";
                case 1:
                    return "SYNC_ON";
                case 2:
                    return "SYNC_OFF";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.datcCarInfo & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcAltL & 3) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcPwrInfo & 15) << 0)));
        bArr[1] = (byte) ((this.datcRearAutoDisp & 3) << 6);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.datcRearOffDisp & 3) << 4)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.datcLowFuelWarn & 3) << 2)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.datcParkingBrake & 3) << 0)));
        bArr[2] = (byte) ((this.datcDrSeatWarmerDisp & 7) << 4);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.datcRearBlowerDisp & 15) << 0)));
        bArr[3] = (byte) ((this.datcRearDispCtrl & 15) << 4);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.datcSyncDisp & 15) << 0)));
        bArr[4] = (byte) ((this.datcPsSeatWarmerDisp & 7) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.datcRearDrModeDisp & 15) << 0)));
        bArr[5] = (byte) ((this.datcPsVentSeatDisp & 7) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.datcDrVentSeatDisp & 7) << 0)));
        bArr[6] = (byte) ((this.datcAcDispOsd & 3) << 6);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.datcAdsOnOffStatus & 3) << 4)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.datcSmartVentOnOffStatus & 3) << 2)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.datcRrDefLed & 3) << 0)));
        bArr[7] = (byte) ((this.datcModeDispOsd & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.datcPsModeDispOsd & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DATC_PE_05.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.datcCarInfo = 2;
        this.datcAltL = 2;
        this.datcPwrInfo = 15;
        this.datcRearAutoDisp = 3;
        this.datcRearOffDisp = 3;
        this.datcLowFuelWarn = 3;
        this.datcParkingBrake = 2;
        this.datcDrSeatWarmerDisp = 7;
        this.datcRearBlowerDisp = 15;
        this.datcRearDispCtrl = 15;
        this.datcSyncDisp = 15;
        this.datcPsSeatWarmerDisp = 7;
        this.datcRearDrModeDisp = 15;
        this.datcPsVentSeatDisp = 7;
        this.datcDrVentSeatDisp = 7;
        this.datcAcDispOsd = 3;
        this.datcAdsOnOffStatus = 3;
        this.datcSmartVentOnOffStatus = 3;
        this.datcRrDefLed = 3;
        this.datcModeDispOsd = 15;
        this.datcPsModeDispOsd = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DatcPe05", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.datcCarInfo = (bArr[0] >>> 6) & 3;
        this.datcAltL = (bArr[0] >>> 4) & 3;
        this.datcPwrInfo = (bArr[0] >>> 0) & 15;
        this.datcRearAutoDisp = (bArr[1] >>> 6) & 3;
        this.datcRearOffDisp = (bArr[1] >>> 4) & 3;
        this.datcLowFuelWarn = (bArr[1] >>> 2) & 3;
        this.datcParkingBrake = (bArr[1] >>> 0) & 3;
        this.datcDrSeatWarmerDisp = (bArr[2] >>> 4) & 7;
        this.datcRearBlowerDisp = (bArr[2] >>> 0) & 15;
        this.datcRearDispCtrl = (bArr[3] >>> 4) & 15;
        this.datcSyncDisp = (bArr[3] >>> 0) & 15;
        this.datcPsSeatWarmerDisp = (bArr[4] >>> 4) & 7;
        this.datcRearDrModeDisp = (bArr[4] >>> 0) & 15;
        this.datcPsVentSeatDisp = (bArr[5] >>> 4) & 7;
        this.datcDrVentSeatDisp = (bArr[5] >>> 0) & 7;
        this.datcAcDispOsd = (bArr[6] >>> 6) & 3;
        this.datcAdsOnOffStatus = (bArr[6] >>> 4) & 3;
        this.datcSmartVentOnOffStatus = (bArr[6] >>> 2) & 3;
        this.datcRrDefLed = (bArr[6] >>> 0) & 3;
        this.datcModeDispOsd = (bArr[7] >>> 4) & 15;
        this.datcPsModeDispOsd = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.datcCarInfo = parcel.readInt();
        this.datcAltL = parcel.readInt();
        this.datcPwrInfo = parcel.readInt();
        this.datcRearAutoDisp = parcel.readInt();
        this.datcRearOffDisp = parcel.readInt();
        this.datcLowFuelWarn = parcel.readInt();
        this.datcParkingBrake = parcel.readInt();
        this.datcDrSeatWarmerDisp = parcel.readInt();
        this.datcRearBlowerDisp = parcel.readInt();
        this.datcRearDispCtrl = parcel.readInt();
        this.datcSyncDisp = parcel.readInt();
        this.datcPsSeatWarmerDisp = parcel.readInt();
        this.datcRearDrModeDisp = parcel.readInt();
        this.datcPsVentSeatDisp = parcel.readInt();
        this.datcDrVentSeatDisp = parcel.readInt();
        this.datcAcDispOsd = parcel.readInt();
        this.datcAdsOnOffStatus = parcel.readInt();
        this.datcSmartVentOnOffStatus = parcel.readInt();
        this.datcRrDefLed = parcel.readInt();
        this.datcModeDispOsd = parcel.readInt();
        this.datcPsModeDispOsd = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DatcPe05(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DATC_PE_05.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("datcCarInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcCarInfo));
        stringBuffer.append("(" + DatcCarInfo.valueToString(this.datcCarInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAltL=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAltL));
        stringBuffer.append("(" + DatcAltL.valueToString(this.datcAltL) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcPwrInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPwrInfo));
        stringBuffer.append("(" + DatcPwrInfo.valueToString(this.datcPwrInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearAutoDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearAutoDisp));
        stringBuffer.append("(" + DatcRearAutoDisp.valueToString(this.datcRearAutoDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearOffDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearOffDisp));
        stringBuffer.append("(" + DatcRearOffDisp.valueToString(this.datcRearOffDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcLowFuelWarn=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcLowFuelWarn));
        stringBuffer.append("(" + DatcLowFuelWarn.valueToString(this.datcLowFuelWarn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcParkingBrake=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcParkingBrake));
        stringBuffer.append("(" + DatcParkingBrake.valueToString(this.datcParkingBrake) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcDrSeatWarmerDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDrSeatWarmerDisp));
        stringBuffer.append("(" + DatcDrSeatWarmerDisp.valueToString(this.datcDrSeatWarmerDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearBlowerDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearBlowerDisp));
        stringBuffer.append("(" + DatcRearBlowerDisp.valueToString(this.datcRearBlowerDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearDispCtrl=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearDispCtrl));
        stringBuffer.append("(" + DatcRearDispCtrl.valueToString(this.datcRearDispCtrl) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcSyncDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcSyncDisp));
        stringBuffer.append("(" + DatcSyncDisp.valueToString(this.datcSyncDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcPsSeatWarmerDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPsSeatWarmerDisp));
        stringBuffer.append("(" + DatcPsSeatWarmerDisp.valueToString(this.datcPsSeatWarmerDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRearDrModeDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearDrModeDisp));
        stringBuffer.append("(" + DatcRearDrModeDisp.valueToString(this.datcRearDrModeDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcPsVentSeatDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPsVentSeatDisp));
        stringBuffer.append("(" + DatcPsVentSeatDisp.valueToString(this.datcPsVentSeatDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcDrVentSeatDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDrVentSeatDisp));
        stringBuffer.append("(" + DatcDrVentSeatDisp.valueToString(this.datcDrVentSeatDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAcDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAcDispOsd));
        stringBuffer.append("(" + DatcAcDispOsd.valueToString(this.datcAcDispOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAdsOnOffStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAdsOnOffStatus));
        stringBuffer.append("(" + DatcAdsOnOffStatus.valueToString(this.datcAdsOnOffStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcSmartVentOnOffStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcSmartVentOnOffStatus));
        stringBuffer.append("(" + DatcSmartVentOnOffStatus.valueToString(this.datcSmartVentOnOffStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcRrDefLed=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRrDefLed));
        stringBuffer.append("(" + DatcRrDefLed.valueToString(this.datcRrDefLed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcModeDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcModeDispOsd));
        stringBuffer.append("(" + DatcModeDispOsd.valueToString(this.datcModeDispOsd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcPsModeDispOsd=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPsModeDispOsd));
        stringBuffer.append("(" + DatcPsModeDispOsd.valueToString(this.datcPsModeDispOsd) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DatcPe05 datcPe05 = (DatcPe05) iVIMessage;
            if (datcPe05.datcCarInfo >= 0) {
                this.datcCarInfo = datcPe05.datcCarInfo;
            }
            if (datcPe05.datcAltL >= 0) {
                this.datcAltL = datcPe05.datcAltL;
            }
            if (datcPe05.datcPwrInfo >= 0) {
                this.datcPwrInfo = datcPe05.datcPwrInfo;
            }
            if (datcPe05.datcRearAutoDisp >= 0) {
                this.datcRearAutoDisp = datcPe05.datcRearAutoDisp;
            }
            if (datcPe05.datcRearOffDisp >= 0) {
                this.datcRearOffDisp = datcPe05.datcRearOffDisp;
            }
            if (datcPe05.datcLowFuelWarn >= 0) {
                this.datcLowFuelWarn = datcPe05.datcLowFuelWarn;
            }
            if (datcPe05.datcParkingBrake >= 0) {
                this.datcParkingBrake = datcPe05.datcParkingBrake;
            }
            if (datcPe05.datcDrSeatWarmerDisp >= 0) {
                this.datcDrSeatWarmerDisp = datcPe05.datcDrSeatWarmerDisp;
            }
            if (datcPe05.datcRearBlowerDisp >= 0) {
                this.datcRearBlowerDisp = datcPe05.datcRearBlowerDisp;
            }
            if (datcPe05.datcRearDispCtrl >= 0) {
                this.datcRearDispCtrl = datcPe05.datcRearDispCtrl;
            }
            if (datcPe05.datcSyncDisp >= 0) {
                this.datcSyncDisp = datcPe05.datcSyncDisp;
            }
            if (datcPe05.datcPsSeatWarmerDisp >= 0) {
                this.datcPsSeatWarmerDisp = datcPe05.datcPsSeatWarmerDisp;
            }
            if (datcPe05.datcRearDrModeDisp >= 0) {
                this.datcRearDrModeDisp = datcPe05.datcRearDrModeDisp;
            }
            if (datcPe05.datcPsVentSeatDisp >= 0) {
                this.datcPsVentSeatDisp = datcPe05.datcPsVentSeatDisp;
            }
            if (datcPe05.datcDrVentSeatDisp >= 0) {
                this.datcDrVentSeatDisp = datcPe05.datcDrVentSeatDisp;
            }
            if (datcPe05.datcAcDispOsd >= 0) {
                this.datcAcDispOsd = datcPe05.datcAcDispOsd;
            }
            if (datcPe05.datcAdsOnOffStatus >= 0) {
                this.datcAdsOnOffStatus = datcPe05.datcAdsOnOffStatus;
            }
            if (datcPe05.datcSmartVentOnOffStatus >= 0) {
                this.datcSmartVentOnOffStatus = datcPe05.datcSmartVentOnOffStatus;
            }
            if (datcPe05.datcRrDefLed >= 0) {
                this.datcRrDefLed = datcPe05.datcRrDefLed;
            }
            if (datcPe05.datcModeDispOsd >= 0) {
                this.datcModeDispOsd = datcPe05.datcModeDispOsd;
            }
            if (datcPe05.datcPsModeDispOsd >= 0) {
                this.datcPsModeDispOsd = datcPe05.datcPsModeDispOsd;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.datcCarInfo);
        parcel.writeInt(this.datcAltL);
        parcel.writeInt(this.datcPwrInfo);
        parcel.writeInt(this.datcRearAutoDisp);
        parcel.writeInt(this.datcRearOffDisp);
        parcel.writeInt(this.datcLowFuelWarn);
        parcel.writeInt(this.datcParkingBrake);
        parcel.writeInt(this.datcDrSeatWarmerDisp);
        parcel.writeInt(this.datcRearBlowerDisp);
        parcel.writeInt(this.datcRearDispCtrl);
        parcel.writeInt(this.datcSyncDisp);
        parcel.writeInt(this.datcPsSeatWarmerDisp);
        parcel.writeInt(this.datcRearDrModeDisp);
        parcel.writeInt(this.datcPsVentSeatDisp);
        parcel.writeInt(this.datcDrVentSeatDisp);
        parcel.writeInt(this.datcAcDispOsd);
        parcel.writeInt(this.datcAdsOnOffStatus);
        parcel.writeInt(this.datcSmartVentOnOffStatus);
        parcel.writeInt(this.datcRrDefLed);
        parcel.writeInt(this.datcModeDispOsd);
        parcel.writeInt(this.datcPsModeDispOsd);
    }
}
