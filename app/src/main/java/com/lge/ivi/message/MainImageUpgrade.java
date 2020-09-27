package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.config.ConfigurationManager;
import com.lge.ivi.eIVIMessage;

public final class MainImageUpgrade extends IVIMessage {
    public int upgrade = -1;

    public static final class Upgrade {
        public static final int END = 0;
        public static final int POP_UP = 2;
        public static final int START = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return ConfigurationManager.EXTRA_SETUP_INITIALIZE_END;
                case 1:
                    return ConfigurationManager.EXTRA_SETUP_INITIALIZE_START;
                case 2:
                    return "POP_UP";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.upgrade & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MAIN_IMAGE_UPGRADE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.upgrade = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("MainImageUpgrade", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.upgrade = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.upgrade = parcel.readInt();
    }

    public MainImageUpgrade setUpgrade(int i) {
        this.upgrade = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MainImageUpgrade(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MAIN_IMAGE_UPGRADE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("upgrade=");
        stringBuffer.append("0x" + Integer.toHexString(this.upgrade));
        stringBuffer.append("(" + Upgrade.valueToString(this.upgrade) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MainImageUpgrade mainImageUpgrade = (MainImageUpgrade) iVIMessage;
            if (mainImageUpgrade.upgrade >= 0) {
                this.upgrade = mainImageUpgrade.upgrade;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.upgrade);
    }
}
