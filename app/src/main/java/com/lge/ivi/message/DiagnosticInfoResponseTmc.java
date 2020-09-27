package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseTmc extends IVIMessage {
    public int eonPi = -1;

    /* renamed from: fs */
    public int f628fs = -1;
    public int info = -1;
    public int mode = -1;

    /* renamed from: mp */
    public int f629mp = -1;
    public int piCode = -1;
    public byte[] psName;
    public int pty = -1;
    public int qlevel = -1;
    public int rds = -1;
    public int tmcpll = -1;
    public int usn = -1;

    public byte[] compose() {
        byte[] bArr = new byte[21];
        bArr[0] = (byte) (this.mode & 255);
        if (this.psName != null) {
            System.arraycopy(this.psName, 0, bArr, 1, 8);
        }
        bArr[9] = (byte) ((this.piCode >>> 8) & 255);
        bArr[10] = (byte) (((this.piCode >>> 0) & 255) << 0);
        bArr[11] = (byte) (this.tmcpll & 255);
        bArr[12] = (byte) (this.f628fs & 255);
        bArr[13] = (byte) (this.f629mp & 255);
        bArr[14] = (byte) (this.usn & 255);
        bArr[15] = (byte) (this.rds & 255);
        bArr[16] = (byte) (this.pty & 255);
        bArr[17] = (byte) (this.info & 255);
        bArr[18] = (byte) ((this.eonPi >>> 8) & 255);
        bArr[19] = (byte) (((this.eonPi >>> 0) & 255) << 0);
        bArr[20] = (byte) (this.qlevel & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_TMC.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.psName = null;
        this.piCode = 0;
        this.tmcpll = 0;
        this.f628fs = 0;
        this.f629mp = 0;
        this.usn = 0;
        this.rds = 0;
        this.pty = 0;
        this.info = 0;
        this.eonPi = 0;
        this.qlevel = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 21) {
            Log.e("DiagnosticInfoResponseTmc", "Invalid data size. Expects 21, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.psName = new byte[8];
        System.arraycopy(bArr, 1, this.psName, 0, 8);
        this.piCode = (((bArr[9] >>> 0) & 255) << 8) | (((bArr[10] >>> 0) & 255) << 0);
        this.tmcpll = (bArr[11] >>> 0) & 255;
        this.f628fs = (bArr[12] >>> 0) & 255;
        this.f629mp = (bArr[13] >>> 0) & 255;
        this.usn = (bArr[14] >>> 0) & 255;
        this.rds = (bArr[15] >>> 0) & 255;
        this.pty = (bArr[16] >>> 0) & 255;
        this.info = (bArr[17] >>> 0) & 255;
        this.eonPi = (((bArr[18] >>> 0) & 255) << 8) | (((bArr[19] >>> 0) & 255) << 0);
        this.qlevel = (bArr[20] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.psName = parcel.createByteArray();
        this.piCode = parcel.readInt();
        this.tmcpll = parcel.readInt();
        this.f628fs = parcel.readInt();
        this.f629mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.rds = parcel.readInt();
        this.pty = parcel.readInt();
        this.info = parcel.readInt();
        this.eonPi = parcel.readInt();
        this.qlevel = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseTmc(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_TMC.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("piCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCode));
        stringBuffer.append(", ");
        stringBuffer.append("tmcpll=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmcpll));
        stringBuffer.append(", ");
        stringBuffer.append("fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.f628fs));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f629mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("rds=");
        stringBuffer.append("0x" + Integer.toHexString(this.rds));
        stringBuffer.append(", ");
        stringBuffer.append("pty=");
        stringBuffer.append("0x" + Integer.toHexString(this.pty));
        stringBuffer.append(", ");
        stringBuffer.append("info=");
        stringBuffer.append("0x" + Integer.toHexString(this.info));
        stringBuffer.append(", ");
        stringBuffer.append("eonPi=");
        stringBuffer.append("0x" + Integer.toHexString(this.eonPi));
        stringBuffer.append(", ");
        stringBuffer.append("qlevel=");
        stringBuffer.append("0x" + Integer.toHexString(this.qlevel));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseTmc diagnosticInfoResponseTmc = (DiagnosticInfoResponseTmc) iVIMessage;
            if (diagnosticInfoResponseTmc.mode >= 0) {
                this.mode = diagnosticInfoResponseTmc.mode;
            }
            if (diagnosticInfoResponseTmc.psName != null) {
                if (diagnosticInfoResponseTmc.psName.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg psName. Expected size is 8, but " + diagnosticInfoResponseTmc.psName.length + " is given");
                }
                this.psName = (byte[]) diagnosticInfoResponseTmc.psName.clone();
            }
            if (diagnosticInfoResponseTmc.piCode >= 0) {
                this.piCode = diagnosticInfoResponseTmc.piCode;
            }
            if (diagnosticInfoResponseTmc.tmcpll >= 0) {
                this.tmcpll = diagnosticInfoResponseTmc.tmcpll;
            }
            if (diagnosticInfoResponseTmc.f628fs >= 0) {
                this.f628fs = diagnosticInfoResponseTmc.f628fs;
            }
            if (diagnosticInfoResponseTmc.f629mp >= 0) {
                this.f629mp = diagnosticInfoResponseTmc.f629mp;
            }
            if (diagnosticInfoResponseTmc.usn >= 0) {
                this.usn = diagnosticInfoResponseTmc.usn;
            }
            if (diagnosticInfoResponseTmc.rds >= 0) {
                this.rds = diagnosticInfoResponseTmc.rds;
            }
            if (diagnosticInfoResponseTmc.pty >= 0) {
                this.pty = diagnosticInfoResponseTmc.pty;
            }
            if (diagnosticInfoResponseTmc.info >= 0) {
                this.info = diagnosticInfoResponseTmc.info;
            }
            if (diagnosticInfoResponseTmc.eonPi >= 0) {
                this.eonPi = diagnosticInfoResponseTmc.eonPi;
            }
            if (diagnosticInfoResponseTmc.qlevel >= 0) {
                this.qlevel = diagnosticInfoResponseTmc.qlevel;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeByteArray(this.psName);
        parcel.writeInt(this.piCode);
        parcel.writeInt(this.tmcpll);
        parcel.writeInt(this.f628fs);
        parcel.writeInt(this.f629mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.rds);
        parcel.writeInt(this.pty);
        parcel.writeInt(this.info);
        parcel.writeInt(this.eonPi);
        parcel.writeInt(this.qlevel);
    }
}
