package o8;

import j8.m;
import j8.r;
import java.util.logging.Logger;
import k8.j;
import u9.h;
import u9.k;
import u9.t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14998c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14999e;

    public /* synthetic */ a(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f14996a = i10;
        this.f14997b = obj;
        this.f14998c = obj2;
        this.d = obj3;
        this.f14999e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i10 = this.f14996a;
        Object obj = this.f14999e;
        Object obj2 = this.d;
        Object obj3 = this.f14998c;
        Object obj4 = this.f14997b;
        switch (i10) {
            case 0:
                c cVar = (c) obj4;
                r rVar = (r) obj3;
                ce.b bVar = (ce.b) obj2;
                m mVar = (m) obj;
                cVar.getClass();
                Logger logger = c.f15003f;
                try {
                    j jVarA = cVar.f15006c.a(rVar.b());
                    int i11 = 0;
                    if (jVarA == null) {
                        String str = String.format("Transport backend '%s' is not registered", rVar.b());
                        logger.warning(str);
                        bVar.a(new IllegalArgumentException(str));
                    } else {
                        cVar.f15007e.a(new b(i11, cVar, rVar, jVarA.a(mVar)));
                        bVar.a(null);
                    }
                } catch (Exception e4) {
                    logger.warning("Error scheduling event " + e4.getMessage());
                    bVar.a(e4);
                    return;
                }
                break;
            default:
                t.a aVar = (t.a) obj4;
                ((t) obj3).A(aVar.f16625a, aVar.f16626b, (h) obj2, (k) obj);
                break;
        }
    }
}
