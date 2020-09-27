package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluP00 extends IVIMessage {
    public int bmsDrvEnaDist = -1;
    public int bmsSocPc = -1;
    public int cluSocSeg = -1;
    public int mcuVehSpdDecKph = -1;
    public int mcuVehSpdKph = -1;
    public int vcuTqMotCluPc = -1;

    public static final class BmsDrvEnaDist {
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

    public static final class CluSocSeg {
        public static final int INVALID = 31;

        public static String valueToString(int i) {
            switch (i) {
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class McuVehSpdKph {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.mcuVehSpdKph & 255);
        bArr[1] = (byte) (this.mcuVehSpdDecKph & 255);
        bArr[2] = (byte) (this.bmsSocPc & 255);
        bArr[3] = (byte) (this.vcuTqMotCluPc & 255);
        bArr[4] = (byte) (this.bmsDrvEnaDist & 255);
        bArr[5] = (byte) ((this.cluSocSeg & 31) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_P_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.mcuVehSpdKph = 255;
        this.mcuVehSpdDecKph = 0;
        this.bmsSocPc = 0;
        this.vcuTqMotCluPc = 0;
        this.bmsDrvEnaDist = 255;
        this.cluSocSeg = 31;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluP00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.mcuVehSpdKph = (bArr[0] >>> 0) & 255;
        this.mcuVehSpdDecKph = (bArr[1] >>> 0) & 255;
        this.bmsSocPc = (bArr[2] >>> 0) & 255;
        this.vcuTqMotCluPc = (bArr[3] >>> 0) & 255;
        this.bmsDrvEnaDist = (bArr[4] >>> 0) & 255;
        this.cluSocSeg = (bArr[5] >>> 0) & 31;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mcuVehSpdKph = parcel.readInt();
        this.mcuVehSpdDecKph = parcel.readInt();
        this.bmsSocPc = parcel.readInt();
        this.vcuTqMotCluPc = parcel.readInt();
        this.bmsDrvEnaDist = parcel.readInt();
        this.cluSocSeg = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluP00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_P_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mcuVehSpdKph=");
        stringBuffer.append("0x" + Integer.toHexString(this.mcuVehSpdKph));
        stringBuffer.append("(" + McuVehSpdKph.valueToString(this.mcuVehSpdKph) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mcuVehSpdDecKph=");
        stringBuffer.append("0x" + Integer.toHexString(this.mcuVehSpdDecKph));
        stringBuffer.append(", ");
        stringBuffer.append("bmsSocPc=");
        stringBuffer.append("0x" + Integer.toHexString(this.bmsSocPc));
        stringBuffer.append(", ");
        stringBuffer.append("vcuTqMotCluPc=");
        stringBuffer.append("0x" + Integer.toHexString(this.vcuTqMotCluPc));
        stringBuffer.append(", ");
        stringBuffer.append("bmsDrvEnaDist=");
        stringBuffer.append("0x" + Integer.toHexString(this.bmsDrvEnaDist));
        stringBuffer.append("(" + BmsDrvEnaDist.valueToString(this.bmsDrvEnaDist) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluSocSeg=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluSocSeg));
        stringBuffer.append("(" + CluSocSeg.valueToString(this.cluSocSeg) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluP00 canCluP00 = (CanCluP00) iVIMessage;
            if (canCluP00.mcuVehSpdKph >= 0) {
                this.mcuVehSpdKph = canCluP00.mcuVehSpdKph;
            }
            if (canCluP00.mcuVehSpdDecKph >= 0) {
                this.mcuVehSpdDecKph = canCluP00.mcuVehSpdDecKph;
            }
            if (canCluP00.bmsSocPc >= 0) {
                this.bmsSocPc = canCluP00.bmsSocPc;
            }
            if (canCluP00.vcuTqMotCluPc >= 0) {
                this.vcuTqMotCluPc = canCluP00.vcuTqMotCluPc;
            }
            if (canCluP00.bmsDrvEnaDist >= 0) {
                this.bmsDrvEnaDist = canCluP00.bmsDrvEnaDist;
            }
            if (canCluP00.cluSocSeg >= 0) {
                this.cluSocSeg = canCluP00.cluSocSeg;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mcuVehSpdKph);
        parcel.writeInt(this.mcuVehSpdDecKph);
        parcel.writeInt(this.bmsSocPc);
        parcel.writeInt(this.vcuTqMotCluPc);
        parcel.writeInt(this.bmsDrvEnaDist);
        parcel.writeInt(this.cluSocSeg);
    }
}
