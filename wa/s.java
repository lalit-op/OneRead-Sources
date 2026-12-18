package wa;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbfw;
import com.google.android.gms.internal.ads.zzbfx;
import com.google.android.gms.internal.ads.zzbqz;
import com.google.android.gms.internal.ads.zzbvi;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbzg;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f17771f = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbyt f17772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f17773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17774c;
    public final zzbzg d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Random f17775e;

    public s() {
        zzbyt zzbytVar = new zzbyt();
        q qVar = new q(new y3(), new x3(), new c3(), new zzbfw(), new zzbvi(), new zzbqz(), new zzbfx());
        String strZzd = zzbyt.zzd();
        zzbzg zzbzgVar = new zzbzg(0, ModuleDescriptor.MODULE_VERSION, true, false, false);
        Random random = new Random();
        this.f17772a = zzbytVar;
        this.f17773b = qVar;
        this.f17774c = strZzd;
        this.d = zzbzgVar;
        this.f17775e = random;
    }
}
