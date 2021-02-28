package com.lge.ivi.tms;

import android.annotation.SuppressLint;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.tms.ITmsManager.Stub;
import com.lge.ivi.upgrade.IviUpgrade;

import java.lang.reflect.Method;

public class TelematicsManager {
    public static final String CATEGORY_MOF = "MOF";
    public static final String CATEGORY_PROVISION = "Provision";
    public static final String CATEGORY_SERVICE = "Service";
    public static final String KEY_ACN = "ACN";
    public static final String KEY_ADC = "ADC";
    public static final String KEY_CDS = "CDS";
    public static final String KEY_CSI = "CSI";
    public static final String KEY_CTC = "CTC";
    public static final String KEY_DAA = "DAA";
    public static final String KEY_DIM = "DIM";
    public static final String KEY_DRI = "DRI";
    public static final String KEY_DTC = "DTC";
    public static final String KEY_DTG = "DTG";
    public static final String KEY_DTP = "DTP";
    public static final String KEY_ECO = "ECO";
    public static final String KEY_EDG = "EDG";
    public static final String KEY_EVC = "EVC";
    public static final String KEY_ICP = "ICP";
    public static final String KEY_IOT = "IOT";
    public static final String KEY_LOS = "LOS";
    public static final String KEY_LSC = "LSC";
    public static final String KEY_MAN = "MAN";
    public static final String KEY_ODD = "ODD";
    public static final String KEY_PCS = "PCS";
    public static final String KEY_PNE = "PNE";
    public static final String KEY_POI = "POI";
    public static final String KEY_PROV_VIN_FROM_MICOM = "VinFromMicom";
    public static final String KEY_QFB = "QFB";
    public static final String KEY_RCS = "RCS";
    public static final String KEY_RDO = "RDO";
    public static final String KEY_RDS = "RDS";
    public static final String KEY_RFC = "RFC";
    public static final String KEY_RGR = "RGR";
    public static final String KEY_RHL = "RHL";
    public static final String KEY_RLO = "RLO";
    public static final String KEY_RNA = "RNA";
    public static final String KEY_RNH = "RNH";
    public static final String KEY_ROA = "ROA";
    public static final String KEY_RRT = "RRT";
    public static final String KEY_RUT = "RUT";
    public static final String KEY_RVS = "RVS";
    public static final String KEY_S2C = "S2C";
    public static final String KEY_SCM = "SCM";
    public static final String KEY_SCP = "SCP";
    public static final String KEY_SOS = "SOS";
    public static final String KEY_SVC = "SVC";
    public static final String KEY_SVD = "SVD";
    public static final String KEY_SVDDAY = "SVDDay";
    public static final String KEY_SVN = "SVN";
    public static final String KEY_SVR = "SVR";
    public static final String KEY_TIG = "TIG";
    public static final String KEY_TIS = "TIS";
    public static final String KEY_USER_ID = "USER.id";
    public static final String KEY_USER_PW = "USER.pw";
    public static final String KEY_VRS = "VRS";
    public static final String KEY_VSI = "VSI";
    public static final String KEY_WSH_HOST = "WSH.host";
    public static final String KEY_WSH_PORT = "WSH.port";
    public static final String KEY_WSH_SSL = "WSH.ssl";
    private static final String SERVICE_NAME = "com.lge.ivi.server.tms";
    private static final String TAG = "TelematicsManager";
    private static TelematicsManager sInstance;
    private ITmsManager mService = getServiceInterface();

    private TelematicsManager() {
    }

    public static synchronized TelematicsManager getInstance() {
        TelematicsManager telematicsManager;
        synchronized (TelematicsManager.class) {
            if (sInstance == null) {
                sInstance = new TelematicsManager();
                sInstance.getServiceInterface();
            }
            telematicsManager = sInstance;
        }
        return telematicsManager;
    }

    @SuppressLint("PrivateApi")
    private IBinder reflectBinder() {
        Method method = null;
        try {
            method = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
            IBinder binder = (IBinder) method.invoke(null, "com.lge.ivi.server.tms");
            if(binder != null) {
                return binder;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public ITmsManager getServiceForTesting() {
        return this.getServiceInterface();
    }

    private synchronized ITmsManager getServiceInterface() {
        ITmsManager iTmsManager;
        if (this.mService == null) {
            this.mService = Stub.asInterface(reflectBinder());
            if (this.mService == null) {
                iTmsManager = null;
            }
        }
        iTmsManager = this.mService;
        return iTmsManager;
    }

    public int getACC() {
        ITmsManager service = getServiceInterface();
        int acc = 0;
        if (service == null) {
            return acc;
        }
        try {
            return service.getACC();
        } catch (RemoteException e) {
            Log.e(TAG, "getACC func occurs RemoteException", e);
            return acc;
        }
    }

    public int getIGN() {
        ITmsManager service = getServiceInterface();
        int ign = 0;
        if (service == null) {
            return ign;
        }
        try {
            return service.getIGN();
        } catch (RemoteException e) {
            Log.e(TAG, "getIGN func occurs RemoteException", e);
            return ign;
        }
    }

    public int getIGNAfter85s() {
        ITmsManager service = getServiceInterface();
        int ignAfter85s = 0;
        if (service == null) {
            return ignAfter85s;
        }
        try {
            return service.getIGNAfter85s();
        } catch (RemoteException e) {
            Log.e(TAG, "getIGNAfter85s func occurs RemoteException", e);
            return ignAfter85s;
        }
    }

    public int getStationary() {
        ITmsManager service = getServiceInterface();
        int stationary = 0;
        if (service == null) {
            return stationary;
        }
        try {
            return service.getStationary();
        } catch (RemoteException e) {
            Log.e(TAG, "getStationary func occurs RemoteException", e);
            return stationary;
        }
    }

    public int getMoving() {
        ITmsManager service = getServiceInterface();
        int moving = 0;
        if (service == null) {
            return moving;
        }
        try {
            return service.getMoving();
        } catch (RemoteException e) {
            Log.e(TAG, "getMoving func occurs RemoteException", e);
            return moving;
        }
    }

    public int getCfCluOdometer() {
        ITmsManager service = getServiceInterface();
        int CfCluOdometer = 0;
        if (service == null) {
            return CfCluOdometer;
        }
        try {
            return service.getCfCluOdometer();
        } catch (RemoteException e) {
            Log.e(TAG, "getCfCluOdometer func occurs RemoteException", e);
            return CfCluOdometer;
        }
    }

    public int getCfCluVanz() {
        ITmsManager service = getServiceInterface();
        int cfCluVanz = 0;
        if (service == null) {
            return cfCluVanz;
        }
        try {
            return service.getCfCluVanz();
        } catch (RemoteException e) {
            Log.e(TAG, "getCfCluVanz func occurs RemoteException", e);
            return cfCluVanz;
        }
    }

    public int getCfCluSpeedUnit() {
        ITmsManager service = getServiceInterface();
        int cfCluSpeedUnit = 0;
        if (service == null) {
            return cfCluSpeedUnit;
        }
        try {
            return service.getCfCluSpeedUnit();
        } catch (RemoteException e) {
            Log.e(TAG, "getCfCluSpeedUnit func occurs RemoteException", e);
            return cfCluSpeedUnit;
        }
    }

    public int getCfCluDisplaySpeed() {
        ITmsManager service = getServiceInterface();
        int cfCluDisplaySpeed = 0;
        if (service == null) {
            return cfCluDisplaySpeed;
        }
        try {
            return service.getCfCluDisplaySpeed();
        } catch (RemoteException e) {
            Log.e(TAG, "getCfCluDisplaySpeed func occurs RemoteException", e);
            return cfCluDisplaySpeed;
        }
    }

    public int getCfHcuRdy() {
        ITmsManager service = getServiceInterface();
        int cfHcuRdy = 0;
        if (service == null) {
            return cfHcuRdy;
        }
        try {
            return service.getCfHcuRdy();
        } catch (RemoteException e) {
            Log.e(TAG, "getCfHcuRdy func occurs RemoteException", e);
            return cfHcuRdy;
        }
    }

    public int getCfHcuHevRdy2Vcrm() {
        ITmsManager service = getServiceInterface();
        int cfHcuHevRdy2Vcrm = 0;
        if (service == null) {
            return cfHcuHevRdy2Vcrm;
        }
        try {
            return service.getCfHcuHevRdy2Vcrm();
        } catch (RemoteException e) {
            Log.e(TAG, "getCfHcuHevRdy2Vcrm func occurs RemoteException", e);
            return cfHcuHevRdy2Vcrm;
        }
    }

    public double getGpsLat() {
        ITmsManager service = getServiceInterface();
        double gpsLat = 0.0d;
        if (service == null) {
            return gpsLat;
        }
        try {
            return service.getGpsLat();
        } catch (RemoteException e) {
            Log.e(TAG, "getGpsLat func occurs RemoteException", e);
            return gpsLat;
        }
    }

    public double getGpsLon() {
        ITmsManager service = getServiceInterface();
        double gpsLon = 0.0d;
        if (service == null) {
            return gpsLon;
        }
        try {
            return service.getGpsLon();
        } catch (RemoteException e) {
            Log.e(TAG, "getGpsLon func occurs RemoteException", e);
            return gpsLon;
        }
    }

    public int getGpsType() {
        ITmsManager service = getServiceInterface();
        int gpsType = 0;
        if (service == null) {
            return gpsType;
        }
        try {
            return service.getGpsType();
        } catch (RemoteException e) {
            Log.e(TAG, "getGpsType func occurs RemoteException", e);
            return gpsType;
        }
    }

    public int getGpsHead() {
        ITmsManager service = getServiceInterface();
        int gpsHead = 0;
        if (service == null) {
            return gpsHead;
        }
        try {
            return service.getGpsHead();
        } catch (RemoteException e) {
            Log.e(TAG, "getGpsHead func occurs RemoteException", e);
            return gpsHead;
        }
    }

    public int getServiceCategoryValue(String parameter, String category) {
        ITmsManager service = getServiceInterface();
        int serviceCategoryValue = 0;
        if (service == null) {
            return serviceCategoryValue;
        }
        try {
            return service.getServiceCategoryValue(parameter, category);
        } catch (RemoteException e) {
            Log.e(TAG, "getServiceCategoryValue func occurs Exception", e);
            return serviceCategoryValue;
        }
    }

    public String getMofCategoryValue(String parameter, String category) {
        ITmsManager service = getServiceInterface();
        String mofCategoryValue = ""; //IviUpgrade.UPGRADE_STARTED_TIME_NONE;
        if (service == null) {
            return mofCategoryValue;
        }
        try {
            return service.getMofCategoryValue(parameter, category);
        } catch (RemoteException e) {
            Log.e(TAG, "getMofCategoryValue func occurs Exception", e);
            return mofCategoryValue;
        }
    }

    public String getProvisionCategoryValue(String parameter, String category) {
        ITmsManager service = getServiceInterface();
        String provisionCategoryValue = ""; //IviUpgrade.UPGRADE_STARTED_TIME_NONE"";
        if (service == null) {
            return provisionCategoryValue;
        }
        try {
            return service.getProvisionCategoryValue(parameter, category);
        } catch (RemoteException e) {
            Log.e(TAG, "getProvisionCategoryValue func occurs Exception", e);
            return provisionCategoryValue;
        }
    }

    public int getServiceActivation() {
        ITmsManager service = getServiceInterface();
        int serviceActivation = 0;
        if (service == null) {
            return serviceActivation;
        }
        try {
            return service.getServiceActivation();
        } catch (RemoteException e) {
            Log.e(TAG, "getServiceActivation func occurs Exception", e);
            return serviceActivation;
        }
    }

    public IVIMessage getCarIf() {
        ITmsManager service = getServiceInterface();
        IVIMessage carIf = null;
        if (service == null) {
            return carIf;
        }
        try {
            return service.getCarIf();
        } catch (RemoteException e) {
            Log.e(TAG, "getCarIf func occurs Exception", e);
            return carIf;
        }
    }

    public IVIMessage getBootStatus() {
        ITmsManager service = getServiceInterface();
        IVIMessage bootStatus = null;
        if (service == null) {
            return bootStatus;
        }
        try {
            return service.getBootStatus();
        } catch (RemoteException e) {
            Log.e(TAG, "getBootStatus func occurs Exception", e);
            return bootStatus;
        }
    }

    public IVIMessage getGwDatcP5() {
        ITmsManager service = getServiceInterface();
        IVIMessage gwDatcP5 = null;
        if (service == null) {
            return gwDatcP5;
        }
        try {
            return service.getGwDatcP5();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwDatcP5 func occurs Exception", e);
            return gwDatcP5;
        }
    }

    public IVIMessage getDatcP2() {
        ITmsManager service = getServiceInterface();
        IVIMessage datcP2 = null;
        if (service == null) {
            return datcP2;
        }
        try {
            return service.getDatcP2();
        } catch (RemoteException e) {
            Log.e(TAG, "getDatcP2 func occurs Exception", e);
            return datcP2;
        }
    }

    public IVIMessage getDatcPe06() {
        ITmsManager service = getServiceInterface();
        IVIMessage datcPe06 = null;
        if (service == null) {
            return datcPe06;
        }
        try {
            return service.getDatcPe06();
        } catch (RemoteException e) {
            Log.e(TAG, "getDatcPe06 func occurs Exception", e);
            return datcPe06;
        }
    }

    public IVIMessage getCanCluPe00() {
        ITmsManager service = getServiceInterface();
        IVIMessage canCluPe00 = null;
        if (service == null) {
            return canCluPe00;
        }
        try {
            return service.getCanCluPe00();
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe00 func occurs Exception", e);
            return canCluPe00;
        }
    }

    public IVIMessage getCanCluPe01() {
        ITmsManager service = getServiceInterface();
        IVIMessage canCluPe01 = null;
        if (service == null) {
            return canCluPe01;
        }
        try {
            return service.getCanCluPe01();
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe01 func occurs Exception", e);
            return canCluPe01;
        }
    }

    public IVIMessage getCanCluPe02() {
        ITmsManager service = getServiceInterface();
        IVIMessage canCluPe02 = null;
        if (service == null) {
            return canCluPe02;
        }
        try {
            return service.getCanCluPe02();
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe02 func occurs Exception", e);
            return canCluPe02;
        }
    }

    public IVIMessage getCanCluPe03() {
        ITmsManager service = getServiceInterface();
        IVIMessage canCluPe03 = null;
        if (service == null) {
            return canCluPe03;
        }
        try {
            return service.getCanCluPe03();
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe03 func occurs Exception", e);
            return canCluPe03;
        }
    }

    public IVIMessage getCanCluP00() {
        ITmsManager service = getServiceInterface();
        IVIMessage canCluP00 = null;
        if (service == null) {
            return canCluP00;
        }
        try {
            return service.getCanCluP00();
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluP00 func occurs Exception", e);
            return canCluP00;
        }
    }

    public IVIMessage getGwEvP03() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP03 = null;
        if (service == null) {
            return GwEvP03;
        }
        try {
            return service.getGwEvP03();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP03 func occurs Exception", e);
            return GwEvP03;
        }
    }

    public IVIMessage getGwEvP04() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP04 = null;
        if (service == null) {
            return GwEvP04;
        }
        try {
            return service.getGwEvP04();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP04 func occurs Exception", e);
            return GwEvP04;
        }
    }

    public IVIMessage getGwEvP05() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP05 = null;
        if (service == null) {
            return GwEvP05;
        }
        try {
            return service.getGwEvP05();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP05 func occurs Exception", e);
            return GwEvP05;
        }
    }

    public IVIMessage getGwEvP06() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP06 = null;
        if (service == null) {
            return GwEvP06;
        }
        try {
            return service.getGwEvP06();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP06 func occurs Exception", e);
            return GwEvP06;
        }
    }

    public IVIMessage getGwEvP07() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP07 = null;
        if (service == null) {
            return GwEvP07;
        }
        try {
            return service.getGwEvP07();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP07 func occurs Exception", e);
            return GwEvP07;
        }
    }

    public IVIMessage getGwEvP08() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP08 = null;
        if (service == null) {
            return GwEvP08;
        }
        try {
            return service.getGwEvP08();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP08 func occurs Exception", e);
            return GwEvP08;
        }
    }

    public IVIMessage getGwEvP10() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwEvP10 = null;
        if (service == null) {
            return GwEvP10;
        }
        try {
            return service.getGwEvP10();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwEvP10 func occurs Exception", e);
            return GwEvP10;
        }
    }

    public IVIMessage getGwPhevP01() {
        ITmsManager service = getServiceInterface();
        IVIMessage GwPhevP01 = null;
        if (service == null) {
            return GwPhevP01;
        }
        try {
            return service.getGwPhevP01();
        } catch (RemoteException e) {
            Log.e(TAG, "getGwPhevP01 func occurs Exception", e);
            return GwPhevP01;
        }
    }

    public IVIMessage getTmuEventHSCanDataEVCP5() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataEVCP5 = null;
        if (service == null) {
            return tmuEventHSCanDataEVCP5;
        }
        try {
            return service.getTmuEventHSCanDataEVCP5();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataEVCP5 func occurs Exception", e);
            return tmuEventHSCanDataEVCP5;
        }
    }

    public IVIMessage getTmuEventCCanDataTpms11() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataTpms11 = null;
        if (service == null) {
            return tmuEventCCanDataTpms11;
        }
        try {
            return service.getTmuEventCCanDataTpms11();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataTpms11 func occurs Exception", e);
            return tmuEventCCanDataTpms11;
        }
    }

    public IVIMessage getTmuEventPCanDataCgwTpms11() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventPCanDataCgwTpms11 = null;
        if (service == null) {
            return tmuEventPCanDataCgwTpms11;
        }
        try {
            return service.getTmuEventPCanDataCgwTpms11();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventPCanDataCgwTpms11 func occurs Exception", e);
            return tmuEventPCanDataCgwTpms11;
        }
    }

    public IVIMessage getTmuEventCCanDataHEV_CP5() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataHEV_CP5 = null;
        if (service == null) {
            return tmuEventCCanDataHEV_CP5;
        }
        try {
            return service.getTmuEventCCanDataHEV_CP5();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataHEV_CP5 func occurs Exception", e);
            return tmuEventCCanDataHEV_CP5;
        }
    }

    public IVIMessage getTmuEventPCanDataCGWCP5() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventPCanDataCGWCP5 = null;
        if (service == null) {
            return tmuEventPCanDataCGWCP5;
        }
        try {
            return service.getTmuEventPCanDataCGWCP5();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventPCanDataCGWCP5 func occurs Exception", e);
            return tmuEventPCanDataCGWCP5;
        }
    }

    public IVIMessage getTmuEventPCanDataCLU13() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventPCanDataCLU13 = null;
        if (service == null) {
            return tmuEventPCanDataCLU13;
        }
        try {
            return service.getTmuEventPCanDataCLU13();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventPCanDataCLU13 func occurs Exception", e);
            return tmuEventPCanDataCLU13;
        }
    }

    public IVIMessage getTmuEventRemoteServiceTeleHeat_Def() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventRemoteServiceTeleHeat_Def = null;
        if (service == null) {
            return tmuEventRemoteServiceTeleHeat_Def;
        }
        try {
            return service.getTmuEventRemoteServiceTeleHeat_Def();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventRemoteServiceTeleHeat_Def func occurs Exception", e);
            return tmuEventRemoteServiceTeleHeat_Def;
        }
    }

    public IVIMessage getTmuEventRemoteServiceTeleHeat_Str() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventRemoteServiceTeleHeat_Str = null;
        if (service == null) {
            return tmuEventRemoteServiceTeleHeat_Str;
        }
        try {
            return service.getTmuEventRemoteServiceTeleHeat_Str();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventRemoteServiceTeleHeat_Str func occurs Exception", e);
            return tmuEventRemoteServiceTeleHeat_Str;
        }
    }

    public IVIMessage getTmuEventCCanDataDATC1() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataDATC1 = null;
        if (service == null) {
            return tmuEventCCanDataDATC1;
        }
        try {
            return service.getTmuEventCCanDataDATC1();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataDATC1 func occurs Exception", e);
            return tmuEventCCanDataDATC1;
        }
    }

    public IVIMessage getTmuEventCCanDataDATC3() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataDATC3 = null;
        if (service == null) {
            return tmuEventCCanDataDATC3;
        }
        try {
            return service.getTmuEventCCanDataDATC3();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataDATC3 func occurs Exception", e);
            return tmuEventCCanDataDATC3;
        }
    }

    public IVIMessage getTmuEventPCanDataDATC12() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventPCanDataDATC12 = null;
        if (service == null) {
            return tmuEventPCanDataDATC12;
        }
        try {
            return service.getTmuEventPCanDataDATC12();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventPCanDataDATC12 func occurs Exception", e);
            return tmuEventPCanDataDATC12;
        }
    }

    public IVIMessage getTmuEventPCanDataDATC13() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventPCanDataDATC13 = null;
        if (service == null) {
            return tmuEventPCanDataDATC13;
        }
        try {
            return service.getTmuEventPCanDataDATC13();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventPCanDataDATC13 func occurs Exception", e);
            return tmuEventPCanDataDATC13;
        }
    }

    public IVIMessage getTmuEventHSCanDataDATC1() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataDATC1 = null;
        if (service == null) {
            return tmuEventHSCanDataDATC1;
        }
        try {
            return service.getTmuEventHSCanDataDATC1();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataDATC1 func occurs Exception", e);
            return tmuEventHSCanDataDATC1;
        }
    }

    public IVIMessage getTmuEventHSCanDataVCU1() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataVCU1 = null;
        if (service == null) {
            return tmuEventHSCanDataVCU1;
        }
        try {
            return service.getTmuEventHSCanDataVCU1();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataVCU1 func occurs Exception", e);
            return tmuEventHSCanDataVCU1;
        }
    }

    public IVIMessage getTmuEventHSCanDataDatcHuPe01() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataDatcHuPe01 = null;
        if (service == null) {
            return tmuEventHSCanDataDatcHuPe01;
        }
        try {
            return service.getTmuEventHSCanDataDatcHuPe01();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataDatcHuPe01 func occurs Exception", e);
            return tmuEventHSCanDataDatcHuPe01;
        }
    }

    public IVIMessage getTmuEventHSCanDataDatcHuPe02() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataDatcHuPe02 = null;
        if (service == null) {
            return tmuEventHSCanDataDatcHuPe02;
        }
        try {
            return service.getTmuEventHSCanDataDatcHuPe02();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataDatcHuPe02 func occurs Exception", e);
            return tmuEventHSCanDataDatcHuPe02;
        }
    }

    public IVIMessage getTmuEventCCanDataBMS5() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataBMS5 = null;
        if (service == null) {
            return tmuEventCCanDataBMS5;
        }
        try {
            return service.getTmuEventCCanDataBMS5();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataBMS5 func occurs Exception", e);
            return tmuEventCCanDataBMS5;
        }
    }

    public IVIMessage getTmuEventCCanDataBMS9() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataBMS9 = null;
        if (service == null) {
            return tmuEventCCanDataBMS9;
        }
        try {
            return service.getTmuEventCCanDataBMS9();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataBMS9 func occurs Exception", e);
            return tmuEventCCanDataBMS9;
        }
    }

    public IVIMessage getTmuEventHSCanDataBMS22() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataBMS22 = null;
        if (service == null) {
            return tmuEventHSCanDataBMS22;
        }
        try {
            return service.getTmuEventHSCanDataBMS22();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataBMS22 func occurs Exception", e);
            return tmuEventHSCanDataBMS22;
        }
    }

    public IVIMessage getTmuEventHSCanDataBMS23() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataBMS23 = null;
        if (service == null) {
            return tmuEventHSCanDataBMS23;
        }
        try {
            return service.getTmuEventHSCanDataBMS23();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataBMS23 func occurs Exception", e);
            return tmuEventHSCanDataBMS23;
        }
    }

    public IVIMessage getTmuEventHSCanDataBMS24() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventHSCanDataBMS24 = null;
        if (service == null) {
            return tmuEventHSCanDataBMS24;
        }
        try {
            return service.getTmuEventHSCanDataBMS24();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventHSCanDataBMS24 func occurs Exception", e);
            return tmuEventHSCanDataBMS24;
        }
    }

    public IVIMessage getTmuEventBCanDataBCMmsg17() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventBCanDataBCMmsg17 = null;
        if (service == null) {
            return tmuEventBCanDataBCMmsg17;
        }
        try {
            return service.getTmuEventBCanDataBCMmsg17();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventBCanDataBCMmsg17 func occurs Exception", e);
            return tmuEventBCanDataBCMmsg17;
        }
    }

    public IVIMessage getTmuEventCCanDataHCU1() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataHCU1 = null;
        if (service == null) {
            return tmuEventCCanDataHCU1;
        }
        try {
            return service.getTmuEventCCanDataHCU1();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataHCU1 func occurs Exception", e);
            return tmuEventCCanDataHCU1;
        }
    }

    public IVIMessage getTmuEventCCanDataHCU13() {
        ITmsManager service = getServiceInterface();
        IVIMessage tmuEventCCanDataHCU13 = null;
        if (service == null) {
            return tmuEventCCanDataHCU13;
        }
        try {
            return service.getTmuEventCCanDataHCU13();
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuEventCCanDataHCU13 func occurs Exception", e);
            return tmuEventCCanDataHCU13;
        }
    }

    public IVIMessage getAskCarIf() {
        ITmsManager service = getServiceInterface();
        IVIMessage askCarIf = null;
        if (service == null) {
            return askCarIf;
        }
        try {
            return service.getAskCarIf();
        } catch (RemoteException e) {
            Log.e(TAG, "getAskCarIf func occurs Exception", e);
            return askCarIf;
        }
    }

    public IVIMessage getEtcStatusChangeEvent() {
        ITmsManager service = getServiceInterface();
        IVIMessage etcStatusChangeEvent = null;
        if (service == null) {
            return etcStatusChangeEvent;
        }
        try {
            return service.getEtcStatusChangeEvent();
        } catch (RemoteException e) {
            Log.e(TAG, "getEtcStatusChangeEvent func occurs Exception", e);
            return etcStatusChangeEvent;
        }
    }

    public boolean getPowerState() {
        ITmsManager service = getServiceInterface();
        boolean powerState = false;
        if (service == null) {
            return powerState;
        }
        try {
            return service.getPowerState();
        } catch (RemoteException e) {
            Log.e(TAG, "getPowerState func occurs RemoteException", e);
            return powerState;
        }
    }

    public boolean getDisplayState() {
        ITmsManager service = getServiceInterface();
        boolean displayState = false;
        if (service == null) {
            return displayState;
        }
        try {
            return service.getDisplayState();
        } catch (RemoteException e) {
            Log.e(TAG, "getDisplayState func occurs RemoteException", e);
            return displayState;
        }
    }

    public boolean getURobotConnect() {
        ITmsManager service = getServiceInterface();
        boolean uRobotConnect = false;
        if (service == null) {
            return uRobotConnect;
        }
        try {
            return service.getURobotConnect();
        } catch (RemoteException e) {
            Log.e(TAG, "getRobotConnect func occurs RemoteException", e);
            return uRobotConnect;
        }
    }

    public boolean getSetupDataCall() {
        ITmsManager service = getServiceInterface();
        boolean isSetupDataCall = false;
        if (service == null) {
            return isSetupDataCall;
        }
        try {
            return service.getSetupDataCall();
        } catch (RemoteException e) {
            Log.e(TAG, "getSetupDataCall func occurs RemoteException", e);
            return isSetupDataCall;
        }
    }

    public boolean getModemConnected() {
        ITmsManager service = getServiceInterface();
        boolean isModemConnected = false;
        if (service == null) {
            return isModemConnected;
        }
        try {
            return service.getModemConnected();
        } catch (RemoteException e) {
            Log.e(TAG, "getModemConnected func occurs Exception", e);
            return isModemConnected;
        }
    }

    public boolean getKeyInfo() {
        ITmsManager service = getServiceInterface();
        boolean keyInfo = false;
        if (service == null) {
            return keyInfo;
        }
        try {
            return service.getKeyInfo();
        } catch (RemoteException e) {
            Log.e(TAG, "getKeyInfo func occurs Exception", e);
            return keyInfo;
        }
    }

    public String getCarType() {
        ITmsManager service = getServiceInterface();
        String carType = null;
        if (service == null) {
            return carType;
        }
        try {
            return service.getCarType();
        } catch (RemoteException e) {
            Log.e(TAG, "getCarType func occurs Exception", e);
            return carType;
        }
    }

    public void syncMessageRemoteService() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.syncMessageRemoteService();
            } catch (RemoteException e) {
                Log.e(TAG, "syncMessageRemoteService func occurs Exception", e);
            }
        }
    }

    public void syncMessageCGWCP5() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.syncMessageCGWCP5();
            } catch (RemoteException e) {
                Log.e(TAG, "syncMessageCGWCP5 func occurs Exception", e);
            }
        }
    }

    public void syncMessageTPMS11() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.syncMessageTPMS11();
            } catch (RemoteException e) {
                Log.e(TAG, "syncMessageTPMS11 func occurs Exception", e);
            }
        }
    }

    public void syncMessageDATC() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.syncMessageDATC();
            } catch (RemoteException e) {
                Log.e(TAG, "syncMessageDATC func occurs Exception", e);
            }
        }
    }

    public void syncVehicleStatus() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.syncVehicleStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "syncVehicleStatus func occurs Exception", e);
            }
        }
    }

    public synchronized String getVehicleStatus() {
        String vehicleStatus;
        ITmsManager service = getServiceInterface();
        vehicleStatus = null;
        if (service != null) {
            try {
                vehicleStatus = service.getVehicleStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "getVehicleStatus func occurs Exception", e);
            }
        }
        return vehicleStatus;
    }

    public void syncEVStatus() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.syncEVStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "syncEVStatus func occurs Exception", e);
            }
        }
    }

    public synchronized String getEVStatus() {
        String evStatus;
        ITmsManager service = getServiceInterface();
        evStatus = null;
        if (service != null) {
            try {
                evStatus = service.getEVStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "getEVStatus func occurs Exception", e);
            }
        }
        return evStatus;
    }

    public synchronized String getLocReport() {
        String locReport;
        ITmsManager service = getServiceInterface();
        locReport = null;
        if (service != null) {
            try {
                locReport = service.getLocReport();
            } catch (RemoteException e) {
                Log.e(TAG, "getLocReport func occurs Exception", e);
            }
        }
        return locReport;
    }

    public void sendCANMessage(IVIMessage message) {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.sendCANMessage(message);
            } catch (RemoteException e) {
                Log.e(TAG, "sendCANMessage func occurs RemoteException", e);
            }
        }
    }

    public void setVICancelPOPUP() {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setVICancelPOPUP();
            } catch (RemoteException e) {
                Log.e(TAG, "setVICancelPOPUP func occurs RemoteException", e);
            }
        }
    }

    public void registerTelematicsServiceListener(int[] ids, ITelematicsInfoListener listener) {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.registerTelematicsServiceListener(ids, listener);
            } catch (RemoteException e) {
                Log.e(TAG, "registerTelematicsServiceListener func occurs RemoteException", e);
            } catch (Exception e2) {
                Log.e(TAG, "registerTelematicsServiceListener func occurs Exception", e2);
            }
        }
    }

    public void unRegisterTelematicsServiceListener(ITelematicsInfoListener listener) {
        ITmsManager service = getServiceInterface();
        if (service != null) {
            try {
                service.unRegisterTelematicsServiceListener(listener);
            } catch (RemoteException e) {
                Log.e(TAG, "registerTelematicsServiceListener func occurs RemoteException", e);
            } catch (Exception e2) {
                Log.e(TAG, "unRegisterTelematicsServiceListener func occurs Exception", e2);
            }
        }
    }
}
