package wb;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18287c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f18288e;

    public r3(w3 w3Var, String str, boolean z10) {
        this.f18288e = w3Var;
        com.google.android.gms.common.internal.l.e(str);
        this.f18285a = str;
        this.f18286b = z10;
    }

    public final void a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f18288e.g().edit();
        editorEdit.putBoolean(this.f18285a, z10);
        editorEdit.apply();
        this.d = z10;
    }

    public final boolean b() {
        if (!this.f18287c) {
            this.f18287c = true;
            this.d = this.f18288e.g().getBoolean(this.f18285a, this.f18286b);
        }
        return this.d;
    }
}
