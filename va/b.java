package va;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbst;
import com.google.android.gms.internal.ads.zzbwb;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import ya.h1;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzbwb f17113c;
    public final zzbst d = new zzbst(false, Collections.emptyList());

    public b(Context context, zzbwb zzbwbVar) {
        this.f17111a = context;
        this.f17113c = zzbwbVar;
    }

    public final void a(String str) {
        List<String> list;
        zzbst zzbstVar = this.d;
        zzbwb zzbwbVar = this.f17113c;
        if ((zzbwbVar != null && zzbwbVar.zza().zzf) || zzbstVar.zza) {
            if (str == null) {
                str = "";
            }
            if (zzbwbVar != null) {
                zzbwbVar.zzd(str, null, 3);
                return;
            }
            if (!zzbstVar.zza || (list = zzbstVar.zzb) == null) {
                return;
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                    h1 h1Var = q.B.f17160c;
                    h1.g(this.f17111a, "", strReplace);
                }
            }
        }
    }

    public final boolean b() {
        zzbwb zzbwbVar = this.f17113c;
        return !((zzbwbVar != null && zzbwbVar.zza().zzf) || this.d.zza) || this.f17112b;
    }
}
