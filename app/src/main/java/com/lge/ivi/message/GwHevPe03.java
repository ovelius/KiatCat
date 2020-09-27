package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwHevPe03 extends IVIMessage {
    public int crBmsSocPc = -1;
    public int crHcuEcoLvl = -1;
    public int crHcuEcoSco = -1;
    public int crHcuHevMod = -1;
    public int crHcuMotGenPwr = -1;

    public static final class CrBmsSocPc {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CrHcuEcoLvl {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CrHcuEcoSco {
        public static final int INVALID = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CrHcuHevMod {
        public static final int ENGINE_BRAKE = 7;
        public static final int ENGINE_BRAKE_REGENERATION = 11;
        public static final int ENGINE_GENERATION = 5;
        public static final int ENGINE_GENERATION_MOTOR_DRIVE = 9;
        public static final int ENGINE_GENERATION_REGENERATION = 10;
        public static final int ENGINE_ONLY_PROPULSION = 4;
        public static final int EV_PROPULSION = 2;
        public static final int INVALID = 15;
        public static final int POWER_ASSIST = 3;
        public static final int POWER_RESEARVE = 8;
        public static final int REGENERATION = 6;
        public static final int VEHICLE_STOP = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "VEHICLE_STOP";
                case 2:
                    return "EV_PROPULSION";
                case 3:
                    return "POWER_ASSIST";
                case 4:
                    return "ENGINE_ONLY_PROPULSION";
                case 5:
                    return "ENGINE_GENERATION";
                case 6:
                    return "REGENERATION";
                case 7:
                    return "ENGINE_BRAKE";
                case 8:
                    return "POWER_RESEARVE";
                case 9:
                    return "ENGINE_GENERATION_MOTOR_DRIVE";
                case 10:
                    return "ENGINE_GENERATION_REGENERATION";
                case 11:
                    return "ENGINE_BRAKE_REGENERATION";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.crHcuMotGenPwr & 7) << 5);
        bArr[1] = (byte) ((this.crHcuMotGenPwr >>> 3) & 7);
        bArr[2] = (byte) ((this.crHcuHevMod & 15) << 0);
        bArr[3] = (byte) (this.crBmsSocPc & 255);
        bArr[4] = (byte) ((this.crHcuEcoSco & 15) << 4);
        bArr[5] = (byte) (this.crHcuEcoLvl & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.GW_HEV_PE_03.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.crHcuMotGenPwr = 0;
        this.crHcuHevMod = 15;
        this.crBmsSocPc = 255;
        this.crHcuEcoSco = 15;
        this.crHcuEcoLvl = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("GwHevPe03", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.crHcuMotGenPwr = (((bArr[0] >>> 5) & 7) << 0) | (((bArr[1] >>> 0) & 7) << 3);
        this.crHcuHevMod = (bArr[2] >>> 0) & 15;
        this.crBmsSocPc = (bArr[3] >>> 0) & 255;
        this.crHcuEcoSco = (bArr[4] >>> 4) & 15;
        this.crHcuEcoLvl = (bArr[5] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.crHcuMotGenPwr = parcel.readInt();
        this.crHcuHevMod = parcel.readInt();
        this.crBmsSocPc = parcel.readInt();
        this.crHcuEcoSco = parcel.readInt();
        this.crHcuEcoLvl = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<GwHevPe03(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.GW_HEV_PE_03.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("crHcuMotGenPwr=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuMotGenPwr));
        stringBuffer.append(", ");
        stringBuffer.append("crHcuHevMod=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuHevMod));
        stringBuffer.append("(" + CrHcuHevMod.valueToString(this.crHcuHevMod) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crBmsSocPc=");
        stringBuffer.append("0x" + Integer.toHexString(this.crBmsSocPc));
        stringBuffer.append("(" + CrBmsSocPc.valueToString(this.crBmsSocPc) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crHcuEcoSco=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuEcoSco));
        stringBuffer.append("(" + CrHcuEcoSco.valueToString(this.crHcuEcoSco) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("crHcuEcoLvl=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuEcoLvl));
        stringBuffer.append("(" + CrHcuEcoLvl.valueToString(this.crHcuEcoLvl) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            GwHevPe03 gwHevPe03 = (GwHevPe03) iVIMessage;
            if (gwHevPe03.crHcuMotGenPwr >= 0) {
                this.crHcuMotGenPwr = gwHevPe03.crHcuMotGenPwr;
            }
            if (gwHevPe03.crHcuHevMod >= 0) {
                this.crHcuHevMod = gwHevPe03.crHcuHevMod;
            }
            if (gwHevPe03.crBmsSocPc >= 0) {
                this.crBmsSocPc = gwHevPe03.crBmsSocPc;
            }
            if (gwHevPe03.crHcuEcoSco >= 0) {
                this.crHcuEcoSco = gwHevPe03.crHcuEcoSco;
            }
            if (gwHevPe03.crHcuEcoLvl >= 0) {
                this.crHcuEcoLvl = gwHevPe03.crHcuEcoLvl;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.crHcuMotGenPwr);
        parcel.writeInt(this.crHcuHevMod);
        parcel.writeInt(this.crBmsSocPc);
        parcel.writeInt(this.crHcuEcoSco);
        parcel.writeInt(this.crHcuEcoLvl);
    }
}
