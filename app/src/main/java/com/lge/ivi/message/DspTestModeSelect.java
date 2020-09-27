package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DspTestModeSelect extends IVIMessage {
    public int mode = -1;

    public static final class Mode {
        public static final int TEST_MODE_OFF = 0;
        public static final int TEST_MODE_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "TEST_MODE_OFF";
                case 1:
                    return "TEST_MODE_ON";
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
        return eIVIMessage.DSP_TEST_MODE_SELECT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("DspTestModeSelect", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
    }

    public DspTestModeSelect setMode(int i) {
        this.mode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DspTestModeSelect(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DSP_TEST_MODE_SELECT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DspTestModeSelect dspTestModeSelect = (DspTestModeSelect) iVIMessage;
            if (dspTestModeSelect.mode >= 0) {
                this.mode = dspTestModeSelect.mode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
    }
}
