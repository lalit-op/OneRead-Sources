package ya;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.internal.ads.zzbbq;
import com.google.android.gms.internal.ads.zzbbs;
import com.google.android.gms.internal.ads.zzgxm;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements zzbbq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzbbs f19149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f19150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f19151c;

    public e1(zzbbs zzbbsVar, Context context, Uri uri) {
        this.f19149a = zzbbsVar;
        this.f19150b = context;
        this.f19151c = uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbbq
    public final void zza() {
        zzbbs zzbbsVar = this.f19149a;
        q3.d dVarZza = zzbbsVar.zza();
        Intent intent = new Intent("android.intent.action.VIEW");
        if (dVarZza != null) {
            intent.setPackage(dVarZza.f15394c.getPackageName());
            IBinder iBinderAsBinder = dVarZza.f15393b.asBinder();
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinderAsBinder);
            PendingIntent pendingIntent = dVarZza.d;
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            intent.putExtras(bundle);
        }
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle2 = new Bundle();
            bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle2);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        Context context = this.f19150b;
        intent.setPackage(zzgxm.zza(context));
        intent.setData(this.f19151c);
        Object obj = androidx.core.content.a.f3557a;
        androidx.core.content.a.C0022a.b(context, intent, null);
        zzbbsVar.zzf((Activity) context);
    }
}
