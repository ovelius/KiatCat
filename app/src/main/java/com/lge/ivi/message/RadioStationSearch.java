package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioStationSearch extends IVIMessage {
    public int function = -1;

    public static final class Function {
        public static final int AUTO_STORE = 5;
        public static final int FAST_SEEK_DOWN = 9;
        public static final int FAST_SEEK_UP = 8;
        public static final int PRESET_SCAN = 7;
        public static final int SCAN = 0;
        public static final int SEARCH_STOP = 16;
        public static final int SEARCH_STOP_MUTE_ON = 17;
        public static final int SEEK_DOWN = 1;
        public static final int SEEK_UP = 2;
        public static final int TUNE_DOWN = 3;
        public static final int TUNE_UP = 4;
        public static final int UPDATE_STATION_LIST = 10;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "SCAN";
                case 1:
                    return "SEEK_DOWN";
                case 2:
                    return "SEEK_UP";
                case 3:
                    return "TUNE_DOWN";
                case 4:
                    return "TUNE_UP";
                case 5:
                    return "AUTO_STORE";
                case 7:
                    return "PRESET_SCAN";
                case 8:
                    return "FAST_SEEK_UP";
                case 9:
                    return "FAST_SEEK_DOWN";
                case 10:
                    return "UPDATE_STATION_LIST";
                case 16:
                    return "SEARCH_STOP";
                case 17:
                    return "SEARCH_STOP_MUTE_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.function & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_STATION_SEARCH.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.function = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("RadioStationSearch", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.function = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.function = parcel.readInt();
    }

    public RadioStationSearch setFunction(int i) {
        this.function = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioStationSearch(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_STATION_SEARCH.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("function=");
        stringBuffer.append("0x" + Integer.toHexString(this.function));
        stringBuffer.append("(" + Function.valueToString(this.function) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioStationSearch radioStationSearch = (RadioStationSearch) iVIMessage;
            if (radioStationSearch.function >= 0) {
                this.function = radioStationSearch.function;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.function);
    }
}
