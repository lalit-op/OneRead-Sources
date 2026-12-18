package x9;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements t9.a<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f18743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18744c;

    public c(List list, String str, boolean z10) {
        this.f18742a = str;
        this.f18743b = Collections.unmodifiableList(list);
        this.f18744c = z10;
    }
}
