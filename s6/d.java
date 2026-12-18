package s6;

import android.app.Activity;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public pg.b f16019g;

    public final void g(Activity activity) {
        this.f16014e = false;
        pg.b bVar = this.f16019g;
        if (bVar != null) {
            rg.c cVar = bVar.f15367e;
            if (cVar != null) {
                cVar.a(activity);
            }
            bVar.f15368f = null;
            bVar.f15369g = null;
        }
        this.f16019g = null;
    }

    public final void h(Activity activity) {
        String str;
        String str2;
        String strT;
        f.f(activity, fd.b.t("E2MaaRNpLnk=", "h5MX384n"));
        int i10 = 0;
        if (this.f16011a) {
            r6.a.C0186a c0186a = r6.a.f15750c;
            if (!c0186a.a().b(activity)) {
                if (this.f16019g == null || c(activity)) {
                    d(false);
                    if (this.f16019g == null) {
                        str = "E2RObgp0emw/YRxlZA==";
                        str2 = "X1p5KyEJ";
                    } else {
                        str = "JGR0c1FvQyBEaSdlPHV0";
                        str2 = "sMET94qK";
                    }
                    e(fd.b.t(str, str2), false);
                    g(activity);
                    return;
                }
                pg.b bVar = this.f16019g;
                if (bVar != null) {
                    b bVar2 = new b(this, i10);
                    t6.a.f16262c.a(activity);
                    t6.a.a();
                    rg.c cVar = bVar.f15367e;
                    if (cVar == null || !cVar.e()) {
                        bVar2.f(false);
                        return;
                    }
                    rg.c cVar2 = bVar.f15367e;
                    cVar2.f15884b = false;
                    cVar2.f15885c = 3000;
                    cVar2.f(activity, bVar2);
                    return;
                }
                return;
            }
            d(false);
            strT = fd.b.t("BWRtaQogK3VcbG1hMCAeaQtldmksdBZyDmE6OiA=", "NOIDxVIx") + c0186a.a().a(activity);
        } else {
            d(false);
            strT = fd.b.t("HG8aIApwP25wQWQ=", "O5heCtiK");
        }
        e(strT, false);
    }
}
