package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseRdsAfLog extends IVIMessage {
    public int afOn = -1;
    public int afType = -1;

    /* renamed from: bw */
    public int f625bw = -1;

    /* renamed from: fs */
    public int f626fs = -1;
    public int largeQ = -1;
    public int mode = -1;

    /* renamed from: mp */
    public int f627mp = -1;
    public int nowpll = -1;
    public int piCode = -1;
    public int rds = -1;
    public int reserved = -1;
    public int trip = -1;
    public int usn = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) ((this.piCode >>> 8) & 255), (byte) (((this.piCode >>> 0) & 255) << 0), (byte) (this.nowpll & 255), (byte) (this.f626fs & 255), (byte) (this.f627mp & 255), (byte) (this.usn & 255), (byte) (this.rds & 255), (byte) (this.f625bw & 255), (byte) (this.largeQ & 255), (byte) (this.afOn & 255), (byte) (this.afType & 255), (byte) ((this.trip >>> 8) & 255), (byte) (((this.trip >>> 0) & 255) << 0), (byte) ((this.reserved >>> 8) & 255), (byte) (((this.reserved >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_RDS_AF_LOG.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.piCode = 0;
        this.nowpll = 0;
        this.f626fs = 0;
        this.f627mp = 0;
        this.usn = 0;
        this.rds = 0;
        this.f625bw = 0;
        this.largeQ = 0;
        this.afOn = 0;
        this.afType = 0;
        this.trip = 0;
        this.reserved = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 16) {
            Log.e("DiagnosticInfoResponseRdsAfLog", "Invalid data size. Expects 16, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.piCode = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.nowpll = (bArr[3] >>> 0) & 255;
        this.f626fs = (bArr[4] >>> 0) & 255;
        this.f627mp = (bArr[5] >>> 0) & 255;
        this.usn = (bArr[6] >>> 0) & 255;
        this.rds = (bArr[7] >>> 0) & 255;
        this.f625bw = (bArr[8] >>> 0) & 255;
        this.largeQ = (bArr[9] >>> 0) & 255;
        this.afOn = (bArr[10] >>> 0) & 255;
        this.afType = (bArr[11] >>> 0) & 255;
        this.trip = (((bArr[12] >>> 0) & 255) << 8) | (((bArr[13] >>> 0) & 255) << 0);
        this.reserved = (((bArr[14] >>> 0) & 255) << 8) | (((bArr[15] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.piCode = parcel.readInt();
        this.nowpll = parcel.readInt();
        this.f626fs = parcel.readInt();
        this.f627mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.rds = parcel.readInt();
        this.f625bw = parcel.readInt();
        this.largeQ = parcel.readInt();
        this.afOn = parcel.readInt();
        this.afType = parcel.readInt();
        this.trip = parcel.readInt();
        this.reserved = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseRdsAfLog(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_RDS_AF_LOG.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("piCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCode));
        stringBuffer.append(", ");
        stringBuffer.append("nowpll=");
        stringBuffer.append("0x" + Integer.toHexString(this.nowpll));
        stringBuffer.append(", ");
        stringBuffer.append("fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.f626fs));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f627mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("rds=");
        stringBuffer.append("0x" + Integer.toHexString(this.rds));
        stringBuffer.append(", ");
        stringBuffer.append("bw=");
        stringBuffer.append("0x" + Integer.toHexString(this.f625bw));
        stringBuffer.append(", ");
        stringBuffer.append("largeQ=");
        stringBuffer.append("0x" + Integer.toHexString(this.largeQ));
        stringBuffer.append(", ");
        stringBuffer.append("afOn=");
        stringBuffer.append("0x" + Integer.toHexString(this.afOn));
        stringBuffer.append(", ");
        stringBuffer.append("afType=");
        stringBuffer.append("0x" + Integer.toHexString(this.afType));
        stringBuffer.append(", ");
        stringBuffer.append("trip=");
        stringBuffer.append("0x" + Integer.toHexString(this.trip));
        stringBuffer.append(", ");
        stringBuffer.append("reserved=");
        stringBuffer.append("0x" + Integer.toHexString(this.reserved));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseRdsAfLog diagnosticInfoResponseRdsAfLog = (DiagnosticInfoResponseRdsAfLog) iVIMessage;
            if (diagnosticInfoResponseRdsAfLog.mode >= 0) {
                this.mode = diagnosticInfoResponseRdsAfLog.mode;
            }
            if (diagnosticInfoResponseRdsAfLog.piCode >= 0) {
                this.piCode = diagnosticInfoResponseRdsAfLog.piCode;
            }
            if (diagnosticInfoResponseRdsAfLog.nowpll >= 0) {
                this.nowpll = diagnosticInfoResponseRdsAfLog.nowpll;
            }
            if (diagnosticInfoResponseRdsAfLog.f626fs >= 0) {
                this.f626fs = diagnosticInfoResponseRdsAfLog.f626fs;
            }
            if (diagnosticInfoResponseRdsAfLog.f627mp >= 0) {
                this.f627mp = diagnosticInfoResponseRdsAfLog.f627mp;
            }
            if (diagnosticInfoResponseRdsAfLog.usn >= 0) {
                this.usn = diagnosticInfoResponseRdsAfLog.usn;
            }
            if (diagnosticInfoResponseRdsAfLog.rds >= 0) {
                this.rds = diagnosticInfoResponseRdsAfLog.rds;
            }
            if (diagnosticInfoResponseRdsAfLog.f625bw >= 0) {
                this.f625bw = diagnosticInfoResponseRdsAfLog.f625bw;
            }
            if (diagnosticInfoResponseRdsAfLog.largeQ >= 0) {
                this.largeQ = diagnosticInfoResponseRdsAfLog.largeQ;
            }
            if (diagnosticInfoResponseRdsAfLog.afOn >= 0) {
                this.afOn = diagnosticInfoResponseRdsAfLog.afOn;
            }
            if (diagnosticInfoResponseRdsAfLog.afType >= 0) {
                this.afType = diagnosticInfoResponseRdsAfLog.afType;
            }
            if (diagnosticInfoResponseRdsAfLog.trip >= 0) {
                this.trip = diagnosticInfoResponseRdsAfLog.trip;
            }
            if (diagnosticInfoResponseRdsAfLog.reserved >= 0) {
                this.reserved = diagnosticInfoResponseRdsAfLog.reserved;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.piCode);
        parcel.writeInt(this.nowpll);
        parcel.writeInt(this.f626fs);
        parcel.writeInt(this.f627mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.rds);
        parcel.writeInt(this.f625bw);
        parcel.writeInt(this.largeQ);
        parcel.writeInt(this.afOn);
        parcel.writeInt(this.afType);
        parcel.writeInt(this.trip);
        parcel.writeInt(this.reserved);
    }
}
