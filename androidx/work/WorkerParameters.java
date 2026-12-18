package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p5.e;
import p5.k;
import p5.n;
import p5.o;
import z5.p;
import z5.r;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f4378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f4380c;
    public final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f4382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a6.a f4383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f4384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f4385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f4386j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f4387a = Collections.emptyList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f4388b = Collections.emptyList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f4389c;
    }

    public WorkerParameters(UUID uuid, b bVar, List list, a aVar, int i10, ExecutorService executorService, a6.a aVar2, n nVar, r rVar, p pVar) {
        this.f4378a = uuid;
        this.f4379b = bVar;
        this.f4380c = new HashSet(list);
        this.d = aVar;
        this.f4381e = i10;
        this.f4382f = executorService;
        this.f4383g = aVar2;
        this.f4384h = nVar;
        this.f4385i = rVar;
        this.f4386j = pVar;
    }
}
