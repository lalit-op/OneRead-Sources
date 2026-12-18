package pg;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.AdSDKNotificationListener;
import com.google.ads.ADRequestList;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import og.d;
import rg.c;
import tg.e;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends pg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f15367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public qg.a f15368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Activity f15369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f15370h = new a();

    public class a implements rg.a.InterfaceC0190a {
        public a() {
        }

        public final void a(Context context, d dVar) {
            b bVar = b.this;
            c cVar = bVar.f15367e;
            if (cVar != null && context != null) {
                tg.a aVarB = tg.a.b();
                if (aVarB.d == -1) {
                    aVarB.a();
                }
                if (aVarB.d != 0) {
                    tg.a aVarB2 = tg.a.b();
                    String strB = cVar.b();
                    aVarB2.getClass();
                    tg.a.c(context, strB, "click");
                }
            }
            if (bVar.f15368f != null) {
                dVar.d = bVar.a();
                bVar.f15368f.c(dVar);
            }
            if (bVar.f15366c) {
                e.f(context).edit().putInt("have_click_ad_times", e.f(context).getInt("have_click_ad_times", 0) + 1).apply();
            }
        }

        public final void b(Context context) {
            c cVar = b.this.f15367e;
            if (cVar == null || context == null) {
                return;
            }
            tg.a aVarB = tg.a.b();
            if (aVarB.f16339c == -1) {
                aVarB.a();
            }
            if (aVarB.f16339c == 1) {
                tg.a aVarB2 = tg.a.b();
                String strB = cVar.b();
                aVarB2.getClass();
                tg.a.c(context, strB, AdSDKNotificationListener.IMPRESSION_EVENT);
            }
        }

        public final void c(Context context, d dVar) {
            b bVar = b.this;
            c cVar = bVar.f15367e;
            if (cVar != null && context != null) {
                tg.a aVarB = tg.a.b();
                if (aVarB.f16338b == -1) {
                    aVarB.a();
                }
                if (aVarB.f16338b == 1) {
                    tg.a aVarB2 = tg.a.b();
                    String strB = cVar.b();
                    aVarB2.getClass();
                    tg.a.c(context, strB, "loaded");
                }
            }
            if (bVar.f15368f != null) {
                dVar.d = bVar.a();
                bVar.f15368f.b(dVar);
            }
        }

        public final void d(Context context, c2.e eVar) {
            fd.b bVarC = fd.b.C();
            String string = eVar.toString();
            bVarC.getClass();
            fd.b.O(string);
            b bVar = b.this;
            c cVar = bVar.f15367e;
            if (cVar != null) {
                String string2 = eVar.toString();
                if (context != null) {
                    tg.a aVarB = tg.a.b();
                    if (aVarB.f16340e == -1) {
                        aVarB.a();
                    }
                    if (aVarB.f16340e == 1) {
                        tg.a aVarB2 = tg.a.b();
                        aVarB2.getClass();
                        tg.a.c(context, cVar.b(), "failed:" + string2);
                    }
                }
            }
            bVar.e(bVar.b());
        }
    }

    public final og.c b() {
        ADRequestList aDRequestList = this.f15364a;
        if (aDRequestList == null || aDRequestList.size() <= 0 || this.f15365b >= this.f15364a.size()) {
            return null;
        }
        og.c cVar = this.f15364a.get(this.f15365b);
        this.f15365b++;
        return cVar;
    }

    public final void c(Activity activity, ADRequestList aDRequestList) {
        this.f15369g = activity;
        Context applicationContext = activity.getApplicationContext();
        int i10 = 1;
        this.f15366c = true;
        this.d = "";
        if (aDRequestList.getADListener() == null) {
            throw new IllegalArgumentException("InterstitialAD:requestList.getADListener() == null, please check.");
        }
        if (!(aDRequestList.getADListener() instanceof qg.a)) {
            throw new IllegalArgumentException("InterstitialAD:requestList.getADListener() type error, please check.");
        }
        boolean z10 = false;
        this.f15365b = 0;
        this.f15368f = (qg.a) aDRequestList.getADListener();
        this.f15364a = aDRequestList;
        wg.b bVarC = wg.b.c();
        bVarC.getClass();
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) applicationContext.getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j10 = memoryInfo.availMem;
            fd.b.C().getClass();
            fd.b.O("free memory:" + ((j10 / 1024.0f) / 1024.0f));
            if (wg.b.f18656c == -1) {
                wg.b.f18656c = e.b(100, applicationContext, null, "low_memory_value");
                fd.b bVarC2 = fd.b.C();
                String str = "low_memory_percent:" + wg.b.f18656c;
                bVarC2.getClass();
                fd.b.O(str);
            }
            if (j10 <= wg.b.f18656c * 1024 * 1024) {
                long jE = bVarC.e();
                fd.b.C().getClass();
                fd.b.O("total memory:" + ((jE / 1024.0f) / 1024.0f));
                if (jE != 0) {
                    double d = (j10 / jE) * 100.0d;
                    if (wg.b.f18655b == -1) {
                        wg.b.f18655b = e.b(5, applicationContext, null, "low_memory_percent");
                        fd.b bVarC3 = fd.b.C();
                        String str2 = "low_memory_percent:" + wg.b.f18655b;
                        bVarC3.getClass();
                        fd.b.O(str2);
                    }
                    if (d < wg.b.f18655b) {
                        z10 = true;
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (z10) {
            d(new c2.e("Free RAM Low, can't load ads.", i10));
        } else {
            e(b());
        }
    }

    public final void d(c2.e eVar) {
        qg.a aVar = this.f15368f;
        if (aVar != null) {
            aVar.a(eVar);
        }
        this.f15368f = null;
        this.f15369g = null;
    }

    public final void e(og.c cVar) {
        c2.e eVar;
        boolean z10;
        Activity activity = this.f15369g;
        int i10 = 1;
        if (activity == null) {
            eVar = new c2.e("Context/Activity == null", i10);
        } else {
            Context applicationContext = activity.getApplicationContext();
            if (cVar != null) {
                if (this.f15366c) {
                    long j10 = e.f(applicationContext).getLong("last_start_click_ad_time", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Locale locale = Locale.ENGLISH;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", locale);
                    Date date = new Date();
                    date.setTime(j10);
                    String str = simpleDateFormat.format(date);
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd", locale);
                    Date date2 = new Date();
                    date2.setTime(jCurrentTimeMillis);
                    if (str.equals(simpleDateFormat2.format(date2))) {
                        z10 = e.f(applicationContext).getInt("have_click_ad_times", 0) >= (!TextUtils.isEmpty(this.d) ? e.b(10, applicationContext, this.d, "ad_click_times") : e.b(10, applicationContext, null, "ad_click_times"));
                    } else {
                        e.f(applicationContext).edit().putInt("have_click_ad_times", 0).apply();
                        e.f(applicationContext).edit().putLong("last_start_click_ad_time", System.currentTimeMillis()).apply();
                    }
                }
                if (!z10) {
                    String str2 = cVar.f15091a;
                    if (str2 != null) {
                        try {
                            c cVar2 = this.f15367e;
                            if (cVar2 != null) {
                                cVar2.a(this.f15369g);
                            }
                            c cVar3 = (c) Class.forName(str2).newInstance();
                            this.f15367e = cVar3;
                            cVar3.d(this.f15369g, cVar, this.f15370h);
                            c cVar4 = this.f15367e;
                            if (cVar4 != null && applicationContext != null) {
                                tg.a aVarB = tg.a.b();
                                if (aVarB.f16337a == -1) {
                                    aVarB.a();
                                }
                                if (aVarB.f16337a == 1) {
                                    tg.a aVarB2 = tg.a.b();
                                    String strB = cVar4.b();
                                    aVarB2.getClass();
                                    tg.a.c(applicationContext, strB, "request");
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            d(new c2.e("ad type or ad request config set error, please check.", i10));
                            return;
                        }
                    }
                    return;
                }
            }
            eVar = new c2.e("load all request, but no ads return", i10);
        }
        d(eVar);
    }
}
