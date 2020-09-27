package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwPhevP00 extends IVIMessage {
    public int cfHcuEngCltClass = -1;
    public int cfHcuEngCltStat = -1;
    public int cfHcuEngTqCmdPc = -1;
    public int cfHcuHevRdy = -1;
    public int cfHcuMilReq = -1;
    public int cfHcuPTOperModForEcu = -1;
    public int cfHcuRdy = -1;
    public int cfHcuSlwDwnStat = -1;
    public int cfHcuStInhStat = -1;

    public static final class CfHcuEngCltClass {
        public static final int E_BRAKE = 3;
        public static final int GEAR_SHIFT = 4;
        public static final int LAUNCH = 1;
        public static final int MAP_CHECK = 5;
        public static final int NONE = 0;
        public static final int SYNC = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "LAUNCH";
                case 2:
                    return "SYNC";
                case 3:
                    return "E_BRAKE";
                case 4:
                    return "GEAR_SHIFT";
                case 5:
                    return "MAP_CHECK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuEngCltStat {
        public static final int LOCK = 2;
        public static final int OPEN = 0;
        public static final int SLIP = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OPEN";
                case 1:
                    return "SLIP";
                case 2:
                    return "LOCK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuHevRdy {
        public static final int DRIVABLE = 1;
        public static final int NOT_READY = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_READY";
                case 1:
                    return "DRIVABLE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuMilReq {
        public static final int MIL_ON_REQUEST = 1;
        public static final int NOT_REQUEST = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_REQUEST";
                case 1:
                    return "MIL_ON_REQUEST";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuPTOperModForEcu {
        public static final int ENG_PASSIVE = 1;
        public static final int ENG_STOP = 0;
        public static final int FULL_LOAD = 4;
        public static final int IDLE = 2;
        public static final int PART_LOAD = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ENG_STOP";
                case 1:
                    return "ENG_PASSIVE";
                case 2:
                    return "IDLE";
                case 3:
                    return "PART_LOAD";
                case 4:
                    return "FULL_LOAD";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuRdy {
        public static final int CTRL_BOARD_RDY = 1;
        public static final int NOT_READY = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_READY";
                case 1:
                    return "CTRL_BOARD_RDY";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuSlwDwnStat {
        public static final int NONE = 0;
        public static final int SLOWDOWN_STATE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SLOWDOWN_STATE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuStInhStat {
        public static final int NONE = 0;
        public static final int START_INHIBIT_STAT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "START_INHIBIT_STAT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfHcuMilReq & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cfHcuEngCltStat & 7) << 2)));
        bArr[1] = (byte) (this.cfHcuEngTqCmdPc & 255);
        bArr[2] = (byte) ((this.cfHcuEngCltClass & 7) << 3);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.cfHcuPTOperModForEcu & 7) << 0)));
        bArr[3] = (byte) ((this.cfHcuHevRdy & 1) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuStInhStat & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuSlwDwnStat & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuRdy & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.GW_PHEV_P_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfHcuMilReq = 0;
        this.cfHcuEngCltStat = 0;
        this.cfHcuEngTqCmdPc = 0;
        this.cfHcuEngCltClass = 0;
        this.cfHcuPTOperModForEcu = 0;
        this.cfHcuHevRdy = 0;
        this.cfHcuStInhStat = 0;
        this.cfHcuSlwDwnStat = 0;
        this.cfHcuRdy = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("GwPhevP00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfHcuMilReq = (bArr[0] >>> 7) & 1;
        this.cfHcuEngCltStat = (bArr[0] >>> 2) & 7;
        this.cfHcuEngTqCmdPc = (bArr[1] >>> 0) & 255;
        this.cfHcuEngCltClass = (bArr[2] >>> 3) & 7;
        this.cfHcuPTOperModForEcu = (bArr[2] >>> 0) & 7;
        this.cfHcuHevRdy = (bArr[3] >>> 6) & 1;
        this.cfHcuStInhStat = (bArr[3] >>> 3) & 1;
        this.cfHcuSlwDwnStat = (bArr[3] >>> 2) & 1;
        this.cfHcuRdy = (bArr[3] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfHcuMilReq = parcel.readInt();
        this.cfHcuEngCltStat = parcel.readInt();
        this.cfHcuEngTqCmdPc = parcel.readInt();
        this.cfHcuEngCltClass = parcel.readInt();
        this.cfHcuPTOperModForEcu = parcel.readInt();
        this.cfHcuHevRdy = parcel.readInt();
        this.cfHcuStInhStat = parcel.readInt();
        this.cfHcuSlwDwnStat = parcel.readInt();
        this.cfHcuRdy = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<GwPhevP00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.GW_PHEV_P_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfHcuMilReq=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuMilReq));
        stringBuffer.append("(" + CfHcuMilReq.valueToString(this.cfHcuMilReq) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuEngCltStat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuEngCltStat));
        stringBuffer.append("(" + CfHcuEngCltStat.valueToString(this.cfHcuEngCltStat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuEngTqCmdPc=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuEngTqCmdPc));
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuEngCltClass=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuEngCltClass));
        stringBuffer.append("(" + CfHcuEngCltClass.valueToString(this.cfHcuEngCltClass) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuPTOperModForEcu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuPTOperModForEcu));
        stringBuffer.append("(" + CfHcuPTOperModForEcu.valueToString(this.cfHcuPTOperModForEcu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuHevRdy=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuHevRdy));
        stringBuffer.append("(" + CfHcuHevRdy.valueToString(this.cfHcuHevRdy) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuStInhStat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuStInhStat));
        stringBuffer.append("(" + CfHcuStInhStat.valueToString(this.cfHcuStInhStat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuSlwDwnStat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuSlwDwnStat));
        stringBuffer.append("(" + CfHcuSlwDwnStat.valueToString(this.cfHcuSlwDwnStat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuRdy=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuRdy));
        stringBuffer.append("(" + CfHcuRdy.valueToString(this.cfHcuRdy) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            GwPhevP00 gwPhevP00 = (GwPhevP00) iVIMessage;
            if (gwPhevP00.cfHcuMilReq >= 0) {
                this.cfHcuMilReq = gwPhevP00.cfHcuMilReq;
            }
            if (gwPhevP00.cfHcuEngCltStat >= 0) {
                this.cfHcuEngCltStat = gwPhevP00.cfHcuEngCltStat;
            }
            if (gwPhevP00.cfHcuEngTqCmdPc >= 0) {
                this.cfHcuEngTqCmdPc = gwPhevP00.cfHcuEngTqCmdPc;
            }
            if (gwPhevP00.cfHcuEngCltClass >= 0) {
                this.cfHcuEngCltClass = gwPhevP00.cfHcuEngCltClass;
            }
            if (gwPhevP00.cfHcuPTOperModForEcu >= 0) {
                this.cfHcuPTOperModForEcu = gwPhevP00.cfHcuPTOperModForEcu;
            }
            if (gwPhevP00.cfHcuHevRdy >= 0) {
                this.cfHcuHevRdy = gwPhevP00.cfHcuHevRdy;
            }
            if (gwPhevP00.cfHcuStInhStat >= 0) {
                this.cfHcuStInhStat = gwPhevP00.cfHcuStInhStat;
            }
            if (gwPhevP00.cfHcuSlwDwnStat >= 0) {
                this.cfHcuSlwDwnStat = gwPhevP00.cfHcuSlwDwnStat;
            }
            if (gwPhevP00.cfHcuRdy >= 0) {
                this.cfHcuRdy = gwPhevP00.cfHcuRdy;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfHcuMilReq);
        parcel.writeInt(this.cfHcuEngCltStat);
        parcel.writeInt(this.cfHcuEngTqCmdPc);
        parcel.writeInt(this.cfHcuEngCltClass);
        parcel.writeInt(this.cfHcuPTOperModForEcu);
        parcel.writeInt(this.cfHcuHevRdy);
        parcel.writeInt(this.cfHcuStInhStat);
        parcel.writeInt(this.cfHcuSlwDwnStat);
        parcel.writeInt(this.cfHcuRdy);
    }
}
