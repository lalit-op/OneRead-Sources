package ue;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f16770c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16772b;

    public j(Context context, String str) {
        this.f16771a = context;
        this.f16772b = str;
    }

    public final synchronized void a() {
        this.f16771a.deleteFile(this.f16772b);
    }
}
