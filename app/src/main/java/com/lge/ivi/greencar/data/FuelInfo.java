package com.lge.ivi.greencar.data;

public class FuelInfo {

    /* renamed from: ff */
    private float f3056ff;

    /* renamed from: yI */
    private float f3057yI;

    FuelInfo() {
    }

    public FuelInfo(float f, float f2) {
        this.f3056ff = f;
        this.f3057yI = f2;
    }

    public float getElectricMotorFuel() {
        return this.f3057yI;
    }

    public float getHybridFuel() {
        return this.f3056ff;
    }

    public void setElectricMotorFuel(float f) {
        this.f3057yI = f;
    }

    public void setHybridFuel(float f) {
        this.f3056ff = f;
    }
}
