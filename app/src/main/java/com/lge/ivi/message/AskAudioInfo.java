package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskAudioInfo extends IVIMessage {
    public int amp13ChMute = -1;
    public int amp24ChMute = -1;
    public int ampMuteStatus = -1;
    public int ampStanby = -1;
    public int audioMode = -1;
    public int band = -1;
    public int carplayAlert = -1;
    public int carplayNavi = -1;
    public int carplayPhone = -1;
    public int carplayPhoneBell = -1;
    public int carplaySiri = -1;
    public int chime = -1;
    public int dsp2ndSecondaryMuteH = -1;
    public int dsp2ndSecondaryMuteL = -1;
    public int dspFlMuteH = -1;
    public int dspFlMuteL = -1;
    public int dspFrMuteH = -1;
    public int dspFrMuteL = -1;
    public int dspMuteStatus = -1;
    public int dspNaviMuteH = -1;
    public int dspNaviMuteL = -1;
    public int dspPhoneMuteH = -1;
    public int dspPhoneMuteL = -1;
    public int dspPrimaryMuteH = -1;
    public int dspPrimaryMuteL = -1;
    public int dspRlMuteH = -1;
    public int dspRlMuteL = -1;
    public int dspRrMuteH = -1;
    public int dspRrMuteL = -1;
    public int dspSecondaryMuteH = -1;
    public int dspSecondaryMuteL = -1;
    public int gpmGuidance = -1;
    public int gpmVr = -1;
    public int hfMode = -1;
    public int huInfo = -1;
    public int keyMuteStatus = -1;
    public int makerId = -1;
    public int muteStatus = -1;
    public int navi = -1;
    public int naviMode = -1;
    public int phone = -1;
    public int phoneBell = -1;
    public int spdifMute = -1;
    public int src = -1;
    public int surroundStatus = -1;
    public int tmuCall = -1;
    public int tmuTbt = -1;

    /* renamed from: vr */
    public int f488vr = -1;
    public int welcoming = -1;

    public byte[] compose() {
        byte[] bArr = new byte[64];
        bArr[0] = (byte) (this.src & 255);
        bArr[1] = (byte) (this.band & 255);
        bArr[2] = (byte) (this.navi & 255);
        bArr[3] = (byte) (this.phone & 255);
        bArr[4] = (byte) (this.phoneBell & 255);
        bArr[5] = (byte) (this.f488vr & 255);
        bArr[6] = (byte) (this.tmuCall & 255);
        bArr[7] = (byte) (this.tmuTbt & 255);
        bArr[8] = (byte) (this.welcoming & 255);
        bArr[9] = (byte) (this.chime & 255);
        bArr[10] = (byte) (this.carplaySiri & 255);
        bArr[11] = (byte) (this.carplayPhone & 255);
        bArr[12] = (byte) (this.carplayPhoneBell & 255);
        bArr[13] = (byte) (this.carplayNavi & 255);
        bArr[14] = (byte) (this.carplayAlert & 255);
        bArr[15] = (byte) (this.gpmGuidance & 255);
        bArr[16] = (byte) (this.gpmVr & 255);
        bArr[23] = (byte) (this.dspMuteStatus & 255);
        bArr[24] = (byte) (this.ampMuteStatus & 255);
        bArr[25] = (byte) (this.keyMuteStatus & 255);
        bArr[29] = (byte) (this.dspPrimaryMuteH & 255);
        bArr[30] = (byte) (this.dspPrimaryMuteL & 255);
        bArr[31] = (byte) (this.dspSecondaryMuteH & 255);
        bArr[32] = (byte) (this.dspSecondaryMuteL & 255);
        bArr[33] = (byte) (this.dsp2ndSecondaryMuteH & 255);
        bArr[34] = (byte) (this.dsp2ndSecondaryMuteL & 255);
        bArr[35] = (byte) (this.dspPhoneMuteH & 255);
        bArr[36] = (byte) (this.dspPhoneMuteL & 255);
        bArr[37] = (byte) (this.dspNaviMuteH & 255);
        bArr[38] = (byte) (this.dspNaviMuteL & 255);
        bArr[39] = (byte) (this.dspFlMuteH & 255);
        bArr[40] = (byte) (this.dspFlMuteL & 255);
        bArr[41] = (byte) (this.dspFrMuteH & 255);
        bArr[42] = (byte) (this.dspFrMuteL & 255);
        bArr[43] = (byte) (this.dspRlMuteH & 255);
        bArr[44] = (byte) (this.dspRlMuteL & 255);
        bArr[45] = (byte) (this.dspRrMuteH & 255);
        bArr[46] = (byte) (this.dspRrMuteL & 255);
        bArr[47] = (byte) (this.ampStanby & 255);
        bArr[48] = (byte) (this.amp13ChMute & 255);
        bArr[49] = (byte) (this.amp24ChMute & 255);
        bArr[53] = (byte) (this.huInfo & 255);
        bArr[54] = (byte) (this.makerId & 255);
        bArr[55] = (byte) (this.muteStatus & 255);
        bArr[56] = (byte) (this.spdifMute & 255);
        bArr[57] = (byte) (this.audioMode & 255);
        bArr[58] = (byte) (this.naviMode & 255);
        bArr[59] = (byte) (this.hfMode & 255);
        bArr[60] = (byte) (this.surroundStatus & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_AUDIO_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.src = 0;
        this.band = 0;
        this.navi = 0;
        this.phone = 0;
        this.phoneBell = 0;
        this.f488vr = 0;
        this.tmuCall = 0;
        this.tmuTbt = 0;
        this.welcoming = 0;
        this.chime = 0;
        this.carplaySiri = 0;
        this.carplayPhone = 0;
        this.carplayPhoneBell = 0;
        this.carplayNavi = 0;
        this.carplayAlert = 0;
        this.gpmGuidance = 0;
        this.gpmVr = 0;
        this.dspMuteStatus = 0;
        this.ampMuteStatus = 0;
        this.keyMuteStatus = 0;
        this.dspPrimaryMuteH = 0;
        this.dspPrimaryMuteL = 0;
        this.dspSecondaryMuteH = 0;
        this.dspSecondaryMuteL = 0;
        this.dsp2ndSecondaryMuteH = 0;
        this.dsp2ndSecondaryMuteL = 0;
        this.dspPhoneMuteH = 0;
        this.dspPhoneMuteL = 0;
        this.dspNaviMuteH = 0;
        this.dspNaviMuteL = 0;
        this.dspFlMuteH = 0;
        this.dspFlMuteL = 0;
        this.dspFrMuteH = 0;
        this.dspFrMuteL = 0;
        this.dspRlMuteH = 0;
        this.dspRlMuteL = 0;
        this.dspRrMuteH = 0;
        this.dspRrMuteL = 0;
        this.ampStanby = 0;
        this.amp13ChMute = 0;
        this.amp24ChMute = 0;
        this.huInfo = 0;
        this.makerId = 0;
        this.muteStatus = 0;
        this.spdifMute = 0;
        this.audioMode = 0;
        this.naviMode = 0;
        this.hfMode = 0;
        this.surroundStatus = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 64) {
            Log.e("AskAudioInfo", "Invalid data size. Expects 64, but " + bArr.length + " is given");
            return false;
        }
        this.src = (bArr[0] >>> 0) & 255;
        this.band = (bArr[1] >>> 0) & 255;
        this.navi = (bArr[2] >>> 0) & 255;
        this.phone = (bArr[3] >>> 0) & 255;
        this.phoneBell = (bArr[4] >>> 0) & 255;
        this.f488vr = (bArr[5] >>> 0) & 255;
        this.tmuCall = (bArr[6] >>> 0) & 255;
        this.tmuTbt = (bArr[7] >>> 0) & 255;
        this.welcoming = (bArr[8] >>> 0) & 255;
        this.chime = (bArr[9] >>> 0) & 255;
        this.carplaySiri = (bArr[10] >>> 0) & 255;
        this.carplayPhone = (bArr[11] >>> 0) & 255;
        this.carplayPhoneBell = (bArr[12] >>> 0) & 255;
        this.carplayNavi = (bArr[13] >>> 0) & 255;
        this.carplayAlert = (bArr[14] >>> 0) & 255;
        this.gpmGuidance = (bArr[15] >>> 0) & 255;
        this.gpmVr = (bArr[16] >>> 0) & 255;
        this.dspMuteStatus = (bArr[23] >>> 0) & 255;
        this.ampMuteStatus = (bArr[24] >>> 0) & 255;
        this.keyMuteStatus = (bArr[25] >>> 0) & 255;
        this.dspPrimaryMuteH = (bArr[29] >>> 0) & 255;
        this.dspPrimaryMuteL = (bArr[30] >>> 0) & 255;
        this.dspSecondaryMuteH = (bArr[31] >>> 0) & 255;
        this.dspSecondaryMuteL = (bArr[32] >>> 0) & 255;
        this.dsp2ndSecondaryMuteH = (bArr[33] >>> 0) & 255;
        this.dsp2ndSecondaryMuteL = (bArr[34] >>> 0) & 255;
        this.dspPhoneMuteH = (bArr[35] >>> 0) & 255;
        this.dspPhoneMuteL = (bArr[36] >>> 0) & 255;
        this.dspNaviMuteH = (bArr[37] >>> 0) & 255;
        this.dspNaviMuteL = (bArr[38] >>> 0) & 255;
        this.dspFlMuteH = (bArr[39] >>> 0) & 255;
        this.dspFlMuteL = (bArr[40] >>> 0) & 255;
        this.dspFrMuteH = (bArr[41] >>> 0) & 255;
        this.dspFrMuteL = (bArr[42] >>> 0) & 255;
        this.dspRlMuteH = (bArr[43] >>> 0) & 255;
        this.dspRlMuteL = (bArr[44] >>> 0) & 255;
        this.dspRrMuteH = (bArr[45] >>> 0) & 255;
        this.dspRrMuteL = (bArr[46] >>> 0) & 255;
        this.ampStanby = (bArr[47] >>> 0) & 255;
        this.amp13ChMute = (bArr[48] >>> 0) & 255;
        this.amp24ChMute = (bArr[49] >>> 0) & 255;
        this.huInfo = (bArr[53] >>> 0) & 255;
        this.makerId = (bArr[54] >>> 0) & 255;
        this.muteStatus = (bArr[55] >>> 0) & 255;
        this.spdifMute = (bArr[56] >>> 0) & 255;
        this.audioMode = (bArr[57] >>> 0) & 255;
        this.naviMode = (bArr[58] >>> 0) & 255;
        this.hfMode = (bArr[59] >>> 0) & 255;
        this.surroundStatus = (bArr[60] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.src = parcel.readInt();
        this.band = parcel.readInt();
        this.navi = parcel.readInt();
        this.phone = parcel.readInt();
        this.phoneBell = parcel.readInt();
        this.f488vr = parcel.readInt();
        this.tmuCall = parcel.readInt();
        this.tmuTbt = parcel.readInt();
        this.welcoming = parcel.readInt();
        this.chime = parcel.readInt();
        this.carplaySiri = parcel.readInt();
        this.carplayPhone = parcel.readInt();
        this.carplayPhoneBell = parcel.readInt();
        this.carplayNavi = parcel.readInt();
        this.carplayAlert = parcel.readInt();
        this.gpmGuidance = parcel.readInt();
        this.gpmVr = parcel.readInt();
        this.dspMuteStatus = parcel.readInt();
        this.ampMuteStatus = parcel.readInt();
        this.keyMuteStatus = parcel.readInt();
        this.dspPrimaryMuteH = parcel.readInt();
        this.dspPrimaryMuteL = parcel.readInt();
        this.dspSecondaryMuteH = parcel.readInt();
        this.dspSecondaryMuteL = parcel.readInt();
        this.dsp2ndSecondaryMuteH = parcel.readInt();
        this.dsp2ndSecondaryMuteL = parcel.readInt();
        this.dspPhoneMuteH = parcel.readInt();
        this.dspPhoneMuteL = parcel.readInt();
        this.dspNaviMuteH = parcel.readInt();
        this.dspNaviMuteL = parcel.readInt();
        this.dspFlMuteH = parcel.readInt();
        this.dspFlMuteL = parcel.readInt();
        this.dspFrMuteH = parcel.readInt();
        this.dspFrMuteL = parcel.readInt();
        this.dspRlMuteH = parcel.readInt();
        this.dspRlMuteL = parcel.readInt();
        this.dspRrMuteH = parcel.readInt();
        this.dspRrMuteL = parcel.readInt();
        this.ampStanby = parcel.readInt();
        this.amp13ChMute = parcel.readInt();
        this.amp24ChMute = parcel.readInt();
        this.huInfo = parcel.readInt();
        this.makerId = parcel.readInt();
        this.muteStatus = parcel.readInt();
        this.spdifMute = parcel.readInt();
        this.audioMode = parcel.readInt();
        this.naviMode = parcel.readInt();
        this.hfMode = parcel.readInt();
        this.surroundStatus = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskAudioInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_AUDIO_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("src=");
        stringBuffer.append("0x" + Integer.toHexString(this.src));
        stringBuffer.append(", ");
        stringBuffer.append("band=");
        stringBuffer.append("0x" + Integer.toHexString(this.band));
        stringBuffer.append(", ");
        stringBuffer.append("navi=");
        stringBuffer.append("0x" + Integer.toHexString(this.navi));
        stringBuffer.append(", ");
        stringBuffer.append("phone=");
        stringBuffer.append("0x" + Integer.toHexString(this.phone));
        stringBuffer.append(", ");
        stringBuffer.append("phoneBell=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneBell));
        stringBuffer.append(", ");
        stringBuffer.append("vr=");
        stringBuffer.append("0x" + Integer.toHexString(this.f488vr));
        stringBuffer.append(", ");
        stringBuffer.append("tmuCall=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuCall));
        stringBuffer.append(", ");
        stringBuffer.append("tmuTbt=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuTbt));
        stringBuffer.append(", ");
        stringBuffer.append("welcoming=");
        stringBuffer.append("0x" + Integer.toHexString(this.welcoming));
        stringBuffer.append(", ");
        stringBuffer.append("chime=");
        stringBuffer.append("0x" + Integer.toHexString(this.chime));
        stringBuffer.append(", ");
        stringBuffer.append("carplaySiri=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplaySiri));
        stringBuffer.append(", ");
        stringBuffer.append("carplayPhone=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayPhone));
        stringBuffer.append(", ");
        stringBuffer.append("carplayPhoneBell=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayPhoneBell));
        stringBuffer.append(", ");
        stringBuffer.append("carplayNavi=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayNavi));
        stringBuffer.append(", ");
        stringBuffer.append("carplayAlert=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayAlert));
        stringBuffer.append(", ");
        stringBuffer.append("gpmGuidance=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmGuidance));
        stringBuffer.append(", ");
        stringBuffer.append("gpmVr=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmVr));
        stringBuffer.append(", ");
        stringBuffer.append("dspMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspMuteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("ampMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.ampMuteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("keyMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.keyMuteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("dspPrimaryMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspPrimaryMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspPrimaryMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspPrimaryMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspSecondaryMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspSecondaryMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspSecondaryMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspSecondaryMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dsp2ndSecondaryMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dsp2ndSecondaryMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dsp2ndSecondaryMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dsp2ndSecondaryMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspPhoneMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspPhoneMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspPhoneMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspPhoneMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspNaviMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspNaviMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspNaviMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspNaviMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspFlMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspFlMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspFlMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspFlMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspFrMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspFrMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspFrMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspFrMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspRlMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspRlMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspRlMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspRlMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("dspRrMuteH=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspRrMuteH));
        stringBuffer.append(", ");
        stringBuffer.append("dspRrMuteL=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspRrMuteL));
        stringBuffer.append(", ");
        stringBuffer.append("ampStanby=");
        stringBuffer.append("0x" + Integer.toHexString(this.ampStanby));
        stringBuffer.append(", ");
        stringBuffer.append("amp13ChMute=");
        stringBuffer.append("0x" + Integer.toHexString(this.amp13ChMute));
        stringBuffer.append(", ");
        stringBuffer.append("amp24ChMute=");
        stringBuffer.append("0x" + Integer.toHexString(this.amp24ChMute));
        stringBuffer.append(", ");
        stringBuffer.append("huInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.huInfo));
        stringBuffer.append(", ");
        stringBuffer.append("makerId=");
        stringBuffer.append("0x" + Integer.toHexString(this.makerId));
        stringBuffer.append(", ");
        stringBuffer.append("muteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.muteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("spdifMute=");
        stringBuffer.append("0x" + Integer.toHexString(this.spdifMute));
        stringBuffer.append(", ");
        stringBuffer.append("audioMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.audioMode));
        stringBuffer.append(", ");
        stringBuffer.append("naviMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviMode));
        stringBuffer.append(", ");
        stringBuffer.append("hfMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.hfMode));
        stringBuffer.append(", ");
        stringBuffer.append("surroundStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.surroundStatus));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskAudioInfo askAudioInfo = (AskAudioInfo) iVIMessage;
            if (askAudioInfo.src >= 0) {
                this.src = askAudioInfo.src;
            }
            if (askAudioInfo.band >= 0) {
                this.band = askAudioInfo.band;
            }
            if (askAudioInfo.navi >= 0) {
                this.navi = askAudioInfo.navi;
            }
            if (askAudioInfo.phone >= 0) {
                this.phone = askAudioInfo.phone;
            }
            if (askAudioInfo.phoneBell >= 0) {
                this.phoneBell = askAudioInfo.phoneBell;
            }
            if (askAudioInfo.f488vr >= 0) {
                this.f488vr = askAudioInfo.f488vr;
            }
            if (askAudioInfo.tmuCall >= 0) {
                this.tmuCall = askAudioInfo.tmuCall;
            }
            if (askAudioInfo.tmuTbt >= 0) {
                this.tmuTbt = askAudioInfo.tmuTbt;
            }
            if (askAudioInfo.welcoming >= 0) {
                this.welcoming = askAudioInfo.welcoming;
            }
            if (askAudioInfo.chime >= 0) {
                this.chime = askAudioInfo.chime;
            }
            if (askAudioInfo.carplaySiri >= 0) {
                this.carplaySiri = askAudioInfo.carplaySiri;
            }
            if (askAudioInfo.carplayPhone >= 0) {
                this.carplayPhone = askAudioInfo.carplayPhone;
            }
            if (askAudioInfo.carplayPhoneBell >= 0) {
                this.carplayPhoneBell = askAudioInfo.carplayPhoneBell;
            }
            if (askAudioInfo.carplayNavi >= 0) {
                this.carplayNavi = askAudioInfo.carplayNavi;
            }
            if (askAudioInfo.carplayAlert >= 0) {
                this.carplayAlert = askAudioInfo.carplayAlert;
            }
            if (askAudioInfo.gpmGuidance >= 0) {
                this.gpmGuidance = askAudioInfo.gpmGuidance;
            }
            if (askAudioInfo.gpmVr >= 0) {
                this.gpmVr = askAudioInfo.gpmVr;
            }
            if (askAudioInfo.dspMuteStatus >= 0) {
                this.dspMuteStatus = askAudioInfo.dspMuteStatus;
            }
            if (askAudioInfo.ampMuteStatus >= 0) {
                this.ampMuteStatus = askAudioInfo.ampMuteStatus;
            }
            if (askAudioInfo.keyMuteStatus >= 0) {
                this.keyMuteStatus = askAudioInfo.keyMuteStatus;
            }
            if (askAudioInfo.dspPrimaryMuteH >= 0) {
                this.dspPrimaryMuteH = askAudioInfo.dspPrimaryMuteH;
            }
            if (askAudioInfo.dspPrimaryMuteL >= 0) {
                this.dspPrimaryMuteL = askAudioInfo.dspPrimaryMuteL;
            }
            if (askAudioInfo.dspSecondaryMuteH >= 0) {
                this.dspSecondaryMuteH = askAudioInfo.dspSecondaryMuteH;
            }
            if (askAudioInfo.dspSecondaryMuteL >= 0) {
                this.dspSecondaryMuteL = askAudioInfo.dspSecondaryMuteL;
            }
            if (askAudioInfo.dsp2ndSecondaryMuteH >= 0) {
                this.dsp2ndSecondaryMuteH = askAudioInfo.dsp2ndSecondaryMuteH;
            }
            if (askAudioInfo.dsp2ndSecondaryMuteL >= 0) {
                this.dsp2ndSecondaryMuteL = askAudioInfo.dsp2ndSecondaryMuteL;
            }
            if (askAudioInfo.dspPhoneMuteH >= 0) {
                this.dspPhoneMuteH = askAudioInfo.dspPhoneMuteH;
            }
            if (askAudioInfo.dspPhoneMuteL >= 0) {
                this.dspPhoneMuteL = askAudioInfo.dspPhoneMuteL;
            }
            if (askAudioInfo.dspNaviMuteH >= 0) {
                this.dspNaviMuteH = askAudioInfo.dspNaviMuteH;
            }
            if (askAudioInfo.dspNaviMuteL >= 0) {
                this.dspNaviMuteL = askAudioInfo.dspNaviMuteL;
            }
            if (askAudioInfo.dspFlMuteH >= 0) {
                this.dspFlMuteH = askAudioInfo.dspFlMuteH;
            }
            if (askAudioInfo.dspFlMuteL >= 0) {
                this.dspFlMuteL = askAudioInfo.dspFlMuteL;
            }
            if (askAudioInfo.dspFrMuteH >= 0) {
                this.dspFrMuteH = askAudioInfo.dspFrMuteH;
            }
            if (askAudioInfo.dspFrMuteL >= 0) {
                this.dspFrMuteL = askAudioInfo.dspFrMuteL;
            }
            if (askAudioInfo.dspRlMuteH >= 0) {
                this.dspRlMuteH = askAudioInfo.dspRlMuteH;
            }
            if (askAudioInfo.dspRlMuteL >= 0) {
                this.dspRlMuteL = askAudioInfo.dspRlMuteL;
            }
            if (askAudioInfo.dspRrMuteH >= 0) {
                this.dspRrMuteH = askAudioInfo.dspRrMuteH;
            }
            if (askAudioInfo.dspRrMuteL >= 0) {
                this.dspRrMuteL = askAudioInfo.dspRrMuteL;
            }
            if (askAudioInfo.ampStanby >= 0) {
                this.ampStanby = askAudioInfo.ampStanby;
            }
            if (askAudioInfo.amp13ChMute >= 0) {
                this.amp13ChMute = askAudioInfo.amp13ChMute;
            }
            if (askAudioInfo.amp24ChMute >= 0) {
                this.amp24ChMute = askAudioInfo.amp24ChMute;
            }
            if (askAudioInfo.huInfo >= 0) {
                this.huInfo = askAudioInfo.huInfo;
            }
            if (askAudioInfo.makerId >= 0) {
                this.makerId = askAudioInfo.makerId;
            }
            if (askAudioInfo.muteStatus >= 0) {
                this.muteStatus = askAudioInfo.muteStatus;
            }
            if (askAudioInfo.spdifMute >= 0) {
                this.spdifMute = askAudioInfo.spdifMute;
            }
            if (askAudioInfo.audioMode >= 0) {
                this.audioMode = askAudioInfo.audioMode;
            }
            if (askAudioInfo.naviMode >= 0) {
                this.naviMode = askAudioInfo.naviMode;
            }
            if (askAudioInfo.hfMode >= 0) {
                this.hfMode = askAudioInfo.hfMode;
            }
            if (askAudioInfo.surroundStatus >= 0) {
                this.surroundStatus = askAudioInfo.surroundStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.src);
        parcel.writeInt(this.band);
        parcel.writeInt(this.navi);
        parcel.writeInt(this.phone);
        parcel.writeInt(this.phoneBell);
        parcel.writeInt(this.f488vr);
        parcel.writeInt(this.tmuCall);
        parcel.writeInt(this.tmuTbt);
        parcel.writeInt(this.welcoming);
        parcel.writeInt(this.chime);
        parcel.writeInt(this.carplaySiri);
        parcel.writeInt(this.carplayPhone);
        parcel.writeInt(this.carplayPhoneBell);
        parcel.writeInt(this.carplayNavi);
        parcel.writeInt(this.carplayAlert);
        parcel.writeInt(this.gpmGuidance);
        parcel.writeInt(this.gpmVr);
        parcel.writeInt(this.dspMuteStatus);
        parcel.writeInt(this.ampMuteStatus);
        parcel.writeInt(this.keyMuteStatus);
        parcel.writeInt(this.dspPrimaryMuteH);
        parcel.writeInt(this.dspPrimaryMuteL);
        parcel.writeInt(this.dspSecondaryMuteH);
        parcel.writeInt(this.dspSecondaryMuteL);
        parcel.writeInt(this.dsp2ndSecondaryMuteH);
        parcel.writeInt(this.dsp2ndSecondaryMuteL);
        parcel.writeInt(this.dspPhoneMuteH);
        parcel.writeInt(this.dspPhoneMuteL);
        parcel.writeInt(this.dspNaviMuteH);
        parcel.writeInt(this.dspNaviMuteL);
        parcel.writeInt(this.dspFlMuteH);
        parcel.writeInt(this.dspFlMuteL);
        parcel.writeInt(this.dspFrMuteH);
        parcel.writeInt(this.dspFrMuteL);
        parcel.writeInt(this.dspRlMuteH);
        parcel.writeInt(this.dspRlMuteL);
        parcel.writeInt(this.dspRrMuteH);
        parcel.writeInt(this.dspRrMuteL);
        parcel.writeInt(this.ampStanby);
        parcel.writeInt(this.amp13ChMute);
        parcel.writeInt(this.amp24ChMute);
        parcel.writeInt(this.huInfo);
        parcel.writeInt(this.makerId);
        parcel.writeInt(this.muteStatus);
        parcel.writeInt(this.spdifMute);
        parcel.writeInt(this.audioMode);
        parcel.writeInt(this.naviMode);
        parcel.writeInt(this.hfMode);
        parcel.writeInt(this.surroundStatus);
    }
}
