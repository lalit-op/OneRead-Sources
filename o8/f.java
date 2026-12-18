package o8;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import p8.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements l8.b<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.a<Context> f15012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dh.a<q8.d> f15013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.a<SchedulerConfig> f15014c;
    public final dh.a<s8.a> d;

    public f(dh.a aVar, dh.a aVar2, r1.b bVar) {
        s8.c cVar = s8.c.a.f16044a;
        this.f15012a = aVar;
        this.f15013b = aVar2;
        this.f15014c = bVar;
        this.d = cVar;
    }

    @Override // dh.a
    public final Object get() {
        Context context = this.f15012a.get();
        q8.d dVar = this.f15013b.get();
        SchedulerConfig schedulerConfig = this.f15014c.get();
        this.d.get();
        return new p8.b(context, dVar, schedulerConfig);
    }
}
