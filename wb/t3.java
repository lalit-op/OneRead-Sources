package wb;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18325c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f18326e;

    public t3(w3 w3Var, String str, long j10) {
        this.f18326e = w3Var;
        com.google.android.gms.common.internal.l.e(str);
        this.f18323a = str;
        this.f18324b = j10;
    }

    public final long a() {
        if (!this.f18325c) {
            this.f18325c = true;
            this.d = this.f18326e.g().getLong(this.f18323a, this.f18324b);
        }
        return this.d;
    }

    public final void b(long j10) {
        SharedPreferences.Editor editorEdit = this.f18326e.g().edit();
        editorEdit.putLong(this.f18323a, j10);
        editorEdit.apply();
        this.d = j10;
    }
}
