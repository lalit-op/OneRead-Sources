package mg;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.internal.ads.zzbza;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import wa.h1;
import wa.o3;
import wa.w2;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14563a = b.class.getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f14564b = i.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f14565c = j.class.getName();
    public static final String d = h.class.getName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f14566e = r.class.getName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f14567f = q.class.getName();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f14568g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f14569h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList<c> f14570i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f14571j = -1;

    /* JADX INFO: renamed from: mg.a$a, reason: collision with other inner class name */
    public class C0165a implements ua.b {
        public C0165a(Context context) {
        }

        @Override // ua.b
        public final void a() {
            a.f14568g = false;
            a.f14569h = true;
            a.c(true);
        }
    }

    public static synchronized void a(c cVar) {
        ArrayList<c> arrayList = f14570i;
        if (arrayList != null) {
            if (arrayList.size() >= 5) {
                arrayList.get(0).a(false);
                arrayList.remove(0);
            }
            arrayList.add(cVar);
        }
    }

    public static void b(Context context, boolean z10, c cVar) {
        if ((z10 && !a.m.g0(context)) || f14569h) {
            cVar.a(true);
            return;
        }
        if (f14568g) {
            a(cVar);
            return;
        }
        f14568g = true;
        a(cVar);
        try {
            MobileAds.a(context, new C0165a(context));
        } catch (Throwable th2) {
            th2.printStackTrace();
            f14568g = false;
            c(false);
        }
    }

    public static synchronized void c(boolean z10) {
        try {
            ArrayList<c> arrayList = f14570i;
            if (arrayList != null) {
                for (c cVar : arrayList) {
                    if (cVar != null) {
                        cVar.a(z10);
                    }
                }
                f14570i.clear();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void d(Context context, oa.g gVar, String str, String str2, String str3, String str4) {
        try {
            if (f14571j == -1) {
                f14571j = TextUtils.isEmpty(str4) ? tg.e.b(0, context, null, "closePaidEvent") : tg.e.b(0, context, str4, "closePaidEvent");
            }
            if (f14571j == 0) {
                Bundle bundle = new Bundle();
                bundle.putDouble("value", gVar.f15053b / 1000000.0d);
                bundle.putString("currency", "USD");
                bundle.putString("adUnitId", str);
                bundle.putString("format", str3);
                bundle.putString("precisionType", String.valueOf(gVar.f15052a));
                bundle.putString("adNetwork", str2);
                FirebaseAnalytics.getInstance(context).f8388a.zzy("Ad_Impression_Revenue", bundle);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void e(boolean z10) {
        try {
            fd.b.C().getClass();
            fd.b.O("Admob updateMuteStatus:" + z10);
            if (f14569h) {
                w2 w2VarB = w2.b();
                synchronized (w2VarB.f17813e) {
                    com.google.android.gms.common.internal.l.j("MobileAds.initialize() must be called prior to setting app muted state.", w2VarB.f17814f != null);
                    try {
                        w2VarB.f17814f.zzp(z10);
                    } catch (RemoteException e4) {
                        zzbza.zzh("Unable to set app mute state.", e4);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void f() {
        oa.p pVar = w2.b().f17815g;
        pVar.getClass();
        oa.p.a aVar = new oa.p.a();
        aVar.b(pVar.f15058a);
        int i10 = pVar.f15059b;
        if (i10 == -1 || i10 == 0 || i10 == 1) {
            aVar.f15062b = i10;
        } else {
            zzbza.zzj("Invalid value passed to setTagForUnderAgeOfConsent: " + i10);
        }
        aVar.a(pVar.f15060c);
        List list = pVar.d;
        ArrayList arrayList = aVar.d;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        aVar.b(1);
        aVar.a("G");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = aVar.d;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        int i11 = aVar.f15061a;
        int i12 = aVar.f15062b;
        oa.p pVar2 = new oa.p(i11, i12, aVar.f15063c, aVar.d);
        w2 w2VarB = w2.b();
        w2VarB.getClass();
        synchronized (w2VarB.f17813e) {
            oa.p pVar3 = w2VarB.f17815g;
            w2VarB.f17815g = pVar2;
            h1 h1Var = w2VarB.f17814f;
            if (h1Var != null && (pVar3.f15058a != i11 || pVar3.f15059b != i12)) {
                try {
                    h1Var.zzu(new o3(pVar2));
                } catch (RemoteException e4) {
                    zzbza.zzh("Unable to set request configuration parcel.", e4);
                }
            }
        }
    }
}
