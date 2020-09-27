package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanHuScc01 extends IVIMessage {
    public int curLinkClass = -1;
    public int curLinkCntLane = -1;
    public int curPosLat = -1;
    public int curPosLon = -1;
    public int curPosTraffic = -1;
    public int curRoadClass = -1;
    public int curTrafLength = -1;
    public int frontPosLat1 = -1;
    public int frontPosLat2 = -1;
    public int frontPosLat3 = -1;
    public int frontPosLat4 = -1;
    public int frontPosLat5 = -1;
    public int frontPosLon1 = -1;
    public int frontPosLon2 = -1;
    public int frontPosLon3 = -1;
    public int frontPosLon4 = -1;
    public int frontPosLon5 = -1;
    public int frontPosUpdate = -1;
    public int msgGroupNum1 = -1;
    public int msgGroupNum2 = -1;
    public int msgGroupNum3 = -1;
    public int msgGroupNum4 = -1;
    public int msgGroupNum5 = -1;
    public int msgGroupNum6 = -1;
    public int naviValidity = -1;
    public int nextCamDist = -1;
    public int nextCamSpdLimit = -1;
    public int nextCamType = -1;
    public int nextPosTraffic = -1;
    public int nextTrafDistance = -1;
    public int nextTurnDist1 = -1;
    public int nextTurnDist2 = -1;
    public int nextTurnType1 = -1;
    public int nextTurnType2 = -1;
    public int offRouteStatus = -1;
    public int rangeCamAvgMovingSpd = -1;
    public int rangeCamDist = -1;
    public int rangeCamInfo = -1;
    public int rangeCamSpdLimit = -1;
    public int setDestStatus = -1;

    public static final class CurLinkClass {
        public static final int DEFAULT = 0;
        public static final int ETC = 8;

        /* renamed from: IC */
        public static final int f587IC = 5;
        public static final int INTERSECTION_INTERNAL = 4;
        public static final int INVALID = 15;

        /* renamed from: JC */
        public static final int f588JC = 3;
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

    public static final class CurPosLat {
        public static final int INVALID = 268435455;

        public static String valueToString(int i) {
            switch (i) {
                case 268435455:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CurPosLon {
        public static final int INVALID = 268435455;

        public static String valueToString(int i) {
            switch (i) {
                case 268435455:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CurPosTraffic {
        public static final int CONGESTED = 1;
        public static final int DELAYED = 2;
        public static final int INVALID = 15;
        public static final int LIGHT = 3;
        public static final int NO_DATA = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_DATA";
                case 1:
                    return "CONGESTED";
                case 2:
                    return "DELAYED";
                case 3:
                    return "LIGHT";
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

    public static final class CurTrafLength {
        public static final int INVALID = 16383;

        public static String valueToString(int i) {
            switch (i) {
                case 16383:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLat1 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLat2 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLat3 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLat4 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLat5 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLon1 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLon2 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLon3 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLon4 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosLon5 {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class FrontPosUpdate {
        public static final int INVALID = 3;
        public static final int NO_UPDATE = 0;
        public static final int RESERVED = 2;
        public static final int UPDATE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_UPDATE";
                case 1:
                    return "UPDATE";
                case 2:
                    return "RESERVED";
                case 3:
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

    public static final class MsgGroupNum2 {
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

    public static final class MsgGroupNum3 {
        public static final int INVALID = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MsgGroupNum4 {
        public static final int INVALID = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MsgGroupNum5 {
        public static final int INVALID = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MsgGroupNum6 {
        public static final int INVALID = 7;

        public static String valueToString(int i) {
            switch (i) {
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

    public static final class NextCamDist {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextCamSpdLimit {
        public static final int INVALID = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextCamType {
        public static final int DEFAULT = 0;
        public static final int ETC_CAM = 5;
        public static final int FIXED_MOVING_TYPE_SPEED = 4;
        public static final int FIXED_TYPE_SPEED = 1;
        public static final int INVALID = 15;
        public static final int MOVING_TYPE_SPEED = 2;
        public static final int SIGNAL_SPEED = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "FIXED_TYPE_SPEED";
                case 2:
                    return "MOVING_TYPE_SPEED";
                case 3:
                    return "SIGNAL_SPEED";
                case 4:
                    return "FIXED_MOVING_TYPE_SPEED";
                case 5:
                    return "ETC_CAM";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextPosTraffic {
        public static final int CONGESTED = 1;
        public static final int DELAYED = 2;
        public static final int INVALID = 15;
        public static final int LIGHT = 3;
        public static final int NO_DATA = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_DATA";
                case 1:
                    return "CONGESTED";
                case 2:
                    return "DELAYED";
                case 3:
                    return "LIGHT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextTrafDistance {
        public static final int INVALID = 16383;

        public static String valueToString(int i) {
            switch (i) {
                case 16383:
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

    public static final class RangeCamAvgMovingSpd {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RangeCamDist {
        public static final int INVALID = 65535;

        public static String valueToString(int i) {
            switch (i) {
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RangeCamInfo {
        public static final int DEFAULT = 0;
        public static final int INVALID = 7;
        public static final int NOT_WITHIN_RANGE_CAM_ZONE = 2;
        public static final int WITHIN_RANGE_CAM_ZONE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "WITHIN_RANGE_CAM_ZONE";
                case 2:
                    return "NOT_WITHIN_RANGE_CAM_ZONE";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RangeCamSpdLimit {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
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
        byte[] bArr = new byte[48];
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
        bArr[8] = (byte) ((this.nextCamType & 15) << 4);
        bArr[8] = (byte) (bArr[8] | ((byte) ((this.msgGroupNum2 & 7) << 0)));
        bArr[9] = (byte) ((this.nextCamDist >>> 2) & 255);
        bArr[10] = (byte) (((this.nextCamDist >>> 0) & 3) << 6);
        bArr[10] = (byte) (bArr[10] | ((byte) ((this.nextCamSpdLimit & 15) << 0)));
        bArr[12] = (byte) ((this.rangeCamInfo & 7) << 4);
        bArr[12] = (byte) (bArr[12] | ((byte) ((this.rangeCamDist >>> 12) & 15)));
        bArr[13] = (byte) (((this.rangeCamDist >>> 4) & 255) << 0);
        bArr[14] = (byte) (((this.rangeCamDist >>> 0) & 15) << 4);
        bArr[14] = (byte) (bArr[14] | ((byte) ((this.rangeCamSpdLimit & 15) << 0)));
        bArr[15] = (byte) (this.rangeCamAvgMovingSpd & 255);
        bArr[16] = (byte) ((this.msgGroupNum3 & 7) << 0);
        bArr[17] = (byte) ((this.curPosLat >>> 20) & 255);
        bArr[18] = (byte) (((this.curPosLat >>> 12) & 255) << 0);
        bArr[19] = (byte) (((this.curPosLat >>> 4) & 255) << 0);
        bArr[20] = (byte) (((this.curPosLat >>> 0) & 15) << 4);
        bArr[20] = (byte) (bArr[20] | ((byte) ((this.curPosLon >>> 24) & 15)));
        bArr[21] = (byte) (((this.curPosLon >>> 16) & 255) << 0);
        bArr[22] = (byte) (((this.curPosLon >>> 8) & 255) << 0);
        bArr[23] = (byte) (((this.curPosLon >>> 0) & 255) << 0);
        bArr[24] = (byte) ((this.msgGroupNum4 & 7) << 4);
        bArr[24] = (byte) (bArr[24] | ((byte) ((this.frontPosLon1 >>> 6) & 15)));
        bArr[25] = (byte) (((this.frontPosLon1 >>> 0) & 63) << 2);
        bArr[25] = (byte) (bArr[25] | ((byte) ((this.frontPosLat1 >>> 8) & 3)));
        bArr[26] = (byte) (((this.frontPosLat1 >>> 0) & 255) << 0);
        bArr[27] = (byte) ((this.frontPosLat2 >>> 2) & 255);
        bArr[28] = (byte) (((this.frontPosLat2 >>> 0) & 3) << 6);
        bArr[28] = (byte) (bArr[28] | ((byte) ((this.frontPosLon2 >>> 4) & 63)));
        bArr[29] = (byte) (((this.frontPosLon2 >>> 0) & 15) << 4);
        bArr[29] = (byte) (bArr[29] | ((byte) ((this.frontPosLat3 >>> 6) & 15)));
        bArr[30] = (byte) (((this.frontPosLat3 >>> 0) & 63) << 2);
        bArr[30] = (byte) (bArr[30] | ((byte) ((this.frontPosLon3 >>> 8) & 3)));
        bArr[31] = (byte) (((this.frontPosLon3 >>> 0) & 255) << 0);
        bArr[32] = (byte) ((this.frontPosUpdate & 3) << 4);
        bArr[32] = (byte) (bArr[32] | ((byte) ((this.msgGroupNum5 & 7) << 0)));
        bArr[33] = (byte) ((this.frontPosLat4 >>> 2) & 255);
        bArr[34] = (byte) (((this.frontPosLat4 >>> 0) & 3) << 6);
        bArr[34] = (byte) (bArr[34] | ((byte) ((this.frontPosLon4 >>> 4) & 63)));
        bArr[35] = (byte) (((this.frontPosLon4 >>> 0) & 15) << 4);
        bArr[35] = (byte) (bArr[35] | ((byte) ((this.frontPosLat5 >>> 6) & 15)));
        bArr[36] = (byte) (((this.frontPosLat5 >>> 0) & 63) << 2);
        bArr[36] = (byte) (bArr[36] | ((byte) ((this.frontPosLon5 >>> 8) & 3)));
        bArr[37] = (byte) (((this.frontPosLon5 >>> 0) & 255) << 0);
        bArr[40] = (byte) ((this.curPosTraffic & 15) << 4);
        bArr[40] = (byte) (bArr[40] | ((byte) ((this.curTrafLength >>> 10) & 15)));
        bArr[41] = (byte) (((this.curTrafLength >>> 2) & 255) << 0);
        bArr[42] = (byte) (((this.curTrafLength >>> 0) & 3) << 6);
        bArr[42] = (byte) (bArr[42] | ((byte) ((this.nextTrafDistance >>> 8) & 63)));
        bArr[43] = (byte) (((this.nextTrafDistance >>> 0) & 255) << 0);
        bArr[44] = (byte) ((this.msgGroupNum6 & 7) << 4);
        bArr[44] = (byte) (bArr[44] | ((byte) ((this.nextPosTraffic & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_HU_SCC_01.getID();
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
        this.nextCamType = 15;
        this.msgGroupNum2 = 7;
        this.nextCamDist = 1023;
        this.nextCamSpdLimit = 15;
        this.rangeCamInfo = 7;
        this.rangeCamDist = 65535;
        this.rangeCamSpdLimit = 255;
        this.rangeCamAvgMovingSpd = 255;
        this.msgGroupNum3 = 7;
        this.curPosLat = 268435455;
        this.curPosLon = 268435455;
        this.msgGroupNum4 = 7;
        this.frontPosLon1 = 1023;
        this.frontPosLat1 = 1023;
        this.frontPosLat2 = 1023;
        this.frontPosLon2 = 1023;
        this.frontPosLat3 = 1023;
        this.frontPosLon3 = 1023;
        this.frontPosUpdate = 3;
        this.msgGroupNum5 = 7;
        this.frontPosLat4 = 1023;
        this.frontPosLon4 = 1023;
        this.frontPosLat5 = 1023;
        this.frontPosLon5 = 1023;
        this.curPosTraffic = 15;
        this.curTrafLength = 16383;
        this.nextTrafDistance = 16383;
        this.msgGroupNum6 = 7;
        this.nextPosTraffic = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 48) {
            Log.e("CanHuScc01", "Invalid data size. Expects 48, but " + bArr.length + " is given");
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
        this.nextCamType = (bArr[8] >>> 4) & 15;
        this.msgGroupNum2 = (bArr[8] >>> 0) & 7;
        this.nextCamDist = (((bArr[9] >>> 0) & 255) << 2) | (((bArr[10] >>> 6) & 3) << 0);
        this.nextCamSpdLimit = (bArr[10] >>> 0) & 15;
        this.rangeCamInfo = (bArr[12] >>> 4) & 7;
        this.rangeCamDist = (((bArr[12] >>> 0) & 15) << 12) | (((bArr[13] >>> 0) & 255) << 4) | (((bArr[14] >>> 4) & 15) << 0);
        this.rangeCamSpdLimit = (bArr[14] >>> 0) & 15;
        this.rangeCamAvgMovingSpd = (bArr[15] >>> 0) & 255;
        this.msgGroupNum3 = (bArr[16] >>> 0) & 7;
        this.curPosLat = (((bArr[17] >>> 0) & 255) << 20) | (((bArr[18] >>> 0) & 255) << 12) | (((bArr[19] >>> 0) & 255) << 4) | (((bArr[20] >>> 4) & 15) << 0);
        this.curPosLon = (((bArr[20] >>> 0) & 15) << 24) | (((bArr[21] >>> 0) & 255) << 16) | (((bArr[22] >>> 0) & 255) << 8) | (((bArr[23] >>> 0) & 255) << 0);
        this.msgGroupNum4 = (bArr[24] >>> 4) & 7;
        this.frontPosLon1 = (((bArr[24] >>> 0) & 15) << 6) | (((bArr[25] >>> 2) & 63) << 0);
        this.frontPosLat1 = (((bArr[25] >>> 0) & 3) << 8) | (((bArr[26] >>> 0) & 255) << 0);
        this.frontPosLat2 = (((bArr[27] >>> 0) & 255) << 2) | (((bArr[28] >>> 6) & 3) << 0);
        this.frontPosLon2 = (((bArr[28] >>> 0) & 63) << 4) | (((bArr[29] >>> 4) & 15) << 0);
        this.frontPosLat3 = (((bArr[29] >>> 0) & 15) << 6) | (((bArr[30] >>> 2) & 63) << 0);
        this.frontPosLon3 = (((bArr[30] >>> 0) & 3) << 8) | (((bArr[31] >>> 0) & 255) << 0);
        this.frontPosUpdate = (bArr[32] >>> 4) & 3;
        this.msgGroupNum5 = (bArr[32] >>> 0) & 7;
        this.frontPosLat4 = (((bArr[33] >>> 0) & 255) << 2) | (((bArr[34] >>> 6) & 3) << 0);
        this.frontPosLon4 = (((bArr[34] >>> 0) & 63) << 4) | (((bArr[35] >>> 4) & 15) << 0);
        this.frontPosLat5 = (((bArr[35] >>> 0) & 15) << 6) | (((bArr[36] >>> 2) & 63) << 0);
        this.frontPosLon5 = (((bArr[36] >>> 0) & 3) << 8) | (((bArr[37] >>> 0) & 255) << 0);
        this.curPosTraffic = (bArr[40] >>> 4) & 15;
        this.curTrafLength = (((bArr[40] >>> 0) & 15) << 10) | (((bArr[41] >>> 0) & 255) << 2) | (((bArr[42] >>> 6) & 3) << 0);
        this.nextTrafDistance = (((bArr[42] >>> 0) & 63) << 8) | (((bArr[43] >>> 0) & 255) << 0);
        this.msgGroupNum6 = (bArr[44] >>> 4) & 7;
        this.nextPosTraffic = (bArr[44] >>> 0) & 15;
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
        this.nextCamType = parcel.readInt();
        this.msgGroupNum2 = parcel.readInt();
        this.nextCamDist = parcel.readInt();
        this.nextCamSpdLimit = parcel.readInt();
        this.rangeCamInfo = parcel.readInt();
        this.rangeCamDist = parcel.readInt();
        this.rangeCamSpdLimit = parcel.readInt();
        this.rangeCamAvgMovingSpd = parcel.readInt();
        this.msgGroupNum3 = parcel.readInt();
        this.curPosLat = parcel.readInt();
        this.curPosLon = parcel.readInt();
        this.msgGroupNum4 = parcel.readInt();
        this.frontPosLon1 = parcel.readInt();
        this.frontPosLat1 = parcel.readInt();
        this.frontPosLat2 = parcel.readInt();
        this.frontPosLon2 = parcel.readInt();
        this.frontPosLat3 = parcel.readInt();
        this.frontPosLon3 = parcel.readInt();
        this.frontPosUpdate = parcel.readInt();
        this.msgGroupNum5 = parcel.readInt();
        this.frontPosLat4 = parcel.readInt();
        this.frontPosLon4 = parcel.readInt();
        this.frontPosLat5 = parcel.readInt();
        this.frontPosLon5 = parcel.readInt();
        this.curPosTraffic = parcel.readInt();
        this.curTrafLength = parcel.readInt();
        this.nextTrafDistance = parcel.readInt();
        this.msgGroupNum6 = parcel.readInt();
        this.nextPosTraffic = parcel.readInt();
    }

    public CanHuScc01 setCurLinkClass(int i) {
        this.curLinkClass = i;
        return this;
    }

    public CanHuScc01 setCurLinkCntLane(int i) {
        this.curLinkCntLane = i;
        return this;
    }

    public CanHuScc01 setCurPosLat(int i) {
        this.curPosLat = i;
        return this;
    }

    public CanHuScc01 setCurPosLon(int i) {
        this.curPosLon = i;
        return this;
    }

    public CanHuScc01 setCurPosTraffic(int i) {
        this.curPosTraffic = i;
        return this;
    }

    public CanHuScc01 setCurRoadClass(int i) {
        this.curRoadClass = i;
        return this;
    }

    public CanHuScc01 setCurTrafLength(int i) {
        this.curTrafLength = i;
        return this;
    }

    public CanHuScc01 setFrontPosLat1(int i) {
        this.frontPosLat1 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLat2(int i) {
        this.frontPosLat2 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLat3(int i) {
        this.frontPosLat3 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLat4(int i) {
        this.frontPosLat4 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLat5(int i) {
        this.frontPosLat5 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLon1(int i) {
        this.frontPosLon1 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLon2(int i) {
        this.frontPosLon2 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLon3(int i) {
        this.frontPosLon3 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLon4(int i) {
        this.frontPosLon4 = i;
        return this;
    }

    public CanHuScc01 setFrontPosLon5(int i) {
        this.frontPosLon5 = i;
        return this;
    }

    public CanHuScc01 setFrontPosUpdate(int i) {
        this.frontPosUpdate = i;
        return this;
    }

    public CanHuScc01 setMsgGroupNum1(int i) {
        this.msgGroupNum1 = i;
        return this;
    }

    public CanHuScc01 setMsgGroupNum2(int i) {
        this.msgGroupNum2 = i;
        return this;
    }

    public CanHuScc01 setMsgGroupNum3(int i) {
        this.msgGroupNum3 = i;
        return this;
    }

    public CanHuScc01 setMsgGroupNum4(int i) {
        this.msgGroupNum4 = i;
        return this;
    }

    public CanHuScc01 setMsgGroupNum5(int i) {
        this.msgGroupNum5 = i;
        return this;
    }

    public CanHuScc01 setMsgGroupNum6(int i) {
        this.msgGroupNum6 = i;
        return this;
    }

    public CanHuScc01 setNaviValidity(int i) {
        this.naviValidity = i;
        return this;
    }

    public CanHuScc01 setNextCamDist(int i) {
        this.nextCamDist = i;
        return this;
    }

    public CanHuScc01 setNextCamSpdLimit(int i) {
        this.nextCamSpdLimit = i;
        return this;
    }

    public CanHuScc01 setNextCamType(int i) {
        this.nextCamType = i;
        return this;
    }

    public CanHuScc01 setNextPosTraffic(int i) {
        this.nextPosTraffic = i;
        return this;
    }

    public CanHuScc01 setNextTrafDistance(int i) {
        this.nextTrafDistance = i;
        return this;
    }

    public CanHuScc01 setNextTurnDist1(int i) {
        this.nextTurnDist1 = i;
        return this;
    }

    public CanHuScc01 setNextTurnDist2(int i) {
        this.nextTurnDist2 = i;
        return this;
    }

    public CanHuScc01 setNextTurnType1(int i) {
        this.nextTurnType1 = i;
        return this;
    }

    public CanHuScc01 setNextTurnType2(int i) {
        this.nextTurnType2 = i;
        return this;
    }

    public CanHuScc01 setOffRouteStatus(int i) {
        this.offRouteStatus = i;
        return this;
    }

    public CanHuScc01 setRangeCamAvgMovingSpd(int i) {
        this.rangeCamAvgMovingSpd = i;
        return this;
    }

    public CanHuScc01 setRangeCamDist(int i) {
        this.rangeCamDist = i;
        return this;
    }

    public CanHuScc01 setRangeCamInfo(int i) {
        this.rangeCamInfo = i;
        return this;
    }

    public CanHuScc01 setRangeCamSpdLimit(int i) {
        this.rangeCamSpdLimit = i;
        return this;
    }

    public CanHuScc01 setSetDestStatus(int i) {
        this.setDestStatus = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanHuScc01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_HU_SCC_01.getID()));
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
        stringBuffer.append(", ");
        stringBuffer.append("nextCamType=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextCamType));
        stringBuffer.append("(" + NextCamType.valueToString(this.nextCamType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum2=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum2));
        stringBuffer.append("(" + MsgGroupNum2.valueToString(this.msgGroupNum2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextCamDist=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextCamDist));
        stringBuffer.append("(" + NextCamDist.valueToString(this.nextCamDist) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextCamSpdLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextCamSpdLimit));
        stringBuffer.append("(" + NextCamSpdLimit.valueToString(this.nextCamSpdLimit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamInfo));
        stringBuffer.append("(" + RangeCamInfo.valueToString(this.rangeCamInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamDist=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamDist));
        stringBuffer.append("(" + RangeCamDist.valueToString(this.rangeCamDist) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamSpdLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamSpdLimit));
        stringBuffer.append("(" + RangeCamSpdLimit.valueToString(this.rangeCamSpdLimit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamAvgMovingSpd=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamAvgMovingSpd));
        stringBuffer.append("(" + RangeCamAvgMovingSpd.valueToString(this.rangeCamAvgMovingSpd) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum3=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum3));
        stringBuffer.append("(" + MsgGroupNum3.valueToString(this.msgGroupNum3) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curPosLat=");
        stringBuffer.append("0x" + Integer.toHexString(this.curPosLat));
        stringBuffer.append("(" + CurPosLat.valueToString(this.curPosLat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curPosLon=");
        stringBuffer.append("0x" + Integer.toHexString(this.curPosLon));
        stringBuffer.append("(" + CurPosLon.valueToString(this.curPosLon) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum4=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum4));
        stringBuffer.append("(" + MsgGroupNum4.valueToString(this.msgGroupNum4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon1=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon1));
        stringBuffer.append("(" + FrontPosLon1.valueToString(this.frontPosLon1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat1=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat1));
        stringBuffer.append("(" + FrontPosLat1.valueToString(this.frontPosLat1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat2=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat2));
        stringBuffer.append("(" + FrontPosLat2.valueToString(this.frontPosLat2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon2=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon2));
        stringBuffer.append("(" + FrontPosLon2.valueToString(this.frontPosLon2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat3=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat3));
        stringBuffer.append("(" + FrontPosLat3.valueToString(this.frontPosLat3) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon3=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon3));
        stringBuffer.append("(" + FrontPosLon3.valueToString(this.frontPosLon3) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosUpdate=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosUpdate));
        stringBuffer.append("(" + FrontPosUpdate.valueToString(this.frontPosUpdate) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum5=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum5));
        stringBuffer.append("(" + MsgGroupNum5.valueToString(this.msgGroupNum5) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat4=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat4));
        stringBuffer.append("(" + FrontPosLat4.valueToString(this.frontPosLat4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon4=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon4));
        stringBuffer.append("(" + FrontPosLon4.valueToString(this.frontPosLon4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat5=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat5));
        stringBuffer.append("(" + FrontPosLat5.valueToString(this.frontPosLat5) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon5=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon5));
        stringBuffer.append("(" + FrontPosLon5.valueToString(this.frontPosLon5) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curPosTraffic=");
        stringBuffer.append("0x" + Integer.toHexString(this.curPosTraffic));
        stringBuffer.append("(" + CurPosTraffic.valueToString(this.curPosTraffic) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curTrafLength=");
        stringBuffer.append("0x" + Integer.toHexString(this.curTrafLength));
        stringBuffer.append("(" + CurTrafLength.valueToString(this.curTrafLength) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextTrafDistance=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextTrafDistance));
        stringBuffer.append("(" + NextTrafDistance.valueToString(this.nextTrafDistance) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum6=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum6));
        stringBuffer.append("(" + MsgGroupNum6.valueToString(this.msgGroupNum6) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextPosTraffic=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextPosTraffic));
        stringBuffer.append("(" + NextPosTraffic.valueToString(this.nextPosTraffic) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanHuScc01 canHuScc01 = (CanHuScc01) iVIMessage;
            if (canHuScc01.offRouteStatus >= 0) {
                this.offRouteStatus = canHuScc01.offRouteStatus;
            }
            if (canHuScc01.setDestStatus >= 0) {
                this.setDestStatus = canHuScc01.setDestStatus;
            }
            if (canHuScc01.msgGroupNum1 >= 0) {
                this.msgGroupNum1 = canHuScc01.msgGroupNum1;
            }
            if (canHuScc01.naviValidity >= 0) {
                this.naviValidity = canHuScc01.naviValidity;
            }
            if (canHuScc01.nextTurnType1 >= 0) {
                this.nextTurnType1 = canHuScc01.nextTurnType1;
            }
            if (canHuScc01.nextTurnDist1 >= 0) {
                this.nextTurnDist1 = canHuScc01.nextTurnDist1;
            }
            if (canHuScc01.nextTurnType2 >= 0) {
                this.nextTurnType2 = canHuScc01.nextTurnType2;
            }
            if (canHuScc01.nextTurnDist2 >= 0) {
                this.nextTurnDist2 = canHuScc01.nextTurnDist2;
            }
            if (canHuScc01.curLinkClass >= 0) {
                this.curLinkClass = canHuScc01.curLinkClass;
            }
            if (canHuScc01.curLinkCntLane >= 0) {
                this.curLinkCntLane = canHuScc01.curLinkCntLane;
            }
            if (canHuScc01.curRoadClass >= 0) {
                this.curRoadClass = canHuScc01.curRoadClass;
            }
            if (canHuScc01.nextCamType >= 0) {
                this.nextCamType = canHuScc01.nextCamType;
            }
            if (canHuScc01.msgGroupNum2 >= 0) {
                this.msgGroupNum2 = canHuScc01.msgGroupNum2;
            }
            if (canHuScc01.nextCamDist >= 0) {
                this.nextCamDist = canHuScc01.nextCamDist;
            }
            if (canHuScc01.nextCamSpdLimit >= 0) {
                this.nextCamSpdLimit = canHuScc01.nextCamSpdLimit;
            }
            if (canHuScc01.rangeCamInfo >= 0) {
                this.rangeCamInfo = canHuScc01.rangeCamInfo;
            }
            if (canHuScc01.rangeCamDist >= 0) {
                this.rangeCamDist = canHuScc01.rangeCamDist;
            }
            if (canHuScc01.rangeCamSpdLimit >= 0) {
                this.rangeCamSpdLimit = canHuScc01.rangeCamSpdLimit;
            }
            if (canHuScc01.rangeCamAvgMovingSpd >= 0) {
                this.rangeCamAvgMovingSpd = canHuScc01.rangeCamAvgMovingSpd;
            }
            if (canHuScc01.msgGroupNum3 >= 0) {
                this.msgGroupNum3 = canHuScc01.msgGroupNum3;
            }
            if (canHuScc01.curPosLat >= 0) {
                this.curPosLat = canHuScc01.curPosLat;
            }
            if (canHuScc01.curPosLon >= 0) {
                this.curPosLon = canHuScc01.curPosLon;
            }
            if (canHuScc01.msgGroupNum4 >= 0) {
                this.msgGroupNum4 = canHuScc01.msgGroupNum4;
            }
            if (canHuScc01.frontPosLon1 >= 0) {
                this.frontPosLon1 = canHuScc01.frontPosLon1;
            }
            if (canHuScc01.frontPosLat1 >= 0) {
                this.frontPosLat1 = canHuScc01.frontPosLat1;
            }
            if (canHuScc01.frontPosLat2 >= 0) {
                this.frontPosLat2 = canHuScc01.frontPosLat2;
            }
            if (canHuScc01.frontPosLon2 >= 0) {
                this.frontPosLon2 = canHuScc01.frontPosLon2;
            }
            if (canHuScc01.frontPosLat3 >= 0) {
                this.frontPosLat3 = canHuScc01.frontPosLat3;
            }
            if (canHuScc01.frontPosLon3 >= 0) {
                this.frontPosLon3 = canHuScc01.frontPosLon3;
            }
            if (canHuScc01.frontPosUpdate >= 0) {
                this.frontPosUpdate = canHuScc01.frontPosUpdate;
            }
            if (canHuScc01.msgGroupNum5 >= 0) {
                this.msgGroupNum5 = canHuScc01.msgGroupNum5;
            }
            if (canHuScc01.frontPosLat4 >= 0) {
                this.frontPosLat4 = canHuScc01.frontPosLat4;
            }
            if (canHuScc01.frontPosLon4 >= 0) {
                this.frontPosLon4 = canHuScc01.frontPosLon4;
            }
            if (canHuScc01.frontPosLat5 >= 0) {
                this.frontPosLat5 = canHuScc01.frontPosLat5;
            }
            if (canHuScc01.frontPosLon5 >= 0) {
                this.frontPosLon5 = canHuScc01.frontPosLon5;
            }
            if (canHuScc01.curPosTraffic >= 0) {
                this.curPosTraffic = canHuScc01.curPosTraffic;
            }
            if (canHuScc01.curTrafLength >= 0) {
                this.curTrafLength = canHuScc01.curTrafLength;
            }
            if (canHuScc01.nextTrafDistance >= 0) {
                this.nextTrafDistance = canHuScc01.nextTrafDistance;
            }
            if (canHuScc01.msgGroupNum6 >= 0) {
                this.msgGroupNum6 = canHuScc01.msgGroupNum6;
            }
            if (canHuScc01.nextPosTraffic >= 0) {
                this.nextPosTraffic = canHuScc01.nextPosTraffic;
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
        parcel.writeInt(this.nextCamType);
        parcel.writeInt(this.msgGroupNum2);
        parcel.writeInt(this.nextCamDist);
        parcel.writeInt(this.nextCamSpdLimit);
        parcel.writeInt(this.rangeCamInfo);
        parcel.writeInt(this.rangeCamDist);
        parcel.writeInt(this.rangeCamSpdLimit);
        parcel.writeInt(this.rangeCamAvgMovingSpd);
        parcel.writeInt(this.msgGroupNum3);
        parcel.writeInt(this.curPosLat);
        parcel.writeInt(this.curPosLon);
        parcel.writeInt(this.msgGroupNum4);
        parcel.writeInt(this.frontPosLon1);
        parcel.writeInt(this.frontPosLat1);
        parcel.writeInt(this.frontPosLat2);
        parcel.writeInt(this.frontPosLon2);
        parcel.writeInt(this.frontPosLat3);
        parcel.writeInt(this.frontPosLon3);
        parcel.writeInt(this.frontPosUpdate);
        parcel.writeInt(this.msgGroupNum5);
        parcel.writeInt(this.frontPosLat4);
        parcel.writeInt(this.frontPosLon4);
        parcel.writeInt(this.frontPosLat5);
        parcel.writeInt(this.frontPosLon5);
        parcel.writeInt(this.curPosTraffic);
        parcel.writeInt(this.curTrafLength);
        parcel.writeInt(this.nextTrafDistance);
        parcel.writeInt(this.msgGroupNum6);
        parcel.writeInt(this.nextPosTraffic);
    }
}
