package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseAfTraceLog extends IVIMessage {

    /* renamed from: fs */
    public int f616fs = -1;
    public int largeQ = -1;
    public int mode = -1;

    /* renamed from: mp */
    public int f617mp = -1;
    public int nowpll = -1;
    public int usn = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.nowpll & 255), (byte) (this.f616fs & 255), (byte) (this.f617mp & 255), (byte) (this.usn & 255), (byte) (this.largeQ & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_AF_TRACE_LOG.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.nowpll = 0;
        this.f616fs = 0;
        this.f617mp = 0;
        this.usn = 0;
        this.largeQ = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 6) {
            Log.e("DiagnosticInfoResponseAfTraceLog", "Invalid data size. Expects 6, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.nowpll = (bArr[1] >>> 0) & 255;
        this.f616fs = (bArr[2] >>> 0) & 255;
        this.f617mp = (bArr[3] >>> 0) & 255;
        this.usn = (bArr[4] >>> 0) & 255;
        this.largeQ = (bArr[5] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.nowpll = parcel.readInt();
        this.f616fs = parcel.readInt();
        this.f617mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.largeQ = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseAfTraceLog(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_AF_TRACE_LOG.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("nowpll=");
        stringBuffer.append("0x" + Integer.toHexString(this.nowpll));
        stringBuffer.append(", ");
        stringBuffer.append("fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.f616fs));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f617mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("largeQ=");
        stringBuffer.append("0x" + Integer.toHexString(this.largeQ));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseAfTraceLog diagnosticInfoResponseAfTraceLog = (DiagnosticInfoResponseAfTraceLog) iVIMessage;
            if (diagnosticInfoResponseAfTraceLog.mode >= 0) {
                this.mode = diagnosticInfoResponseAfTraceLog.mode;
            }
            if (diagnosticInfoResponseAfTraceLog.nowpll >= 0) {
                this.nowpll = diagnosticInfoResponseAfTraceLog.nowpll;
            }
            if (diagnosticInfoResponseAfTraceLog.f616fs >= 0) {
                this.f616fs = diagnosticInfoResponseAfTraceLog.f616fs;
            }
            if (diagnosticInfoResponseAfTraceLog.f617mp >= 0) {
                this.f617mp = diagnosticInfoResponseAfTraceLog.f617mp;
            }
            if (diagnosticInfoResponseAfTraceLog.usn >= 0) {
                this.usn = diagnosticInfoResponseAfTraceLog.usn;
            }
            if (diagnosticInfoResponseAfTraceLog.largeQ >= 0) {
                this.largeQ = diagnosticInfoResponseAfTraceLog.largeQ;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.nowpll);
        parcel.writeInt(this.f616fs);
        parcel.writeInt(this.f617mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.largeQ);
    }
}
