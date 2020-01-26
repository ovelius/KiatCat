package com.lge.ivi.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.lge.ivi.upgrade.IviUpgrade;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CarOption implements Parcelable {
    public static final Creator<CarOption> CREATOR = new Creator<CarOption>() {
        public CarOption[] newArray(int size) {
            return new CarOption[size];
        }

        public CarOption createFromParcel(Parcel in) {
            return new CarOption(in);
        }
    };
    public String AMP;
    public String AUX;
    public String BodyType;
    public String Broadcast;
    public String CameraTune;
    public String CarModel;
    public String Country;
    public String CustomKey;
    public String DATC;
    public String ENV;
    public String LCD;
    public String MYEAR;
    public String Modem;
    public String OptionNumber;
    public String PGType;
    public String PTT;
    public String Platform;
    public String ProjectCode;
    public String SWFeatures;
    public String UxVersion;

    /* renamed from: VR */
    public String f11VR;
    public String Vendor;
    private List<String> columnNames = new ArrayList(Arrays.asList(new String[]{"Car Type", "Option Number", "Buyer", "Project Code", "Body Type", "Greencar Type", "Broadcast", "AMP Type", "eCALL", "LCD Size", "VR", "Modem", "DATC", "Parking GuideLine Owner", "Country", "S/W Features", "PTT", "Custom Key", "Platform", "UX Version", "SOP Release Year", "AUX Supported"}));
    public String eCALL;
    private String[] swftrNames = {"VR", "My Music", "USB Video", "Voice Memo", "VCRM", IviUpgrade.STR_BLANK, IviUpgrade.STR_BLANK, IviUpgrade.STR_BLANK, "AA", "CP", "ML", "CarLife", IviUpgrade.STR_BLANK, IviUpgrade.STR_BLANK, IviUpgrade.STR_BLANK, IviUpgrade.STR_BLANK, "LCD Rheostat", "BTSMS", "BTSMS_TTS", "BEEP Volume"};

    private CarOption() {
    }

    public CarOption(HashMap dbmap) {
        this.CarModel = (String) dbmap.get(Integer.valueOf(100));
        this.OptionNumber = (String) dbmap.get(Integer.valueOf(101));
        this.Vendor = (String) dbmap.get(Integer.valueOf(102));
        this.ProjectCode = (String) dbmap.get(Integer.valueOf(103));
        this.BodyType = (String) dbmap.get(Integer.valueOf(104));
        this.ENV = (String) dbmap.get(Integer.valueOf(105));
        this.Broadcast = (String) dbmap.get(Integer.valueOf(106));
        this.AMP = (String) dbmap.get(Integer.valueOf(107));
        this.eCALL = (String) dbmap.get(Integer.valueOf(108));
        this.LCD = (String) dbmap.get(Integer.valueOf(109));
        this.f11VR = (String) dbmap.get(Integer.valueOf(110));
        this.Modem = (String) dbmap.get(Integer.valueOf(111));
        this.DATC = (String) dbmap.get(Integer.valueOf(112));
        this.PGType = (String) dbmap.get(Integer.valueOf(113));
        this.Country = (String) dbmap.get(Integer.valueOf(114));
        this.SWFeatures = (String) dbmap.get(Integer.valueOf(115));
        this.PTT = (String) dbmap.get(Integer.valueOf(116));
        this.CustomKey = (String) dbmap.get(Integer.valueOf(117));
        this.Platform = (String) dbmap.get(Integer.valueOf(118));
        this.UxVersion = (String) dbmap.get(Integer.valueOf(119));
        this.MYEAR = (String) dbmap.get(Integer.valueOf(120));
        this.CameraTune = (String) dbmap.get(Integer.valueOf(121));
        this.AUX = (String) dbmap.get(Integer.valueOf(122));
    }

    public List<String> getColumnNames() {
        return this.columnNames;
    }

    public List<String> getColumnValues() {
        return new ArrayList(Arrays.asList(new String[]{this.CarModel, this.OptionNumber, this.Vendor, this.ProjectCode, this.BodyType, this.ENV, this.Broadcast, this.AMP, this.eCALL, this.LCD, this.f11VR, this.Modem, this.DATC, this.PGType, this.Country, this.SWFeatures, this.PTT, this.CustomKey, this.Platform, this.UxVersion, this.MYEAR, this.AUX}));
    }

    public String getSWFeaturesString() {
        StringBuilder sb = new StringBuilder(IviUpgrade.STR_BLANK);
        if (this.SWFeatures.equals(IviUpgrade.STR_BLANK)) {
            return IviUpgrade.STR_BLANK;
        }
        int featureFlags = Integer.parseInt(this.SWFeatures, 16);
        for (int j = 0; j < 20; j++) {
            if (((featureFlags >>> j) & 1) == 1) {
                sb.append(this.swftrNames[j]).append(". ");
            }
        }
        return sb.toString();
    }

    public String toString() {
        List<String> val = getColumnValues();
        StringBuilder sb = new StringBuilder();
        sb.append("[CarOption Full Info] ");
        for (int i = 0; i < val.size(); i++) {
            sb.append((String) this.columnNames.get(i)).append("=").append((String) val.get(i));
            if (i < val.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.CarModel);
        dest.writeString(this.OptionNumber);
        dest.writeString(this.Vendor);
        dest.writeString(this.ProjectCode);
        dest.writeString(this.BodyType);
        dest.writeString(this.ENV);
        dest.writeString(this.Broadcast);
        dest.writeString(this.AMP);
        dest.writeString(this.eCALL);
        dest.writeString(this.LCD);
        dest.writeString(this.f11VR);
        dest.writeString(this.Modem);
        dest.writeString(this.DATC);
        dest.writeString(this.PGType);
        dest.writeString(this.Country);
        dest.writeString(this.SWFeatures);
        dest.writeString(this.PTT);
        dest.writeString(this.CustomKey);
        dest.writeString(this.Platform);
        dest.writeString(this.UxVersion);
        dest.writeString(this.MYEAR);
        dest.writeString(this.CameraTune);
        dest.writeString(this.AUX);
    }

    public CarOption(Parcel in) {
        readToParcel(in);
    }

    public void readToParcel(Parcel in) {
        this.CarModel = in.readString();
        this.OptionNumber = in.readString();
        this.Vendor = in.readString();
        this.ProjectCode = in.readString();
        this.BodyType = in.readString();
        this.ENV = in.readString();
        this.Broadcast = in.readString();
        this.AMP = in.readString();
        this.eCALL = in.readString();
        this.LCD = in.readString();
        this.f11VR = in.readString();
        this.Modem = in.readString();
        this.DATC = in.readString();
        this.PGType = in.readString();
        this.Country = in.readString();
        this.SWFeatures = in.readString();
        this.PTT = in.readString();
        this.CustomKey = in.readString();
        this.Platform = in.readString();
        this.UxVersion = in.readString();
        this.MYEAR = in.readString();
        this.CameraTune = in.readString();
        this.AUX = in.readString();
    }
}
