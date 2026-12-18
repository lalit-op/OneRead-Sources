package wb;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18366c;
    public final /* synthetic */ w3 d;

    public v3(w3 w3Var, String str) {
        this.d = w3Var;
        com.google.android.gms.common.internal.l.e(str);
        this.f18364a = str;
    }

    public final String a() {
        if (!this.f18365b) {
            this.f18365b = true;
            this.f18366c = this.d.g().getString(this.f18364a, null);
        }
        return this.f18366c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.d.g().edit();
        editorEdit.putString(this.f18364a, str);
        editorEdit.apply();
        this.f18366c = str;
    }
}
