package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuGwP00 extends IVIMessage {
    public int cfTmuAirconCtr = -1;
    public int cfTmuAirconCtrCancel = -1;
    public int cfTmuAliveCnt1 = -1;
    public int cfTmuBfslp = -1;
    public int cfTmuCharCancel = -1;
    public int cfTmuChargeCtr = -1;
    // Defrost activate/deactivate?
    public int cfTmuDefrostCtr = -1;
    public int cfTmuFailConfirmed = -1;
    public int cfTmuIg3Rly = -1;
    public int cfTmuImmeCharData = -1;
    public int cfTmuImmeCharMode = -1;
    public int cfTmuRdy = -1;
    public int cfTmuReqRepCnd = -1;
    public int cfTmuSepzoneDisp = -1;
    public int cfTmuTempMd = -1;
    public int cfTmuTempSet = -1;
    public int cfTmuVehImmo = -1;
    public int cfTmuVehSld = -1;

    public static final class CfTmuAirconCtr {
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

    public static final class CfTmuAirconCtrCancel {
        public static final int AIR_CONDITIONER_CONTROL_CANCEL = 1;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "AIR_CONDITIONER_CONTROL_CANCEL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuBfslp {
        public static final int BEFORE_SLEEP = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "BEFORE_SLEEP";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuCharCancel {
        public static final int CHARGE_CONTROL_CANCEL = 1;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "CHARGE_CONTROL_CANCEL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuChargeCtr {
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

    public static final class CfTmuDefrostCtr {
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

    public static final class CfTmuFailConfirmed {
        public static final int CONFIRMED = 1;
        public static final int NOT_CONFIRMED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_CONFIRMED";
                case 1:
                    return "CONFIRMED";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuIg3Rly {
        public static final int IMMEDIATE = 3;
        public static final int MONITORING = 1;
        public static final int NONE = 0;
        public static final int RESERVATION = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "MONITORING";
                case 2:
                    return "RESERVATION";
                case 3:
                    return "IMMEDIATE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuImmeCharMode {
        public static final int FULL_CHARGE = 0;
        public static final int NONE = 3;
        public static final int POWER_CHARGE = 2;
        public static final int SOC_CHARGE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FULL_CHARGE";
                case 1:
                    return "SOC_CHARGE";
                case 2:
                    return "POWER_CHARGE";
                case 3:
                    return "NONE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuRdy {
        public static final int READY = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "READY";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuReqRepCnd {
        public static final int NORMAL_STATE = 0;
        public static final int REPROGRAMMING_COMPLETE = 2;
        public static final int REPROGRAMMING_REQUEST = 1;
        public static final int RESERVED = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL_STATE";
                case 1:
                    return "REPROGRAMMING_REQUEST";
                case 2:
                    return "REPROGRAMMING_COMPLETE";
                case 3:
                    return "RESERVED";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuSepzoneDisp {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f650ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuTempMd {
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

    public static final class CfTmuVehImmo {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f651ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfTmuVehSld {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f652ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfTmuChargeCtr & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuDefrostCtr & 1) << 6)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuTempMd & 1) << 5)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuAirconCtr & 1) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuReqRepCnd & 3) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuVehImmo & 1) << 1)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfTmuVehSld & 1) << 0)));
        bArr[1] = (byte) ((this.cfTmuTempSet >>> 8) & 255);
        bArr[2] = (byte) (((this.cfTmuTempSet >>> 0) & 255) << 0);
        bArr[3] = (byte) ((this.cfTmuImmeCharData & 63) << 2);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfTmuImmeCharMode & 3) << 0)));
        bArr[4] = (byte) ((this.cfTmuSepzoneDisp & 1) << 7);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfTmuAirconCtrCancel & 1) << 6)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfTmuFailConfirmed & 1) << 5)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfTmuCharCancel & 1) << 4)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfTmuBfslp & 1) << 3)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfTmuRdy & 1) << 2)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfTmuIg3Rly & 3) << 0)));
        bArr[5] = (byte) ((this.cfTmuAliveCnt1 & 15) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_GW_P_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfTmuChargeCtr = 0;
        this.cfTmuDefrostCtr = 0;
        this.cfTmuTempMd = 0;
        this.cfTmuAirconCtr = 0;
        this.cfTmuReqRepCnd = 0;
        this.cfTmuVehImmo = 0;
        this.cfTmuVehSld = 0;
        this.cfTmuTempSet = 0;
        this.cfTmuImmeCharData = 0;
        this.cfTmuImmeCharMode = 0;
        this.cfTmuSepzoneDisp = 0;
        this.cfTmuAirconCtrCancel = 0;
        this.cfTmuFailConfirmed = 0;
        this.cfTmuCharCancel = 0;
        this.cfTmuBfslp = 0;
        this.cfTmuRdy = 0;
        this.cfTmuIg3Rly = 0;
        this.cfTmuAliveCnt1 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuGwP00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfTmuChargeCtr = (bArr[0] >>> 7) & 1;
        this.cfTmuDefrostCtr = (bArr[0] >>> 6) & 1;
        this.cfTmuTempMd = (bArr[0] >>> 5) & 1;
        this.cfTmuAirconCtr = (bArr[0] >>> 4) & 1;
        this.cfTmuReqRepCnd = (bArr[0] >>> 2) & 3;
        this.cfTmuVehImmo = (bArr[0] >>> 1) & 1;
        this.cfTmuVehSld = (bArr[0] >>> 0) & 1;
        this.cfTmuTempSet = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.cfTmuImmeCharData = (bArr[3] >>> 2) & 63;
        this.cfTmuImmeCharMode = (bArr[3] >>> 0) & 3;
        this.cfTmuSepzoneDisp = (bArr[4] >>> 7) & 1;
        this.cfTmuAirconCtrCancel = (bArr[4] >>> 6) & 1;
        this.cfTmuFailConfirmed = (bArr[4] >>> 5) & 1;
        this.cfTmuCharCancel = (bArr[4] >>> 4) & 1;
        this.cfTmuBfslp = (bArr[4] >>> 3) & 1;
        this.cfTmuRdy = (bArr[4] >>> 2) & 1;
        this.cfTmuIg3Rly = (bArr[4] >>> 0) & 3;
        this.cfTmuAliveCnt1 = (bArr[5] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfTmuChargeCtr = parcel.readInt();
        this.cfTmuDefrostCtr = parcel.readInt();
        this.cfTmuTempMd = parcel.readInt();
        this.cfTmuAirconCtr = parcel.readInt();
        this.cfTmuReqRepCnd = parcel.readInt();
        this.cfTmuVehImmo = parcel.readInt();
        this.cfTmuVehSld = parcel.readInt();
        this.cfTmuTempSet = parcel.readInt();
        this.cfTmuImmeCharData = parcel.readInt();
        this.cfTmuImmeCharMode = parcel.readInt();
        this.cfTmuSepzoneDisp = parcel.readInt();
        this.cfTmuAirconCtrCancel = parcel.readInt();
        this.cfTmuFailConfirmed = parcel.readInt();
        this.cfTmuCharCancel = parcel.readInt();
        this.cfTmuBfslp = parcel.readInt();
        this.cfTmuRdy = parcel.readInt();
        this.cfTmuIg3Rly = parcel.readInt();
        this.cfTmuAliveCnt1 = parcel.readInt();
    }

    public HuGwP00 setCfTmuAirconCtr(int i) {
        this.cfTmuAirconCtr = i;
        return this;
    }

    public HuGwP00 setCfTmuAirconCtrCancel(int i) {
        this.cfTmuAirconCtrCancel = i;
        return this;
    }

    public HuGwP00 setCfTmuAliveCnt1(int i) {
        this.cfTmuAliveCnt1 = i;
        return this;
    }

    public HuGwP00 setCfTmuBfslp(int i) {
        this.cfTmuBfslp = i;
        return this;
    }

    public HuGwP00 setCfTmuCharCancel(int i) {
        this.cfTmuCharCancel = i;
        return this;
    }

    public HuGwP00 setCfTmuChargeCtr(int i) {
        this.cfTmuChargeCtr = i;
        return this;
    }

    public HuGwP00 setCfTmuDefrostCtr(int i) {
        this.cfTmuDefrostCtr = i;
        return this;
    }

    public HuGwP00 setCfTmuFailConfirmed(int i) {
        this.cfTmuFailConfirmed = i;
        return this;
    }

    public HuGwP00 setCfTmuIg3Rly(int i) {
        this.cfTmuIg3Rly = i;
        return this;
    }

    public HuGwP00 setCfTmuImmeCharData(int i) {
        this.cfTmuImmeCharData = i;
        return this;
    }

    public HuGwP00 setCfTmuImmeCharMode(int i) {
        this.cfTmuImmeCharMode = i;
        return this;
    }

    public HuGwP00 setCfTmuRdy(int i) {
        this.cfTmuRdy = i;
        return this;
    }

    public HuGwP00 setCfTmuReqRepCnd(int i) {
        this.cfTmuReqRepCnd = i;
        return this;
    }

    public HuGwP00 setCfTmuSepzoneDisp(int i) {
        this.cfTmuSepzoneDisp = i;
        return this;
    }

    public HuGwP00 setCfTmuTempMd(int i) {
        this.cfTmuTempMd = i;
        return this;
    }

    public HuGwP00 setCfTmuTempSet(int i) {
        this.cfTmuTempSet = i;
        return this;
    }

    public HuGwP00 setCfTmuVehImmo(int i) {
        this.cfTmuVehImmo = i;
        return this;
    }

    public HuGwP00 setCfTmuVehSld(int i) {
        this.cfTmuVehSld = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuGwP00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_GW_P_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfTmuChargeCtr=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuChargeCtr));
        stringBuffer.append("(" + CfTmuChargeCtr.valueToString(this.cfTmuChargeCtr) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuDefrostCtr=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuDefrostCtr));
        stringBuffer.append("(" + CfTmuDefrostCtr.valueToString(this.cfTmuDefrostCtr) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuTempMd=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuTempMd));
        stringBuffer.append("(" + CfTmuTempMd.valueToString(this.cfTmuTempMd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuAirconCtr=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuAirconCtr));
        stringBuffer.append("(" + CfTmuAirconCtr.valueToString(this.cfTmuAirconCtr) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuReqRepCnd=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuReqRepCnd));
        stringBuffer.append("(" + CfTmuReqRepCnd.valueToString(this.cfTmuReqRepCnd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuVehImmo=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuVehImmo));
        stringBuffer.append("(" + CfTmuVehImmo.valueToString(this.cfTmuVehImmo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuVehSld=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuVehSld));
        stringBuffer.append("(" + CfTmuVehSld.valueToString(this.cfTmuVehSld) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuTempSet=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuTempSet));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuImmeCharData=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuImmeCharData));
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuImmeCharMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuImmeCharMode));
        stringBuffer.append("(" + CfTmuImmeCharMode.valueToString(this.cfTmuImmeCharMode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuSepzoneDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuSepzoneDisp));
        stringBuffer.append("(" + CfTmuSepzoneDisp.valueToString(this.cfTmuSepzoneDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuAirconCtrCancel=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuAirconCtrCancel));
        stringBuffer.append("(" + CfTmuAirconCtrCancel.valueToString(this.cfTmuAirconCtrCancel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuFailConfirmed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuFailConfirmed));
        stringBuffer.append("(" + CfTmuFailConfirmed.valueToString(this.cfTmuFailConfirmed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuCharCancel=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuCharCancel));
        stringBuffer.append("(" + CfTmuCharCancel.valueToString(this.cfTmuCharCancel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuBfslp=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuBfslp));
        stringBuffer.append("(" + CfTmuBfslp.valueToString(this.cfTmuBfslp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuRdy=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuRdy));
        stringBuffer.append("(" + CfTmuRdy.valueToString(this.cfTmuRdy) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuIg3Rly=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuIg3Rly));
        stringBuffer.append("(" + CfTmuIg3Rly.valueToString(this.cfTmuIg3Rly) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTmuAliveCnt1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTmuAliveCnt1));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuGwP00 huGwP00 = (HuGwP00) iVIMessage;
            if (huGwP00.cfTmuChargeCtr >= 0) {
                this.cfTmuChargeCtr = huGwP00.cfTmuChargeCtr;
            }
            if (huGwP00.cfTmuDefrostCtr >= 0) {
                this.cfTmuDefrostCtr = huGwP00.cfTmuDefrostCtr;
            }
            if (huGwP00.cfTmuTempMd >= 0) {
                this.cfTmuTempMd = huGwP00.cfTmuTempMd;
            }
            if (huGwP00.cfTmuAirconCtr >= 0) {
                this.cfTmuAirconCtr = huGwP00.cfTmuAirconCtr;
            }
            if (huGwP00.cfTmuReqRepCnd >= 0) {
                this.cfTmuReqRepCnd = huGwP00.cfTmuReqRepCnd;
            }
            if (huGwP00.cfTmuVehImmo >= 0) {
                this.cfTmuVehImmo = huGwP00.cfTmuVehImmo;
            }
            if (huGwP00.cfTmuVehSld >= 0) {
                this.cfTmuVehSld = huGwP00.cfTmuVehSld;
            }
            if (huGwP00.cfTmuTempSet >= 0) {
                this.cfTmuTempSet = huGwP00.cfTmuTempSet;
            }
            if (huGwP00.cfTmuImmeCharData >= 0) {
                this.cfTmuImmeCharData = huGwP00.cfTmuImmeCharData;
            }
            if (huGwP00.cfTmuImmeCharMode >= 0) {
                this.cfTmuImmeCharMode = huGwP00.cfTmuImmeCharMode;
            }
            if (huGwP00.cfTmuSepzoneDisp >= 0) {
                this.cfTmuSepzoneDisp = huGwP00.cfTmuSepzoneDisp;
            }
            if (huGwP00.cfTmuAirconCtrCancel >= 0) {
                this.cfTmuAirconCtrCancel = huGwP00.cfTmuAirconCtrCancel;
            }
            if (huGwP00.cfTmuFailConfirmed >= 0) {
                this.cfTmuFailConfirmed = huGwP00.cfTmuFailConfirmed;
            }
            if (huGwP00.cfTmuCharCancel >= 0) {
                this.cfTmuCharCancel = huGwP00.cfTmuCharCancel;
            }
            if (huGwP00.cfTmuBfslp >= 0) {
                this.cfTmuBfslp = huGwP00.cfTmuBfslp;
            }
            if (huGwP00.cfTmuRdy >= 0) {
                this.cfTmuRdy = huGwP00.cfTmuRdy;
            }
            if (huGwP00.cfTmuIg3Rly >= 0) {
                this.cfTmuIg3Rly = huGwP00.cfTmuIg3Rly;
            }
            if (huGwP00.cfTmuAliveCnt1 >= 0) {
                this.cfTmuAliveCnt1 = huGwP00.cfTmuAliveCnt1;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfTmuChargeCtr);
        parcel.writeInt(this.cfTmuDefrostCtr);
        parcel.writeInt(this.cfTmuTempMd);
        parcel.writeInt(this.cfTmuAirconCtr);
        parcel.writeInt(this.cfTmuReqRepCnd);
        parcel.writeInt(this.cfTmuVehImmo);
        parcel.writeInt(this.cfTmuVehSld);
        parcel.writeInt(this.cfTmuTempSet);
        parcel.writeInt(this.cfTmuImmeCharData);
        parcel.writeInt(this.cfTmuImmeCharMode);
        parcel.writeInt(this.cfTmuSepzoneDisp);
        parcel.writeInt(this.cfTmuAirconCtrCancel);
        parcel.writeInt(this.cfTmuFailConfirmed);
        parcel.writeInt(this.cfTmuCharCancel);
        parcel.writeInt(this.cfTmuBfslp);
        parcel.writeInt(this.cfTmuRdy);
        parcel.writeInt(this.cfTmuIg3Rly);
        parcel.writeInt(this.cfTmuAliveCnt1);
    }
}
