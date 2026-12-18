package lb;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class e0 {
    public static final e0 d = new e0(true, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f13921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Throwable f13922c;

    public e0(boolean z10, @Nullable String str, @Nullable Exception exc) {
        this.f13920a = z10;
        this.f13921b = str;
        this.f13922c = exc;
    }

    @Nullable
    public String a() {
        return this.f13921b;
    }
}
