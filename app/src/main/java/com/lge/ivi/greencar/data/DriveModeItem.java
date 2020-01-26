package com.lge.ivi.greencar.data;

import android.content.Context;
import android.util.Log;

public class DriveModeItem {
    public int ecoBrake;
    public int ecoClimateLmt;
    public int ecoPotential;
    public int maxSpeed;
    public int normalBrake;
    public int normalClimateLmt;
    public int normalPotential;
    public int sportBrake;
    public int sportClimateLmt;
    public int sportPotential;

    public DriveModeItem() {
    }

    public DriveModeItem(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.normalClimateLmt = i;
        this.sportClimateLmt = i2;
        this.ecoClimateLmt = i3;
        this.normalBrake = i4;
        this.sportBrake = i5;
        this.ecoBrake = i6;
        this.maxSpeed = i7;
    }

    public DriveModeItem(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.normalPotential = i;
        this.sportPotential = i2;
        this.ecoPotential = i3;
        this.normalClimateLmt = i4;
        this.sportClimateLmt = i5;
        this.ecoClimateLmt = i6;
        this.normalBrake = i7;
        this.sportBrake = i8;
        this.ecoBrake = i9;
        this.maxSpeed = i10;
    }

    public int getBrakeEnergy(int i) {
        switch (i) {
            case 0:
                return this.ecoBrake;
            case 1:
                return this.normalBrake;
            case 2:
                return this.sportBrake;
            default:
                return 3;
        }
    }

    public int getClimateCtrlOnOff(int i) {
        switch (i) {
            case 0:
                return this.ecoClimateLmt;
            case 1:
                return this.normalClimateLmt;
            case 2:
                return this.sportClimateLmt;
            default:
                return 3;
        }
    }

    public int getEcoBrake() {
        return this.ecoBrake;
    }

    public int getEcoClimateLmt() {
        return this.ecoClimateLmt;
    }

    public int getEcoPotential() {
        return this.ecoPotential;
    }

    public int getMaxSpeed() {
        return this.maxSpeed;
    }

    public int getNormalBrake() {
        return this.normalBrake;
    }

    public int getNormalClimateLmt() {
        return this.normalClimateLmt;
    }

    public int getNormalPotential() {
        return this.normalPotential;
    }

    public int getSportBrake() {
        return this.sportBrake;
    }

    public int getSportClimateLmt() {
        return this.sportClimateLmt;
    }

    public int getSportPotential() {
        return this.sportPotential;
    }

    public boolean isSameValue(Context context, DriveModeItem driveModeItem) {
        if (this.maxSpeed != driveModeItem.maxSpeed) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - maxSpeed is not equal\nTMU maxSpeed : " + this.maxSpeed + "\nHCU maxSpeed : " + driveModeItem.maxSpeed);
            return false;
        } else if (this.normalClimateLmt != driveModeItem.normalClimateLmt) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - normalClimateLmt is not equal\nTMU normalClimateLmt : " + this.normalClimateLmt + "\nHCU normalClimateLmt : " + driveModeItem.normalClimateLmt);
            return false;
        } else if (this.sportClimateLmt != driveModeItem.sportClimateLmt) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - sportClimateLmt is not equal\nTMU sportClimateLmt : " + this.sportClimateLmt + "\nHCU sportClimateLmt : " + driveModeItem.sportClimateLmt);
            return false;
        } else if (this.ecoClimateLmt != driveModeItem.ecoClimateLmt) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - ecoClimateLmt is not equal\nTMU ecoClimateLmt : " + this.ecoClimateLmt + "\nHCU ecoClimateLmt : " + driveModeItem.ecoClimateLmt);
            return false;
        } else if (this.normalBrake != driveModeItem.normalBrake) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - normalBrake is not equal\nTMU normalBrake : " + this.normalBrake + "\nHCU normalBrake : " + driveModeItem.normalBrake);
            return false;
        } else if (this.sportBrake != driveModeItem.sportBrake) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - sportBrake is not equal\nTMU sportBrake : " + this.sportBrake + "\nHCU sportBrake : " + driveModeItem.sportBrake);
            return false;
        } else if (this.ecoBrake == driveModeItem.ecoBrake) {
            return true;
        } else {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DriveModeItem-isSameValue() - ecoBrake is not equal\nTMU ecoBrake : " + this.ecoBrake + "\nHCU ecoBrake : " + driveModeItem.ecoBrake);
            return false;
        }
    }

    public void setBrakeEnergy(int i, int i2) {
        switch (i) {
            case 0:
                this.ecoBrake = i2;
                return;
            case 1:
                this.normalBrake = i2;
                return;
            case 2:
                this.sportBrake = i2;
                return;
            default:
                return;
        }
    }

    public void setClimateCtrlOnOff(int i, int i2) {
        switch (i) {
            case 0:
                this.ecoClimateLmt = i2;
                return;
            case 1:
                this.normalClimateLmt = i2;
                return;
            case 2:
                this.sportClimateLmt = i2;
                return;
            default:
                return;
        }
    }

    public void setEcoBrake(int i) {
        this.ecoBrake = i;
    }

    public void setEcoClimateLmt(int i) {
        this.ecoClimateLmt = i;
    }

    public void setEcoPotential(int i) {
        this.ecoPotential = i;
    }

    public void setMaxSpeed(int i) {
        this.maxSpeed = i;
    }

    public void setNormalBrake(int i) {
        this.normalBrake = i;
    }

    public void setNormalClimateLmt(int i) {
        this.normalClimateLmt = i;
    }

    public void setNormalPotential(int i) {
        this.normalPotential = i;
    }

    public void setSportBrake(int i) {
        this.sportBrake = i;
    }

    public void setSportClimateLmt(int i) {
        this.sportClimateLmt = i;
    }

    public void setSportPotentail(int i) {
        this.sportPotential = i;
    }
}
