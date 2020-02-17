package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuEventBCanCarIf extends IVIMessage {
    private static final String TAG = "TmuEventBCanCarIf";
    public int assistDoorOpen = -1;
    public int assistDoorUnlock = -1;
    public int driverDoorOpen = -1;
    public int driverDoorUnlock = -1;
    public int hood = -1;
    public int pPositionClutch = -1;
    public int rearLeftDoorOpen = -1;
    public int rearLeftDoorUnlock = -1;
    public int rearRightDoorOpen = -1;
    public int rearRightDoorUnlock = -1;
    public int trunk = -1;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_B_CAN_CAR_IF.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 2) {
            Log.e(TAG, "Invalid data size. Expects 2, but " + b.length + " is given");
            return false;
        }
        this.rearRightDoorOpen = (b[0] >>> 7) & 1;
        this.rearLeftDoorOpen = (b[0] >>> 6) & 1;
        this.assistDoorOpen = (b[0] >>> 5) & 1;
        this.driverDoorOpen = (b[0] >>> 4) & 1;
        this.rearRightDoorUnlock = (b[0] >>> 3) & 1;
        this.rearLeftDoorUnlock = (b[0] >>> 2) & 1;
        this.assistDoorUnlock = (b[0] >>> 1) & 1;
        this.driverDoorUnlock = (b[0] >>> 0) & 1;
        this.pPositionClutch = (b[1] >>> 2) & 1;
        this.hood = (b[1] >>> 1) & 1;
        this.trunk = (b[1] >>> 0) & 1;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[2];
        r[0] = (byte) ((this.rearRightDoorOpen & 1) << 7);
        r[0] = (byte) (r[0] | ((byte) ((this.rearLeftDoorOpen & 1) << 6)));
        r[0] = (byte) (r[0] | ((byte) ((this.assistDoorOpen & 1) << 5)));
        r[0] = (byte) (r[0] | ((byte) ((this.driverDoorOpen & 1) << 4)));
        r[0] = (byte) (r[0] | ((byte) ((this.rearRightDoorUnlock & 1) << 3)));
        r[0] = (byte) (r[0] | ((byte) ((this.rearLeftDoorUnlock & 1) << 2)));
        r[0] = (byte) (r[0] | ((byte) ((this.assistDoorUnlock & 1) << 1)));
        r[0] = (byte) (r[0] | ((byte) ((this.driverDoorUnlock & 1) << 0)));
        r[1] = (byte) ((this.pPositionClutch & 1) << 2);
        r[1] = (byte) (r[1] | ((byte) ((this.hood & 1) << 1)));
        r[1] = (byte) (r[1] | ((byte) ((this.trunk & 1) << 0)));
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuEventBCanCarIf(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_B_CAN_CAR_IF.getID()));
        sbuf.append("): rearRightDoorOpen=0x");
        sbuf.append(Integer.toHexString(this.rearRightDoorOpen));
        sbuf.append(", rearLeftDoorOpen=0x");
        sbuf.append(Integer.toHexString(this.rearLeftDoorOpen));
        sbuf.append(", assistDoorOpen=0x");
        sbuf.append(Integer.toHexString(this.assistDoorOpen));
        sbuf.append(", driverDoorOpen=0x");
        sbuf.append(Integer.toHexString(this.driverDoorOpen));
        sbuf.append(", rearRightDoorUnlock=0x");
        sbuf.append(Integer.toHexString(this.rearRightDoorUnlock));
        sbuf.append(", rearLeftDoorUnlock=0x");
        sbuf.append(Integer.toHexString(this.rearLeftDoorUnlock));
        sbuf.append(", assistDoorUnlock=0x");
        sbuf.append(Integer.toHexString(this.assistDoorUnlock));
        sbuf.append(", driverDoorUnlock=0x");
        sbuf.append(Integer.toHexString(this.driverDoorUnlock));
        sbuf.append(", pPositionClutch=0x");
        sbuf.append(Integer.toHexString(this.pPositionClutch));
        sbuf.append(", hood=0x");
        sbuf.append(Integer.toHexString(this.hood));
        sbuf.append(", trunk=0x");
        sbuf.append(Integer.toHexString(this.trunk));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.rearRightDoorOpen);
        out.writeInt(this.rearLeftDoorOpen);
        out.writeInt(this.assistDoorOpen);
        out.writeInt(this.driverDoorOpen);
        out.writeInt(this.rearRightDoorUnlock);
        out.writeInt(this.rearLeftDoorUnlock);
        out.writeInt(this.assistDoorUnlock);
        out.writeInt(this.driverDoorUnlock);
        out.writeInt(this.pPositionClutch);
        out.writeInt(this.hood);
        out.writeInt(this.trunk);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.rearRightDoorOpen = in.readInt();
        this.rearLeftDoorOpen = in.readInt();
        this.assistDoorOpen = in.readInt();
        this.driverDoorOpen = in.readInt();
        this.rearRightDoorUnlock = in.readInt();
        this.rearLeftDoorUnlock = in.readInt();
        this.assistDoorUnlock = in.readInt();
        this.driverDoorUnlock = in.readInt();
        this.pPositionClutch = in.readInt();
        this.hood = in.readInt();
        this.trunk = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventBCanCarIf m = (TmuEventBCanCarIf) iviMessage;
            if (m.rearRightDoorOpen >= 0) {
                this.rearRightDoorOpen = m.rearRightDoorOpen;
            }
            if (m.rearLeftDoorOpen >= 0) {
                this.rearLeftDoorOpen = m.rearLeftDoorOpen;
            }
            if (m.assistDoorOpen >= 0) {
                this.assistDoorOpen = m.assistDoorOpen;
            }
            if (m.driverDoorOpen >= 0) {
                this.driverDoorOpen = m.driverDoorOpen;
            }
            if (m.rearRightDoorUnlock >= 0) {
                this.rearRightDoorUnlock = m.rearRightDoorUnlock;
            }
            if (m.rearLeftDoorUnlock >= 0) {
                this.rearLeftDoorUnlock = m.rearLeftDoorUnlock;
            }
            if (m.assistDoorUnlock >= 0) {
                this.assistDoorUnlock = m.assistDoorUnlock;
            }
            if (m.driverDoorUnlock >= 0) {
                this.driverDoorUnlock = m.driverDoorUnlock;
            }
            if (m.pPositionClutch >= 0) {
                this.pPositionClutch = m.pPositionClutch;
            }
            if (m.hood >= 0) {
                this.hood = m.hood;
            }
            if (m.trunk >= 0) {
                this.trunk = m.trunk;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.rearRightDoorOpen = 0;
        this.rearLeftDoorOpen = 0;
        this.assistDoorOpen = 0;
        this.driverDoorOpen = 0;
        this.rearRightDoorUnlock = 0;
        this.rearLeftDoorUnlock = 0;
        this.assistDoorUnlock = 0;
        this.driverDoorUnlock = 0;
        this.pPositionClutch = 0;
        this.hood = 0;
        this.trunk = 0;
    }
}
