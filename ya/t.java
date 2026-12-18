package ya;

import android.content.Context;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzako;
import com.google.android.gms.internal.ads.zzakx;
import com.google.android.gms.internal.ads.zzald;
import com.google.android.gms.internal.ads.zzalp;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbjk;
import com.google.android.gms.internal.ads.zzbyt;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class t extends zzald {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19222a;

    public t(Context context, zzalp zzalpVar) {
        super(zzalpVar);
        this.f19222a = context;
    }

    @Override // com.google.android.gms.internal.ads.zzald, com.google.android.gms.internal.ads.zzakh
    public final zzakk zza(zzako zzakoVar) throws zzakx {
        if (zzakoVar.zza() == 0) {
            if (Pattern.matches((String) wa.u.d.f17802c.zzb(zzbar.zzdZ), zzakoVar.zzk())) {
                zzbyt zzbytVar = wa.s.f17771f.f17772a;
                Context context = this.f19222a;
                if (zzbyt.zzt(context, 13400000)) {
                    zzakk zzakkVarZza = new zzbjk(context).zza(zzakoVar);
                    if (zzakkVarZza != null) {
                        x0.a("Got gmscore asset response: ".concat(String.valueOf(zzakoVar.zzk())));
                        return zzakkVarZza;
                    }
                    x0.a("Failed to get gmscore asset response: ".concat(String.valueOf(zzakoVar.zzk())));
                }
            }
        }
        return super.zza(zzakoVar);
    }
}
