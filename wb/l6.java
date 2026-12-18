package wb;

import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes2.dex */
public final class l6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzcf f18148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18150c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f18151e;

    public l6(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2, boolean z10) {
        this.f18151e = appMeasurementDynamiteService;
        this.f18148a = zzcfVar;
        this.f18149b = str;
        this.f18150c = str2;
        this.d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j6 j6VarP = this.f18151e.f7387a.p();
        zzcf zzcfVar = this.f18148a;
        String str = this.f18149b;
        String str2 = this.f18150c;
        boolean z10 = this.d;
        j6VarP.b();
        j6VarP.c();
        j6VarP.o(new x5(j6VarP, str, str2, j6VarP.l(false), z10, zzcfVar));
    }
}
