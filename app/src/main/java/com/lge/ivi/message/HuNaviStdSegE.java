package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviStdSegE extends IVIMessage {
    public int segBridge = -1;
    public int segBuiltUpArea = -1;
    public int segCalculatedRoute = -1;
    public int segComplexIntersection = -1;
    public int segCyclicCounter = -1;
    public int segDevidedRoad = -1;
    public int segDirectionLanes = -1;
    public int segFormOfWay = -1;
    public int segFunctionRoadClass = -1;
    public int segMessageType = -1;
    public int segOffset = -1;
    public int segOppositeLanes = -1;
    public int segPathIndex = -1;
    public int segRelativeProbability = -1;
    public int segRetransemission = -1;
    public int segSpeedLimit = -1;
    public int segSpeedLimitType = -1;
    public int segTunnel = -1;
    public int segUpdate = -1;

    public static final class SegBridge {
        public static final int BRIDGE = 1;
        public static final int INVALID = 3;
        public static final int NOT_BRIDGE = 0;
        public static final int UNKNOWN = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_BRIDGE";
                case 1:
                    return "BRIDGE";
                case 2:
                    return "UNKNOWN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegBuiltUpArea {
        public static final int BUILT_UP_AREA = 1;
        public static final int INVALID = 3;
        public static final int NOT_BUILT_UP_AREA = 0;
        public static final int UNKNOWN = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_BUILT_UP_AREA";
                case 1:
                    return "BUILT_UP_AREA";
                case 2:
                    return "UNKNOWN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegCalculatedRoute {
        public static final int CALCULATED_ROUTE = 1;
        public static final int INVALID = 3;
        public static final int NOT_CALCULATED_ROUTE = 0;
        public static final int OFF_ROUTE = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_CALCULATED_ROUTE";
                case 1:
                    return "CALCULATED_ROUTE";
                case 2:
                    return "OFF_ROUTE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegComplexIntersection {
        public static final int COMPLEX_INTERSECTION = 1;
        public static final int INVALID = 3;
        public static final int NOT_COMPLEX_INTERSECTION = 0;
        public static final int UNKNOWN = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_COMPLEX_INTERSECTION";
                case 1:
                    return "COMPLEX_INTERSECTION";
                case 2:
                    return "UNKNOWN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegDevidedRoad {
        public static final int DEVIDED_ROAD = 1;
        public static final int INVALID = 3;
        public static final int NOT_DEVIDED_ROAD = 0;
        public static final int UNKNOWN = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_DEVIDED_ROAD";
                case 1:
                    return "DEVIDED_ROAD";
                case 2:
                    return "UNKNOWN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegDirectionLanes {
        public static final int INVALID = 7;
        public static final int MORE_LANES = 6;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 6:
                    return "MORE_LANES";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegFormOfWay {
        public static final int FRONTAGE_ROAD = 13;

        /* renamed from: IC */
        public static final int f659IC = 5;
        public static final int INTERSECTION_INTERNAL = 14;
        public static final int INVALID = 15;

        /* renamed from: JC */
        public static final int f660JC = 3;
        public static final int MAIN_ROAD_DISJUNCTION = 2;
        public static final int MAIN_ROAD_NONDISJUNCTION = 1;
        public static final int PEDESTRIAN = 12;
        public static final int PLURAL_JUNCTION_M = 4;
        public static final int P_TURN = 10;
        public static final int ROUNDABOUT = 9;
        public static final int SERVICE_AREA = 7;
        public static final int UNKONWN = 0;
        public static final int U_TRUN = 11;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKONWN";
                case 1:
                    return "MAIN_ROAD_NONDISJUNCTION";
                case 2:
                    return "MAIN_ROAD_DISJUNCTION";
                case 3:
                    return "JC";
                case 4:
                    return "PLURAL_JUNCTION_M";
                case 5:
                    return "IC";
                case 7:
                    return "SERVICE_AREA";
                case 9:
                    return "ROUNDABOUT";
                case 10:
                    return "P_TURN";
                case 11:
                    return "U_TRUN";
                case 12:
                    return "PEDESTRIAN";
                case 13:
                    return "FRONTAGE_ROAD";
                case 14:
                    return "INTERSECTION_INTERNAL";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegFunctionRoadClass {
        public static final int ARTERIAL = 2;
        public static final int COLLECTOR = 4;
        public static final int COUNTY = 3;
        public static final int ETC = 6;
        public static final int FREEWAY = 1;
        public static final int INVALID = 7;
        public static final int LOCAL = 5;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1:
                    return "FREEWAY";
                case 2:
                    return "ARTERIAL";
                case 3:
                    return "COUNTY";
                case 4:
                    return "COLLECTOR";
                case 5:
                    return "LOCAL";
                case 6:
                    return "ETC";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegMessageType {
        public static final int INVALID = 7;
        public static final int META_DATA = 6;
        public static final int POSITION = 1;
        public static final int PROFILE_LONG = 5;
        public static final int PROFILE_SHORT = 4;
        public static final int RESERVED = 0;
        public static final int SEGMENT = 2;
        public static final int STUB = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 1:
                    return "POSITION";
                case 2:
                    return "SEGMENT";
                case 3:
                    return "STUB";
                case 4:
                    return "PROFILE_SHORT";
                case 5:
                    return "PROFILE_LONG";
                case 6:
                    return "META_DATA";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegOffset {
        public static final int INVALID = 8191;

        public static String valueToString(int i) {
            switch (i) {
                case 8191:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegOppositeLanes {
        public static final int INVALID = 3;
        public static final int MORE_LANES = 2;
        public static final int ONE_LANE = 1;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1:
                    return "ONE_LANE";
                case 2:
                    return "MORE_LANES";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegRelativeProbability {
        public static final int DRIVING_NOT_ALLOWED = 0;
        public static final int INVALID = 31;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DRIVING_NOT_ALLOWED";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegRetransemission {
        public static final int FALSE = 0;
        public static final int TRUE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FALSE";
                case 1:
                    return "TRUE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegSpeedLimit {
        public static final int INVALID = 31;
        public static final int KPH_10 = 3;
        public static final int KPH_100 = 21;
        public static final int KPH_105 = 22;
        public static final int KPH_110 = 23;
        public static final int KPH_115 = 24;
        public static final int KPH_120 = 25;
        public static final int KPH_130 = 26;
        public static final int KPH_140 = 27;
        public static final int KPH_15 = 4;
        public static final int KPH_150 = 28;
        public static final int KPH_160 = 29;
        public static final int KPH_20 = 5;
        public static final int KPH_25 = 6;
        public static final int KPH_30 = 7;
        public static final int KPH_35 = 8;
        public static final int KPH_40 = 9;
        public static final int KPH_45 = 10;
        public static final int KPH_50 = 11;
        public static final int KPH_55 = 12;
        public static final int KPH_60 = 13;
        public static final int KPH_65 = 14;
        public static final int KPH_7 = 2;
        public static final int KPH_70 = 15;
        public static final int KPH_75 = 16;
        public static final int KPH_80 = 17;
        public static final int KPH_85 = 18;
        public static final int KPH_90 = 19;
        public static final int KPH_95 = 20;
        public static final int UNDER_5_KPH = 1;
        public static final int UNKNOWN = 0;
        public static final int UNLIMITED = 30;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1:
                    return "UNDER_5_KPH";
                case 2:
                    return "KPH_7";
                case 3:
                    return "KPH_10";
                case 4:
                    return "KPH_15";
                case 5:
                    return "KPH_20";
                case 6:
                    return "KPH_25";
                case 7:
                    return "KPH_30";
                case 8:
                    return "KPH_35";
                case 9:
                    return "KPH_40";
                case 10:
                    return "KPH_45";
                case 11:
                    return "KPH_50";
                case 12:
                    return "KPH_55";
                case 13:
                    return "KPH_60";
                case 14:
                    return "KPH_65";
                case 15:
                    return "KPH_70";
                case 16:
                    return "KPH_75";
                case 17:
                    return "KPH_80";
                case 18:
                    return "KPH_85";
                case 19:
                    return "KPH_90";
                case 20:
                    return "KPH_95";
                case 21:
                    return "KPH_100";
                case 22:
                    return "KPH_105";
                case 23:
                    return "KPH_110";
                case 24:
                    return "KPH_115";
                case 25:
                    return "KPH_120";
                case 26:
                    return "KPH_130";
                case 27:
                    return "KPH_140";
                case 28:
                    return "KPH_150";
                case 29:
                    return "KPH_160";
                case 30:
                    return "UNLIMITED";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegSpeedLimitType {
        public static final int BY_DAY = 3;
        public static final int BY_NIGHT = 2;
        public static final int DEFAULT = 0;
        public static final int ON_TRAFFIC_SIGN = 1;
        public static final int RAIN = 5;
        public static final int SNOW = 6;
        public static final int TIME_OF_DAY = 4;
        public static final int UNKNOWN = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "ON_TRAFFIC_SIGN";
                case 2:
                    return "BY_NIGHT";
                case 3:
                    return "BY_DAY";
                case 4:
                    return "TIME_OF_DAY";
                case 5:
                    return "RAIN";
                case 6:
                    return "SNOW";
                case 7:
                    return "UNKNOWN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegTunnel {
        public static final int INVALID = 3;
        public static final int NOT_TUNNEL = 0;
        public static final int TUNNEL = 1;
        public static final int UNKNOWN = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_TUNNEL";
                case 1:
                    return "TUNNEL";
                case 2:
                    return "UNKNOWN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SegUpdate {
        public static final int FALSE = 0;
        public static final int TRUE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FALSE";
                case 1:
                    return "TRUE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.segMessageType & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.segOffset >>> 8) & 31)));
        bArr[1] = (byte) (((this.segOffset >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.segCyclicCounter & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.segPathIndex & 63) << 0)));
        bArr[3] = (byte) ((this.segTunnel & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.segBridge & 3) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.segBuiltUpArea & 3) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.segRetransemission & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.segUpdate & 1) << 0)));
        bArr[4] = (byte) ((this.segRelativeProbability & 31) << 3);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.segFunctionRoadClass & 7) << 0)));
        bArr[5] = (byte) ((this.segCalculatedRoute & 3) << 6);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.segComplexIntersection & 3) << 4)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.segFormOfWay & 15) << 0)));
        bArr[6] = (byte) ((this.segSpeedLimit & 31) << 3);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.segSpeedLimitType & 7) << 0)));
        bArr[7] = (byte) ((this.segDevidedRoad & 3) << 5);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.segOppositeLanes & 3) << 3)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.segDirectionLanes & 7) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_STD_SEG_E.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.segMessageType = 7;
        this.segOffset = 8191;
        this.segCyclicCounter = 0;
        this.segPathIndex = 0;
        this.segTunnel = 3;
        this.segBridge = 3;
        this.segBuiltUpArea = 3;
        this.segRetransemission = 0;
        this.segUpdate = 0;
        this.segRelativeProbability = 31;
        this.segFunctionRoadClass = 7;
        this.segCalculatedRoute = 3;
        this.segComplexIntersection = 3;
        this.segFormOfWay = 15;
        this.segSpeedLimit = 31;
        this.segSpeedLimitType = 0;
        this.segDevidedRoad = 3;
        this.segOppositeLanes = 3;
        this.segDirectionLanes = 7;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviStdSegE", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.segMessageType = (bArr[0] >>> 5) & 7;
        this.segOffset = (((bArr[0] >>> 0) & 31) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.segCyclicCounter = (bArr[2] >>> 6) & 3;
        this.segPathIndex = (bArr[2] >>> 0) & 63;
        this.segTunnel = (bArr[3] >>> 6) & 3;
        this.segBridge = (bArr[3] >>> 4) & 3;
        this.segBuiltUpArea = (bArr[3] >>> 2) & 3;
        this.segRetransemission = (bArr[3] >>> 1) & 1;
        this.segUpdate = (bArr[3] >>> 0) & 1;
        this.segRelativeProbability = (bArr[4] >>> 3) & 31;
        this.segFunctionRoadClass = (bArr[4] >>> 0) & 7;
        this.segCalculatedRoute = (bArr[5] >>> 6) & 3;
        this.segComplexIntersection = (bArr[5] >>> 4) & 3;
        this.segFormOfWay = (bArr[5] >>> 0) & 15;
        this.segSpeedLimit = (bArr[6] >>> 3) & 31;
        this.segSpeedLimitType = (bArr[6] >>> 0) & 7;
        this.segDevidedRoad = (bArr[7] >>> 5) & 3;
        this.segOppositeLanes = (bArr[7] >>> 3) & 3;
        this.segDirectionLanes = (bArr[7] >>> 0) & 7;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.segMessageType = parcel.readInt();
        this.segOffset = parcel.readInt();
        this.segCyclicCounter = parcel.readInt();
        this.segPathIndex = parcel.readInt();
        this.segTunnel = parcel.readInt();
        this.segBridge = parcel.readInt();
        this.segBuiltUpArea = parcel.readInt();
        this.segRetransemission = parcel.readInt();
        this.segUpdate = parcel.readInt();
        this.segRelativeProbability = parcel.readInt();
        this.segFunctionRoadClass = parcel.readInt();
        this.segCalculatedRoute = parcel.readInt();
        this.segComplexIntersection = parcel.readInt();
        this.segFormOfWay = parcel.readInt();
        this.segSpeedLimit = parcel.readInt();
        this.segSpeedLimitType = parcel.readInt();
        this.segDevidedRoad = parcel.readInt();
        this.segOppositeLanes = parcel.readInt();
        this.segDirectionLanes = parcel.readInt();
    }

    public HuNaviStdSegE setSegBridge(int i) {
        this.segBridge = i;
        return this;
    }

    public HuNaviStdSegE setSegBuiltUpArea(int i) {
        this.segBuiltUpArea = i;
        return this;
    }

    public HuNaviStdSegE setSegCalculatedRoute(int i) {
        this.segCalculatedRoute = i;
        return this;
    }

    public HuNaviStdSegE setSegComplexIntersection(int i) {
        this.segComplexIntersection = i;
        return this;
    }

    public HuNaviStdSegE setSegCyclicCounter(int i) {
        this.segCyclicCounter = i;
        return this;
    }

    public HuNaviStdSegE setSegDevidedRoad(int i) {
        this.segDevidedRoad = i;
        return this;
    }

    public HuNaviStdSegE setSegDirectionLanes(int i) {
        this.segDirectionLanes = i;
        return this;
    }

    public HuNaviStdSegE setSegFormOfWay(int i) {
        this.segFormOfWay = i;
        return this;
    }

    public HuNaviStdSegE setSegFunctionRoadClass(int i) {
        this.segFunctionRoadClass = i;
        return this;
    }

    public HuNaviStdSegE setSegMessageType(int i) {
        this.segMessageType = i;
        return this;
    }

    public HuNaviStdSegE setSegOffset(int i) {
        this.segOffset = i;
        return this;
    }

    public HuNaviStdSegE setSegOppositeLanes(int i) {
        this.segOppositeLanes = i;
        return this;
    }

    public HuNaviStdSegE setSegPathIndex(int i) {
        this.segPathIndex = i;
        return this;
    }

    public HuNaviStdSegE setSegRelativeProbability(int i) {
        this.segRelativeProbability = i;
        return this;
    }

    public HuNaviStdSegE setSegRetransemission(int i) {
        this.segRetransemission = i;
        return this;
    }

    public HuNaviStdSegE setSegSpeedLimit(int i) {
        this.segSpeedLimit = i;
        return this;
    }

    public HuNaviStdSegE setSegSpeedLimitType(int i) {
        this.segSpeedLimitType = i;
        return this;
    }

    public HuNaviStdSegE setSegTunnel(int i) {
        this.segTunnel = i;
        return this;
    }

    public HuNaviStdSegE setSegUpdate(int i) {
        this.segUpdate = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviStdSegE(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_STD_SEG_E.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("segMessageType=");
        stringBuffer.append("0x" + Integer.toHexString(this.segMessageType));
        stringBuffer.append("(" + SegMessageType.valueToString(this.segMessageType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.segOffset));
        stringBuffer.append("(" + SegOffset.valueToString(this.segOffset) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segCyclicCounter=");
        stringBuffer.append("0x" + Integer.toHexString(this.segCyclicCounter));
        stringBuffer.append(", ");
        stringBuffer.append("segPathIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.segPathIndex));
        stringBuffer.append(", ");
        stringBuffer.append("segTunnel=");
        stringBuffer.append("0x" + Integer.toHexString(this.segTunnel));
        stringBuffer.append("(" + SegTunnel.valueToString(this.segTunnel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segBridge=");
        stringBuffer.append("0x" + Integer.toHexString(this.segBridge));
        stringBuffer.append("(" + SegBridge.valueToString(this.segBridge) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segBuiltUpArea=");
        stringBuffer.append("0x" + Integer.toHexString(this.segBuiltUpArea));
        stringBuffer.append("(" + SegBuiltUpArea.valueToString(this.segBuiltUpArea) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segRetransemission=");
        stringBuffer.append("0x" + Integer.toHexString(this.segRetransemission));
        stringBuffer.append("(" + SegRetransemission.valueToString(this.segRetransemission) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segUpdate=");
        stringBuffer.append("0x" + Integer.toHexString(this.segUpdate));
        stringBuffer.append("(" + SegUpdate.valueToString(this.segUpdate) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segRelativeProbability=");
        stringBuffer.append("0x" + Integer.toHexString(this.segRelativeProbability));
        stringBuffer.append("(" + SegRelativeProbability.valueToString(this.segRelativeProbability) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segFunctionRoadClass=");
        stringBuffer.append("0x" + Integer.toHexString(this.segFunctionRoadClass));
        stringBuffer.append("(" + SegFunctionRoadClass.valueToString(this.segFunctionRoadClass) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segCalculatedRoute=");
        stringBuffer.append("0x" + Integer.toHexString(this.segCalculatedRoute));
        stringBuffer.append("(" + SegCalculatedRoute.valueToString(this.segCalculatedRoute) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segComplexIntersection=");
        stringBuffer.append("0x" + Integer.toHexString(this.segComplexIntersection));
        stringBuffer.append("(" + SegComplexIntersection.valueToString(this.segComplexIntersection) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segFormOfWay=");
        stringBuffer.append("0x" + Integer.toHexString(this.segFormOfWay));
        stringBuffer.append("(" + SegFormOfWay.valueToString(this.segFormOfWay) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segSpeedLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.segSpeedLimit));
        stringBuffer.append("(" + SegSpeedLimit.valueToString(this.segSpeedLimit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segSpeedLimitType=");
        stringBuffer.append("0x" + Integer.toHexString(this.segSpeedLimitType));
        stringBuffer.append("(" + SegSpeedLimitType.valueToString(this.segSpeedLimitType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segDevidedRoad=");
        stringBuffer.append("0x" + Integer.toHexString(this.segDevidedRoad));
        stringBuffer.append("(" + SegDevidedRoad.valueToString(this.segDevidedRoad) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segOppositeLanes=");
        stringBuffer.append("0x" + Integer.toHexString(this.segOppositeLanes));
        stringBuffer.append("(" + SegOppositeLanes.valueToString(this.segOppositeLanes) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("segDirectionLanes=");
        stringBuffer.append("0x" + Integer.toHexString(this.segDirectionLanes));
        stringBuffer.append("(" + SegDirectionLanes.valueToString(this.segDirectionLanes) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviStdSegE huNaviStdSegE = (HuNaviStdSegE) iVIMessage;
            if (huNaviStdSegE.segMessageType >= 0) {
                this.segMessageType = huNaviStdSegE.segMessageType;
            }
            if (huNaviStdSegE.segOffset >= 0) {
                this.segOffset = huNaviStdSegE.segOffset;
            }
            if (huNaviStdSegE.segCyclicCounter >= 0) {
                this.segCyclicCounter = huNaviStdSegE.segCyclicCounter;
            }
            if (huNaviStdSegE.segPathIndex >= 0) {
                this.segPathIndex = huNaviStdSegE.segPathIndex;
            }
            if (huNaviStdSegE.segTunnel >= 0) {
                this.segTunnel = huNaviStdSegE.segTunnel;
            }
            if (huNaviStdSegE.segBridge >= 0) {
                this.segBridge = huNaviStdSegE.segBridge;
            }
            if (huNaviStdSegE.segBuiltUpArea >= 0) {
                this.segBuiltUpArea = huNaviStdSegE.segBuiltUpArea;
            }
            if (huNaviStdSegE.segRetransemission >= 0) {
                this.segRetransemission = huNaviStdSegE.segRetransemission;
            }
            if (huNaviStdSegE.segUpdate >= 0) {
                this.segUpdate = huNaviStdSegE.segUpdate;
            }
            if (huNaviStdSegE.segRelativeProbability >= 0) {
                this.segRelativeProbability = huNaviStdSegE.segRelativeProbability;
            }
            if (huNaviStdSegE.segFunctionRoadClass >= 0) {
                this.segFunctionRoadClass = huNaviStdSegE.segFunctionRoadClass;
            }
            if (huNaviStdSegE.segCalculatedRoute >= 0) {
                this.segCalculatedRoute = huNaviStdSegE.segCalculatedRoute;
            }
            if (huNaviStdSegE.segComplexIntersection >= 0) {
                this.segComplexIntersection = huNaviStdSegE.segComplexIntersection;
            }
            if (huNaviStdSegE.segFormOfWay >= 0) {
                this.segFormOfWay = huNaviStdSegE.segFormOfWay;
            }
            if (huNaviStdSegE.segSpeedLimit >= 0) {
                this.segSpeedLimit = huNaviStdSegE.segSpeedLimit;
            }
            if (huNaviStdSegE.segSpeedLimitType >= 0) {
                this.segSpeedLimitType = huNaviStdSegE.segSpeedLimitType;
            }
            if (huNaviStdSegE.segDevidedRoad >= 0) {
                this.segDevidedRoad = huNaviStdSegE.segDevidedRoad;
            }
            if (huNaviStdSegE.segOppositeLanes >= 0) {
                this.segOppositeLanes = huNaviStdSegE.segOppositeLanes;
            }
            if (huNaviStdSegE.segDirectionLanes >= 0) {
                this.segDirectionLanes = huNaviStdSegE.segDirectionLanes;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.segMessageType);
        parcel.writeInt(this.segOffset);
        parcel.writeInt(this.segCyclicCounter);
        parcel.writeInt(this.segPathIndex);
        parcel.writeInt(this.segTunnel);
        parcel.writeInt(this.segBridge);
        parcel.writeInt(this.segBuiltUpArea);
        parcel.writeInt(this.segRetransemission);
        parcel.writeInt(this.segUpdate);
        parcel.writeInt(this.segRelativeProbability);
        parcel.writeInt(this.segFunctionRoadClass);
        parcel.writeInt(this.segCalculatedRoute);
        parcel.writeInt(this.segComplexIntersection);
        parcel.writeInt(this.segFormOfWay);
        parcel.writeInt(this.segSpeedLimit);
        parcel.writeInt(this.segSpeedLimitType);
        parcel.writeInt(this.segDevidedRoad);
        parcel.writeInt(this.segOppositeLanes);
        parcel.writeInt(this.segDirectionLanes);
    }
}
