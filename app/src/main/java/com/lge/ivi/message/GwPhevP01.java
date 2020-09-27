package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwPhevP01 extends IVIMessage {
    public int cfHcuProgCharSet1 = -1;
    public int cfHcuProgCharSet1Fri = -1;
    public int cfHcuProgCharSet1Mode = -1;
    public int cfHcuProgCharSet1Mon = -1;
    public int cfHcuProgCharSet1Sat = -1;
    public int cfHcuProgCharSet1StopOpt = -1;
    public int cfHcuProgCharSet1Sun = -1;
    public int cfHcuProgCharSet1Thu = -1;
    public int cfHcuProgCharSet1Tue = -1;
    public int cfHcuProgCharSet1Wed = -1;
    public int cfHcuProgCharSet4 = -1;
    public int cfHcuProgCharSet4Mon = -1;
    public int crHcuProgCharSet1StartHour = -1;
    public int crHcuProgCharSet1StartMin = -1;
    public int crHcuProgCharSet1StopData = -1;
    public int crHcuProgCharSet1StopHour = -1;
    public int crHcuProgCharSet1StopMin = -1;

    public static final class CfHcuProgCharSet1 {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Fri {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Mode {
        public static final int START_TIME = 3;
        public static final int START_TIME_AND_DATA = 2;
        public static final int START_TIME_ONLY = 0;
        public static final int STOP_TIME_ONLY = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "START_TIME_ONLY";
                case 1:
                    return "STOP_TIME_ONLY";
                case 2:
                    return "START_TIME_AND_DATA";
                case 3:
                    return "START_TIME";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Mon {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Sat {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1StopOpt {
        public static final int NONE = 3;
        public static final int POWER_BASED = 2;
        public static final int SOC_BASED = 1;
        public static final int TIME_BASED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "TIME_BASED";
                case 1:
                    return "SOC_BASED";
                case 2:
                    return "POWER_BASED";
                case 3:
                    return "NONE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Sun {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Thu {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Tue {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet1Wed {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet4 {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfHcuProgCharSet4Mon {
        public static final int NONE = 0;
        public static final int SET = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "SET";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.crHcuProgCharSet1StartMin & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.crHcuProgCharSet1StartHour & 31) << 0)));
        bArr[1] = (byte) ((this.crHcuProgCharSet1StopMin & 7) << 5);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.crHcuProgCharSet1StopHour & 31) << 0)));
        bArr[2] = (byte) ((this.crHcuProgCharSet1StopData & 63) << 2);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.cfHcuProgCharSet1StopOpt & 3) << 0)));
        bArr[3] = (byte) ((this.cfHcuProgCharSet4 & 1) << 7);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet4Mon & 1) << 6)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet1Sun & 1) << 5)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet1Mon & 1) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet1Tue & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet1Wed & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet1Thu & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cfHcuProgCharSet1Fri & 1) << 0)));
        bArr[4] = (byte) ((this.cfHcuProgCharSet1Sat & 1) << 7);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfHcuProgCharSet1 & 1) << 6)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfHcuProgCharSet1Mode & 3) << 3)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.GW_PHEV_P_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.crHcuProgCharSet1StartMin = 0;
        this.crHcuProgCharSet1StartHour = 0;
        this.crHcuProgCharSet1StopMin = 0;
        this.crHcuProgCharSet1StopHour = 0;
        this.crHcuProgCharSet1StopData = 0;
        this.cfHcuProgCharSet1StopOpt = 0;
        this.cfHcuProgCharSet4 = 0;
        this.cfHcuProgCharSet4Mon = 0;
        this.cfHcuProgCharSet1Sun = 0;
        this.cfHcuProgCharSet1Mon = 0;
        this.cfHcuProgCharSet1Tue = 0;
        this.cfHcuProgCharSet1Wed = 0;
        this.cfHcuProgCharSet1Thu = 0;
        this.cfHcuProgCharSet1Fri = 0;
        this.cfHcuProgCharSet1Sat = 0;
        this.cfHcuProgCharSet1 = 0;
        this.cfHcuProgCharSet1Mode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("GwPhevP01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.crHcuProgCharSet1StartMin = (bArr[0] >>> 5) & 7;
        this.crHcuProgCharSet1StartHour = (bArr[0] >>> 0) & 31;
        this.crHcuProgCharSet1StopMin = (bArr[1] >>> 5) & 7;
        this.crHcuProgCharSet1StopHour = (bArr[1] >>> 0) & 31;
        this.crHcuProgCharSet1StopData = (bArr[2] >>> 2) & 63;
        this.cfHcuProgCharSet1StopOpt = (bArr[2] >>> 0) & 3;
        this.cfHcuProgCharSet4 = (bArr[3] >>> 7) & 1;
        this.cfHcuProgCharSet4Mon = (bArr[3] >>> 6) & 1;
        this.cfHcuProgCharSet1Sun = (bArr[3] >>> 5) & 1;
        this.cfHcuProgCharSet1Mon = (bArr[3] >>> 4) & 1;
        this.cfHcuProgCharSet1Tue = (bArr[3] >>> 3) & 1;
        this.cfHcuProgCharSet1Wed = (bArr[3] >>> 2) & 1;
        this.cfHcuProgCharSet1Thu = (bArr[3] >>> 1) & 1;
        this.cfHcuProgCharSet1Fri = (bArr[3] >>> 0) & 1;
        this.cfHcuProgCharSet1Sat = (bArr[4] >>> 7) & 1;
        this.cfHcuProgCharSet1 = (bArr[4] >>> 6) & 1;
        this.cfHcuProgCharSet1Mode = (bArr[4] >>> 3) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.crHcuProgCharSet1StartMin = parcel.readInt();
        this.crHcuProgCharSet1StartHour = parcel.readInt();
        this.crHcuProgCharSet1StopMin = parcel.readInt();
        this.crHcuProgCharSet1StopHour = parcel.readInt();
        this.crHcuProgCharSet1StopData = parcel.readInt();
        this.cfHcuProgCharSet1StopOpt = parcel.readInt();
        this.cfHcuProgCharSet4 = parcel.readInt();
        this.cfHcuProgCharSet4Mon = parcel.readInt();
        this.cfHcuProgCharSet1Sun = parcel.readInt();
        this.cfHcuProgCharSet1Mon = parcel.readInt();
        this.cfHcuProgCharSet1Tue = parcel.readInt();
        this.cfHcuProgCharSet1Wed = parcel.readInt();
        this.cfHcuProgCharSet1Thu = parcel.readInt();
        this.cfHcuProgCharSet1Fri = parcel.readInt();
        this.cfHcuProgCharSet1Sat = parcel.readInt();
        this.cfHcuProgCharSet1 = parcel.readInt();
        this.cfHcuProgCharSet1Mode = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<GwPhevP01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.GW_PHEV_P_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("crHcuProgCharSet1StartMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuProgCharSet1StartMin));
        stringBuffer.append(", ");
        stringBuffer.append("crHcuProgCharSet1StartHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuProgCharSet1StartHour));
        stringBuffer.append(", ");
        stringBuffer.append("crHcuProgCharSet1StopMin=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuProgCharSet1StopMin));
        stringBuffer.append(", ");
        stringBuffer.append("crHcuProgCharSet1StopHour=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuProgCharSet1StopHour));
        stringBuffer.append(", ");
        stringBuffer.append("crHcuProgCharSet1StopData=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuProgCharSet1StopData));
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1StopOpt=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1StopOpt));
        stringBuffer.append("(" + CfHcuProgCharSet1StopOpt.valueToString(this.cfHcuProgCharSet1StopOpt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet4=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet4));
        stringBuffer.append("(" + CfHcuProgCharSet4.valueToString(this.cfHcuProgCharSet4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet4Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet4Mon));
        stringBuffer.append("(" + CfHcuProgCharSet4Mon.valueToString(this.cfHcuProgCharSet4Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Sun=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Sun));
        stringBuffer.append("(" + CfHcuProgCharSet1Sun.valueToString(this.cfHcuProgCharSet1Sun) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Mon=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Mon));
        stringBuffer.append("(" + CfHcuProgCharSet1Mon.valueToString(this.cfHcuProgCharSet1Mon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Tue=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Tue));
        stringBuffer.append("(" + CfHcuProgCharSet1Tue.valueToString(this.cfHcuProgCharSet1Tue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Wed=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Wed));
        stringBuffer.append("(" + CfHcuProgCharSet1Wed.valueToString(this.cfHcuProgCharSet1Wed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Thu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Thu));
        stringBuffer.append("(" + CfHcuProgCharSet1Thu.valueToString(this.cfHcuProgCharSet1Thu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Fri=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Fri));
        stringBuffer.append("(" + CfHcuProgCharSet1Fri.valueToString(this.cfHcuProgCharSet1Fri) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Sat=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Sat));
        stringBuffer.append("(" + CfHcuProgCharSet1Sat.valueToString(this.cfHcuProgCharSet1Sat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1));
        stringBuffer.append("(" + CfHcuProgCharSet1.valueToString(this.cfHcuProgCharSet1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfHcuProgCharSet1Mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfHcuProgCharSet1Mode));
        stringBuffer.append("(" + CfHcuProgCharSet1Mode.valueToString(this.cfHcuProgCharSet1Mode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            GwPhevP01 gwPhevP01 = (GwPhevP01) iVIMessage;
            if (gwPhevP01.crHcuProgCharSet1StartMin >= 0) {
                this.crHcuProgCharSet1StartMin = gwPhevP01.crHcuProgCharSet1StartMin;
            }
            if (gwPhevP01.crHcuProgCharSet1StartHour >= 0) {
                this.crHcuProgCharSet1StartHour = gwPhevP01.crHcuProgCharSet1StartHour;
            }
            if (gwPhevP01.crHcuProgCharSet1StopMin >= 0) {
                this.crHcuProgCharSet1StopMin = gwPhevP01.crHcuProgCharSet1StopMin;
            }
            if (gwPhevP01.crHcuProgCharSet1StopHour >= 0) {
                this.crHcuProgCharSet1StopHour = gwPhevP01.crHcuProgCharSet1StopHour;
            }
            if (gwPhevP01.crHcuProgCharSet1StopData >= 0) {
                this.crHcuProgCharSet1StopData = gwPhevP01.crHcuProgCharSet1StopData;
            }
            if (gwPhevP01.cfHcuProgCharSet1StopOpt >= 0) {
                this.cfHcuProgCharSet1StopOpt = gwPhevP01.cfHcuProgCharSet1StopOpt;
            }
            if (gwPhevP01.cfHcuProgCharSet4 >= 0) {
                this.cfHcuProgCharSet4 = gwPhevP01.cfHcuProgCharSet4;
            }
            if (gwPhevP01.cfHcuProgCharSet4Mon >= 0) {
                this.cfHcuProgCharSet4Mon = gwPhevP01.cfHcuProgCharSet4Mon;
            }
            if (gwPhevP01.cfHcuProgCharSet1Sun >= 0) {
                this.cfHcuProgCharSet1Sun = gwPhevP01.cfHcuProgCharSet1Sun;
            }
            if (gwPhevP01.cfHcuProgCharSet1Mon >= 0) {
                this.cfHcuProgCharSet1Mon = gwPhevP01.cfHcuProgCharSet1Mon;
            }
            if (gwPhevP01.cfHcuProgCharSet1Tue >= 0) {
                this.cfHcuProgCharSet1Tue = gwPhevP01.cfHcuProgCharSet1Tue;
            }
            if (gwPhevP01.cfHcuProgCharSet1Wed >= 0) {
                this.cfHcuProgCharSet1Wed = gwPhevP01.cfHcuProgCharSet1Wed;
            }
            if (gwPhevP01.cfHcuProgCharSet1Thu >= 0) {
                this.cfHcuProgCharSet1Thu = gwPhevP01.cfHcuProgCharSet1Thu;
            }
            if (gwPhevP01.cfHcuProgCharSet1Fri >= 0) {
                this.cfHcuProgCharSet1Fri = gwPhevP01.cfHcuProgCharSet1Fri;
            }
            if (gwPhevP01.cfHcuProgCharSet1Sat >= 0) {
                this.cfHcuProgCharSet1Sat = gwPhevP01.cfHcuProgCharSet1Sat;
            }
            if (gwPhevP01.cfHcuProgCharSet1 >= 0) {
                this.cfHcuProgCharSet1 = gwPhevP01.cfHcuProgCharSet1;
            }
            if (gwPhevP01.cfHcuProgCharSet1Mode >= 0) {
                this.cfHcuProgCharSet1Mode = gwPhevP01.cfHcuProgCharSet1Mode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.crHcuProgCharSet1StartMin);
        parcel.writeInt(this.crHcuProgCharSet1StartHour);
        parcel.writeInt(this.crHcuProgCharSet1StopMin);
        parcel.writeInt(this.crHcuProgCharSet1StopHour);
        parcel.writeInt(this.crHcuProgCharSet1StopData);
        parcel.writeInt(this.cfHcuProgCharSet1StopOpt);
        parcel.writeInt(this.cfHcuProgCharSet4);
        parcel.writeInt(this.cfHcuProgCharSet4Mon);
        parcel.writeInt(this.cfHcuProgCharSet1Sun);
        parcel.writeInt(this.cfHcuProgCharSet1Mon);
        parcel.writeInt(this.cfHcuProgCharSet1Tue);
        parcel.writeInt(this.cfHcuProgCharSet1Wed);
        parcel.writeInt(this.cfHcuProgCharSet1Thu);
        parcel.writeInt(this.cfHcuProgCharSet1Fri);
        parcel.writeInt(this.cfHcuProgCharSet1Sat);
        parcel.writeInt(this.cfHcuProgCharSet1);
        parcel.writeInt(this.cfHcuProgCharSet1Mode);
    }
}
