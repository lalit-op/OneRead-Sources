package a5;

import android.content.Context;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.v5;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import wd.j0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f146c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n(int i10, Object obj, Object obj2, Object obj3) {
        this.f144a = i10;
        this.f145b = obj;
        this.f146c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f144a;
        Object obj = this.d;
        Object obj2 = this.f146c;
        Object obj3 = this.f145b;
        switch (i10) {
            case 0:
                ((p) obj3).getClass();
                ((d5.d) obj2).h();
                ((q) obj).getClass();
                throw null;
            case 1:
                ((p) obj3).getClass();
                throw null;
            case 2:
                Callable callable = (Callable) obj3;
                Executor executor = (Executor) obj2;
                zb.h hVar = (zb.h) obj;
                ExecutorService executorService = j0.f18581a;
                try {
                    ((zb.g) callable.call()).h(executor, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(hVar, 6));
                    return;
                } catch (Exception e4) {
                    hVar.a(e4);
                    return;
                }
            case 3:
                ((com.google.firebase.storage.q) obj3).f8633e.b(obj2, (com.google.firebase.storage.n.a) obj);
                return;
            case 4:
                ((com.my.target.l) obj3).a((com.my.target.o) obj2, (String) obj);
                return;
            default:
                NativeBanner nativeBanner = (NativeBanner) obj2;
                Context context = (Context) obj;
                v5.a(v5.a((String) obj3, nativeBanner.getNavigationType(), nativeBanner.getTitle(), nativeBanner.getCtaText(), nativeBanner.getDomain(), nativeBanner.getAgeRestrictions(), nativeBanner.getDisclaimer(), nativeBanner.getDescription(), nativeBanner.getRating(), nativeBanner.getVotes(), false, context), context);
                return;
        }
    }
}
