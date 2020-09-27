package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseSoundB extends IVIMessage {
    public int audioVol = -1;
    public int auxBass = -1;
    public int auxMid = -1;
    public int auxTreble = -1;
    public int avc = -1;
    public int avcSpeed = -1;
    public int avcTable = -1;
    public int balance = -1;
    public int bass = -1;
    public int beep = -1;
    public int eqMode = -1;
    public int fader = -1;
    public int loudness = -1;
    public int mid = -1;
    public int mode = -1;
    public int powerBass = -1;
    public int speedConter = -1;
    public int surround = -1;
    public int treble = -1;
    public int veq = -1;
    public byte[] volume;
    public int welcoming = -1;

    public byte[] compose() {
        byte[] bArr = new byte[39];
        bArr[0] = (byte) (this.mode & 255);
        bArr[1] = (byte) (this.loudness & 255);
        bArr[2] = (byte) (this.bass & 255);
        bArr[3] = (byte) (this.mid & 255);
        bArr[4] = (byte) (this.treble & 255);
        bArr[5] = (byte) (this.balance & 255);
        bArr[6] = (byte) (this.fader & 255);
        bArr[7] = (byte) (this.veq & 255);
        bArr[8] = (byte) (this.avc & 255);
        bArr[9] = (byte) (this.surround & 255);
        bArr[10] = (byte) (this.beep & 255);
        bArr[11] = (byte) (this.powerBass & 255);
        bArr[12] = (byte) (this.auxBass & 255);
        bArr[13] = (byte) (this.auxMid & 255);
        bArr[14] = (byte) (this.auxTreble & 255);
        bArr[15] = (byte) (this.welcoming & 255);
        if (this.volume != null) {
            System.arraycopy(this.volume, 0, bArr, 16, 12);
        }
        bArr[28] = (byte) ((this.audioVol >>> 24) & 255);
        bArr[29] = (byte) (((this.audioVol >>> 16) & 255) << 0);
        bArr[30] = (byte) (((this.audioVol >>> 8) & 255) << 0);
        bArr[31] = (byte) (((this.audioVol >>> 0) & 255) << 0);
        bArr[32] = (byte) (this.avcTable & 255);
        bArr[33] = (byte) (this.avcSpeed & 255);
        bArr[34] = (byte) (this.eqMode & 255);
        bArr[35] = (byte) ((this.speedConter >>> 24) & 255);
        bArr[36] = (byte) (((this.speedConter >>> 16) & 255) << 0);
        bArr[37] = (byte) (((this.speedConter >>> 8) & 255) << 0);
        bArr[38] = (byte) (((this.speedConter >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_SOUND_B.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.loudness = 0;
        this.bass = 0;
        this.mid = 0;
        this.treble = 0;
        this.balance = 0;
        this.fader = 0;
        this.veq = 0;
        this.avc = 0;
        this.surround = 0;
        this.beep = 0;
        this.powerBass = 0;
        this.auxBass = 0;
        this.auxMid = 0;
        this.auxTreble = 0;
        this.welcoming = 0;
        this.volume = null;
        this.audioVol = 0;
        this.avcTable = 0;
        this.avcSpeed = 0;
        this.eqMode = 0;
        this.speedConter = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 39) {
            Log.e("DiagnosticInfoResponseSoundB", "Invalid data size. Expects 39, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.loudness = (bArr[1] >>> 0) & 255;
        this.bass = (bArr[2] >>> 0) & 255;
        this.mid = (bArr[3] >>> 0) & 255;
        this.treble = (bArr[4] >>> 0) & 255;
        this.balance = (bArr[5] >>> 0) & 255;
        this.fader = (bArr[6] >>> 0) & 255;
        this.veq = (bArr[7] >>> 0) & 255;
        this.avc = (bArr[8] >>> 0) & 255;
        this.surround = (bArr[9] >>> 0) & 255;
        this.beep = (bArr[10] >>> 0) & 255;
        this.powerBass = (bArr[11] >>> 0) & 255;
        this.auxBass = (bArr[12] >>> 0) & 255;
        this.auxMid = (bArr[13] >>> 0) & 255;
        this.auxTreble = (bArr[14] >>> 0) & 255;
        this.welcoming = (bArr[15] >>> 0) & 255;
        this.volume = new byte[12];
        System.arraycopy(bArr, 16, this.volume, 0, 12);
        this.audioVol = (((bArr[28] >>> 0) & 255) << 24) | (((bArr[29] >>> 0) & 255) << 16) | (((bArr[30] >>> 0) & 255) << 8) | (((bArr[31] >>> 0) & 255) << 0);
        this.avcTable = (bArr[32] >>> 0) & 255;
        this.avcSpeed = (bArr[33] >>> 0) & 255;
        this.eqMode = (bArr[34] >>> 0) & 255;
        this.speedConter = (((bArr[35] >>> 0) & 255) << 24) | (((bArr[36] >>> 0) & 255) << 16) | (((bArr[37] >>> 0) & 255) << 8) | (((bArr[38] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.loudness = parcel.readInt();
        this.bass = parcel.readInt();
        this.mid = parcel.readInt();
        this.treble = parcel.readInt();
        this.balance = parcel.readInt();
        this.fader = parcel.readInt();
        this.veq = parcel.readInt();
        this.avc = parcel.readInt();
        this.surround = parcel.readInt();
        this.beep = parcel.readInt();
        this.powerBass = parcel.readInt();
        this.auxBass = parcel.readInt();
        this.auxMid = parcel.readInt();
        this.auxTreble = parcel.readInt();
        this.welcoming = parcel.readInt();
        this.volume = parcel.createByteArray();
        this.audioVol = parcel.readInt();
        this.avcTable = parcel.readInt();
        this.avcSpeed = parcel.readInt();
        this.eqMode = parcel.readInt();
        this.speedConter = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseSoundB(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_SOUND_B.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("loudness=");
        stringBuffer.append("0x" + Integer.toHexString(this.loudness));
        stringBuffer.append(", ");
        stringBuffer.append("bass=");
        stringBuffer.append("0x" + Integer.toHexString(this.bass));
        stringBuffer.append(", ");
        stringBuffer.append("mid=");
        stringBuffer.append("0x" + Integer.toHexString(this.mid));
        stringBuffer.append(", ");
        stringBuffer.append("treble=");
        stringBuffer.append("0x" + Integer.toHexString(this.treble));
        stringBuffer.append(", ");
        stringBuffer.append("balance=");
        stringBuffer.append("0x" + Integer.toHexString(this.balance));
        stringBuffer.append(", ");
        stringBuffer.append("fader=");
        stringBuffer.append("0x" + Integer.toHexString(this.fader));
        stringBuffer.append(", ");
        stringBuffer.append("veq=");
        stringBuffer.append("0x" + Integer.toHexString(this.veq));
        stringBuffer.append(", ");
        stringBuffer.append("avc=");
        stringBuffer.append("0x" + Integer.toHexString(this.avc));
        stringBuffer.append(", ");
        stringBuffer.append("surround=");
        stringBuffer.append("0x" + Integer.toHexString(this.surround));
        stringBuffer.append(", ");
        stringBuffer.append("beep=");
        stringBuffer.append("0x" + Integer.toHexString(this.beep));
        stringBuffer.append(", ");
        stringBuffer.append("powerBass=");
        stringBuffer.append("0x" + Integer.toHexString(this.powerBass));
        stringBuffer.append(", ");
        stringBuffer.append("auxBass=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxBass));
        stringBuffer.append(", ");
        stringBuffer.append("auxMid=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxMid));
        stringBuffer.append(", ");
        stringBuffer.append("auxTreble=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxTreble));
        stringBuffer.append(", ");
        stringBuffer.append("welcoming=");
        stringBuffer.append("0x" + Integer.toHexString(this.welcoming));
        stringBuffer.append(", ");
        stringBuffer.append("audioVol=");
        stringBuffer.append("0x" + Integer.toHexString(this.audioVol));
        stringBuffer.append(", ");
        stringBuffer.append("avcTable=");
        stringBuffer.append("0x" + Integer.toHexString(this.avcTable));
        stringBuffer.append(", ");
        stringBuffer.append("avcSpeed=");
        stringBuffer.append("0x" + Integer.toHexString(this.avcSpeed));
        stringBuffer.append(", ");
        stringBuffer.append("eqMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.eqMode));
        stringBuffer.append(", ");
        stringBuffer.append("speedConter=");
        stringBuffer.append("0x" + Integer.toHexString(this.speedConter));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseSoundB diagnosticInfoResponseSoundB = (DiagnosticInfoResponseSoundB) iVIMessage;
            if (diagnosticInfoResponseSoundB.mode >= 0) {
                this.mode = diagnosticInfoResponseSoundB.mode;
            }
            if (diagnosticInfoResponseSoundB.loudness >= 0) {
                this.loudness = diagnosticInfoResponseSoundB.loudness;
            }
            if (diagnosticInfoResponseSoundB.bass >= 0) {
                this.bass = diagnosticInfoResponseSoundB.bass;
            }
            if (diagnosticInfoResponseSoundB.mid >= 0) {
                this.mid = diagnosticInfoResponseSoundB.mid;
            }
            if (diagnosticInfoResponseSoundB.treble >= 0) {
                this.treble = diagnosticInfoResponseSoundB.treble;
            }
            if (diagnosticInfoResponseSoundB.balance >= 0) {
                this.balance = diagnosticInfoResponseSoundB.balance;
            }
            if (diagnosticInfoResponseSoundB.fader >= 0) {
                this.fader = diagnosticInfoResponseSoundB.fader;
            }
            if (diagnosticInfoResponseSoundB.veq >= 0) {
                this.veq = diagnosticInfoResponseSoundB.veq;
            }
            if (diagnosticInfoResponseSoundB.avc >= 0) {
                this.avc = diagnosticInfoResponseSoundB.avc;
            }
            if (diagnosticInfoResponseSoundB.surround >= 0) {
                this.surround = diagnosticInfoResponseSoundB.surround;
            }
            if (diagnosticInfoResponseSoundB.beep >= 0) {
                this.beep = diagnosticInfoResponseSoundB.beep;
            }
            if (diagnosticInfoResponseSoundB.powerBass >= 0) {
                this.powerBass = diagnosticInfoResponseSoundB.powerBass;
            }
            if (diagnosticInfoResponseSoundB.auxBass >= 0) {
                this.auxBass = diagnosticInfoResponseSoundB.auxBass;
            }
            if (diagnosticInfoResponseSoundB.auxMid >= 0) {
                this.auxMid = diagnosticInfoResponseSoundB.auxMid;
            }
            if (diagnosticInfoResponseSoundB.auxTreble >= 0) {
                this.auxTreble = diagnosticInfoResponseSoundB.auxTreble;
            }
            if (diagnosticInfoResponseSoundB.welcoming >= 0) {
                this.welcoming = diagnosticInfoResponseSoundB.welcoming;
            }
            if (diagnosticInfoResponseSoundB.volume != null) {
                if (diagnosticInfoResponseSoundB.volume.length != 12) {
                    throw new IllegalArgumentException("Given message has invalid arg volume. Expected size is 12, but " + diagnosticInfoResponseSoundB.volume.length + " is given");
                }
                this.volume = (byte[]) diagnosticInfoResponseSoundB.volume.clone();
            }
            if (diagnosticInfoResponseSoundB.audioVol >= 0) {
                this.audioVol = diagnosticInfoResponseSoundB.audioVol;
            }
            if (diagnosticInfoResponseSoundB.avcTable >= 0) {
                this.avcTable = diagnosticInfoResponseSoundB.avcTable;
            }
            if (diagnosticInfoResponseSoundB.avcSpeed >= 0) {
                this.avcSpeed = diagnosticInfoResponseSoundB.avcSpeed;
            }
            if (diagnosticInfoResponseSoundB.eqMode >= 0) {
                this.eqMode = diagnosticInfoResponseSoundB.eqMode;
            }
            if (diagnosticInfoResponseSoundB.speedConter >= 0) {
                this.speedConter = diagnosticInfoResponseSoundB.speedConter;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.loudness);
        parcel.writeInt(this.bass);
        parcel.writeInt(this.mid);
        parcel.writeInt(this.treble);
        parcel.writeInt(this.balance);
        parcel.writeInt(this.fader);
        parcel.writeInt(this.veq);
        parcel.writeInt(this.avc);
        parcel.writeInt(this.surround);
        parcel.writeInt(this.beep);
        parcel.writeInt(this.powerBass);
        parcel.writeInt(this.auxBass);
        parcel.writeInt(this.auxMid);
        parcel.writeInt(this.auxTreble);
        parcel.writeInt(this.welcoming);
        parcel.writeByteArray(this.volume);
        parcel.writeInt(this.audioVol);
        parcel.writeInt(this.avcTable);
        parcel.writeInt(this.avcSpeed);
        parcel.writeInt(this.eqMode);
        parcel.writeInt(this.speedConter);
    }
}
