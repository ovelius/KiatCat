package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe02Evt extends IVIMessage {
    public int tbtBarGraphLevel = -1;
    public int tbtCombinedSideStreet = -1;
    public int tbtDirection = -1;
    public int tbtDisplayType = -1;
    public int tbtDistanceToTurnPoint = -1;
    public int tbtDistanceTurnPoint = -1;
    public int tbtScale = -1;
    public int tbtSideStreet = -1;

    public static final class TbtBarGraphLevel {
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

    public static final class TbtCombinedSideStreet {
        public static final int BOTH_SDID = 3;
        public static final int INVALID = 15;
        public static final int LEFT_COMBINED = 2;
        public static final int NO_COMBINED = 0;
        public static final int RIGHT_COMBINED = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_COMBINED";
                case 1:
                    return "RIGHT_COMBINED";
                case 2:
                    return "LEFT_COMBINED";
                case 3:
                    return "BOTH_SDID";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class TbtDirection {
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

    public static final class TbtDisplayType {
        public static final int ARRIVED = 3;
        public static final int ARRIVED_DESTINATION_OFF_MAP = 5;
        public static final int ASIDE_OVERPASS_C = 80;
        public static final int ASIDE_OVERPASS_L = 82;
        public static final int ASIDE_OVERPASS_R = 81;
        public static final int ASIDE_UNDERPASS_C = 83;
        public static final int ASIDE_UNDERPASS_L = 85;
        public static final int ASIDE_UNDERPASS_R = 84;
        public static final int CALC_ROUTE = 9;
        public static final int CHANGE_LANE = 12;
        public static final int CHWY_ENTRANCE_C = 166;
        public static final int CHWY_ENTRANCE_L = 168;
        public static final int CHWY_ENTRANCE_R = 167;
        public static final int CHWY_EXIT_C = 169;
        public static final int CHWY_EXIT_L = 171;
        public static final int CHWY_EXIT_R = 170;
        public static final int COIN_TOLLGATE = 184;
        public static final int DESTINATION_C = 112;
        public static final int DESTINATION_L = 114;
        public static final int DESTINATION_R = 113;
        public static final int DIRECTION_TO_DESTINATION = 2;
        public static final int EXIT_LEFT = 18;
        public static final int EXIT_LEFT_COMBINATION_1 = 20;
        public static final int EXIT_LEFT_COMBINATION_2 = 22;
        public static final int EXIT_LEFT_RAMP_DOWN = 42;
        public static final int EXIT_LEFT_RAMP_UP = 41;
        public static final int EXIT_RIGHT = 17;
        public static final int EXIT_RIGHT_COMBINATION_1 = 19;
        public static final int EXIT_RIGHT_COMBINATION_2 = 21;
        public static final int EXIT_RIGHT_RAMP_DOWN = 40;
        public static final int EXIT_RIGHT_RAMP_UP = 39;
        public static final int EXIT_ROUNDABOUT_TRS_LEFT = 33;
        public static final int EXIT_ROUNDABOUT_TRS_RIGHT = 32;
        public static final int FERRY = 176;
        public static final int FOLLOW_STREET = 11;
        public static final int FORK_2 = 25;
        public static final int FORK_2_LEFT = 145;
        public static final int FORK_2_RIGHT = 144;
        public static final int FORK_3 = 26;
        public static final int FORK_SL_LEFT = 149;
        public static final int FORK_SL_STRAIGHT = 148;
        public static final int FORK_SR_RIGHT = 147;
        public static final int FORK_SR_STRAIGHT = 146;
        public static final int FWY_ENTRANCE_C = 160;
        public static final int FWY_ENTRANCE_L = 162;
        public static final int FWY_ENTRANCE_R = 161;
        public static final int FWY_EXIT_C = 163;
        public static final int FWY_EXIT_L = 165;
        public static final int FWY_EXIT_R = 164;

        /* renamed from: IC */
        public static final int f548IC = 179;
        public static final int INTO_OVERPASS_C = 86;
        public static final int INTO_OVERPASS_L = 88;
        public static final int INTO_OVERPASS_R = 87;
        public static final int INTO_UNDERPASS_C = 89;
        public static final int INTO_UNDERPASS_L = 91;
        public static final int INTO_UNDERPASS_R = 90;
        public static final int INVALID = 255;

        /* renamed from: JC */
        public static final int f549JC = 180;
        public static final int JC_EXIT_C = 185;
        public static final int JC_EXIT_L = 187;
        public static final int JC_EXIT_R = 186;
        public static final int MAIN_ROAD_ENTRANCE_C = 172;
        public static final int MAIN_ROAD_ENTRANCE_L = 174;
        public static final int MAIN_ROAD_ENTRANCE_R = 173;
        public static final int NEAR_DESTINATION = 4;
        public static final int NO_INFO = 1;
        public static final int NO_ROUTE_GUIDANCE_COMPASS = 8;
        public static final int NO_SYMBOL = 0;
        public static final int OFF_MAP = 7;
        public static final int OFF_ROAD = 6;
        public static final int OVERPASS_LEFT = 44;
        public static final int OVERPASS_RIGHT = 43;

        /* renamed from: PA */
        public static final int f550PA = 182;
        public static final int PERMITTED_LEFT_TURN = 76;
        public static final int PREPARE_EXIT = 36;
        public static final int PREPARE_ROUNDABOUT = 35;
        public static final int PREPARE_SQUARE = 37;
        public static final int PREPARE_TURN = 34;
        public static final int PREPARE_U_TURN = 38;
        public static final int P_TURN_L = 74;
        public static final int P_TURN_R = 75;
        public static final int RECALC_ROUTE = 10;
        public static final int ROUNDABOUT_L1 = 193;
        public static final int ROUNDABOUT_L10 = 202;
        public static final int ROUNDABOUT_L11 = 203;
        public static final int ROUNDABOUT_L12 = 192;
        public static final int ROUNDABOUT_L2 = 194;
        public static final int ROUNDABOUT_L3 = 195;
        public static final int ROUNDABOUT_L4 = 196;
        public static final int ROUNDABOUT_L5 = 197;
        public static final int ROUNDABOUT_L6 = 198;
        public static final int ROUNDABOUT_L7 = 199;
        public static final int ROUNDABOUT_L8 = 200;
        public static final int ROUNDABOUT_L9 = 201;
        public static final int ROUNDABOUT_R1 = 97;
        public static final int ROUNDABOUT_R10 = 106;
        public static final int ROUNDABOUT_R11 = 107;
        public static final int ROUNDABOUT_R12 = 96;
        public static final int ROUNDABOUT_R2 = 98;
        public static final int ROUNDABOUT_R3 = 99;
        public static final int ROUNDABOUT_R4 = 100;
        public static final int ROUNDABOUT_R5 = 101;
        public static final int ROUNDABOUT_R6 = 102;
        public static final int ROUNDABOUT_R7 = 103;
        public static final int ROUNDABOUT_R8 = 104;
        public static final int ROUNDABOUT_R9 = 105;
        public static final int ROUNDABOUT_TRS_LEFT = 28;
        public static final int ROUNDABOUT_TRS_RIGHT = 27;

        /* renamed from: SA */
        public static final int f551SA = 181;
        public static final int SA_ENTRANCE = 183;
        public static final int SCHEMATIC_DIAGRAM = 47;
        public static final int SERVICE_ROAD_LEFT = 24;
        public static final int SERVICE_ROAD_RIGHT = 23;
        public static final int SQUARE_TRS_LEFT = 30;
        public static final int SQUARE_TRS_RIGHT = 29;
        public static final int TOLLGATE = 178;
        public static final int TUNNEL = 177;
        public static final int TURN = 13;
        public static final int TURN_11_CLOCK = 71;
        public static final int TURN_1_CLOCK = 66;
        public static final int TURN_4_CLOCK = 68;
        public static final int TURN_8_CLOCK = 69;
        public static final int TURN_COMBINATION_1 = 15;
        public static final int TURN_COMBINATION_2 = 16;
        public static final int TURN_LEFT = 70;
        public static final int TURN_ON_MAIN_ROAD = 14;
        public static final int TURN_RIGHT = 67;
        public static final int UNDERPASS_LEFT = 46;
        public static final int UNDERPASS_RIGHT = 45;
        public static final int U_TURN = 31;
        public static final int U_TURN_L = 72;
        public static final int U_TURN_R = 73;
        public static final int WAYPOINT1_C = 115;
        public static final int WAYPOINT1_L = 117;
        public static final int WAYPOINT1_R = 116;
        public static final int WAYPOINT2_C = 118;
        public static final int WAYPOINT2_L = 120;
        public static final int WAYPOINT2_R = 119;
        public static final int WAYPOINT3_C = 121;
        public static final int WAYPOINT3_L = 123;
        public static final int WAYPOINT3_R = 122;
        public static final int WAYPOINT4_C = 124;
        public static final int WAYPOINT4_L = 126;
        public static final int WAYPOINT4_R = 125;
        public static final int WAYPOINT5_C = 128;
        public static final int WAYPOINT5_L = 129;
        public static final int WAYPOINT5_R = 130;
        public static final int WAYPOINT6_C = 131;
        public static final int WAYPOINT6_L = 132;
        public static final int WAYPOINT6_R = 133;
        public static final int WAYPOINT7_C = 134;
        public static final int WAYPOINT7_L = 135;
        public static final int WAYPOINT7_R = 136;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_SYMBOL";
                case 1:
                    return "NO_INFO";
                case 2:
                    return "DIRECTION_TO_DESTINATION";
                case 3:
                    return "ARRIVED";
                case 4:
                    return "NEAR_DESTINATION";
                case 5:
                    return "ARRIVED_DESTINATION_OFF_MAP";
                case 6:
                    return "OFF_ROAD";
                case 7:
                    return "OFF_MAP";
                case 8:
                    return "NO_ROUTE_GUIDANCE_COMPASS";
                case 9:
                    return "CALC_ROUTE";
                case 10:
                    return "RECALC_ROUTE";
                case 11:
                    return "FOLLOW_STREET";
                case 12:
                    return "CHANGE_LANE";
                case 13:
                    return "TURN";
                case 14:
                    return "TURN_ON_MAIN_ROAD";
                case 15:
                    return "TURN_COMBINATION_1";
                case 16:
                    return "TURN_COMBINATION_2";
                case 17:
                    return "EXIT_RIGHT";
                case 18:
                    return "EXIT_LEFT";
                case 19:
                    return "EXIT_RIGHT_COMBINATION_1";
                case 20:
                    return "EXIT_LEFT_COMBINATION_1";
                case 21:
                    return "EXIT_RIGHT_COMBINATION_2";
                case 22:
                    return "EXIT_LEFT_COMBINATION_2";
                case 23:
                    return "SERVICE_ROAD_RIGHT";
                case 24:
                    return "SERVICE_ROAD_LEFT";
                case 25:
                    return "FORK_2";
                case 26:
                    return "FORK_3";
                case 27:
                    return "ROUNDABOUT_TRS_RIGHT";
                case 28:
                    return "ROUNDABOUT_TRS_LEFT";
                case 29:
                    return "SQUARE_TRS_RIGHT";
                case 30:
                    return "SQUARE_TRS_LEFT";
                case 31:
                    return "U_TURN";
                case 32:
                    return "EXIT_ROUNDABOUT_TRS_RIGHT";
                case 33:
                    return "EXIT_ROUNDABOUT_TRS_LEFT";
                case 34:
                    return "PREPARE_TURN";
                case 35:
                    return "PREPARE_ROUNDABOUT";
                case 36:
                    return "PREPARE_EXIT";
                case 37:
                    return "PREPARE_SQUARE";
                case 38:
                    return "PREPARE_U_TURN";
                case 39:
                    return "EXIT_RIGHT_RAMP_UP";
                case 40:
                    return "EXIT_RIGHT_RAMP_DOWN";
                case 41:
                    return "EXIT_LEFT_RAMP_UP";
                case 42:
                    return "EXIT_LEFT_RAMP_DOWN";
                case 43:
                    return "OVERPASS_RIGHT";
                case 44:
                    return "OVERPASS_LEFT";
                case 45:
                    return "UNDERPASS_RIGHT";
                case 46:
                    return "UNDERPASS_LEFT";
                case 47:
                    return "SCHEMATIC_DIAGRAM";
                case 66:
                    return "TURN_1_CLOCK";
                case 67:
                    return "TURN_RIGHT";
                case 68:
                    return "TURN_4_CLOCK";
                case 69:
                    return "TURN_8_CLOCK";
                case 70:
                    return "TURN_LEFT";
                case 71:
                    return "TURN_11_CLOCK";
                case 72:
                    return "U_TURN_L";
                case 73:
                    return "U_TURN_R";
                case 74:
                    return "P_TURN_L";
                case 75:
                    return "P_TURN_R";
                case 76:
                    return "PERMITTED_LEFT_TURN";
                case 80:
                    return "ASIDE_OVERPASS_C";
                case 81:
                    return "ASIDE_OVERPASS_R";
                case 82:
                    return "ASIDE_OVERPASS_L";
                case 83:
                    return "ASIDE_UNDERPASS_C";
                case 84:
                    return "ASIDE_UNDERPASS_R";
                case 85:
                    return "ASIDE_UNDERPASS_L";
                case 86:
                    return "INTO_OVERPASS_C";
                case 87:
                    return "INTO_OVERPASS_R";
                case 88:
                    return "INTO_OVERPASS_L";
                case 89:
                    return "INTO_UNDERPASS_C";
                case 90:
                    return "INTO_UNDERPASS_R";
                case 91:
                    return "INTO_UNDERPASS_L";
                case 96:
                    return "ROUNDABOUT_R12";
                case 97:
                    return "ROUNDABOUT_R1";
                case 98:
                    return "ROUNDABOUT_R2";
                case 99:
                    return "ROUNDABOUT_R3";
                case 100:
                    return "ROUNDABOUT_R4";
                case 101:
                    return "ROUNDABOUT_R5";
                case 102:
                    return "ROUNDABOUT_R6";
                case 103:
                    return "ROUNDABOUT_R7";
                case 104:
                    return "ROUNDABOUT_R8";
                case 105:
                    return "ROUNDABOUT_R9";
                case 106:
                    return "ROUNDABOUT_R10";
                case 107:
                    return "ROUNDABOUT_R11";
                case 112:
                    return "DESTINATION_C";
                case 113:
                    return "DESTINATION_R";
                case 114:
                    return "DESTINATION_L";
                case 115:
                    return "WAYPOINT1_C";
                case 116:
                    return "WAYPOINT1_R";
                case 117:
                    return "WAYPOINT1_L";
                case 118:
                    return "WAYPOINT2_C";
                case 119:
                    return "WAYPOINT2_R";
                case 120:
                    return "WAYPOINT2_L";
                case 121:
                    return "WAYPOINT3_C";
                case 122:
                    return "WAYPOINT3_R";
                case 123:
                    return "WAYPOINT3_L";
                case WAYPOINT4_C /*124*/:
                    return "WAYPOINT4_C";
                case WAYPOINT4_R /*125*/:
                    return "WAYPOINT4_R";
                case 126:
                    return "WAYPOINT4_L";
                case 128:
                    return "WAYPOINT5_C";
                case 129:
                    return "WAYPOINT5_L";
                case 130:
                    return "WAYPOINT5_R";
                case 131:
                    return "WAYPOINT6_C";
                case WAYPOINT6_L /*132*/:
                    return "WAYPOINT6_L";
                case WAYPOINT6_R /*133*/:
                    return "WAYPOINT6_R";
                case WAYPOINT7_C /*134*/:
                    return "WAYPOINT7_C";
                case WAYPOINT7_L /*135*/:
                    return "WAYPOINT7_L";
                case WAYPOINT7_R /*136*/:
                    return "WAYPOINT7_R";
                case 144:
                    return "FORK_2_RIGHT";
                case FORK_2_LEFT /*145*/:
                    return "FORK_2_LEFT";
                case FORK_SR_STRAIGHT /*146*/:
                    return "FORK_SR_STRAIGHT";
                case FORK_SR_RIGHT /*147*/:
                    return "FORK_SR_RIGHT";
                case FORK_SL_STRAIGHT /*148*/:
                    return "FORK_SL_STRAIGHT";
                case FORK_SL_LEFT /*149*/:
                    return "FORK_SL_LEFT";
                case 160:
                    return "FWY_ENTRANCE_C";
                case 161:
                    return "FWY_ENTRANCE_R";
                case FWY_ENTRANCE_L /*162*/:
                    return "FWY_ENTRANCE_L";
                case FWY_EXIT_C /*163*/:
                    return "FWY_EXIT_C";
                case FWY_EXIT_R /*164*/:
                    return "FWY_EXIT_R";
                case FWY_EXIT_L /*165*/:
                    return "FWY_EXIT_L";
                case CHWY_ENTRANCE_C /*166*/:
                    return "CHWY_ENTRANCE_C";
                case CHWY_ENTRANCE_R /*167*/:
                    return "CHWY_ENTRANCE_R";
                case CHWY_ENTRANCE_L /*168*/:
                    return "CHWY_ENTRANCE_L";
                case CHWY_EXIT_C /*169*/:
                    return "CHWY_EXIT_C";
                case CHWY_EXIT_R /*170*/:
                    return "CHWY_EXIT_R";
                case CHWY_EXIT_L /*171*/:
                    return "CHWY_EXIT_L";
                case MAIN_ROAD_ENTRANCE_C /*172*/:
                    return "MAIN_ROAD_ENTRANCE_C";
                case MAIN_ROAD_ENTRANCE_R /*173*/:
                    return "MAIN_ROAD_ENTRANCE_R";
                case MAIN_ROAD_ENTRANCE_L /*174*/:
                    return "MAIN_ROAD_ENTRANCE_L";
                case 176:
                    return "FERRY";
                case TUNNEL /*177*/:
                    return "TUNNEL";
                case TOLLGATE /*178*/:
                    return "TOLLGATE";
                case f548IC /*179*/:
                    return "IC";
                case f549JC /*180*/:
                    return "JC";
                case f551SA /*181*/:
                    return "SA";
                case f550PA /*182*/:
                    return "PA";
                case SA_ENTRANCE /*183*/:
                    return "SA_ENTRANCE";
                case COIN_TOLLGATE /*184*/:
                    return "COIN_TOLLGATE";
                case JC_EXIT_C /*185*/:
                    return "JC_EXIT_C";
                case JC_EXIT_R /*186*/:
                    return "JC_EXIT_R";
                case JC_EXIT_L /*187*/:
                    return "JC_EXIT_L";
                case 192:
                    return "ROUNDABOUT_L12";
                case ROUNDABOUT_L1 /*193*/:
                    return "ROUNDABOUT_L1";
                case ROUNDABOUT_L2 /*194*/:
                    return "ROUNDABOUT_L2";
                case ROUNDABOUT_L3 /*195*/:
                    return "ROUNDABOUT_L3";
                case ROUNDABOUT_L4 /*196*/:
                    return "ROUNDABOUT_L4";
                case ROUNDABOUT_L5 /*197*/:
                    return "ROUNDABOUT_L5";
                case ROUNDABOUT_L6 /*198*/:
                    return "ROUNDABOUT_L6";
                case ROUNDABOUT_L7 /*199*/:
                    return "ROUNDABOUT_L7";
                case 200:
                    return "ROUNDABOUT_L8";
                case ROUNDABOUT_L9 /*201*/:
                    return "ROUNDABOUT_L9";
                case ROUNDABOUT_L10 /*202*/:
                    return "ROUNDABOUT_L10";
                case ROUNDABOUT_L11 /*203*/:
                    return "ROUNDABOUT_L11";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class TbtDistanceToTurnPoint {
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

    public static final class TbtDistanceTurnPoint {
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

    public static final class TbtScale {
        public static final int FEET = 3;
        public static final int INVALID = 15;
        public static final int KILOMETER = 1;
        public static final int METER = 0;
        public static final int MILE = 2;
        public static final int YARD = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "METER";
                case 1:
                    return "KILOMETER";
                case 2:
                    return "MILE";
                case 3:
                    return "FEET";
                case 4:
                    return "YARD";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class TbtSideStreet {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.tbtDisplayType & 255);
        bArr[1] = (byte) ((this.tbtSideStreet >>> 8) & 255);
        bArr[2] = (byte) (((this.tbtSideStreet >>> 0) & 255) << 0);
        bArr[3] = (byte) (this.tbtDirection & 255);
        bArr[4] = (byte) ((this.tbtDistanceTurnPoint >>> 8) & 255);
        bArr[5] = (byte) (((this.tbtDistanceTurnPoint >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.tbtScale & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.tbtCombinedSideStreet & 15) << 0)));
        bArr[7] = (byte) ((this.tbtBarGraphLevel & 15) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.tbtDistanceToTurnPoint & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_02_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.tbtDisplayType = 255;
        this.tbtSideStreet = 65535;
        this.tbtDirection = 255;
        this.tbtDistanceTurnPoint = 65535;
        this.tbtScale = 15;
        this.tbtCombinedSideStreet = 15;
        this.tbtBarGraphLevel = 15;
        this.tbtDistanceToTurnPoint = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe02Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.tbtDisplayType = (bArr[0] >>> 0) & 255;
        this.tbtSideStreet = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.tbtDirection = (bArr[3] >>> 0) & 255;
        this.tbtDistanceTurnPoint = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.tbtScale = (bArr[6] >>> 4) & 15;
        this.tbtCombinedSideStreet = (bArr[6] >>> 0) & 15;
        this.tbtBarGraphLevel = (bArr[7] >>> 4) & 15;
        this.tbtDistanceToTurnPoint = (bArr[7] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.tbtDisplayType = parcel.readInt();
        this.tbtSideStreet = parcel.readInt();
        this.tbtDirection = parcel.readInt();
        this.tbtDistanceTurnPoint = parcel.readInt();
        this.tbtScale = parcel.readInt();
        this.tbtCombinedSideStreet = parcel.readInt();
        this.tbtBarGraphLevel = parcel.readInt();
        this.tbtDistanceToTurnPoint = parcel.readInt();
    }

    public CanCluPe02Evt setTbtBarGraphLevel(int i) {
        this.tbtBarGraphLevel = i;
        return this;
    }

    public CanCluPe02Evt setTbtCombinedSideStreet(int i) {
        this.tbtCombinedSideStreet = i;
        return this;
    }

    public CanCluPe02Evt setTbtDirection(int i) {
        this.tbtDirection = i;
        return this;
    }

    public CanCluPe02Evt setTbtDisplayType(int i) {
        this.tbtDisplayType = i;
        return this;
    }

    public CanCluPe02Evt setTbtDistanceToTurnPoint(int i) {
        this.tbtDistanceToTurnPoint = i;
        return this;
    }

    public CanCluPe02Evt setTbtDistanceTurnPoint(int i) {
        this.tbtDistanceTurnPoint = i;
        return this;
    }

    public CanCluPe02Evt setTbtScale(int i) {
        this.tbtScale = i;
        return this;
    }

    public CanCluPe02Evt setTbtSideStreet(int i) {
        this.tbtSideStreet = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe02Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_02_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("tbtDisplayType=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtDisplayType));
        stringBuffer.append("(" + TbtDisplayType.valueToString(this.tbtDisplayType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtSideStreet=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtSideStreet));
        stringBuffer.append("(" + TbtSideStreet.valueToString(this.tbtSideStreet) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtDirection=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtDirection));
        stringBuffer.append("(" + TbtDirection.valueToString(this.tbtDirection) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtDistanceTurnPoint=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtDistanceTurnPoint));
        stringBuffer.append("(" + TbtDistanceTurnPoint.valueToString(this.tbtDistanceTurnPoint) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtScale));
        stringBuffer.append("(" + TbtScale.valueToString(this.tbtScale) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtCombinedSideStreet=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtCombinedSideStreet));
        stringBuffer.append("(" + TbtCombinedSideStreet.valueToString(this.tbtCombinedSideStreet) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtBarGraphLevel=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtBarGraphLevel));
        stringBuffer.append("(" + TbtBarGraphLevel.valueToString(this.tbtBarGraphLevel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("tbtDistanceToTurnPoint=");
        stringBuffer.append("0x" + Integer.toHexString(this.tbtDistanceToTurnPoint));
        stringBuffer.append("(" + TbtDistanceToTurnPoint.valueToString(this.tbtDistanceToTurnPoint) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe02Evt canCluPe02Evt = (CanCluPe02Evt) iVIMessage;
            if (canCluPe02Evt.tbtDisplayType >= 0) {
                this.tbtDisplayType = canCluPe02Evt.tbtDisplayType;
            }
            if (canCluPe02Evt.tbtSideStreet >= 0) {
                this.tbtSideStreet = canCluPe02Evt.tbtSideStreet;
            }
            if (canCluPe02Evt.tbtDirection >= 0) {
                this.tbtDirection = canCluPe02Evt.tbtDirection;
            }
            if (canCluPe02Evt.tbtDistanceTurnPoint >= 0) {
                this.tbtDistanceTurnPoint = canCluPe02Evt.tbtDistanceTurnPoint;
            }
            if (canCluPe02Evt.tbtScale >= 0) {
                this.tbtScale = canCluPe02Evt.tbtScale;
            }
            if (canCluPe02Evt.tbtCombinedSideStreet >= 0) {
                this.tbtCombinedSideStreet = canCluPe02Evt.tbtCombinedSideStreet;
            }
            if (canCluPe02Evt.tbtBarGraphLevel >= 0) {
                this.tbtBarGraphLevel = canCluPe02Evt.tbtBarGraphLevel;
            }
            if (canCluPe02Evt.tbtDistanceToTurnPoint >= 0) {
                this.tbtDistanceToTurnPoint = canCluPe02Evt.tbtDistanceToTurnPoint;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.tbtDisplayType);
        parcel.writeInt(this.tbtSideStreet);
        parcel.writeInt(this.tbtDirection);
        parcel.writeInt(this.tbtDistanceTurnPoint);
        parcel.writeInt(this.tbtScale);
        parcel.writeInt(this.tbtCombinedSideStreet);
        parcel.writeInt(this.tbtBarGraphLevel);
        parcel.writeInt(this.tbtDistanceToTurnPoint);
    }
}
