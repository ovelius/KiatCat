package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TestModeControl extends IVIMessage {
    public int mode = -1;

    public static final class Mode {
        public static final int ENGINEERING_MODE = 1;
        public static final int EXPLORER = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "EXPLORER";
                case 1:
                    return "ENGINEERING_MODE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TEST_MODE_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("TestModeControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TestModeControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TEST_MODE_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TestModeControl testModeControl = (TestModeControl) iVIMessage;
            if (testModeControl.mode >= 0) {
                this.mode = testModeControl.mode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
    }
}
