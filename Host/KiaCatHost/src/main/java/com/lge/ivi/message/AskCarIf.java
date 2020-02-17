package com.lge.ivi.message;

import com.lge.ivi.Parcel;
import com.lge.ivi.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AskCarIf extends IVIMessage {
		//registerIVIMessageListener(new {eIVIMessage.ASK_CAR_IF.getID(eIVIMessage.GW_EV_PE_00.getIeIVIMessage.GW_EV_P_02.getID(eIVIMessage.GW_EV_P_03.getID(eIVIMessage.GW_EV_P_04.getID(eIVIMessage.GW_EV_P_05.getID(), eIVIMessage.GW_EV_P_06.getID(), eIVIMessage.DATC_PE_03.getID(), eIVIMessage.ETC_STATUS_CHANGE_EVENT.getID()}, this.f1424j);
    public int alt = -1;
    public int amp = -1;
    public int autoLight = -1;
    public int autolightDet = -1;
    public int aux = -1;
    public int avm = -1;
    public int bvDetect = -1;
    public int camPower = -1;
    public int canIf2 = -1;
    public int cdInsert = -1;
    public int clu = -1;
    public int datc = -1;
    public int door = -1;
    public int ign = -1;
    public int ign3 = -1;
    public int ill = -1;
    public int illPwm = -1;
    public int lowFuel = -1;
    public int pPosition = -1;
    public int parking = -1;
    public int pgs = -1;
    public int rearCam = -1;
    public int rearGear = -1;
    public int speed = -1;

    public static final class Alt {
        public static final int ALT_OFF = 0;
        public static final int ALT_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALT_OFF";
                case 1:
                    return "ALT_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Amp {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AutoLight {
        public static final int SENSOR_DAY = 1;
        public static final int SENSOR_NIGHT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "SENSOR_NIGHT";
                case 1:
                    return "SENSOR_DAY";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AutolightDet {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Aux {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Avm {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class BvDetect {
        public static final int AVM_PGS = 1;
        public static final int DIRECT_CAM = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DIRECT_CAM";
                case 1:
                    return "AVM_PGS";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CamPower {
        public static final int POWER_OFF = 0;
        public static final int POWER_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return MetaInfo.EXTRA_APP_TYPE_POWER_OFF;
                case 1:
                    return "POWER_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CdInsert {
        public static final int CD_IN = 1;
        public static final int EMPTY = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "EMPTY";
                case 1:
                    return "CD_IN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Clu {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Datc {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Door {
        public static final int CLOSE = 0;
        public static final int OPEN = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CLOSE";
                case 1:
                    return "OPEN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Ign {
        public static final int IGN_OFF = 0;
        public static final int IGN_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "IGN_OFF";
                case 1:
                    return "IGN_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Ign3 {
        public static final int IGN3_OFF = 0;
        public static final int IGN3_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "IGN3_OFF";
                case 1:
                    return "IGN3_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Ill {
        public static final int ILL_OFF = 0;
        public static final int ILL_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ILL_OFF";
                case 1:
                    return "ILL_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class LowFuel {
        public static final int LOW_FUEL = 1;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LOW_FUEL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PPosition {
        public static final int OFF = 0;
        public static final int P_POSITION = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "P_POSITION";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Parking {
        public static final int DRIVING = 0;
        public static final int PARKING = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DRIVING";
                case 1:
                    return "PARKING";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Pgs {
        public static final int CONNECT = 1;
        public static final int DISCONNECT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISCONNECT";
                case 1:
                    return "CONNECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RearCam {
        public static final int OFF = 0;
        public static final int REAR_CAM = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "REAR_CAM";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RearGear {
        public static final int FRONT = 0;
        public static final int REAR = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FRONT";
                case 1:
                    return "REAR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[6];
        bArr[0] = (byte) ((this.alt & 1) << 7);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.ill & 1) << 6)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.parking & 1) << 5)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.rearGear & 1) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.aux & 1) << 3)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.camPower & 1) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cdInsert & 1) << 1)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.autoLight & 1) << 0)));
        bArr[1] = (byte) ((this.bvDetect & 1) << 7);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.pPosition & 1) << 6)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.ign3 & 1) << 5)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.rearCam & 1) << 4)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.lowFuel & 1) << 3)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.door & 1) << 2)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.ign & 1) << 1)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.autolightDet & 1) << 0)));
        bArr[2] = (byte) ((this.clu & 1) << 4);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.avm & 1) << 3)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.pgs & 1) << 2)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.datc & 1) << 1)));
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.amp & 1) << 0)));
        bArr[3] = (byte) (this.canIf2 & 255);
        bArr[4] = (byte) (this.speed & 255);
        bArr[5] = (byte) (this.illPwm & 255);
        return bArr;
    }

    /* renamed from: id */
    public int messageID() {
        return eIVIMessage.ASK_CAR_IF.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.alt = 0;
        this.ill = 0;
        this.parking = 0;
        this.rearGear = 0;
        this.aux = 0;
        this.camPower = 0;
        this.cdInsert = 0;
        this.autoLight = 0;
        this.bvDetect = 0;
        this.pPosition = 0;
        this.ign3 = 0;
        this.rearCam = 0;
        this.lowFuel = 0;
        this.door = 0;
        this.ign = 0;
        this.autolightDet = 0;
        this.clu = 0;
        this.avm = 0;
        this.pgs = 0;
        this.datc = 0;
        this.amp = 0;
        this.canIf2 = 0;
        this.speed = 0;
        this.illPwm = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 6) {
            Log.e("AskCarIf", "Invalid data size. Expects 6, but " + bArr.length + " is given");
            return false;
        }
        this.alt = (bArr[0] >>> 7) & 1;
        this.ill = (bArr[0] >>> 6) & 1;
        this.parking = (bArr[0] >>> 5) & 1;
        this.rearGear = (bArr[0] >>> 4) & 1;
        this.aux = (bArr[0] >>> 3) & 1;
        this.camPower = (bArr[0] >>> 2) & 1;
        this.cdInsert = (bArr[0] >>> 1) & 1;
        this.autoLight = (bArr[0] >>> 0) & 1;
        this.bvDetect = (bArr[1] >>> 7) & 1;
        this.pPosition = (bArr[1] >>> 6) & 1;
        this.ign3 = (bArr[1] >>> 5) & 1;
        this.rearCam = (bArr[1] >>> 4) & 1;
        this.lowFuel = (bArr[1] >>> 3) & 1;
        this.door = (bArr[1] >>> 2) & 1;
        this.ign = (bArr[1] >>> 1) & 1;
        this.autolightDet = (bArr[1] >>> 0) & 1;
        this.clu = (bArr[2] >>> 4) & 1;
        this.avm = (bArr[2] >>> 3) & 1;
        this.pgs = (bArr[2] >>> 2) & 1;
        this.datc = (bArr[2] >>> 1) & 1;
        this.amp = (bArr[2] >>> 0) & 1;
        this.canIf2 = (bArr[3] >>> 0) & 255;
        this.speed = (bArr[4] >>> 0) & 255;
        this.illPwm = (bArr[5] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.alt = parcel.readInt();
        this.ill = parcel.readInt();
        this.parking = parcel.readInt();
        this.rearGear = parcel.readInt();
        this.aux = parcel.readInt();
        this.camPower = parcel.readInt();
        this.cdInsert = parcel.readInt();
        this.autoLight = parcel.readInt();
        this.bvDetect = parcel.readInt();
        this.pPosition = parcel.readInt();
        this.ign3 = parcel.readInt();
        this.rearCam = parcel.readInt();
        this.lowFuel = parcel.readInt();
        this.door = parcel.readInt();
        this.ign = parcel.readInt();
        this.autolightDet = parcel.readInt();
        this.clu = parcel.readInt();
        this.avm = parcel.readInt();
        this.pgs = parcel.readInt();
        this.datc = parcel.readInt();
        this.amp = parcel.readInt();
        this.canIf2 = parcel.readInt();
        this.speed = parcel.readInt();
        this.illPwm = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskCarIf(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_CAR_IF.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("alt=");
        stringBuffer.append("0x" + Integer.toHexString(this.alt));
        stringBuffer.append("(" + Alt.valueToString(this.alt) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("ill=");
        stringBuffer.append("0x" + Integer.toHexString(this.ill));
        stringBuffer.append("(" + Ill.valueToString(this.ill) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("parking=");
        stringBuffer.append("0x" + Integer.toHexString(this.parking));
        stringBuffer.append("(" + Parking.valueToString(this.parking) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rearGear=");
        stringBuffer.append("0x" + Integer.toHexString(this.rearGear));
        stringBuffer.append("(" + RearGear.valueToString(this.rearGear) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("aux=");
        stringBuffer.append("0x" + Integer.toHexString(this.aux));
        stringBuffer.append("(" + Aux.valueToString(this.aux) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("camPower=");
        stringBuffer.append("0x" + Integer.toHexString(this.camPower));
        stringBuffer.append("(" + CamPower.valueToString(this.camPower) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cdInsert=");
        stringBuffer.append("0x" + Integer.toHexString(this.cdInsert));
        stringBuffer.append("(" + CdInsert.valueToString(this.cdInsert) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("autoLight=");
        stringBuffer.append("0x" + Integer.toHexString(this.autoLight));
        stringBuffer.append("(" + AutoLight.valueToString(this.autoLight) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("bvDetect=");
        stringBuffer.append("0x" + Integer.toHexString(this.bvDetect));
        stringBuffer.append("(" + BvDetect.valueToString(this.bvDetect) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("pPosition=");
        stringBuffer.append("0x" + Integer.toHexString(this.pPosition));
        stringBuffer.append("(" + PPosition.valueToString(this.pPosition) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("ign3=");
        stringBuffer.append("0x" + Integer.toHexString(this.ign3));
        stringBuffer.append("(" + Ign3.valueToString(this.ign3) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rearCam=");
        stringBuffer.append("0x" + Integer.toHexString(this.rearCam));
        stringBuffer.append("(" + RearCam.valueToString(this.rearCam) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("lowFuel=");
        stringBuffer.append("0x" + Integer.toHexString(this.lowFuel));
        stringBuffer.append("(" + LowFuel.valueToString(this.lowFuel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("door=");
        stringBuffer.append("0x" + Integer.toHexString(this.door));
        stringBuffer.append("(" + Door.valueToString(this.door) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("ign=");
        stringBuffer.append("0x" + Integer.toHexString(this.ign));
        stringBuffer.append("(" + Ign.valueToString(this.ign) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("autolightDet=");
        stringBuffer.append("0x" + Integer.toHexString(this.autolightDet));
        stringBuffer.append("(" + AutolightDet.valueToString(this.autolightDet) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("clu=");
        stringBuffer.append("0x" + Integer.toHexString(this.clu));
        stringBuffer.append("(" + Clu.valueToString(this.clu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("avm=");
        stringBuffer.append("0x" + Integer.toHexString(this.avm));
        stringBuffer.append("(" + Avm.valueToString(this.avm) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("pgs=");
        stringBuffer.append("0x" + Integer.toHexString(this.pgs));
        stringBuffer.append("(" + Pgs.valueToString(this.pgs) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datc=");
        stringBuffer.append("0x" + Integer.toHexString(this.datc));
        stringBuffer.append("(" + Datc.valueToString(this.datc) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("amp=");
        stringBuffer.append("0x" + Integer.toHexString(this.amp));
        stringBuffer.append("(" + Amp.valueToString(this.amp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("canIf2=");
        stringBuffer.append("0x" + Integer.toHexString(this.canIf2));
        stringBuffer.append(", ");
        stringBuffer.append("speed=");
        stringBuffer.append("0x" + Integer.toHexString(this.speed));
        stringBuffer.append(", ");
        stringBuffer.append("illPwm=");
        stringBuffer.append("0x" + Integer.toHexString(this.illPwm));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskCarIf askCarIf = (AskCarIf) iVIMessage;
            if (askCarIf.alt >= 0) {
                this.alt = askCarIf.alt;
            }
            if (askCarIf.ill >= 0) {
                this.ill = askCarIf.ill;
            }
            if (askCarIf.parking >= 0) {
                this.parking = askCarIf.parking;
            }
            if (askCarIf.rearGear >= 0) {
                this.rearGear = askCarIf.rearGear;
            }
            if (askCarIf.aux >= 0) {
                this.aux = askCarIf.aux;
            }
            if (askCarIf.camPower >= 0) {
                this.camPower = askCarIf.camPower;
            }
            if (askCarIf.cdInsert >= 0) {
                this.cdInsert = askCarIf.cdInsert;
            }
            if (askCarIf.autoLight >= 0) {
                this.autoLight = askCarIf.autoLight;
            }
            if (askCarIf.bvDetect >= 0) {
                this.bvDetect = askCarIf.bvDetect;
            }
            if (askCarIf.pPosition >= 0) {
                this.pPosition = askCarIf.pPosition;
            }
            if (askCarIf.ign3 >= 0) {
                this.ign3 = askCarIf.ign3;
            }
            if (askCarIf.rearCam >= 0) {
                this.rearCam = askCarIf.rearCam;
            }
            if (askCarIf.lowFuel >= 0) {
                this.lowFuel = askCarIf.lowFuel;
            }
            if (askCarIf.door >= 0) {
                this.door = askCarIf.door;
            }
            if (askCarIf.ign >= 0) {
                this.ign = askCarIf.ign;
            }
            if (askCarIf.autolightDet >= 0) {
                this.autolightDet = askCarIf.autolightDet;
            }
            if (askCarIf.clu >= 0) {
                this.clu = askCarIf.clu;
            }
            if (askCarIf.avm >= 0) {
                this.avm = askCarIf.avm;
            }
            if (askCarIf.pgs >= 0) {
                this.pgs = askCarIf.pgs;
            }
            if (askCarIf.datc >= 0) {
                this.datc = askCarIf.datc;
            }
            if (askCarIf.amp >= 0) {
                this.amp = askCarIf.amp;
            }
            if (askCarIf.canIf2 >= 0) {
                this.canIf2 = askCarIf.canIf2;
            }
            if (askCarIf.speed >= 0) {
                this.speed = askCarIf.speed;
            }
            if (askCarIf.illPwm >= 0) {
                this.illPwm = askCarIf.illPwm;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.alt);
        parcel.writeInt(this.ill);
        parcel.writeInt(this.parking);
        parcel.writeInt(this.rearGear);
        parcel.writeInt(this.aux);
        parcel.writeInt(this.camPower);
        parcel.writeInt(this.cdInsert);
        parcel.writeInt(this.autoLight);
        parcel.writeInt(this.bvDetect);
        parcel.writeInt(this.pPosition);
        parcel.writeInt(this.ign3);
        parcel.writeInt(this.rearCam);
        parcel.writeInt(this.lowFuel);
        parcel.writeInt(this.door);
        parcel.writeInt(this.ign);
        parcel.writeInt(this.autolightDet);
        parcel.writeInt(this.clu);
        parcel.writeInt(this.avm);
        parcel.writeInt(this.pgs);
        parcel.writeInt(this.datc);
        parcel.writeInt(this.amp);
        parcel.writeInt(this.canIf2);
        parcel.writeInt(this.speed);
        parcel.writeInt(this.illPwm);
    }
}
