package wb;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18343c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f18344e;

    public /* synthetic */ u3(w3 w3Var, long j10) {
        this.f18344e = w3Var;
        com.google.android.gms.common.internal.l.e("health_monitor");
        com.google.android.gms.common.internal.l.b(j10 > 0);
        this.f18341a = "health_monitor:start";
        this.f18342b = "health_monitor:count";
        this.f18343c = "health_monitor:value";
        this.d = j10;
    }

    public final void a() {
        w3 w3Var = this.f18344e;
        w3Var.b();
        w3Var.f18367a.f18136n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = w3Var.g().edit();
        editorEdit.remove(this.f18342b);
        editorEdit.remove(this.f18343c);
        editorEdit.putLong(this.f18341a, jCurrentTimeMillis);
        editorEdit.apply();
    }
}
