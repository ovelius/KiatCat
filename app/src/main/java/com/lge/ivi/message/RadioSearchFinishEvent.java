package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioSearchFinishEvent extends IVIMessage {
    public int searchFinish = -1;

    public static final class SearchFinish {
        public static final int BSM_COMPLETE = 3;
        public static final int FINISH = 0;
        public static final int PRESET_SCAN = 5;
        public static final int SCAN_COMPLETE = 1;
        public static final int SEEK_COMPLETE = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FINISH";
                case 1:
                    return "SCAN_COMPLETE";
                case 2:
                    return "SEEK_COMPLETE";
                case 3:
                    return "BSM_COMPLETE";
                case 5:
                    return "PRESET_SCAN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.searchFinish & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_SEARCH_FINISH_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.searchFinish = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("RadioSearchFinishEvent", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.searchFinish = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.searchFinish = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioSearchFinishEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_SEARCH_FINISH_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("searchFinish=");
        stringBuffer.append("0x" + Integer.toHexString(this.searchFinish));
        stringBuffer.append("(" + SearchFinish.valueToString(this.searchFinish) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioSearchFinishEvent radioSearchFinishEvent = (RadioSearchFinishEvent) iVIMessage;
            if (radioSearchFinishEvent.searchFinish >= 0) {
                this.searchFinish = radioSearchFinishEvent.searchFinish;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.searchFinish);
    }
}
