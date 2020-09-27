package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmcOtherCountrySet extends IVIMessage {
    public int countryCode = -1;
    public int extendedCountryCode = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.countryCode & 255), (byte) (this.extendedCountryCode & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMC_OTHER_COUNTRY_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.countryCode = 0;
        this.extendedCountryCode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("TmcOtherCountrySet", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.countryCode = (bArr[0] >>> 0) & 255;
        this.extendedCountryCode = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.countryCode = parcel.readInt();
        this.extendedCountryCode = parcel.readInt();
    }

    public TmcOtherCountrySet setCountryCode(int i) {
        this.countryCode = i;
        return this;
    }

    public TmcOtherCountrySet setExtendedCountryCode(int i) {
        this.extendedCountryCode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TmcOtherCountrySet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TMC_OTHER_COUNTRY_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("countryCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.countryCode));
        stringBuffer.append(", ");
        stringBuffer.append("extendedCountryCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.extendedCountryCode));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TmcOtherCountrySet tmcOtherCountrySet = (TmcOtherCountrySet) iVIMessage;
            if (tmcOtherCountrySet.countryCode >= 0) {
                this.countryCode = tmcOtherCountrySet.countryCode;
            }
            if (tmcOtherCountrySet.extendedCountryCode >= 0) {
                this.extendedCountryCode = tmcOtherCountrySet.extendedCountryCode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.countryCode);
        parcel.writeInt(this.extendedCountryCode);
    }
}
