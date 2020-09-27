package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskVolume extends IVIMessage {
    public int aux = -1;
    public int beep = -1;
    public int btAudio = -1;
    public int carplayNavi = -1;
    public int carplayPhone = -1;
    public int carplayPhoneBell = -1;
    public int carplaySiri = -1;
    public int dabInfo = -1;
    public int gpmGuidance = -1;
    public int gpmVr = -1;
    public int iboxCall = -1;
    public int media = -1;
    public int navi = -1;
    public int phone = -1;
    public int phoneBell = -1;

    /* renamed from: ta */
    public int f511ta = -1;
    public int tmuCall = -1;
    public int tmuTbt = -1;

    /* renamed from: vr */
    public int f512vr = -1;

    public byte[] compose() {
        byte[] bArr = new byte[22];
        bArr[0] = (byte) (this.media & 255);
        bArr[1] = (byte) (this.navi & 255);
        bArr[2] = (byte) (this.phone & 255);
        bArr[3] = (byte) (this.aux & 255);
        bArr[4] = (byte) (this.f511ta & 255);
        bArr[5] = (byte) (this.beep & 255);
        bArr[6] = (byte) (this.btAudio & 255);
        bArr[7] = (byte) (this.dabInfo & 255);
        bArr[8] = (byte) (this.phoneBell & 255);
        bArr[9] = (byte) (this.tmuCall & 255);
        bArr[10] = (byte) (this.tmuTbt & 255);
        bArr[12] = (byte) (this.carplaySiri & 255);
        bArr[13] = (byte) (this.carplayNavi & 255);
        bArr[14] = (byte) (this.carplayPhone & 255);
        bArr[15] = (byte) (this.carplayPhoneBell & 255);
        bArr[17] = (byte) (this.gpmGuidance & 255);
        bArr[18] = (byte) (this.gpmVr & 255);
        bArr[19] = (byte) (this.f512vr & 255);
        bArr[20] = (byte) (this.iboxCall & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_VOLUME.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.media = 0;
        this.navi = 0;
        this.phone = 0;
        this.aux = 0;
        this.f511ta = 0;
        this.beep = 0;
        this.btAudio = 0;
        this.dabInfo = 0;
        this.phoneBell = 0;
        this.tmuCall = 0;
        this.tmuTbt = 0;
        this.carplaySiri = 0;
        this.carplayNavi = 0;
        this.carplayPhone = 0;
        this.carplayPhoneBell = 0;
        this.gpmGuidance = 0;
        this.gpmVr = 0;
        this.f512vr = 0;
        this.iboxCall = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 22) {
            Log.e("AskVolume", "Invalid data size. Expects 22, but " + bArr.length + " is given");
            return false;
        }
        this.media = (bArr[0] >>> 0) & 255;
        this.navi = (bArr[1] >>> 0) & 255;
        this.phone = (bArr[2] >>> 0) & 255;
        this.aux = (bArr[3] >>> 0) & 255;
        this.f511ta = (bArr[4] >>> 0) & 255;
        this.beep = (bArr[5] >>> 0) & 255;
        this.btAudio = (bArr[6] >>> 0) & 255;
        this.dabInfo = (bArr[7] >>> 0) & 255;
        this.phoneBell = (bArr[8] >>> 0) & 255;
        this.tmuCall = (bArr[9] >>> 0) & 255;
        this.tmuTbt = (bArr[10] >>> 0) & 255;
        this.carplaySiri = (bArr[12] >>> 0) & 255;
        this.carplayNavi = (bArr[13] >>> 0) & 255;
        this.carplayPhone = (bArr[14] >>> 0) & 255;
        this.carplayPhoneBell = (bArr[15] >>> 0) & 255;
        this.gpmGuidance = (bArr[17] >>> 0) & 255;
        this.gpmVr = (bArr[18] >>> 0) & 255;
        this.f512vr = (bArr[19] >>> 0) & 255;
        this.iboxCall = (bArr[20] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.media = parcel.readInt();
        this.navi = parcel.readInt();
        this.phone = parcel.readInt();
        this.aux = parcel.readInt();
        this.f511ta = parcel.readInt();
        this.beep = parcel.readInt();
        this.btAudio = parcel.readInt();
        this.dabInfo = parcel.readInt();
        this.phoneBell = parcel.readInt();
        this.tmuCall = parcel.readInt();
        this.tmuTbt = parcel.readInt();
        this.carplaySiri = parcel.readInt();
        this.carplayNavi = parcel.readInt();
        this.carplayPhone = parcel.readInt();
        this.carplayPhoneBell = parcel.readInt();
        this.gpmGuidance = parcel.readInt();
        this.gpmVr = parcel.readInt();
        this.f512vr = parcel.readInt();
        this.iboxCall = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskVolume(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_VOLUME.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("media=");
        stringBuffer.append("0x" + Integer.toHexString(this.media));
        stringBuffer.append(", ");
        stringBuffer.append("navi=");
        stringBuffer.append("0x" + Integer.toHexString(this.navi));
        stringBuffer.append(", ");
        stringBuffer.append("phone=");
        stringBuffer.append("0x" + Integer.toHexString(this.phone));
        stringBuffer.append(", ");
        stringBuffer.append("aux=");
        stringBuffer.append("0x" + Integer.toHexString(this.aux));
        stringBuffer.append(", ");
        stringBuffer.append("ta=");
        stringBuffer.append("0x" + Integer.toHexString(this.f511ta));
        stringBuffer.append(", ");
        stringBuffer.append("beep=");
        stringBuffer.append("0x" + Integer.toHexString(this.beep));
        stringBuffer.append(", ");
        stringBuffer.append("btAudio=");
        stringBuffer.append("0x" + Integer.toHexString(this.btAudio));
        stringBuffer.append(", ");
        stringBuffer.append("dabInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.dabInfo));
        stringBuffer.append(", ");
        stringBuffer.append("phoneBell=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneBell));
        stringBuffer.append(", ");
        stringBuffer.append("tmuCall=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuCall));
        stringBuffer.append(", ");
        stringBuffer.append("tmuTbt=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuTbt));
        stringBuffer.append(", ");
        stringBuffer.append("carplaySiri=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplaySiri));
        stringBuffer.append(", ");
        stringBuffer.append("carplayNavi=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayNavi));
        stringBuffer.append(", ");
        stringBuffer.append("carplayPhone=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayPhone));
        stringBuffer.append(", ");
        stringBuffer.append("carplayPhoneBell=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayPhoneBell));
        stringBuffer.append(", ");
        stringBuffer.append("gpmGuidance=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmGuidance));
        stringBuffer.append(", ");
        stringBuffer.append("gpmVr=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmVr));
        stringBuffer.append(", ");
        stringBuffer.append("vr=");
        stringBuffer.append("0x" + Integer.toHexString(this.f512vr));
        stringBuffer.append(", ");
        stringBuffer.append("iboxCall=");
        stringBuffer.append("0x" + Integer.toHexString(this.iboxCall));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskVolume askVolume = (AskVolume) iVIMessage;
            if (askVolume.media >= 0) {
                this.media = askVolume.media;
            }
            if (askVolume.navi >= 0) {
                this.navi = askVolume.navi;
            }
            if (askVolume.phone >= 0) {
                this.phone = askVolume.phone;
            }
            if (askVolume.aux >= 0) {
                this.aux = askVolume.aux;
            }
            if (askVolume.f511ta >= 0) {
                this.f511ta = askVolume.f511ta;
            }
            if (askVolume.beep >= 0) {
                this.beep = askVolume.beep;
            }
            if (askVolume.btAudio >= 0) {
                this.btAudio = askVolume.btAudio;
            }
            if (askVolume.dabInfo >= 0) {
                this.dabInfo = askVolume.dabInfo;
            }
            if (askVolume.phoneBell >= 0) {
                this.phoneBell = askVolume.phoneBell;
            }
            if (askVolume.tmuCall >= 0) {
                this.tmuCall = askVolume.tmuCall;
            }
            if (askVolume.tmuTbt >= 0) {
                this.tmuTbt = askVolume.tmuTbt;
            }
            if (askVolume.carplaySiri >= 0) {
                this.carplaySiri = askVolume.carplaySiri;
            }
            if (askVolume.carplayNavi >= 0) {
                this.carplayNavi = askVolume.carplayNavi;
            }
            if (askVolume.carplayPhone >= 0) {
                this.carplayPhone = askVolume.carplayPhone;
            }
            if (askVolume.carplayPhoneBell >= 0) {
                this.carplayPhoneBell = askVolume.carplayPhoneBell;
            }
            if (askVolume.gpmGuidance >= 0) {
                this.gpmGuidance = askVolume.gpmGuidance;
            }
            if (askVolume.gpmVr >= 0) {
                this.gpmVr = askVolume.gpmVr;
            }
            if (askVolume.f512vr >= 0) {
                this.f512vr = askVolume.f512vr;
            }
            if (askVolume.iboxCall >= 0) {
                this.iboxCall = askVolume.iboxCall;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.media);
        parcel.writeInt(this.navi);
        parcel.writeInt(this.phone);
        parcel.writeInt(this.aux);
        parcel.writeInt(this.f511ta);
        parcel.writeInt(this.beep);
        parcel.writeInt(this.btAudio);
        parcel.writeInt(this.dabInfo);
        parcel.writeInt(this.phoneBell);
        parcel.writeInt(this.tmuCall);
        parcel.writeInt(this.tmuTbt);
        parcel.writeInt(this.carplaySiri);
        parcel.writeInt(this.carplayNavi);
        parcel.writeInt(this.carplayPhone);
        parcel.writeInt(this.carplayPhoneBell);
        parcel.writeInt(this.gpmGuidance);
        parcel.writeInt(this.gpmVr);
        parcel.writeInt(this.f512vr);
        parcel.writeInt(this.iboxCall);
    }
}
