package wb;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzcl;

/* JADX INFO: loaded from: classes2.dex */
public final class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17878c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f17879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzcl f17881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f17883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f17884j;

    public b5(Context context, zzcl zzclVar, Long l10) {
        this.f17882h = true;
        com.google.android.gms.common.internal.l.h(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.l.h(applicationContext);
        this.f17876a = applicationContext;
        this.f17883i = l10;
        if (zzclVar != null) {
            this.f17881g = zzclVar;
            this.f17877b = zzclVar.zzf;
            this.f17878c = zzclVar.zze;
            this.d = zzclVar.zzd;
            this.f17882h = zzclVar.zzc;
            this.f17880f = zzclVar.zzb;
            this.f17884j = zzclVar.zzh;
            Bundle bundle = zzclVar.zzg;
            if (bundle != null) {
                this.f17879e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
