package mg;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f14599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rg.a.InterfaceC0190a f14600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f14601c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f14602a;

        public a(boolean z10) {
            this.f14602a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0077 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x007f A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0089  */
        /* JADX WARN: Code duplicated, block: B:23:0x008b  */
        /* JADX WARN: Code duplicated, block: B:25:0x008e A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0091 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0099  */
        /* JADX WARN: Code duplicated, block: B:30:0x009c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:31:0x009d A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00a8 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00b0 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:10:0x005a, B:12:0x0065, B:17:0x0074, B:37:0x00b2, B:39:0x00b6, B:40:0x00c7, B:48:0x00f0, B:50:0x00f5, B:49:0x00f3, B:45:0x00e9, B:18:0x0077, B:20:0x007f, B:25:0x008e, B:26:0x0091, B:31:0x009d, B:33:0x00a5, B:34:0x00a8, B:36:0x00b0, B:42:0x00db), top: B:61:0x005a, inners: #1 }] */
        @Override // java.lang.Runnable
        public final void run() {
            int iA;
            boolean z10;
            boolean zIsMusicActive;
            boolean z11 = this.f14602a;
            k kVar = k.this;
            if (!z11) {
                rg.a.InterfaceC0190a interfaceC0190a = kVar.f14600b;
                if (interfaceC0190a != null) {
                    ((pg.b.a) interfaceC0190a).d(kVar.f14599a, new c2.e("AdmobOpenAd:Admob has not been inited or is initing", 1));
                    return;
                }
                return;
            }
            q qVar = kVar.f14601c;
            og.a aVar = qVar.f14621h;
            Activity activity = kVar.f14599a;
            Context applicationContext = activity.getApplicationContext();
            Bundle bundle = aVar.f15087b;
            if (bundle != null) {
                qVar.f14627n = bundle.getBoolean("ad_for_child");
                Bundle bundle2 = aVar.f15087b;
                qVar.f14622i = bundle2.getString("adx_id", "");
                qVar.f14623j = bundle2.getString("adh_id", "");
                qVar.f14624k = bundle2.getString("ads_id", "");
                qVar.f14625l = bundle2.getString("adc_id", "");
                qVar.f14626m = bundle2.getString("common_config", "");
                qVar.f14628o = bundle2.getBoolean("skip_init");
            }
            if (qVar.f14627n) {
                mg.a.f();
            }
            try {
                String str = aVar.f15086a;
                if (!TextUtils.isEmpty(qVar.f14622i)) {
                    if (tg.e.b(0, applicationContext, qVar.f14626m, "use_adx_id") == 1) {
                        str = qVar.f14622i;
                    } else if (TextUtils.isEmpty(qVar.f14625l)) {
                        iA = tg.e.a(applicationContext, qVar.f14626m);
                        if (iA != 1) {
                            if (iA == 2) {
                                str = qVar.f14624k;
                            }
                        } else if (!TextUtils.isEmpty(qVar.f14623j)) {
                            str = qVar.f14623j;
                        }
                    } else {
                        if (tg.e.b(0, applicationContext, qVar.f14626m, "use_adc_id") == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            str = qVar.f14625l;
                        } else {
                            iA = tg.e.a(applicationContext, qVar.f14626m);
                            if (iA != 1) {
                                if (iA == 2) {
                                    str = qVar.f14624k;
                                }
                            } else if (!TextUtils.isEmpty(qVar.f14623j)) {
                                str = qVar.f14623j;
                            }
                        }
                    }
                } else if (TextUtils.isEmpty(qVar.f14625l)) {
                    iA = tg.e.a(applicationContext, qVar.f14626m);
                    if (iA != 1) {
                        if (iA == 2 && !TextUtils.isEmpty(qVar.f14624k)) {
                            str = qVar.f14624k;
                        }
                    } else if (!TextUtils.isEmpty(qVar.f14623j)) {
                        str = qVar.f14623j;
                    }
                } else {
                    if (tg.e.b(0, applicationContext, qVar.f14626m, "use_adc_id") == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        str = qVar.f14625l;
                    } else {
                        iA = tg.e.a(applicationContext, qVar.f14626m);
                        if (iA != 1) {
                            if (iA == 2) {
                                str = qVar.f14624k;
                            }
                        } else if (!TextUtils.isEmpty(qVar.f14623j)) {
                            str = qVar.f14623j;
                        }
                    }
                }
                if (a.m.x) {
                    Log.e("ad_log", "AdmobOpenAd:id " + str);
                }
                qVar.f14629p = str;
                oa.e.a aVar2 = new oa.e.a();
                qVar.f14619f = new m(qVar, applicationContext);
                if (a.m.g0(applicationContext)) {
                    qVar.f14634v = true;
                } else {
                    try {
                        zIsMusicActive = ((AudioManager) applicationContext.getSystemService("audio")).isMusicActive();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        zIsMusicActive = false;
                    }
                    if (zIsMusicActive) {
                        qVar.f14634v = true;
                    } else {
                        qVar.f14634v = false;
                    }
                }
                mg.a.e(qVar.f14634v);
                qa.a.load(applicationContext, qVar.f14629p, new oa.e(aVar2), 1, qVar.f14619f);
                new Thread(new n(qVar, applicationContext, activity), "Open ad timeout").start();
            } catch (Throwable th3) {
                rg.a.InterfaceC0190a interfaceC0190a2 = qVar.f14618e;
                if (interfaceC0190a2 != null) {
                    ((pg.b.a) interfaceC0190a2).d(applicationContext, new c2.e("AdmobOpenAd:load exception, please check log", 1));
                }
                fd.b.C().getClass();
                fd.b.Q(th3);
            }
        }
    }

    public k(q qVar, Activity activity, pg.b.a aVar) {
        this.f14601c = qVar;
        this.f14599a = activity;
        this.f14600b = aVar;
    }

    @Override // mg.c
    public final void a(boolean z10) {
        fd.b.C().getClass();
        fd.b.O("AdmobOpenAd:Admob init " + z10);
        this.f14599a.runOnUiThread(new a(z10));
    }
}
