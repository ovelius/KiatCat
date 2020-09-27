package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MassProductionTestOnRequest extends IVIMessage {

    /* renamed from: on */
    public int f663on = -1;
    public int save = -1;

    /* renamed from: com.lge.ivi.message.MassProductionTestOnRequest$On */
    public static final class  C0168On {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f664ON = 1;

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

    public static final class  Save {
        public static final int NOT_SAVE = 0;
        public static final int SAVE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_SAVE";
                case 1:
                    return "SAVE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.f663on & 255), (byte) (this.save & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MASS_PRODUCTION_TEST_ON_REQUEST.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f663on = 0;
        this.save = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("MassProductionTestOnRequest", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.f663on = (bArr[0] >>> 0) & 255;
        this.save = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f663on = parcel.readInt();
        this.save = parcel.readInt();
    }

    public MassProductionTestOnRequest setOn(int i) {
        this.f663on = i;
        return this;
    }

    public MassProductionTestOnRequest setSave(int i) {
        this.save = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MassProductionTestOnRequest(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MASS_PRODUCTION_TEST_ON_REQUEST.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("on=");
        stringBuffer.append("0x" + Integer.toHexString(this.f663on));
        stringBuffer.append("(" + C0168On.valueToString(this.f663on) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("save=");
        stringBuffer.append("0x" + Integer.toHexString(this.save));
        stringBuffer.append("(" + Save.valueToString(this.save) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MassProductionTestOnRequest massProductionTestOnRequest = (MassProductionTestOnRequest) iVIMessage;
            if (massProductionTestOnRequest.f663on >= 0) {
                this.f663on = massProductionTestOnRequest.f663on;
            }
            if (massProductionTestOnRequest.save >= 0) {
                this.save = massProductionTestOnRequest.save;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f663on);
        parcel.writeInt(this.save);
    }
}
