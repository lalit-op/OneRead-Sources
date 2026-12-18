package r6;

import android.app.Activity;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import com.google.android.gms.internal.consent_sdk.zzd;
import com.google.android.gms.internal.consent_sdk.zzk;
import kotlin.jvm.internal.f;
import sg.g;

/* JADX INFO: loaded from: classes.dex */
public final class b implements sg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f15754a;

    public b(Activity activity) {
        this.f15754a = activity;
    }

    @Override // sg.a
    public final void a() {
    }

    @Override // sg.a
    public final void b() {
        a0.b.N = true;
    }

    @Override // sg.a
    public final void c() {
        int consentStatus;
        a0.b.N = false;
        String strT = fd.b.t("CG8pdFx4dA==", "qGkG9cJF");
        Activity activity = this.f15754a;
        f.f(activity, strT);
        g.a().getClass();
        try {
            zzk zzkVarZzb = zzd.zza(activity).zzb();
            consentStatus = zzkVarZzb != null ? zzkVarZzb.getConsentStatus() : 0;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        LogFileHelper.f5683a = 3 == consentStatus || consentStatus == 1;
        g gVarA = g.a();
        gVarA.f16091a = null;
        gVarA.f16092b = null;
        gVarA.f16093c = null;
        g.d = null;
    }

    @Override // sg.a
    public final void d() {
        int consentStatus;
        a0.b.N = false;
        String strT = fd.b.t("CG8pdFx4dA==", "qGkG9cJF");
        Activity activity = this.f15754a;
        f.f(activity, strT);
        g.a().getClass();
        try {
            zzk zzkVarZzb = zzd.zza(activity).zzb();
            consentStatus = zzkVarZzb != null ? zzkVarZzb.getConsentStatus() : 0;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        LogFileHelper.f5683a = 3 == consentStatus || consentStatus == 1;
        g gVarA = g.a();
        gVarA.f16091a = null;
        gVarA.f16092b = null;
        gVarA.f16093c = null;
        g.d = null;
    }
}
