package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.my.target.e6;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.r6;
import com.my.target.v5;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1569c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3) {
        this.f1567a = i10;
        this.f1568b = obj;
        this.f1569c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1567a;
        Object obj = this.d;
        Object obj2 = this.f1569c;
        Object obj3 = this.f1568b;
        switch (i10) {
            case 0:
                final d dVar = (d) obj3;
                lh.a aVar = (lh.a) obj2;
                final a aVar2 = (a) obj;
                kotlin.jvm.internal.f.f(dVar, fd.b.t("EGgkc0Aw", "DCNWvLxr"));
                kotlin.jvm.internal.f.f(aVar, fd.b.t("VnQPc2s=", "mw09XsCr"));
                kotlin.jvm.internal.f.f(aVar2, fd.b.t("QGMsbAhiLGNr", "4IAr6soC"));
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = fd.b.t("F3QschBTKGFCYyUg", "E4F1yudi") + jCurrentTimeMillis;
                String str2 = dVar.f1573a;
                Log.d(str2, str);
                final boolean zBooleanValue = ((Boolean) aVar.invoke()).booleanValue();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                eh.c cVar = dVar.f1575c;
                ((Handler) cVar.getValue()).removeCallbacksAndMessages(null);
                AtomicLong atomicLong = dVar.f1582k;
                long j10 = jCurrentTimeMillis2 - atomicLong.get();
                long j11 = dVar.f1581j;
                long j12 = j10 > j11 ? 0L : j11 - (jCurrentTimeMillis2 - atomicLong.get());
                Log.d(str2, fd.b.t("F2UscgdoGWldZSA=", "lp2CnYdz") + (jCurrentTimeMillis2 - jCurrentTimeMillis) + fd.b.t("UmQLbAR5IA==", "A5zKoVEP") + j12 + fd.b.t("cmVZZCdpPWUg", "ClR7sPCo") + jCurrentTimeMillis2);
                ((Handler) cVar.getValue()).postDelayed(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        String str4;
                        String strT = fd.b.t("BmgHc0Ew", "SavTrE9b");
                        d dVar2 = dVar;
                        kotlin.jvm.internal.f.f(dVar2, strT);
                        String strT2 = fd.b.t("SmMPbCRiB2Nr", "49nnHfIp");
                        a aVar3 = aVar2;
                        kotlin.jvm.internal.f.f(aVar3, strT2);
                        dVar2.f1577f.run();
                        boolean z10 = dVar2.f1579h;
                        boolean z11 = zBooleanValue;
                        if (!z10 || z11) {
                            if (dVar2.f1578g) {
                                str3 = "GmEdIBdlKXU8dFhiJnRIZFZzRnIseShkIQ==";
                                str4 = "e5lVLDxk";
                            } else {
                                aVar3.a(z11);
                            }
                            dVar2.d = false;
                        }
                        str3 = "G3NOdAByN2k+YQxpPG4h";
                        str4 = "I5XCKw44";
                        Log.d(dVar2.f1573a, fd.b.t(str3, str4));
                        dVar2.d = false;
                    }
                }, j12);
                break;
            case 1:
                rd.g gVar = (rd.g) obj3;
                gVar.getClass();
                gVar.f15875a.execute(new com.drojian.pdfedit.relation.ui.base.a(6, (Runnable) obj2, (rd.h.b) obj));
                break;
            case 2:
                ((r6) obj3).a((e6) obj2, (Context) obj);
                break;
            default:
                NativePromoBanner nativePromoBanner = (NativePromoBanner) obj2;
                Context context = (Context) obj;
                v5.a(v5.a((String) obj3, nativePromoBanner.getNavigationType(), nativePromoBanner.getTitle(), nativePromoBanner.getCtaText(), nativePromoBanner.getDomain(), nativePromoBanner.getAgeRestrictions(), nativePromoBanner.getDisclaimer(), nativePromoBanner.getDescription(), nativePromoBanner.getRating(), nativePromoBanner.getVotes(), nativePromoBanner.hasVideo(), context), context);
                break;
        }
    }
}
