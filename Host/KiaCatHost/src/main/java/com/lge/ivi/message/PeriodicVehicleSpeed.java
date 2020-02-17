package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class PeriodicVehicleSpeed extends IVIMessage {
    private static final String TAG = "PeriodicVehicleSpeed";
    public byte[] speed;

    public PeriodicVehicleSpeed setSpeed(byte[] value) {
        if (value.length != 10) {
            throw new IllegalArgumentException("Length of given arg for speed is invalid. Expected 10, given " + value.length);
        }
        this.speed = (byte[]) value.clone();
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.PERIODIC_VEHICLE_SPEED.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 10) {
            Log.e(TAG, "Invalid data size. Expects 10, but " + b.length + " is given");
            return false;
        }
        this.speed = new byte[10];
        System.arraycopy(b, 0, this.speed, 0, 10);
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[10];
        if (this.speed != null) {
            System.arraycopy(this.speed, 0, r, 0, 10);
        }
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<PeriodicVehicleSpeed(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.PERIODIC_VEHICLE_SPEED.getID()));
        sbuf.append("): ");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeByteArray(this.speed);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.speed = in.createByteArray();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            PeriodicVehicleSpeed m = (PeriodicVehicleSpeed) iviMessage;
            if (m.speed != null) {
                if (m.speed.length != 10) {
                    throw new IllegalArgumentException("Given message has invalid arg speed. Expected size is 10, but " + m.speed.length + " is given");
                }
                this.speed = (byte[]) m.speed.clone();
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.speed = null;
    }
}
