package z5;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q5.j f19708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f19709c;

    public a(q5.j jVar, UUID uuid) {
        this.f19708b = jVar;
        this.f19709c = uuid;
    }

    @Override // z5.d
    public final void b() {
        q5.j jVar = this.f19708b;
        WorkDatabase workDatabase = jVar.f15430c;
        workDatabase.c();
        try {
            d.a(jVar, this.f19709c.toString());
            workDatabase.j();
            workDatabase.g();
            q5.e.a(jVar.f15429b, jVar.f15430c, jVar.f15431e);
        } catch (Throwable th2) {
            workDatabase.g();
            throw th2;
        }
    }
}
