package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.internal.ads.zzapw;
import com.google.android.gms.internal.ads.zzapx;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbap;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbcd;
import com.google.android.gms.internal.ads.zzbrr;
import com.google.android.gms.internal.ads.zzbsa;
import com.google.android.gms.internal.ads.zzbxo;
import com.google.android.gms.internal.ads.zzbxq;
import com.google.android.gms.internal.ads.zzbxv;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzcgd;
import com.google.android.gms.internal.ads.zzctx;
import com.google.android.gms.internal.ads.zzczz;
import com.google.android.gms.internal.ads.zzdlf;
import com.google.android.gms.internal.ads.zzdpd;
import com.google.android.gms.internal.ads.zzdpn;
import com.google.android.gms.internal.ads.zzeyv;
import com.google.android.gms.internal.ads.zzezt;
import com.google.android.gms.internal.ads.zzfeb;
import com.google.android.gms.internal.ads.zzfec;
import com.google.android.gms.internal.ads.zzfen;
import com.google.android.gms.internal.ads.zzfep;
import com.google.android.gms.internal.ads.zzfff;
import com.google.android.gms.internal.ads.zzfnj;
import com.google.android.gms.internal.ads.zzfoj;
import com.google.android.gms.internal.ads.zzftq;
import com.google.android.gms.internal.ads.zzfua;
import com.google.android.gms.internal.ads.zzfuj;
import com.google.android.gms.internal.ads.zzfut;
import com.google.android.gms.internal.ads.zzfuu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import wa.e4;
import wa.t2;
import wa.z3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends zzbxq {
    public static final ArrayList D = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    public static final ArrayList E = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    public static final ArrayList F = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    public static final ArrayList G = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public final ArrayList A;
    public final ArrayList B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzcgd f7100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f7101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzapw f7102c;
    public final zzezt d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zzfuu f7104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScheduledExecutorService f7105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zzbsa f7106h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f7110l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final zzdpn f7111m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final zzfff f7112n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f7113o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f7114p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f7115q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f7116r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f7117s;
    public final String t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final zzbzg f7119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f7120w;
    public final String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f7121y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f7122z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public zzdpd f7103e = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Point f7107i = new Point();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Point f7108j = new Point();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f7109k = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicInteger f7118u = new AtomicInteger(0);
    public final zzfuu C = zzbzn.zze;

    public c(zzcgd zzcgdVar, Context context, zzapw zzapwVar, zzezt zzeztVar, zzfuu zzfuuVar, ScheduledExecutorService scheduledExecutorService, zzdpn zzdpnVar, zzfff zzfffVar, zzbzg zzbzgVar) {
        ArrayList arrayListO;
        this.f7100a = zzcgdVar;
        this.f7101b = context;
        this.f7102c = zzapwVar;
        this.d = zzeztVar;
        this.f7104f = zzfuuVar;
        this.f7105g = scheduledExecutorService;
        this.f7110l = zzcgdVar.zzm();
        this.f7111m = zzdpnVar;
        this.f7112n = zzfffVar;
        this.f7119v = zzbzgVar;
        zzbaj zzbajVar = zzbar.zzgO;
        wa.u uVar = wa.u.d;
        this.f7113o = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        zzbaj zzbajVar2 = zzbar.zzgN;
        zzbap zzbapVar = uVar.f17802c;
        this.f7114p = ((Boolean) zzbapVar.zzb(zzbajVar2)).booleanValue();
        this.f7115q = ((Boolean) zzbapVar.zzb(zzbar.zzgP)).booleanValue();
        this.f7116r = ((Boolean) zzbapVar.zzb(zzbar.zzgR)).booleanValue();
        this.f7117s = (String) zzbapVar.zzb(zzbar.zzgQ);
        this.t = (String) zzbapVar.zzb(zzbar.zzgS);
        this.x = (String) zzbapVar.zzb(zzbar.zzgT);
        if (((Boolean) zzbapVar.zzb(zzbar.zzgU)).booleanValue()) {
            this.f7121y = O((String) zzbapVar.zzb(zzbar.zzgV));
            this.f7122z = O((String) zzbapVar.zzb(zzbar.zzgW));
            this.A = O((String) zzbapVar.zzb(zzbar.zzgX));
            arrayListO = O((String) zzbapVar.zzb(zzbar.zzgY));
        } else {
            this.f7121y = D;
            this.f7122z = E;
            this.A = F;
            arrayListO = G;
        }
        this.B = arrayListO;
    }

    public static boolean M(Uri uri, ArrayList arrayList, ArrayList arrayList2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host == null || path == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (path.contains((String) it.next())) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (host.endsWith((String) it2.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final Uri N(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i10 = iIndexOf + 1;
        return Uri.parse(string.substring(0, i10) + str + "=" + str2 + "&" + string.substring(i10));
    }

    public static final ArrayList O(String str) {
        String[] strArrSplit = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!zzfoj.zzd(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static zzfen P(zzfut zzfutVar, zzbxv zzbxvVar) {
        if (!zzfep.zza() || !((Boolean) zzbcd.zze.zze()).booleanValue()) {
            return null;
        }
        try {
            zzfen zzfenVarZzb = ((x) zzfuj.zzo(zzfutVar)).zzb();
            zzfenVarZzb.zzd(new ArrayList(Collections.singletonList(zzbxvVar.zzb)));
            z3 z3Var = zzbxvVar.zzd;
            zzfenVarZzb.zzb(z3Var == null ? "" : z3Var.f17838p);
            return zzfenVarZzb;
        } catch (ExecutionException e4) {
            va.q.B.f17163g.zzu(e4, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }

    public static void r(c cVar, String str, String str2, zzdpd zzdpdVar) {
        zzbaj zzbajVar = zzbar.zzgz;
        wa.u uVar = wa.u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzgF)).booleanValue()) {
                zzbzn.zza.execute(new y(0, cVar, str, str2, zzdpdVar));
            } else {
                cVar.f7110l.a(str, str2, zzdpdVar);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    public final x I(Context context, String str, String str2, e4 e4Var, z3 z3Var) {
        e4 e4Var2;
        byte b10;
        zzeyv zzeyvVar = new zzeyv();
        if ("REWARDED".equals(str2)) {
            zzeyvVar.zzo().zza(2);
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            zzeyvVar.zzo().zza(3);
        }
        w wVarZzn = this.f7100a.zzn();
        zzctx zzctxVar = new zzctx();
        zzctxVar.zzd(context);
        zzeyvVar.zzs(str == null ? "adUnitId" : str);
        zzeyvVar.zzE(z3Var == null ? new z3(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null) : z3Var);
        if (e4Var == null) {
            switch (str2) {
                case "NATIVE":
                    b10 = 3;
                    break;
                case "APP_OPEN_AD":
                    b10 = 4;
                    break;
                case "REWARDED":
                    b10 = 1;
                    break;
                case "REWARDED_INTERSTITIAL":
                    b10 = 2;
                    break;
                case "BANNER":
                    b10 = 0;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                e4Var2 = new e4(oa.f.f15036h, context);
            } else if (b10 == 1 || b10 == 2) {
                e4Var2 = new e4("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
            } else if (b10 != 3) {
                e4Var2 = b10 != 4 ? new e4() : e4.s();
            } else {
                e4Var2 = e4.t();
            }
        } else {
            e4Var2 = e4Var;
        }
        zzeyvVar.zzr(e4Var2);
        zzeyvVar.zzx(true);
        zzctxVar.zzh(zzeyvVar.zzG());
        wVarZzn.zza(zzctxVar.zzi());
        e eVar = new e();
        eVar.f7135a = str2;
        wVarZzn.zzb(new f(eVar));
        new zzczz();
        x xVarZzc = wVarZzn.zzc();
        this.f7103e = xVarZzc.zza();
        return xVarZzc;
    }

    public final zzfut J(final String str) {
        final zzdlf[] zzdlfVarArr = new zzdlf[1];
        zzfut zzfutVarZza = this.d.zza();
        zzftq zzftqVar = new zzftq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.b0
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) throws JSONException {
                zzdlf zzdlfVar = (zzdlf) obj;
                c cVar = this.f7097a;
                cVar.getClass();
                zzdlfVarArr[0] = zzdlfVar;
                Context context = cVar.f7101b;
                zzbsa zzbsaVar = cVar.f7106h;
                Map map = zzbsaVar.zzb;
                JSONObject jSONObjectC = ya.k0.c(context, map, map, zzbsaVar.zza, null);
                JSONObject jSONObjectF = ya.k0.f(cVar.f7101b, cVar.f7106h.zza);
                JSONObject jSONObjectE = ya.k0.e(cVar.f7106h.zza);
                JSONObject jSONObjectD = ya.k0.d(cVar.f7101b, cVar.f7106h.zza);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("asset_view_signal", jSONObjectC);
                jSONObject.put("ad_view_signal", jSONObjectF);
                jSONObject.put("scroll_view_signal", jSONObjectE);
                jSONObject.put("lock_screen_signal", jSONObjectD);
                String str2 = str;
                if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str2)) {
                    jSONObject.put("click_signal", ya.k0.b(null, cVar.f7101b, cVar.f7108j, cVar.f7107i));
                }
                return zzdlfVar.zzd(str2, jSONObject);
            }
        };
        zzfuu zzfuuVar = this.f7104f;
        zzfut zzfutVarZzm = zzfuj.zzm(zzfutVarZza, zzftqVar, zzfuuVar);
        zzfutVarZzm.zzc(new c0(0, this, zzdlfVarArr), zzfuuVar);
        return zzfuj.zze(zzfuj.zzl((zzfua) zzfuj.zzn(zzfua.zzv(zzfutVarZzm), ((Integer) wa.u.d.f17802c.zzb(zzbar.zzhe)).intValue(), TimeUnit.MILLISECONDS, this.f7105g), new zzfnj() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.z
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                ArrayList arrayList = c.D;
                return ((JSONObject) obj).optString("nas");
            }
        }, zzfuuVar), Exception.class, new zzfnj() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.a0
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                ArrayList arrayList = c.D;
                zzbza.zzh("", (Exception) obj);
                return null;
            }
        }, zzfuuVar);
    }

    public final void K(List list, final sb.a aVar, zzbrr zzbrrVar, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        zzfut zzfutVarZzm;
        Map map;
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzhd)).booleanValue()) {
            zzbza.zzj("The updating URL feature is not enabled.");
            try {
                zzbrrVar.zze("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e4) {
                zzbza.zzh("", e4);
                return;
            }
        }
        Iterator it = list.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f7122z;
            arrayList2 = this.f7121y;
            if (!zHasNext) {
                break;
            } else if (M((Uri) it.next(), arrayList2, arrayList)) {
                i10++;
            }
        }
        if (i10 > 1) {
            zzbza.zzj("Multiple google urls found: ".concat(String.valueOf(list)));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final Uri uri = (Uri) it2.next();
            if (M(uri, arrayList2, arrayList)) {
                Callable callable = new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.h0
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws Exception {
                        Uri uriZza = uri;
                        sb.a aVar2 = aVar;
                        c cVar = this.f7145a;
                        cVar.getClass();
                        try {
                            uriZza = cVar.f7102c.zza(uriZza, cVar.f7101b, (View) sb.b.I(aVar2), null);
                        } catch (zzapx e10) {
                            zzbza.zzk("", e10);
                        }
                        if (uriZza.getQueryParameter("ms") != null) {
                            return uriZza;
                        }
                        throw new Exception("Failed to append spam signals to click url.");
                    }
                };
                zzfuu zzfuuVar = this.f7104f;
                zzfut zzfutVarZzb = zzfuuVar.zzb(callable);
                zzbsa zzbsaVar = this.f7106h;
                if ((zzbsaVar == null || (map = zzbsaVar.zzb) == null || map.isEmpty()) ? false : true) {
                    zzfutVarZzm = zzfuj.zzm(zzfutVarZzb, new zzftq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.i0
                        @Override // com.google.android.gms.internal.ads.zzftq
                        public final zzfut zza(Object obj) {
                            final Uri uri2 = (Uri) obj;
                            c cVar = this.f7149a;
                            return zzfuj.zzl(cVar.J("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzfnj() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.d0
                                @Override // com.google.android.gms.internal.ads.zzfnj
                                public final Object apply(Object obj2) {
                                    String str = (String) obj2;
                                    boolean zIsEmpty = TextUtils.isEmpty(str);
                                    Uri uri3 = uri2;
                                    return !zIsEmpty ? c.N(uri3, "nas", str) : uri3;
                                }
                            }, cVar.f7104f);
                        }
                    }, zzfuuVar);
                } else {
                    zzbza.zzi("Asset view map is empty.");
                    zzfutVarZzm = zzfutVarZzb;
                }
            } else {
                zzbza.zzj("Not a Google URL: ".concat(String.valueOf(uri)));
                zzfutVarZzm = zzfuj.zzh(uri);
            }
            arrayList3.add(zzfutVarZzm);
        }
        zzfuj.zzq(zzfuj.zzd(arrayList3), new n0(this, zzbrrVar, z10), this.f7100a.zzA());
    }

    public final void L(final List list, final sb.a aVar, zzbrr zzbrrVar, boolean z10) {
        Map map;
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzhd)).booleanValue()) {
            try {
                zzbrrVar.zze("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e4) {
                zzbza.zzh("", e4);
                return;
            }
        }
        Callable callable = new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.j0
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                c cVar = this.f7153a;
                zzapw zzapwVar = cVar.f7102c;
                String strZzh = zzapwVar.zzc() != null ? zzapwVar.zzc().zzh(cVar.f7101b, (View) sb.b.I(aVar), null) : "";
                if (TextUtils.isEmpty(strZzh)) {
                    throw new Exception("Failed to get view signals.");
                }
                ArrayList arrayList = new ArrayList();
                for (Uri uriN : list) {
                    if (c.M(uriN, cVar.A, cVar.B)) {
                        uriN = c.N(uriN, "ms", strZzh);
                    } else {
                        zzbza.zzj("Not a Google URL: ".concat(String.valueOf(uriN)));
                    }
                    arrayList.add(uriN);
                }
                if (arrayList.isEmpty()) {
                    throw new Exception("Empty impression URLs result.");
                }
                return arrayList;
            }
        };
        zzfuu zzfuuVar = this.f7104f;
        zzfut zzfutVarZzb = zzfuuVar.zzb(callable);
        zzbsa zzbsaVar = this.f7106h;
        if ((zzbsaVar == null || (map = zzbsaVar.zzb) == null || map.isEmpty()) ? false : true) {
            zzfutVarZzb = zzfuj.zzm(zzfutVarZzb, new zzftq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.k0
                @Override // com.google.android.gms.internal.ads.zzftq
                public final zzfut zza(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final c cVar = this.f7157a;
                    return zzfuj.zzl(cVar.J("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzfnj() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.e0
                        @Override // com.google.android.gms.internal.ads.zzfnj
                        public final Object apply(Object obj2) {
                            String str = (String) obj2;
                            c cVar2 = cVar;
                            cVar2.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            for (Uri uriN : arrayList) {
                                if (c.M(uriN, cVar2.A, cVar2.B) && !TextUtils.isEmpty(str)) {
                                    uriN = c.N(uriN, "nas", str);
                                }
                                arrayList2.add(uriN);
                            }
                            return arrayList2;
                        }
                    }, cVar.f7104f);
                }
            }, zzfuuVar);
        } else {
            zzbza.zzi("Asset view map is empty.");
        }
        zzfuj.zzq(zzfutVarZzb, new m0(this, zzbrrVar, z10), this.f7100a.zzA());
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zze(sb.a aVar, zzbxv zzbxvVar, zzbxo zzbxoVar) {
        zzfut zzfutVarZzh;
        zzfut zzfutVarZzc;
        Context context = (Context) sb.b.I(aVar);
        this.f7101b = context;
        zzfec zzfecVarZza = zzfeb.zza(context, 22);
        zzfecVarZza.zzh();
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzjr)).booleanValue()) {
            zzfuu zzfuuVar = zzbzn.zza;
            zzfutVarZzh = zzfuuVar.zzb(new f0(0, this, zzbxvVar));
            zzfutVarZzc = zzfuj.zzm(zzfutVarZzh, new zzftq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.g0
                @Override // com.google.android.gms.internal.ads.zzftq
                public final zzfut zza(Object obj) {
                    return ((x) obj).zzc();
                }
            }, zzfuuVar);
        } else {
            x xVarI = I(this.f7101b, zzbxvVar.zza, zzbxvVar.zzb, zzbxvVar.zzc, zzbxvVar.zzd);
            zzfutVarZzh = zzfuj.zzh(xVarI);
            zzfutVarZzc = xVarI.zzc();
        }
        va.q.B.f17166j.getClass();
        zzfuj.zzq(zzfutVarZzc, new l0(this, zzfutVarZzh, zzbxvVar, zzbxoVar, zzfecVarZza, System.currentTimeMillis()), this.f7100a.zzA());
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzf(zzbsa zzbsaVar) {
        this.f7106h = zzbsaVar;
        this.d.zzc(1);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzg(List list, sb.a aVar, zzbrr zzbrrVar) {
        K(list, aVar, zzbrrVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzh(List list, sb.a aVar, zzbrr zzbrrVar) {
        L(list, aVar, zzbrrVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    @SuppressLint({"AddJavascriptInterface"})
    public final void zzi(sb.a aVar) {
        zzbaj zzbajVar = zzbar.zziE;
        wa.u uVar = wa.u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziF)).booleanValue()) {
                if (!((Boolean) uVar.f17802c.zzb(zzbar.zziI)).booleanValue()) {
                    zzfuj.zzq(((Boolean) uVar.f17802c.zzb(zzbar.zzjr)).booleanValue() ? zzfuj.zzk(new l8.c(this), zzbzn.zza) : I(this.f7101b, null, AdFormat.BANNER.name(), null, null).zzc(), new c2.a(this), this.f7100a.zzA());
                }
            }
            WebView webView = (WebView) sb.b.I(aVar);
            if (webView == null) {
                zzbza.zzg("The webView cannot be null.");
                return;
            }
            Set set = this.f7109k;
            if (set.contains(webView)) {
                zzbza.zzi("This webview has already been registered.");
                return;
            }
            set.add(webView);
            webView.addJavascriptInterface(new a(webView, this.f7102c, this.f7111m, this.f7112n), "gmaSdk");
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziL)).booleanValue()) {
                this.C.execute(new t2(this, webView));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzj(sb.a aVar) {
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzhd)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) sb.b.I(aVar);
            zzbsa zzbsaVar = this.f7106h;
            View view = zzbsaVar == null ? null : zzbsaVar.zza;
            int[] iArr = new int[2];
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            this.f7107i = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
            if (motionEvent.getAction() == 0) {
                this.f7108j = this.f7107i;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            Point point = this.f7107i;
            motionEventObtain.setLocation(point.x, point.y);
            this.f7102c.zzd(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzk(List list, sb.a aVar, zzbrr zzbrrVar) {
        K(list, aVar, zzbrrVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzl(List list, sb.a aVar, zzbrr zzbrrVar) {
        L(list, aVar, zzbrrVar, false);
    }
}
