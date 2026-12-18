package a8;

import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f182a = 0;

    public abstract void a();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f182a > 1000) {
            this.f182a = jElapsedRealtime;
            a();
        }
    }
}
