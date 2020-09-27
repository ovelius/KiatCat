package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioUpdateStationListUpdate extends IVIMessage {
    public int band = -1;
    public int freq = -1;
    public int presetNo = -1;
    public int quality = -1;
    public int strength = -1;

    public static final class Band {

        /* renamed from: AM */
        public static final int f678AM = 4;
        public static final int FM1 = 1;
        public static final int FM2 = 2;
        public static final int FM3 = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "FM1";
                case 2:
                    return "FM2";
                case 3:
                    return "FM3";
                case 4:
                    return "AM";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PresetNo {
        public static final int PRESET_1 = 0;
        public static final int PRESET_NONE = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "PRESET_1";
                case 255:
                    return "PRESET_NONE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.band & 255), (byte) (this.presetNo & 255), (byte) ((this.freq >>> 8) & 255), (byte) (((this.freq >>> 0) & 255) << 0), (byte) (this.quality & 255), (byte) (this.strength & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_UPDATE_STATION_LIST_UPDATE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.band = 0;
        this.presetNo = 0;
        this.freq = 0;
        this.quality = 0;
        this.strength = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 6) {
            Log.e("RadioUpdateStationListUpdate", "Invalid data size. Expects 6, but " + bArr.length + " is given");
            return false;
        }
        this.band = (bArr[0] >>> 0) & 255;
        this.presetNo = (bArr[1] >>> 0) & 255;
        this.freq = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.quality = (bArr[4] >>> 0) & 255;
        this.strength = (bArr[5] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.band = parcel.readInt();
        this.presetNo = parcel.readInt();
        this.freq = parcel.readInt();
        this.quality = parcel.readInt();
        this.strength = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioUpdateStationListUpdate(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_UPDATE_STATION_LIST_UPDATE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("band=");
        stringBuffer.append("0x" + Integer.toHexString(this.band));
        stringBuffer.append("(" + Band.valueToString(this.band) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("presetNo=");
        stringBuffer.append("0x" + Integer.toHexString(this.presetNo));
        stringBuffer.append("(" + PresetNo.valueToString(this.presetNo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq));
        stringBuffer.append(", ");
        stringBuffer.append("quality=");
        stringBuffer.append("0x" + Integer.toHexString(this.quality));
        stringBuffer.append(", ");
        stringBuffer.append("strength=");
        stringBuffer.append("0x" + Integer.toHexString(this.strength));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioUpdateStationListUpdate radioUpdateStationListUpdate = (RadioUpdateStationListUpdate) iVIMessage;
            if (radioUpdateStationListUpdate.band >= 0) {
                this.band = radioUpdateStationListUpdate.band;
            }
            if (radioUpdateStationListUpdate.presetNo >= 0) {
                this.presetNo = radioUpdateStationListUpdate.presetNo;
            }
            if (radioUpdateStationListUpdate.freq >= 0) {
                this.freq = radioUpdateStationListUpdate.freq;
            }
            if (radioUpdateStationListUpdate.quality >= 0) {
                this.quality = radioUpdateStationListUpdate.quality;
            }
            if (radioUpdateStationListUpdate.strength >= 0) {
                this.strength = radioUpdateStationListUpdate.strength;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.band);
        parcel.writeInt(this.presetNo);
        parcel.writeInt(this.freq);
        parcel.writeInt(this.quality);
        parcel.writeInt(this.strength);
    }
}
