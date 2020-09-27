package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmcAutoSeekMode extends IVIMessage {
    public int mode = -1;

    public static final class  Mode {
        public static final int DISABLE = 0;
        public static final int ENABLE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISABLE";
                case 1:
                    return "ENABLE";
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
        return eIVIMessage.TMC_AUTO_SEEK_MODE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("TmcAutoSeekMode", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
    }

    public TmcAutoSeekMode setMode(int i) {
        this.mode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TmcAutoSeekMode(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TMC_AUTO_SEEK_MODE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TmcAutoSeekMode tmcAutoSeekMode = (TmcAutoSeekMode) iVIMessage;
            if (tmcAutoSeekMode.mode >= 0) {
                this.mode = tmcAutoSeekMode.mode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
    }
}
