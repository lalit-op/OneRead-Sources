package ya;

import com.google.android.gms.internal.ads.zzalt;
import com.google.android.gms.internal.ads.zzbyz;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends zzalt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f19111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f19112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbyz f19113c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(int i10, String str, c0 c0Var, a0 a0Var, byte[] bArr, HashMap map, zzbyz zzbyzVar) {
        super(i10, str, c0Var, a0Var);
        this.f19111a = bArr;
        this.f19112b = map;
        this.f19113c = zzbyzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzako
    public final Map zzl() {
        Map map = this.f19112b;
        return map == null ? Collections.emptyMap() : map;
    }

    @Override // com.google.android.gms.internal.ads.zzako
    public final byte[] zzx() {
        byte[] bArr = this.f19111a;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzalt, com.google.android.gms.internal.ads.zzako
    /* JADX INFO: renamed from: zzz */
    public final void zzo(String str) {
        this.f19113c.zzg(str);
        super.zzo(str);
    }
}
