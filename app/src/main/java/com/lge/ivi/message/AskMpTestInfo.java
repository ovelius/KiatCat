package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskMpTestInfo extends IVIMessage {
    public int mpTest = -1;

    public static final class MpTest {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f508ON = 1;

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
        return new byte[]{(byte) (this.mpTest & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_MP_TEST_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mpTest = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AskMpTestInfo", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.mpTest = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mpTest = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskMpTestInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_MP_TEST_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mpTest=");
        stringBuffer.append("0x" + Integer.toHexString(this.mpTest));
        stringBuffer.append("(" + MpTest.valueToString(this.mpTest) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskMpTestInfo askMpTestInfo = (AskMpTestInfo) iVIMessage;
            if (askMpTestInfo.mpTest >= 0) {
                this.mpTest = askMpTestInfo.mpTest;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mpTest);
    }
}
