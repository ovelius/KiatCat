package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe00 extends IVIMessage {
    private static final String TAG = "CanCluPe00";
    public int cfVcuRdy = -1;
    public int mmCfVcuEvRdy = -1;
    public int mmCfVcuLdx12VCharge = -1;

    public CanCluPe00 setCfVcuRdy(int value) {
        this.cfVcuRdy = value;
        return this;
    }

    public CanCluPe00 setMmCfVcuLdx12VCharge(int value) {
        this.mmCfVcuLdx12VCharge = value;
        return this;
    }

    public CanCluPe00 setMmCfVcuEvRdy(int value) {
        this.mmCfVcuEvRdy = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.CAN_CLU_PE_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + b.length + " is given");
            return false;
        }
        this.cfVcuRdy = (b[0] >>> 2) & 1;
        this.mmCfVcuLdx12VCharge = (b[0] >>> 1) & 1;
        this.mmCfVcuEvRdy = (b[0] >>> 0) & 1;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) ((this.cfVcuRdy & 1) << 2);
        r[0] = (byte) (r[0] | ((byte) ((this.mmCfVcuLdx12VCharge & 1) << 1)));
        r[0] = (byte) (r[0] | ((byte) ((this.mmCfVcuEvRdy & 1) << 0)));
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<CanCluPe00(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.CAN_CLU_PE_00.getID()));
        sbuf.append("): cfVcuRdy=0x");
        sbuf.append(Integer.toHexString(this.cfVcuRdy));
        sbuf.append(", mmCfVcuLdx12VCharge=0x");
        sbuf.append(Integer.toHexString(this.mmCfVcuLdx12VCharge));
        sbuf.append(", mmCfVcuEvRdy=0x");
        sbuf.append(Integer.toHexString(this.mmCfVcuEvRdy));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.cfVcuRdy);
        out.writeInt(this.mmCfVcuLdx12VCharge);
        out.writeInt(this.mmCfVcuEvRdy);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.cfVcuRdy = in.readInt();
        this.mmCfVcuLdx12VCharge = in.readInt();
        this.mmCfVcuEvRdy = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            CanCluPe00 m = (CanCluPe00) iviMessage;
            if (m.cfVcuRdy >= 0) {
                this.cfVcuRdy = m.cfVcuRdy;
            }
            if (m.mmCfVcuLdx12VCharge >= 0) {
                this.mmCfVcuLdx12VCharge = m.mmCfVcuLdx12VCharge;
            }
            if (m.mmCfVcuEvRdy >= 0) {
                this.mmCfVcuEvRdy = m.mmCfVcuEvRdy;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.cfVcuRdy = 0;
        this.mmCfVcuLdx12VCharge = 0;
        this.mmCfVcuEvRdy = 0;
    }
}
