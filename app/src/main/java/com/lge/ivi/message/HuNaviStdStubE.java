package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviStdStubE extends IVIMessage {
    public int stubCalculatedRoute = -1;
    public int stubComplexIntersection = -1;
    public int stubCyclicCounter = -1;
    public int stubDirectionLanes = -1;
    public int stubFormOfWay = -1;
    public int stubFunctionRoadClass = -1;
    public int stubLastAtOffset = -1;
    public int stubMessageType = -1;
    public int stubOffset = -1;
    public int stubOppositeLanes = -1;
    public int stubPathIndex = -1;
    public int stubRelativeProbability = -1;
    public int stubRetransemission = -1;
    public int stubRightOfWay = -1;
    public int stubSubPathIndex = -1;
    public int stubTurnAngle = -1;
    public int stubUpdate = -1;

    public static final class StubCalculatedRoute {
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

    public static final class StubComplexIntersection {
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

    public static final class StubDirectionLanes {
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

    public static final class StubFormOfWay {
        public static final int FRONTAGE_ROAD = 13;

        /* renamed from: IC */
        public static final int f661IC = 5;
        public static final int INTERSECTION_INTERNAL = 14;
        public static final int INVALID = 15;

        /* renamed from: JC */
        public static final int f662JC = 3;
        public static final int MAIN_PATH_DISJUNCTION = 2;
        public static final int MAIN_PATH_NONDISJUNCTION = 1;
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
                    return "MAIN_PATH_NONDISJUNCTION";
                case 2:
                    return "MAIN_PATH_DISJUNCTION";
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

    public static final class StubFunctionRoadClass {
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

    public static final class StubLastAtOffset {
        public static final int LAST_ONE = 1;
        public static final int MORE_STUB_MESSAGE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MORE_STUB_MESSAGE";
                case 1:
                    return "LAST_ONE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class StubMessageType {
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

    public static final class StubOffset {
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

    public static final class StubOppositeLanes {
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

    public static final class StubRelativeProbability {
        public static final int INVALID = 31;
        public static final int NOT_ALLOWED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_ALLOWED";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class StubRetransemission {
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

    public static final class StubRightOfWay {
        public static final int INVALID = 3;
        public static final int PARENT_PATH = 0;
        public static final int SUB_PATH = 1;
        public static final int UNKNOWN = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "PARENT_PATH";
                case 1:
                    return "SUB_PATH";
                case 2:
                    return "UNKNOWN";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class StubTurnAngle {
        public static final int DEGREES_LEFT_178_583 = 128;
        public static final int DEGREES_LEFT_1_417 = 253;
        public static final int DEGREES_RIGHT_178_583 = 126;
        public static final int DEGREES_RIGHT_1_417 = 1;
        public static final int INVALID = 255;
        public static final int IN_PATH_DIRECTION = 0;
        public static final int OPPOSITE_DIRECTION = 127;
        public static final int UNKNOWN = 254;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "IN_PATH_DIRECTION";
                case 1:
                    return "DEGREES_RIGHT_1_417";
                case 126:
                    return "DEGREES_RIGHT_178_583";
                case 127:
                    return "OPPOSITE_DIRECTION";
                case 128:
                    return "DEGREES_LEFT_178_583";
                case 253:
                    return "DEGREES_LEFT_1_417";
                case 254:
                    return "UNKNOWN";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class StubUpdate {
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
        bArr[0] = (byte) ((this.stubMessageType & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.stubOffset >>> 8) & 31)));
        bArr[1] = (byte) (((this.stubOffset >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.stubCyclicCounter & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.stubPathIndex & 63) << 0)));
        bArr[3] = (byte) ((this.stubSubPathIndex & 63) << 2);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.stubRetransemission & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.stubUpdate & 1) << 0)));
        bArr[4] = (byte) ((this.stubRelativeProbability & 31) << 3);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.stubFunctionRoadClass & 7) << 0)));
        bArr[5] = (byte) ((this.stubCalculatedRoute & 3) << 6);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.stubComplexIntersection & 3) << 4)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.stubFormOfWay & 15) << 0)));
        bArr[6] = (byte) (this.stubTurnAngle & 255);
        bArr[7] = (byte) ((this.stubLastAtOffset & 1) << 7);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.stubRightOfWay & 3) << 5)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.stubOppositeLanes & 3) << 3)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.stubDirectionLanes & 7) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_STD_STUB_E.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.stubMessageType = 7;
        this.stubOffset = 8191;
        this.stubCyclicCounter = 0;
        this.stubPathIndex = 0;
        this.stubSubPathIndex = 0;
        this.stubRetransemission = 0;
        this.stubUpdate = 0;
        this.stubRelativeProbability = 31;
        this.stubFunctionRoadClass = 7;
        this.stubCalculatedRoute = 3;
        this.stubComplexIntersection = 3;
        this.stubFormOfWay = 15;
        this.stubTurnAngle = 255;
        this.stubLastAtOffset = 0;
        this.stubRightOfWay = 3;
        this.stubOppositeLanes = 3;
        this.stubDirectionLanes = 7;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviStdStubE", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.stubMessageType = (bArr[0] >>> 5) & 7;
        this.stubOffset = (((bArr[0] >>> 0) & 31) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.stubCyclicCounter = (bArr[2] >>> 6) & 3;
        this.stubPathIndex = (bArr[2] >>> 0) & 63;
        this.stubSubPathIndex = (bArr[3] >>> 2) & 63;
        this.stubRetransemission = (bArr[3] >>> 1) & 1;
        this.stubUpdate = (bArr[3] >>> 0) & 1;
        this.stubRelativeProbability = (bArr[4] >>> 3) & 31;
        this.stubFunctionRoadClass = (bArr[4] >>> 0) & 7;
        this.stubCalculatedRoute = (bArr[5] >>> 6) & 3;
        this.stubComplexIntersection = (bArr[5] >>> 4) & 3;
        this.stubFormOfWay = (bArr[5] >>> 0) & 15;
        this.stubTurnAngle = (bArr[6] >>> 0) & 255;
        this.stubLastAtOffset = (bArr[7] >>> 7) & 1;
        this.stubRightOfWay = (bArr[7] >>> 5) & 3;
        this.stubOppositeLanes = (bArr[7] >>> 3) & 3;
        this.stubDirectionLanes = (bArr[7] >>> 0) & 7;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.stubMessageType = parcel.readInt();
        this.stubOffset = parcel.readInt();
        this.stubCyclicCounter = parcel.readInt();
        this.stubPathIndex = parcel.readInt();
        this.stubSubPathIndex = parcel.readInt();
        this.stubRetransemission = parcel.readInt();
        this.stubUpdate = parcel.readInt();
        this.stubRelativeProbability = parcel.readInt();
        this.stubFunctionRoadClass = parcel.readInt();
        this.stubCalculatedRoute = parcel.readInt();
        this.stubComplexIntersection = parcel.readInt();
        this.stubFormOfWay = parcel.readInt();
        this.stubTurnAngle = parcel.readInt();
        this.stubLastAtOffset = parcel.readInt();
        this.stubRightOfWay = parcel.readInt();
        this.stubOppositeLanes = parcel.readInt();
        this.stubDirectionLanes = parcel.readInt();
    }

    public HuNaviStdStubE setStubCalculatedRoute(int i) {
        this.stubCalculatedRoute = i;
        return this;
    }

    public HuNaviStdStubE setStubComplexIntersection(int i) {
        this.stubComplexIntersection = i;
        return this;
    }

    public HuNaviStdStubE setStubCyclicCounter(int i) {
        this.stubCyclicCounter = i;
        return this;
    }

    public HuNaviStdStubE setStubDirectionLanes(int i) {
        this.stubDirectionLanes = i;
        return this;
    }

    public HuNaviStdStubE setStubFormOfWay(int i) {
        this.stubFormOfWay = i;
        return this;
    }

    public HuNaviStdStubE setStubFunctionRoadClass(int i) {
        this.stubFunctionRoadClass = i;
        return this;
    }

    public HuNaviStdStubE setStubLastAtOffset(int i) {
        this.stubLastAtOffset = i;
        return this;
    }

    public HuNaviStdStubE setStubMessageType(int i) {
        this.stubMessageType = i;
        return this;
    }

    public HuNaviStdStubE setStubOffset(int i) {
        this.stubOffset = i;
        return this;
    }

    public HuNaviStdStubE setStubOppositeLanes(int i) {
        this.stubOppositeLanes = i;
        return this;
    }

    public HuNaviStdStubE setStubPathIndex(int i) {
        this.stubPathIndex = i;
        return this;
    }

    public HuNaviStdStubE setStubRelativeProbability(int i) {
        this.stubRelativeProbability = i;
        return this;
    }

    public HuNaviStdStubE setStubRetransemission(int i) {
        this.stubRetransemission = i;
        return this;
    }

    public HuNaviStdStubE setStubRightOfWay(int i) {
        this.stubRightOfWay = i;
        return this;
    }

    public HuNaviStdStubE setStubSubPathIndex(int i) {
        this.stubSubPathIndex = i;
        return this;
    }

    public HuNaviStdStubE setStubTurnAngle(int i) {
        this.stubTurnAngle = i;
        return this;
    }

    public HuNaviStdStubE setStubUpdate(int i) {
        this.stubUpdate = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviStdStubE(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_STD_STUB_E.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("stubMessageType=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubMessageType));
        stringBuffer.append("(" + StubMessageType.valueToString(this.stubMessageType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubOffset));
        stringBuffer.append("(" + StubOffset.valueToString(this.stubOffset) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubCyclicCounter=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubCyclicCounter));
        stringBuffer.append(", ");
        stringBuffer.append("stubPathIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubPathIndex));
        stringBuffer.append(", ");
        stringBuffer.append("stubSubPathIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubSubPathIndex));
        stringBuffer.append(", ");
        stringBuffer.append("stubRetransemission=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubRetransemission));
        stringBuffer.append("(" + StubRetransemission.valueToString(this.stubRetransemission) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubUpdate=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubUpdate));
        stringBuffer.append("(" + StubUpdate.valueToString(this.stubUpdate) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubRelativeProbability=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubRelativeProbability));
        stringBuffer.append("(" + StubRelativeProbability.valueToString(this.stubRelativeProbability) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubFunctionRoadClass=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubFunctionRoadClass));
        stringBuffer.append("(" + StubFunctionRoadClass.valueToString(this.stubFunctionRoadClass) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubCalculatedRoute=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubCalculatedRoute));
        stringBuffer.append("(" + StubCalculatedRoute.valueToString(this.stubCalculatedRoute) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubComplexIntersection=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubComplexIntersection));
        stringBuffer.append("(" + StubComplexIntersection.valueToString(this.stubComplexIntersection) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubFormOfWay=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubFormOfWay));
        stringBuffer.append("(" + StubFormOfWay.valueToString(this.stubFormOfWay) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubTurnAngle=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubTurnAngle));
        stringBuffer.append("(" + StubTurnAngle.valueToString(this.stubTurnAngle) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubLastAtOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubLastAtOffset));
        stringBuffer.append("(" + StubLastAtOffset.valueToString(this.stubLastAtOffset) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubRightOfWay=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubRightOfWay));
        stringBuffer.append("(" + StubRightOfWay.valueToString(this.stubRightOfWay) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubOppositeLanes=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubOppositeLanes));
        stringBuffer.append("(" + StubOppositeLanes.valueToString(this.stubOppositeLanes) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("stubDirectionLanes=");
        stringBuffer.append("0x" + Integer.toHexString(this.stubDirectionLanes));
        stringBuffer.append("(" + StubDirectionLanes.valueToString(this.stubDirectionLanes) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviStdStubE huNaviStdStubE = (HuNaviStdStubE) iVIMessage;
            if (huNaviStdStubE.stubMessageType >= 0) {
                this.stubMessageType = huNaviStdStubE.stubMessageType;
            }
            if (huNaviStdStubE.stubOffset >= 0) {
                this.stubOffset = huNaviStdStubE.stubOffset;
            }
            if (huNaviStdStubE.stubCyclicCounter >= 0) {
                this.stubCyclicCounter = huNaviStdStubE.stubCyclicCounter;
            }
            if (huNaviStdStubE.stubPathIndex >= 0) {
                this.stubPathIndex = huNaviStdStubE.stubPathIndex;
            }
            if (huNaviStdStubE.stubSubPathIndex >= 0) {
                this.stubSubPathIndex = huNaviStdStubE.stubSubPathIndex;
            }
            if (huNaviStdStubE.stubRetransemission >= 0) {
                this.stubRetransemission = huNaviStdStubE.stubRetransemission;
            }
            if (huNaviStdStubE.stubUpdate >= 0) {
                this.stubUpdate = huNaviStdStubE.stubUpdate;
            }
            if (huNaviStdStubE.stubRelativeProbability >= 0) {
                this.stubRelativeProbability = huNaviStdStubE.stubRelativeProbability;
            }
            if (huNaviStdStubE.stubFunctionRoadClass >= 0) {
                this.stubFunctionRoadClass = huNaviStdStubE.stubFunctionRoadClass;
            }
            if (huNaviStdStubE.stubCalculatedRoute >= 0) {
                this.stubCalculatedRoute = huNaviStdStubE.stubCalculatedRoute;
            }
            if (huNaviStdStubE.stubComplexIntersection >= 0) {
                this.stubComplexIntersection = huNaviStdStubE.stubComplexIntersection;
            }
            if (huNaviStdStubE.stubFormOfWay >= 0) {
                this.stubFormOfWay = huNaviStdStubE.stubFormOfWay;
            }
            if (huNaviStdStubE.stubTurnAngle >= 0) {
                this.stubTurnAngle = huNaviStdStubE.stubTurnAngle;
            }
            if (huNaviStdStubE.stubLastAtOffset >= 0) {
                this.stubLastAtOffset = huNaviStdStubE.stubLastAtOffset;
            }
            if (huNaviStdStubE.stubRightOfWay >= 0) {
                this.stubRightOfWay = huNaviStdStubE.stubRightOfWay;
            }
            if (huNaviStdStubE.stubOppositeLanes >= 0) {
                this.stubOppositeLanes = huNaviStdStubE.stubOppositeLanes;
            }
            if (huNaviStdStubE.stubDirectionLanes >= 0) {
                this.stubDirectionLanes = huNaviStdStubE.stubDirectionLanes;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.stubMessageType);
        parcel.writeInt(this.stubOffset);
        parcel.writeInt(this.stubCyclicCounter);
        parcel.writeInt(this.stubPathIndex);
        parcel.writeInt(this.stubSubPathIndex);
        parcel.writeInt(this.stubRetransemission);
        parcel.writeInt(this.stubUpdate);
        parcel.writeInt(this.stubRelativeProbability);
        parcel.writeInt(this.stubFunctionRoadClass);
        parcel.writeInt(this.stubCalculatedRoute);
        parcel.writeInt(this.stubComplexIntersection);
        parcel.writeInt(this.stubFormOfWay);
        parcel.writeInt(this.stubTurnAngle);
        parcel.writeInt(this.stubLastAtOffset);
        parcel.writeInt(this.stubRightOfWay);
        parcel.writeInt(this.stubOppositeLanes);
        parcel.writeInt(this.stubDirectionLanes);
    }
}
