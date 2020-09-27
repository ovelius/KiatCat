package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class EtcTuningModeSet extends IVIMessage {
    public int mode = -1;

    public static final class Mode {
        public static final int ALL = 1;
        public static final int AUDIO = 2;
        public static final int MICOM = 0;
        public static final int MODE_RESPONSE = 255;
        public static final int RADIO = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MICOM";
                case 1:
                    return "ALL";
                case 2:
                    return "AUDIO";
                case 3:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_RADIO;
                case 255:
                    return "MODE_RESPONSE";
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
        return eIVIMessage.ETC_TUNING_MODE_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcTuningModeSet", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
    }

    public EtcTuningModeSet setMode(int i) {
        this.mode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcTuningModeSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_TUNING_MODE_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcTuningModeSet etcTuningModeSet = (EtcTuningModeSet) iVIMessage;
            if (etcTuningModeSet.mode >= 0) {
                this.mode = etcTuningModeSet.mode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
    }
}
