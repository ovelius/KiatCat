package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviP00 extends IVIMessage {
    public int curLinkClass = -1;
    public int curLinkCntLane = -1;
    public int curRoadClass = -1;
    public int msgGroupNum1 = -1;
    public int naviValidity = -1;
    public int nextTurnDist1 = -1;
    public int nextTurnDist2 = -1;
    public int nextTurnType1 = -1;
    public int nextTurnType2 = -1;
    public int offRouteStatus = -1;
    public int setDestStatus = -1;

    public static final class CurLinkClass {
        public static final int DEFAULT = 0;
        public static final int ETC = 8;

        /* renamed from: IC */
        public static final int f653IC = 5;
        public static final int INTERSECTION_INTERNAL = 4;
        public static final int INVALID = 15;

        /* renamed from: JC */
        public static final int f654JC = 3;
        public static final int LINK_IN_THE_ROTARY = 7;
        public static final int MAIN_NON_SEPARATION = 1;
        public static final int MAIN_SEPARATION = 2;
        public static final int SERVICE_AREA = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "MAIN_NON_SEPARATION";
                case 2:
                    return "MAIN_SEPARATION";
                case 3:
                    return "JC";
                case 4:
                    return "INTERSECTION_INTERNAL";
                case 5:
                    return "IC";
                case 6:
                    return "SERVICE_AREA";
                case 7:
                    return "LINK_IN_THE_ROTARY";
                case 8:
                    return "ETC";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CurLinkCntLane {
        public static final int DEFAULT = 0;
        public static final int INVALID = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CurRoadClass {
        public static final int CITY_HIGHWAY = 2;
        public static final int DEFAULT = 0;
        public static final int FERRY = 8;
        public static final int GENERAL_ROAD = 6;
        public static final int HIGHWAY = 1;
        public static final int INVALID = 15;
        public static final int LOCALITY_ROAD = 5;
        public static final int NARROW_ROAD = 7;
        public static final int NATIONAL_LOCALITY_ROAD = 4;
        public static final int NATIONAL_ROAD = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "HIGHWAY";
                case 2:
                    return "CITY_HIGHWAY";
                case 3:
                    return "NATIONAL_ROAD";
                case 4:
                    return "NATIONAL_LOCALITY_ROAD";
                case 5:
                    return "LOCALITY_ROAD";
                case 6:
                    return "GENERAL_ROAD";
                case 7:
                    return "NARROW_ROAD";
                case 8:
                    return "FERRY";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MsgGroupNum1 {
        public static final int INVALID = 7;
        public static final int RESERVED = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviValidity {
        public static final int INVALID = 7;
        public static final int NAVI_ERROR = 1;
        public static final int NORMAL = 0;
        public static final int NO_NAVI = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "NAVI_ERROR";
                case 2:
                    return "NO_NAVI";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextTurnDist1 {
        public static final int INVALID = 4095;

        public static String valueToString(int i) {
            switch (i) {
                case 4095:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextTurnDist2 {
        public static final int INVALID = 4095;

        public static String valueToString(int i) {
            switch (i) {
                case 4095:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextTurnType1 {
        public static final int DEFAULT = 0;
        public static final int DESTINATION = 18;
        public static final int FERRY = 20;
        public static final int HIGHWAY_ENTRY_LEFT = 16;
        public static final int HIGHWAY_ENTRY_RIGHT = 15;
        public static final int HIGHWAY_ENTRY_STRAIGHT = 17;
        public static final int HIGHWAY_EXIT_LEFT = 13;
        public static final int HIGHWAY_EXIT_RIGHT = 12;
        public static final int HIGHWAY_EXIT_STRAIGHT = 14;
        public static final int INVALID = 31;
        public static final int LEFT = 3;
        public static final int LEFT_SIDE_OF_Y_BRANCH = 5;
        public static final int OVERPASS_AVOIDANCE = 8;
        public static final int OVERPASS_ENTRY = 7;
        public static final int RIGHT = 2;
        public static final int RIGHT_SIDE_OF_Y_BRANCH = 4;
        public static final int ROTARY_ENTRY = 11;
        public static final int STRAIGHT = 1;
        public static final int TOLL_GATE = 22;
        public static final int TUNNEL = 21;
        public static final int UNDERPASS_AVOIDANCE = 10;
        public static final int UNDERPASS_ENTRY = 9;
        public static final int U_TURN = 6;
        public static final int WAYPOINT = 19;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "STRAIGHT";
                case 2:
                    return "RIGHT";
                case 3:
                    return "LEFT";
                case 4:
                    return "RIGHT_SIDE_OF_Y_BRANCH";
                case 5:
                    return "LEFT_SIDE_OF_Y_BRANCH";
                case 6:
                    return "U_TURN";
                case 7:
                    return "OVERPASS_ENTRY";
                case 8:
                    return "OVERPASS_AVOIDANCE";
                case 9:
                    return "UNDERPASS_ENTRY";
                case 10:
                    return "UNDERPASS_AVOIDANCE";
                case 11:
                    return "ROTARY_ENTRY";
                case 12:
                    return "HIGHWAY_EXIT_RIGHT";
                case 13:
                    return "HIGHWAY_EXIT_LEFT";
                case 14:
                    return "HIGHWAY_EXIT_STRAIGHT";
                case 15:
                    return "HIGHWAY_ENTRY_RIGHT";
                case 16:
                    return "HIGHWAY_ENTRY_LEFT";
                case 17:
                    return "HIGHWAY_ENTRY_STRAIGHT";
                case 18:
                    return "DESTINATION";
                case 19:
                    return "WAYPOINT";
                case 20:
                    return "FERRY";
                case 21:
                    return "TUNNEL";
                case 22:
                    return "TOLL_GATE";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextTurnType2 {
        public static final int DEFAULT = 0;
        public static final int DESTINATION = 18;
        public static final int FERRY = 20;
        public static final int HIGHWAY_ENTRY_LEFT = 16;
        public static final int HIGHWAY_ENTRY_RIGHT = 15;
        public static final int HIGHWAY_ENTRY_STRAIGHT = 17;
        public static final int HIGHWAY_EXIT_LEFT = 13;
        public static final int HIGHWAY_EXIT_RIGHT = 12;
        public static final int HIGHWAY_EXIT_STRAIGHT = 14;
        public static final int INVALID = 31;
        public static final int LEFT = 3;
        public static final int LEFT_SIDE_OF_Y_BRANCH = 5;
        public static final int OVERPASS_AVOIDANCE = 8;
        public static final int OVERPASS_ENTRY = 7;
        public static final int RIGHT = 2;
        public static final int RIGHT_SIDE_OF_Y_BRANCH = 4;
        public static final int ROTARY_ENTRY = 11;
        public static final int STRAIGHT = 1;
        public static final int TOLL_GATE = 22;
        public static final int TUNNEL = 21;
        public static final int UNDERPASS_AVOIDANCE = 10;
        public static final int UNDERPASS_ENTRY = 9;
        public static final int U_TURN = 6;
        public static final int WAYPOINT = 19;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "STRAIGHT";
                case 2:
                    return "RIGHT";
                case 3:
                    return "LEFT";
                case 4:
                    return "RIGHT_SIDE_OF_Y_BRANCH";
                case 5:
                    return "LEFT_SIDE_OF_Y_BRANCH";
                case 6:
                    return "U_TURN";
                case 7:
                    return "OVERPASS_ENTRY";
                case 8:
                    return "OVERPASS_AVOIDANCE";
                case 9:
                    return "UNDERPASS_ENTRY";
                case 10:
                    return "UNDERPASS_AVOIDANCE";
                case 11:
                    return "ROTARY_ENTRY";
                case 12:
                    return "HIGHWAY_EXIT_RIGHT";
                case 13:
                    return "HIGHWAY_EXIT_LEFT";
                case 14:
                    return "HIGHWAY_EXIT_STRAIGHT";
                case 15:
                    return "HIGHWAY_ENTRY_RIGHT";
                case 16:
                    return "HIGHWAY_ENTRY_LEFT";
                case 17:
                    return "HIGHWAY_ENTRY_STRAIGHT";
                case 18:
                    return "DESTINATION";
                case 19:
                    return "WAYPOINT";
                case 20:
                    return "FERRY";
                case 21:
                    return "TUNNEL";
                case 22:
                    return "TOLL_GATE";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class OffRouteStatus {
        public static final int INVALID = 7;
        public static final int OFF_ROUTE_STATUS_1 = 1;
        public static final int OFF_ROUTE_STATUS_2 = 2;
        public static final int OFF_ROUTE_STATUS_3 = 3;
        public static final int ON_ROUTE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ON_ROUTE";
                case 1:
                    return "OFF_ROUTE_STATUS_1";
                case 2:
                    return "OFF_ROUTE_STATUS_2";
                case 3:
                    return "OFF_ROUTE_STATUS_3";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SetDestStatus {
        public static final int INVALID = 3;
        public static final int NO_ROUTE_SETTING = 0;
        public static final int RESERVED = 2;
        public static final int ROUTE_SETTING = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_ROUTE_SETTING";
                case 1:
                    return "ROUTE_SETTING";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.offRouteStatus & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.setDestStatus & 3) << 3)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.msgGroupNum1 & 7) << 0)));
        bArr[1] = (byte) ((this.naviValidity & 7) << 5);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.nextTurnType1 & 31) << 0)));
        bArr[2] = (byte) ((this.nextTurnDist1 >>> 4) & 255);
        bArr[3] = (byte) (((this.nextTurnDist1 >>> 0) & 15) << 4);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.nextTurnType2 >>> 1) & 15)));
        bArr[4] = (byte) (((this.nextTurnType2 >>> 0) & 1) << 7);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.nextTurnDist2 >>> 5) & 127)));
        bArr[5] = (byte) (((this.nextTurnDist2 >>> 0) & 31) << 3);
        bArr[6] = (byte) ((this.curLinkClass & 15) << 0);
        bArr[7] = (byte) ((this.curLinkCntLane & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.curRoadClass & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_P_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.offRouteStatus = 7;
        this.setDestStatus = 3;
        this.msgGroupNum1 = 7;
        this.naviValidity = 7;
        this.nextTurnType1 = 31;
        this.nextTurnDist1 = 4095;
        this.nextTurnType2 = 31;
        this.nextTurnDist2 = 4095;
        this.curLinkClass = 15;
        this.curLinkCntLane = 15;
        this.curRoadClass = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviP00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.offRouteStatus = (bArr[0] >>> 5) & 7;
        this.setDestStatus = (bArr[0] >>> 3) & 3;
        this.msgGroupNum1 = (bArr[0] >>> 0) & 7;
        this.naviValidity = (bArr[1] >>> 5) & 7;
        this.nextTurnType1 = (bArr[1] >>> 0) & 31;
        this.nextTurnDist1 = (((bArr[2] >>> 0) & 255) << 4) | (((bArr[3] >>> 4) & 15) << 0);
        this.nextTurnType2 = (((bArr[3] >>> 0) & 15) << 1) | (((bArr[4] >>> 7) & 1) << 0);
        this.nextTurnDist2 = (((bArr[4] >>> 0) & 127) << 5) | (((bArr[5] >>> 3) & 31) << 0);
        this.curLinkClass = (bArr[6] >>> 0) & 15;
        this.curLinkCntLane = (bArr[7] >>> 4) & 15;
        this.curRoadClass = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.offRouteStatus = parcel.readInt();
        this.setDestStatus = parcel.readInt();
        this.msgGroupNum1 = parcel.readInt();
        this.naviValidity = parcel.readInt();
        this.nextTurnType1 = parcel.readInt();
        this.nextTurnDist1 = parcel.readInt();
        this.nextTurnType2 = parcel.readInt();
        this.nextTurnDist2 = parcel.readInt();
        this.curLinkClass = parcel.readInt();
        this.curLinkCntLane = parcel.readInt();
        this.curRoadClass = parcel.readInt();
    }

    public HuNaviP00 setCurLinkClass(int i) {
        this.curLinkClass = i;
        return this;
    }

    public HuNaviP00 setCurLinkCntLane(int i) {
        this.curLinkCntLane = i;
        return this;
    }

    public HuNaviP00 setCurRoadClass(int i) {
        this.curRoadClass = i;
        return this;
    }

    public HuNaviP00 setMsgGroupNum1(int i) {
        this.msgGroupNum1 = i;
        return this;
    }

    public HuNaviP00 setNaviValidity(int i) {
        this.naviValidity = i;
        return this;
    }

    public HuNaviP00 setNextTurnDist1(int i) {
        this.nextTurnDist1 = i;
        return this;
    }

    public HuNaviP00 setNextTurnDist2(int i) {
        this.nextTurnDist2 = i;
        return this;
    }

    public HuNaviP00 setNextTurnType1(int i) {
        this.nextTurnType1 = i;
        return this;
    }

    public HuNaviP00 setNextTurnType2(int i) {
        this.nextTurnType2 = i;
        return this;
    }

    public HuNaviP00 setOffRouteStatus(int i) {
        this.offRouteStatus = i;
        return this;
    }

    public HuNaviP00 setSetDestStatus(int i) {
        this.setDestStatus = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviP00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_P_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("offRouteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.offRouteStatus));
        stringBuffer.append("(" + OffRouteStatus.valueToString(this.offRouteStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("setDestStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.setDestStatus));
        stringBuffer.append("(" + SetDestStatus.valueToString(this.setDestStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum1=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum1));
        stringBuffer.append("(" + MsgGroupNum1.valueToString(this.msgGroupNum1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviValidity=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviValidity));
        stringBuffer.append("(" + NaviValidity.valueToString(this.naviValidity) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextTurnType1=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextTurnType1));
        stringBuffer.append("(" + NextTurnType1.valueToString(this.nextTurnType1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextTurnDist1=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextTurnDist1));
        stringBuffer.append("(" + NextTurnDist1.valueToString(this.nextTurnDist1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextTurnType2=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextTurnType2));
        stringBuffer.append("(" + NextTurnType2.valueToString(this.nextTurnType2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextTurnDist2=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextTurnDist2));
        stringBuffer.append("(" + NextTurnDist2.valueToString(this.nextTurnDist2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curLinkClass=");
        stringBuffer.append("0x" + Integer.toHexString(this.curLinkClass));
        stringBuffer.append("(" + CurLinkClass.valueToString(this.curLinkClass) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curLinkCntLane=");
        stringBuffer.append("0x" + Integer.toHexString(this.curLinkCntLane));
        stringBuffer.append("(" + CurLinkCntLane.valueToString(this.curLinkCntLane) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curRoadClass=");
        stringBuffer.append("0x" + Integer.toHexString(this.curRoadClass));
        stringBuffer.append("(" + CurRoadClass.valueToString(this.curRoadClass) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviP00 huNaviP00 = (HuNaviP00) iVIMessage;
            if (huNaviP00.offRouteStatus >= 0) {
                this.offRouteStatus = huNaviP00.offRouteStatus;
            }
            if (huNaviP00.setDestStatus >= 0) {
                this.setDestStatus = huNaviP00.setDestStatus;
            }
            if (huNaviP00.msgGroupNum1 >= 0) {
                this.msgGroupNum1 = huNaviP00.msgGroupNum1;
            }
            if (huNaviP00.naviValidity >= 0) {
                this.naviValidity = huNaviP00.naviValidity;
            }
            if (huNaviP00.nextTurnType1 >= 0) {
                this.nextTurnType1 = huNaviP00.nextTurnType1;
            }
            if (huNaviP00.nextTurnDist1 >= 0) {
                this.nextTurnDist1 = huNaviP00.nextTurnDist1;
            }
            if (huNaviP00.nextTurnType2 >= 0) {
                this.nextTurnType2 = huNaviP00.nextTurnType2;
            }
            if (huNaviP00.nextTurnDist2 >= 0) {
                this.nextTurnDist2 = huNaviP00.nextTurnDist2;
            }
            if (huNaviP00.curLinkClass >= 0) {
                this.curLinkClass = huNaviP00.curLinkClass;
            }
            if (huNaviP00.curLinkCntLane >= 0) {
                this.curLinkCntLane = huNaviP00.curLinkCntLane;
            }
            if (huNaviP00.curRoadClass >= 0) {
                this.curRoadClass = huNaviP00.curRoadClass;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.offRouteStatus);
        parcel.writeInt(this.setDestStatus);
        parcel.writeInt(this.msgGroupNum1);
        parcel.writeInt(this.naviValidity);
        parcel.writeInt(this.nextTurnType1);
        parcel.writeInt(this.nextTurnDist1);
        parcel.writeInt(this.nextTurnType2);
        parcel.writeInt(this.nextTurnDist2);
        parcel.writeInt(this.curLinkClass);
        parcel.writeInt(this.curLinkCntLane);
        parcel.writeInt(this.curRoadClass);
    }
}
