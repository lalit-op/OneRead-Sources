package mg;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f14573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rg.a.InterfaceC0190a f14574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f14575c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f14576a;

        public a(boolean z10) {
            this.f14576a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0030 A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:15:0x0038 A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:17:0x0042  */
        /* JADX WARN: Code duplicated, block: B:18:0x0044  */
        /* JADX WARN: Code duplicated, block: B:20:0x0047 A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052  */
        /* JADX WARN: Code duplicated, block: B:25:0x0055 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:26:0x0056 A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0061 A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0069 A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:5:0x0013, B:7:0x001e, B:12:0x002d, B:32:0x006b, B:34:0x006f, B:35:0x0080, B:43:0x00a2, B:45:0x00a7, B:44:0x00a5, B:40:0x009b, B:13:0x0030, B:15:0x0038, B:20:0x0047, B:21:0x004a, B:26:0x0056, B:28:0x005e, B:29:0x0061, B:31:0x0069, B:37:0x008d), top: B:58:0x0013, inners: #0 }] */
        @Override // java.lang.Runnable
        public final void run() {
            int iA;
            boolean z10;
            boolean zIsMusicActive;
            boolean z11 = this.f14576a;
            d dVar = d.this;
            if (!z11) {
                rg.a.InterfaceC0190a interfaceC0190a = dVar.f14574b;
                if (interfaceC0190a != null) {
                    ((pg.b.a) interfaceC0190a).d(dVar.f14573a, new c2.e("AdmobInterstitial:Admob has not been inited or is initing", 1));
                    return;
                }
                return;
            }
            h hVar = dVar.f14575c;
            og.a aVar = hVar.f14585f;
            Context applicationContext = dVar.f14573a.getApplicationContext();
            try {
                String str = aVar.f15086a;
                if (!TextUtils.isEmpty(hVar.f14588i)) {
                    if (tg.e.b(0, applicationContext, hVar.f14592m, "use_adx_id") == 1) {
                        str = hVar.f14588i;
                    } else if (TextUtils.isEmpty(hVar.f14591l)) {
                        iA = tg.e.a(applicationContext, hVar.f14592m);
                        if (iA != 1) {
                            if (iA == 2) {
                                str = hVar.f14590k;
                            }
                        } else if (!TextUtils.isEmpty(hVar.f14589j)) {
                            str = hVar.f14589j;
                        }
                    } else {
                        if (tg.e.b(0, applicationContext, hVar.f14592m, "use_adc_id") == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            str = hVar.f14591l;
                        } else {
                            iA = tg.e.a(applicationContext, hVar.f14592m);
                            if (iA != 1) {
                                if (iA == 2) {
                                    str = hVar.f14590k;
                                }
                            } else if (!TextUtils.isEmpty(hVar.f14589j)) {
                                str = hVar.f14589j;
                            }
                        }
                    }
                } else if (TextUtils.isEmpty(hVar.f14591l)) {
                    iA = tg.e.a(applicationContext, hVar.f14592m);
                    if (iA != 1) {
                        if (iA == 2 && !TextUtils.isEmpty(hVar.f14590k)) {
                            str = hVar.f14590k;
                        }
                    } else if (!TextUtils.isEmpty(hVar.f14589j)) {
                        str = hVar.f14589j;
                    }
                } else {
                    if (tg.e.b(0, applicationContext, hVar.f14592m, "use_adc_id") == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        str = hVar.f14591l;
                    } else {
                        iA = tg.e.a(applicationContext, hVar.f14592m);
                        if (iA != 1) {
                            if (iA == 2) {
                                str = hVar.f14590k;
                            }
                        } else if (!TextUtils.isEmpty(hVar.f14589j)) {
                            str = hVar.f14589j;
                        }
                    }
                }
                if (a.m.x) {
                    Log.e("ad_log", "AdmobInterstitial:id " + str);
                }
                hVar.f14594o = str;
                oa.e.a aVar2 = new oa.e.a();
                if (a.m.g0(applicationContext)) {
                    hVar.f14596q = true;
                } else {
                    try {
                        zIsMusicActive = ((AudioManager) applicationContext.getSystemService("audio")).isMusicActive();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        zIsMusicActive = false;
                    }
                    if (zIsMusicActive) {
                        hVar.f14596q = true;
                    } else {
                        hVar.f14596q = false;
                    }
                }
                mg.a.e(hVar.f14596q);
                za.a.load(applicationContext.getApplicationContext(), str, new oa.e(aVar2), new f(hVar, applicationContext));
            } catch (Throwable th3) {
                rg.a.InterfaceC0190a interfaceC0190a2 = hVar.f14584e;
                if (interfaceC0190a2 != null) {
                    ((pg.b.a) interfaceC0190a2).d(applicationContext, new c2.e("AdmobInterstitial:load exception, please check log", 1));
                }
                fd.b.C().getClass();
                fd.b.Q(th3);
            }
        }
    }

    public d(h hVar, Activity activity, pg.b.a aVar) {
        this.f14575c = hVar;
        this.f14573a = activity;
        this.f14574b = aVar;
    }

    @Override // mg.c
    public final void a(boolean z10) {
        this.f14573a.runOnUiThread(new a(z10));
    }
}
