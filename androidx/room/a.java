package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d5.b.c f4192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4194c;
    public final RoomDatabase.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<RoomDatabase.b> f4195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<Object> f4196f = Collections.emptyList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f4197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f4198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4200j;

    @SuppressLint({"LambdaLast"})
    public a(Context context, String str, d5.b.c cVar, RoomDatabase.c cVar2, ArrayList arrayList, boolean z10, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z11, boolean z12) {
        this.f4192a = cVar;
        this.f4193b = context;
        this.f4194c = str;
        this.d = cVar2;
        this.f4195e = arrayList;
        this.f4197g = executor;
        this.f4198h = executor2;
        this.f4199i = z11;
        this.f4200j = z12;
    }

    public final boolean a(int i10, int i11) {
        return !((i10 > i11) && this.f4200j) && this.f4199i;
    }
}
