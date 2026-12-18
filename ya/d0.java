package ya;

import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzako;
import com.google.android.gms.internal.ads.zzaku;
import com.google.android.gms.internal.ads.zzall;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbzs;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends zzako {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbzs f19141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzbyz f19142b;

    public d0(String str, zzbzs zzbzsVar) {
        super(0, str, new c2.a(zzbzsVar));
        this.f19141a = zzbzsVar;
        zzbyz zzbyzVar = new zzbyz(null);
        this.f19142b = zzbyzVar;
        zzbyzVar.zzd(str, "GET", null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzako
    public final zzaku zzh(zzakk zzakkVar) {
        return zzaku.zzb(zzakkVar, zzall.zzb(zzakkVar));
    }

    @Override // com.google.android.gms.internal.ads.zzako
    public final /* bridge */ /* synthetic */ void zzo(Object obj) {
        zzakk zzakkVar = (zzakk) obj;
        Map map = zzakkVar.zzc;
        int i10 = zzakkVar.zza;
        zzbyz zzbyzVar = this.f19142b;
        zzbyzVar.zzf(map, i10);
        byte[] bArr = zzakkVar.zzb;
        if (zzbyz.zzl() && bArr != null) {
            zzbyzVar.zzh(bArr);
        }
        this.f19141a.zzd(zzakkVar);
    }
}
