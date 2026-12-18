package com.my.target;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f9137a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f9138b = true;

    public static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9139a = "cdma";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9141c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f9142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f9143f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f9144g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f9145h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f9146i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f9147j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f9148k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f9149l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f9150m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f9151n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f9152o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f9153p;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24) {
            this.f9140b = i10;
            this.f9141c = i11;
            this.d = i12;
            this.f9142e = i13;
            this.f9143f = i14;
            this.f9144g = i15;
            this.f9145h = i16;
            this.f9146i = i17;
            this.f9147j = i18;
            this.f9148k = i19;
            this.f9149l = i20;
            this.f9150m = i21;
            this.f9151n = i22;
            this.f9152o = i23;
            this.f9153p = i24;
        }

        @Override // com.my.target.g1.b
        public String a() {
            return this.f9139a + "," + this.f9140b + "," + this.f9141c + "," + this.d + "," + this.f9142e + "," + this.f9143f + "," + this.f9144g + "," + this.f9145h + "," + this.f9146i + "," + this.f9147j + "," + this.f9148k + "," + this.f9149l + "," + this.f9150m + "," + this.f9151n + "," + this.f9152o + "," + this.f9153p;
        }
    }

    public interface b {
        String a();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<b> f9154a;

        public c(Context context) {
            b bVarB;
            this.f9154a = null;
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return;
            }
            try {
                boolean z10 = Build.VERSION.SDK_INT < 29 && i1.checkPermission("android.permission.ACCESS_COARSE_LOCATION", context);
                boolean zCheckPermission = i1.checkPermission("android.permission.ACCESS_FINE_LOCATION", context);
                if (z10 || zCheckPermission) {
                    this.f9154a = a(telephonyManager);
                    List<b> list = this.f9154a;
                    if ((list == null || list.isEmpty()) && (bVarB = b(telephonyManager)) != null) {
                        ArrayList arrayList = new ArrayList();
                        this.f9154a = arrayList;
                        arrayList.add(bVarB);
                    }
                }
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("EnvironmentParamsDataProvider$CellEnvironment: Environment provider error - "));
            }
        }

        @SuppressLint({"MissingPermission"})
        @TargetApi(17)
        public static List<b> a(TelephonyManager telephonyManager) {
            b dVar;
            b dVar2;
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    if (cellInfo instanceof CellInfoLte) {
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        long ci2 = cellIdentity.getCi();
                        int i10 = Build.VERSION.SDK_INT;
                        dVar = new d("lte", ci2, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, i10 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i10 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel(), cellSignalStrength.getTimingAdvance(), i10 >= 24 ? cellIdentity.getEarfcn() : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentity.getTac());
                    } else if (cellInfo instanceof CellInfoGsm) {
                        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                        CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                        CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                        long cid = cellIdentity2.getCid();
                        int lac = cellIdentity2.getLac();
                        int i11 = Build.VERSION.SDK_INT;
                        dVar = new d("gsm", cid, lac, i11 >= 28 ? cellIdentity2.getMccString() : String.valueOf(cellIdentity2.getMcc()), i11 >= 28 ? cellIdentity2.getMncString() : String.valueOf(cellIdentity2.getMnc()), cellSignalStrength2.getLevel(), cellSignalStrength2.getDbm(), cellSignalStrength2.getAsuLevel(), i11 >= 26 ? cellSignalStrength2.getTimingAdvance() : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, i11 >= 24 ? cellIdentity2.getBsic() : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentity2.getPsc(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
                    } else {
                        int i12 = Build.VERSION.SDK_INT;
                        if (cellInfo instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                            CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
                            CellSignalStrengthWcdma cellSignalStrength3 = cellInfoWcdma.getCellSignalStrength();
                            dVar2 = new d("wcdma", cellIdentity3.getCid(), cellIdentity3.getLac(), i12 >= 28 ? cellIdentity3.getMccString() : String.valueOf(cellIdentity3.getMcc()), i12 >= 28 ? cellIdentity3.getMncString() : String.valueOf(cellIdentity3.getMnc()), cellSignalStrength3.getLevel(), cellSignalStrength3.getDbm(), cellSignalStrength3.getAsuLevel(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, i12 >= 24 ? cellIdentity3.getUarfcn() : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentity3.getPsc(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
                            arrayList.add(dVar2);
                        } else if (cellInfo instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            CellIdentityCdma cellIdentity4 = cellInfoCdma.getCellIdentity();
                            CellSignalStrengthCdma cellSignalStrength4 = cellInfoCdma.getCellSignalStrength();
                            dVar = new a(cellIdentity4.getNetworkId(), cellIdentity4.getSystemId(), cellIdentity4.getBasestationId(), cellIdentity4.getLatitude(), cellIdentity4.getLongitude(), cellSignalStrength4.getCdmaLevel(), cellSignalStrength4.getLevel(), cellSignalStrength4.getEvdoLevel(), cellSignalStrength4.getAsuLevel(), cellSignalStrength4.getCdmaDbm(), cellSignalStrength4.getDbm(), cellSignalStrength4.getEvdoDbm(), cellSignalStrength4.getEvdoEcio(), cellSignalStrength4.getCdmaEcio(), cellSignalStrength4.getEvdoSnr());
                        } else if (i12 >= 29 && (cellInfo instanceof CellInfoNr)) {
                            CellInfoNr cellInfoNr = (CellInfoNr) cellInfo;
                            CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
                            CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) cellInfoNr.getCellSignalStrength();
                            dVar = new d("nr", cellIdentityNr.getNci(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentityNr.getMccString(), cellIdentityNr.getMncString(), cellSignalStrengthNr.getLevel(), cellSignalStrengthNr.getDbm(), cellSignalStrengthNr.getAsuLevel(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentityNr.getNrarfcn(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentityNr.getTac());
                        } else if (i12 >= 30 && (cellInfo instanceof CellInfoTdscdma)) {
                            CellIdentityTdscdma cellIdentity5 = ((CellInfoTdscdma) cellInfo).getCellIdentity();
                            CellSignalStrengthTdscdma cellSignalStrengthTdscdma = (CellSignalStrengthTdscdma) cellInfo.getCellSignalStrength();
                            dVar = new d("tdscdma", cellIdentity5.getCid(), cellIdentity5.getLac(), cellIdentity5.getMccString(), cellIdentity5.getMncString(), cellSignalStrengthTdscdma.getLevel(), cellSignalStrengthTdscdma.getDbm(), cellSignalStrengthTdscdma.getAsuLevel(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, cellIdentity5.getUarfcn(), com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
                        }
                    }
                    dVar2 = dVar;
                    arrayList.add(dVar2);
                }
            }
            return arrayList;
        }

        @SuppressLint({"MissingPermission"})
        public static b b(TelephonyManager telephonyManager) {
            String str;
            String str2;
            String strSubstring;
            CellLocation cellLocation = telephonyManager.getCellLocation();
            String strSubstring2 = null;
            if (!(cellLocation instanceof GsmCellLocation)) {
                return null;
            }
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            String networkOperator = telephonyManager.getNetworkOperator();
            if (networkOperator == null || networkOperator.length() == 0) {
                str = null;
                str2 = null;
            } else {
                try {
                    strSubstring = networkOperator.substring(0, 3);
                    try {
                        strSubstring2 = networkOperator.substring(3);
                    } catch (Throwable unused) {
                        c9.a("EnvironmentParamsDataProvider$CellEnvironment: Unable to substring network operator ".concat(networkOperator));
                    }
                } catch (Throwable unused2) {
                    strSubstring = null;
                }
                str2 = strSubstring2;
                str = strSubstring;
            }
            return new d("gsm", gsmCellLocation.getCid(), gsmCellLocation.getLac(), str, str2, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
        }
    }

    public static class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f9157c;
        public final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f9158e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f9159f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f9160g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f9161h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f9162i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f9163j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f9164k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f9165l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f9166m;

        public d(String str, long j10, int i10, String str2, String str3, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f9155a = str;
            this.d = j10;
            this.f9158e = i10;
            this.f9156b = str2 == null ? String.valueOf(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER) : str2;
            this.f9157c = str3 == null ? String.valueOf(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER) : str3;
            this.f9159f = i11;
            this.f9160g = i12;
            this.f9161h = i13;
            this.f9162i = i14;
            this.f9163j = i15;
            this.f9164k = i16;
            this.f9165l = i17;
            this.f9166m = i18;
        }

        @Override // com.my.target.g1.b
        public String a() {
            return this.f9155a + "," + this.d + "," + this.f9158e + "," + this.f9156b + "," + this.f9157c + "," + this.f9159f + "," + this.f9160g + "," + this.f9161h + "," + this.f9162i + "," + this.f9163j + "," + this.f9164k + "," + this.f9165l + "," + this.f9166m;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WifiInfo f9167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<ScanResult> f9168b;

        @SuppressLint({"MissingPermission"})
        public e(Context context) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    this.f9167a = wifiManager.getConnectionInfo();
                    if (Build.VERSION.SDK_INT < 24 || g1.a(context)) {
                        this.f9168b = wifiManager.getScanResults();
                    }
                    List<ScanResult> list = this.f9168b;
                    if (list == null) {
                        return;
                    }
                    Collections.sort(list, new ia.c(4));
                }
            } catch (Throwable unused) {
                c9.a("EnvironmentParamsDataProvider$WiFiEnvironment: No permissions for access to wifi state");
            }
        }

        public static /* synthetic */ int a(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    public static boolean a(Context context) {
        return i1.checkPermission("android.permission.ACCESS_FINE_LOCATION", context) || i1.checkPermission("android.permission.ACCESS_COARSE_LOCATION", context);
    }

    @SuppressLint({"MissingPermission"})
    public static void b(Context context, Map<String, String> map) {
        LocationManager locationManager;
        if (a(context) && (locationManager = (LocationManager) context.getSystemService("location")) != null) {
            Location location = null;
            String str = null;
            long j10 = 0;
            float f10 = Float.MAX_VALUE;
            for (String str2 : locationManager.getAllProviders()) {
                try {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                    if (lastKnownLocation != null) {
                        c9.a("EnvironmentParamsDataProvider: LocationProvider - " + str2);
                        float accuracy = lastKnownLocation.getAccuracy();
                        long time = lastKnownLocation.getTime();
                        if (location == null || (time > j10 && accuracy < f10)) {
                            str = str2;
                            location = lastKnownLocation;
                            f10 = accuracy;
                            j10 = time;
                        }
                    }
                } catch (Throwable unused) {
                    c9.a("EnvironmentParamsDataProvider: No permissions for get geo data");
                }
            }
            if (location == null) {
                return;
            }
            String str3 = location.getLatitude() + "," + location.getLongitude() + "," + location.getAccuracy() + "," + location.getSpeed() + "," + (j10 / 1000);
            map.put("location", str3);
            c9.a("EnvironmentParamsDataProvider: Location - " + str3);
            map.put("location_provider", str);
        }
    }

    public final void a(Context context, Map<String, String> map) {
        List<b> list;
        if (this.f9138b && i1.checkPermission("android.permission.ACCESS_COARSE_LOCATION", context) && (list = new c(context).f9154a) != null) {
            int i10 = 0;
            while (i10 < list.size()) {
                StringBuilder sb2 = new StringBuilder("cell");
                sb2.append(i10 != 0 ? Integer.valueOf(i10) : "");
                map.put(sb2.toString(), list.get(i10).a());
                i10++;
            }
        }
    }

    public void a(boolean z10) {
        this.f9138b = z10;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(Context context) {
        if (!this.f9137a) {
            removeAll();
            return;
        }
        HashMap map = new HashMap();
        b(context, map);
        c(context, map);
        a(context, map);
        synchronized (this) {
            removeAll();
            addParams(map);
        }
    }

    public void b(boolean z10) {
        this.f9137a = z10;
    }

    @SuppressLint({"HardwareIds"})
    public final void c(Context context, Map<String, String> map) {
        if (this.f9138b && i1.checkPermission("android.permission.ACCESS_WIFI_STATE", context)) {
            e eVar = new e(context);
            WifiInfo wifiInfo = eVar.f9167a;
            if (wifiInfo != null) {
                String bssid = wifiInfo.getBSSID();
                if (bssid == null) {
                    bssid = "";
                }
                int linkSpeed = wifiInfo.getLinkSpeed();
                int networkId = wifiInfo.getNetworkId();
                int rssi = wifiInfo.getRssi();
                String ssid = wifiInfo.getSSID();
                if (ssid == null) {
                    ssid = "";
                }
                String str = bssid + "," + ssid + "," + rssi + "," + networkId + "," + linkSpeed;
                map.put("wifi", str);
                c9.a("EnvironmentParamsDataProvider: ip - " + wifiInfo.getIpAddress());
                c9.a("EnvironmentParamsDataProvider: wifi - " + str);
            }
            List<ScanResult> list = eVar.f9168b;
            if (list == null) {
                return;
            }
            int iMin = Math.min(list.size(), 5);
            int i10 = 0;
            while (i10 < iMin) {
                ScanResult scanResult = list.get(i10);
                c9.a(scanResult.level + "");
                String str2 = scanResult.BSSID;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = scanResult.SSID;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str2 + "," + str3 + "," + scanResult.level;
                StringBuilder sb2 = new StringBuilder("wifi");
                i10++;
                sb2.append(i10);
                map.put(sb2.toString(), str4);
                c9.a("EnvironmentParamsDataProvider: wifi" + i10 + " - " + str4);
            }
        }
    }

    @Override // com.my.target.i1
    public void collectData(Context context) {
        z.b(new h.o(7, this, context));
    }
}
