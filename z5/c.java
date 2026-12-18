package z5;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q5.j f19712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19713c;
    public final /* synthetic */ boolean d = false;

    public c(q5.j jVar, String str) {
        this.f19712b = jVar;
        this.f19713c = str;
    }

    @Override // z5.d
    public final void b() {
        q5.j jVar = this.f19712b;
        WorkDatabase workDatabase = jVar.f15430c;
        workDatabase.c();
        try {
            Iterator it = ((y5.r) workDatabase.q()).g(this.f19713c).iterator();
            while (it.hasNext()) {
                d.a(jVar, (String) it.next());
            }
            workDatabase.j();
            workDatabase.g();
            if (this.d) {
                q5.e.a(jVar.f15429b, jVar.f15430c, jVar.f15431e);
            }
        } catch (Throwable th2) {
            workDatabase.g();
            throw th2;
        }
    }
}
