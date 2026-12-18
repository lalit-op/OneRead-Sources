package u8;

import android.content.Context;
import com.my.target.e9;
import com.my.target.u0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements ka.l.a, zb.a, e9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16499c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g(int i10, Object obj, Object obj2, Object obj3) {
        this.f16497a = i10;
        this.f16498b = obj;
        this.f16499c = obj2;
        this.d = obj3;
    }

    @Override // com.my.target.e9.a
    public final void a(String str) {
        ((u0) this.f16498b).a((com.my.target.b) this.f16499c, (Context) this.d, str);
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        switch (this.f16497a) {
            case 0:
                b bVar = (b) obj;
                bVar.q();
                bVar.Q();
                bVar.w();
                break;
            default:
                ((b) obj).b();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if ((r1 == null || !r0.f16756c.equals(r1.f16756c)) == false) goto L19;
     */
    @Override // zb.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object then(zb.g r6) {
        /*
            r5 = this;
            java.lang.Object r6 = r5.f16498b
            te.e r6 = (te.e) r6
            java.lang.Object r0 = r5.f16499c
            zb.g r0 = (zb.g) r0
            java.lang.Object r1 = r5.d
            zb.g r1 = (zb.g) r1
            r6.getClass()
            boolean r2 = r0.o()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r0.l()
            if (r2 != 0) goto L1c
            goto L67
        L1c:
            java.lang.Object r0 = r0.l()
            ue.f r0 = (ue.f) r0
            boolean r2 = r1.o()
            if (r2 == 0) goto L41
            java.lang.Object r1 = r1.l()
            ue.f r1 = (ue.f) r1
            if (r1 == 0) goto L3d
            java.util.Date r2 = r0.f16756c
            java.util.Date r1 = r1.f16756c
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L3b
            goto L3d
        L3b:
            r1 = 0
            goto L3e
        L3d:
            r1 = 1
        L3e:
            if (r1 != 0) goto L41
            goto L67
        L41:
            ue.e r1 = r6.d
            r1.getClass()
            ue.c r2 = new ue.c
            r2.<init>(r1, r0)
            java.util.concurrent.Executor r3 = r1.f16749a
            zb.x r2 = zb.j.c(r2, r3)
            ue.d r4 = new ue.d
            r4.<init>(r1, r0)
            zb.g r0 = r2.p(r3, r4)
            alldocumentreader.office.viewer.filereader.pages.d r1 = new alldocumentreader.office.viewer.filereader.pages.d
            r2 = 7
            r1.<init>(r6, r2)
            java.util.concurrent.Executor r6 = r6.f16311b
            zb.g r6 = r0.h(r6, r1)
            goto L6d
        L67:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            zb.x r6 = zb.j.e(r6)
        L6d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.g.then(zb.g):java.lang.Object");
    }
}
