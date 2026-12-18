package n;

import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14645a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14645a) {
            case 0:
                Toast toast = l.f14646a;
                if (toast != null) {
                    toast.show();
                }
                break;
            default:
                Toast toast2 = l.f14646a;
                if (toast2 != null) {
                    toast2.show();
                }
                break;
        }
    }
}
