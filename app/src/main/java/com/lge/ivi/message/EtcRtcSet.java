package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcRtcSet extends IVIMessage {
    public int day = -1;
    public int hour = -1;
    public int minute = -1;
    public int month = -1;
    public int real = -1;
    public int second = -1;
    public int year = -1;

    public static final class Real {
        public static final int REAL = 1;
        public static final int UNREAL = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNREAL";
                case 1:
                    return "REAL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.real & 255), (byte) ((this.year >>> 8) & 255), (byte) (((this.year >>> 0) & 255) << 0), (byte) (this.month & 255), (byte) (this.day & 255), (byte) (this.hour & 255), (byte) (this.minute & 255), (byte) (this.second & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_RTC_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.real = 0;
        this.year = 0;
        this.month = 0;
        this.day = 0;
        this.hour = 0;
        this.minute = 0;
        this.second = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("EtcRtcSet", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.real = (bArr[0] >>> 0) & 255;
        this.year = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.month = (bArr[3] >>> 0) & 255;
        this.day = (bArr[4] >>> 0) & 255;
        this.hour = (bArr[5] >>> 0) & 255;
        this.minute = (bArr[6] >>> 0) & 255;
        this.second = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.real = parcel.readInt();
        this.year = parcel.readInt();
        this.month = parcel.readInt();
        this.day = parcel.readInt();
        this.hour = parcel.readInt();
        this.minute = parcel.readInt();
        this.second = parcel.readInt();
    }

    public EtcRtcSet setDay(int i) {
        this.day = i;
        return this;
    }

    public EtcRtcSet setHour(int i) {
        this.hour = i;
        return this;
    }

    public EtcRtcSet setMinute(int i) {
        this.minute = i;
        return this;
    }

    public EtcRtcSet setMonth(int i) {
        this.month = i;
        return this;
    }

    public EtcRtcSet setReal(int i) {
        this.real = i;
        return this;
    }

    public EtcRtcSet setSecond(int i) {
        this.second = i;
        return this;
    }

    public EtcRtcSet setYear(int i) {
        this.year = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcRtcSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_RTC_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("real=");
        stringBuffer.append("0x" + Integer.toHexString(this.real));
        stringBuffer.append("(" + Real.valueToString(this.real) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("year=");
        stringBuffer.append("0x" + Integer.toHexString(this.year));
        stringBuffer.append(", ");
        stringBuffer.append("month=");
        stringBuffer.append("0x" + Integer.toHexString(this.month));
        stringBuffer.append(", ");
        stringBuffer.append("day=");
        stringBuffer.append("0x" + Integer.toHexString(this.day));
        stringBuffer.append(", ");
        stringBuffer.append("hour=");
        stringBuffer.append("0x" + Integer.toHexString(this.hour));
        stringBuffer.append(", ");
        stringBuffer.append("minute=");
        stringBuffer.append("0x" + Integer.toHexString(this.minute));
        stringBuffer.append(", ");
        stringBuffer.append("second=");
        stringBuffer.append("0x" + Integer.toHexString(this.second));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcRtcSet etcRtcSet = (EtcRtcSet) iVIMessage;
            if (etcRtcSet.real >= 0) {
                this.real = etcRtcSet.real;
            }
            if (etcRtcSet.year >= 0) {
                this.year = etcRtcSet.year;
            }
            if (etcRtcSet.month >= 0) {
                this.month = etcRtcSet.month;
            }
            if (etcRtcSet.day >= 0) {
                this.day = etcRtcSet.day;
            }
            if (etcRtcSet.hour >= 0) {
                this.hour = etcRtcSet.hour;
            }
            if (etcRtcSet.minute >= 0) {
                this.minute = etcRtcSet.minute;
            }
            if (etcRtcSet.second >= 0) {
                this.second = etcRtcSet.second;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.real);
        parcel.writeInt(this.year);
        parcel.writeInt(this.month);
        parcel.writeInt(this.day);
        parcel.writeInt(this.hour);
        parcel.writeInt(this.minute);
        parcel.writeInt(this.second);
    }
}
