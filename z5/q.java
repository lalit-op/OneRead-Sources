package z5;

import androidx.room.RoomDatabase;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UUID f19752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.work.b f19753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.futures.a f19754c;
    public final /* synthetic */ r d;

    public q(r rVar, UUID uuid, androidx.work.b bVar, androidx.work.impl.utils.futures.a aVar) {
        this.d = rVar;
        this.f19752a = uuid;
        this.f19753b = bVar;
        this.f19754c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.work.impl.utils.futures.a aVar = this.f19754c;
        UUID uuid = this.f19752a;
        String string = uuid.toString();
        p5.h hVarC = p5.h.c();
        String str = r.f19755c;
        androidx.work.b bVar = this.f19753b;
        hVarC.a(str, String.format("Updating progress for %s (%s)", uuid, bVar), new Throwable[0]);
        r rVar = this.d;
        WorkDatabase workDatabase = rVar.f19756a;
        WorkDatabase workDatabase2 = rVar.f19756a;
        workDatabase.c();
        try {
            y5.p pVarI = ((y5.r) workDatabase2.q()).i(string);
            if (pVarI == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (pVarI.f18895b == WorkInfo$State.RUNNING) {
                y5.m mVar = new y5.m(string, bVar);
                y5.o oVar = (y5.o) workDatabase2.p();
                RoomDatabase roomDatabase = oVar.f18891a;
                roomDatabase.b();
                roomDatabase.c();
                try {
                    oVar.f18892b.f(mVar);
                    roomDatabase.j();
                    roomDatabase.g();
                } catch (Throwable th2) {
                    roomDatabase.g();
                    throw th2;
                }
            } else {
                p5.h.c().f(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
            }
            aVar.i(null);
            workDatabase2.j();
        } catch (Throwable th3) {
            try {
                p5.h.c().b(r.f19755c, "Error updating Worker progress", th3);
                aVar.j(th3);
            } finally {
                workDatabase2.g();
            }
        }
    }
}
