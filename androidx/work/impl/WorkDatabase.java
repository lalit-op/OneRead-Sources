package androidx.work.impl;

import androidx.room.RoomDatabase;
import java.util.concurrent.TimeUnit;
import y5.b;
import y5.e;
import y5.h;
import y5.k;
import y5.n;
import y5.q;
import y5.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f4401k = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f4402l = 0;

    public abstract b l();

    public abstract e m();

    public abstract h n();

    public abstract k o();

    public abstract n p();

    public abstract q q();

    public abstract t r();
}
