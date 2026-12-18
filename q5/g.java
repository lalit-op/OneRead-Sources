package q5;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d5.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f15422a;

    public g(Context context) {
        this.f15422a = context;
    }

    @Override // d5.b.c
    public final d5.b a(d5.b.C0097b c0097b) {
        d5.b.a aVar = c0097b.f10223c;
        if (aVar == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.");
        }
        Context context = this.f15422a;
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        String str = c0097b.f10222b;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new e5.b(context, str, aVar, true);
    }
}
