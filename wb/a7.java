package wb;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzra;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a7 extends y6 {
    public a7(d7 d7Var) {
        super(d7Var);
    }

    public final h2.c c(String str) throws Throwable {
        zzra.zzc();
        l4 l4Var = this.f18367a;
        h2.c cVar = null;
        if (l4Var.f18129g.k(null, w2.f18399m0)) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.a("sgtm feature flag enabled.");
            d7 d7Var = this.f18495b;
            j jVar = d7Var.f17928c;
            d7.D(jVar);
            y4 y4VarW = jVar.w(str);
            if (y4VarW == null) {
                return new h2.c(e(str));
            }
            if (y4VarW.z()) {
                l4.g(i3Var);
                i3Var.f18043n.a("sgtm upload enabled in manifest.");
                f4 f4Var = d7Var.f17926a;
                d7.D(f4Var);
                zzff zzffVarM = f4Var.m(y4VarW.E());
                if (zzffVarM != null) {
                    String strZzj = zzffVarM.zzj();
                    if (!TextUtils.isEmpty(strZzj)) {
                        String strZzi = zzffVarM.zzi();
                        l4.g(i3Var);
                        i3Var.f18043n.c(strZzj, "sgtm configured with upload_url, server_info", true != TextUtils.isEmpty(strZzi) ? "N" : "Y");
                        if (TextUtils.isEmpty(strZzi)) {
                            cVar = new h2.c(strZzj);
                        } else {
                            HashMap map = new HashMap();
                            map.put("x-google-sgtm-server-info", strZzi);
                            cVar = new h2.c(strZzj, map);
                        }
                    }
                }
            }
            if (cVar != null) {
                return cVar;
            }
        }
        return new h2.c(e(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String e(String str) throws Throwable {
        f4 f4Var = this.f18495b.f17926a;
        d7.D(f4Var);
        f4Var.b();
        f4Var.i(str);
        String str2 = (String) f4Var.f17982l.getOrDefault(str, null);
        if (TextUtils.isEmpty(str2)) {
            return (String) w2.f18407r.a(null);
        }
        Uri uri = Uri.parse((String) w2.f18407r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(str2 + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
