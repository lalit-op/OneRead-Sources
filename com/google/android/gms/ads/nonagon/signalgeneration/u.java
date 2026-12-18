package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.zzdpd;
import com.google.android.gms.internal.ads.zzdpn;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import wb.d7;
import wb.f6;
import wb.g6;
import wb.j6;
import wb.m5;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7196c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7197e;

    public /* synthetic */ u(zzdpn zzdpnVar, zzdpd zzdpdVar, String str, Pair[] pairArr) {
        this.f7194a = 0;
        this.f7196c = zzdpnVar;
        this.d = zzdpdVar;
        this.f7195b = str;
        this.f7197e = pairArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7194a;
        String str = this.f7195b;
        Object obj = this.f7197e;
        Object obj2 = this.d;
        Object obj3 = this.f7196c;
        switch (i10) {
            case 0:
                zzdpn zzdpnVar = (zzdpn) obj3;
                zzdpd zzdpdVar = (zzdpd) obj2;
                Pair[] pairArr = (Pair[]) obj;
                Map mapZzc = zzdpdVar == null ? zzdpnVar.zzc() : zzdpdVar.zza();
                if (!TextUtils.isEmpty("action") && !TextUtils.isEmpty(str)) {
                    mapZzc.put("action", str);
                }
                for (Pair pair : pairArr) {
                    String str2 = (String) pair.first;
                    String str3 = (String) pair.second;
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                        mapZzc.put(str2, str3);
                    }
                }
                zzdpnVar.zze(mapZzc);
                break;
            case 1:
            default:
                j6 j6VarP = ((AppMeasurementDynamiteService) obj).f7387a.p();
                j6VarP.b();
                j6VarP.c();
                j6VarP.o(new g6(j6VarP, this.f7195b, (String) obj2, j6VarP.l(false), (zzcf) obj3));
                break;
            case 2:
                j6 j6VarP2 = ((m5) obj).f18367a.p();
                j6VarP2.b();
                j6VarP2.c();
                j6VarP2.o(new f6(j6VarP2, (AtomicReference) obj3, this.f7195b, (String) obj2, j6VarP2.l(false)));
                break;
            case 3:
                k2.c cVar = (k2.c) obj;
                ((qb.e) ((d7) cVar.f13208a).zzax()).getClass();
                wb.s sVarL0 = ((d7) cVar.f13208a).L().l0((String) obj3, (Bundle) obj2, "auto", System.currentTimeMillis(), false);
                d7 d7Var = (d7) cVar.f13208a;
                com.google.android.gms.common.internal.l.h(sVarL0);
                d7Var.f(sVarL0, str);
                break;
        }
    }

    public u(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2) {
        this.f7194a = 4;
        this.f7197e = appMeasurementDynamiteService;
        this.f7196c = zzcfVar;
        this.f7195b = str;
        this.d = str2;
    }

    public u(k2.c cVar, String str, Bundle bundle) {
        this.f7194a = 3;
        this.f7197e = cVar;
        this.f7195b = str;
        this.f7196c = "_err";
        this.d = bundle;
    }

    public u(m5 m5Var, AtomicReference atomicReference, String str, String str2) {
        this.f7194a = 2;
        this.f7197e = m5Var;
        this.f7196c = atomicReference;
        this.f7195b = str;
        this.d = str2;
    }
}
