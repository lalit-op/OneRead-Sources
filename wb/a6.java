package wb;

import android.app.job.JobParameters;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class a6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17864a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17866c;
    public final /* synthetic */ Object d;

    public a6(j6 j6Var, m7 m7Var, Bundle bundle) {
        this.d = j6Var;
        this.f17865b = m7Var;
        this.f17866c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17864a;
        Object obj = this.f17866c;
        Object obj2 = this.d;
        Object obj3 = this.f17865b;
        switch (i10) {
            case 0:
                j6 j6Var = (j6) obj2;
                z2 z2Var = j6Var.d;
                l4 l4Var = j6Var.f18367a;
                if (z2Var == null) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.a("Failed to send default event parameters to service");
                } else {
                    try {
                        com.google.android.gms.common.internal.l.h((m7) obj3);
                        z2Var.E((Bundle) obj, (m7) obj3);
                    } catch (RemoteException e4) {
                        i3 i3Var2 = l4Var.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18035f.b(e4, "Failed to send default event parameters to service");
                    }
                }
                break;
            default:
                p6 p6Var = (p6) obj3;
                p6Var.getClass();
                ((i3) obj).f18043n.a("AppMeasurementJobService processed last upload request.");
                ((o6) p6Var.f18260a).b((JobParameters) obj2);
                break;
        }
    }

    public /* synthetic */ a6(p6 p6Var, i3 i3Var, JobParameters jobParameters) {
        this.f17865b = p6Var;
        this.f17866c = i3Var;
        this.d = jobParameters;
    }
}
