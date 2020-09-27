package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class FmQualityWeightSet extends IVIMessage {
    public int mode = -1;
    public int range1 = -1;
    public int range2 = -1;

    public static final class Mode {
        public static final int DEFAULT = 0;
        public static final int MP_SET = 1;
        public static final int REQUEST = 3;
        public static final int USN_SET = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "MP_SET";
                case 2:
                    return "USN_SET";
                case 3:
                    return "REQUEST";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = (this.mode == 0 || this.mode == 3) ? new byte[4] : new byte[1];
        bArr[0] = (byte) (this.mode & 255);
        if (bArr.length == 4) {
            bArr[1] = (byte) (this.range1 & 255);
            bArr[2] = (byte) ((this.range2 >>> 8) & 255);
            bArr[3] = (byte) (((this.range2 >>> 0) & 255) << 0);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.FM_QUALITY_WEIGHT_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.range1 = 0;
        this.range2 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 1 || i == 4) {
            this.mode = (bArr[0] >>> 0) & 255;
            if (i == 4) {
                this.range1 = (bArr[1] >>> 0) & 255;
                this.range2 = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
            }
            return true;
        }
        Log.e("FmQualityWeightSet", "Invalid data size. Expects 1 or 4, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.range1 = parcel.readInt();
        this.range2 = parcel.readInt();
    }

    public FmQualityWeightSet setMode(int i) {
        this.mode = i;
        return this;
    }

    public FmQualityWeightSet setRange1(int i) {
        this.range1 = i;
        return this;
    }

    public FmQualityWeightSet setRange2(int i) {
        this.range2 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<FmQualityWeightSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.FM_QUALITY_WEIGHT_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("range1=");
        stringBuffer.append("0x" + Integer.toHexString(this.range1));
        stringBuffer.append(", ");
        stringBuffer.append("range2=");
        stringBuffer.append("0x" + Integer.toHexString(this.range2));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            FmQualityWeightSet fmQualityWeightSet = (FmQualityWeightSet) iVIMessage;
            if (fmQualityWeightSet.mode >= 0) {
                this.mode = fmQualityWeightSet.mode;
            }
            if (fmQualityWeightSet.range1 >= 0) {
                this.range1 = fmQualityWeightSet.range1;
            }
            if (fmQualityWeightSet.range2 >= 0) {
                this.range2 = fmQualityWeightSet.range2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.range1);
        parcel.writeInt(this.range2);
    }
}
