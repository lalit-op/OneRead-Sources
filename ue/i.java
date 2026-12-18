package ue;

import android.content.Context;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f16767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.c f16768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ne.d f16769c;

    public i(fd.e eVar, ne.d dVar, ConfigFetchHandler configFetchHandler, e eVar2, Context context, com.google.firebase.remoteconfig.internal.b bVar, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f16767a = linkedHashSet;
        this.f16768b = new com.google.firebase.remoteconfig.internal.c(eVar, dVar, configFetchHandler, eVar2, context, linkedHashSet, bVar, scheduledExecutorService);
        this.f16769c = dVar;
    }

    public final synchronized void a() {
        if (!this.f16767a.isEmpty()) {
            this.f16768b.e(0L);
        }
    }
}
