package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskGuiMode extends IVIMessage {
    public int guiMode = -1;
    public int lcdOff = -1;

    public static final class LcdOff {
        public static final int LOCK = 1;
        public static final int UNLOCK = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNLOCK";
                case 1:
                    return "LOCK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.guiMode & 255), (byte) (this.lcdOff & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_GUI_MODE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.guiMode = 0;
        this.lcdOff = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AskGuiMode", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.guiMode = (bArr[0] >>> 0) & 255;
        this.lcdOff = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.guiMode = parcel.readInt();
        this.lcdOff = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskGuiMode(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_GUI_MODE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("guiMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.guiMode));
        stringBuffer.append(", ");
        stringBuffer.append("lcdOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.lcdOff));
        stringBuffer.append("(" + LcdOff.valueToString(this.lcdOff) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskGuiMode askGuiMode = (AskGuiMode) iVIMessage;
            if (askGuiMode.guiMode >= 0) {
                this.guiMode = askGuiMode.guiMode;
            }
            if (askGuiMode.lcdOff >= 0) {
                this.lcdOff = askGuiMode.lcdOff;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.guiMode);
        parcel.writeInt(this.lcdOff);
    }
}
