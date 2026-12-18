package z5;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q5.j f19710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19711c = "offline_ping_sender_work";

    public b(q5.j jVar) {
        this.f19710b = jVar;
    }

    @Override // z5.d
    public final void b() {
        q5.j jVar = this.f19710b;
        WorkDatabase workDatabase = jVar.f15430c;
        workDatabase.c();
        try {
            Iterator it = ((y5.r) workDatabase.q()).h(this.f19711c).iterator();
            while (it.hasNext()) {
                d.a(jVar, (String) it.next());
            }
            workDatabase.j();
            workDatabase.g();
            q5.e.a(jVar.f15429b, jVar.f15430c, jVar.f15431e);
        } catch (Throwable th2) {
            workDatabase.g();
            throw th2;
        }
    }
}
