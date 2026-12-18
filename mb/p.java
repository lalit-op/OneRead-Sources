package mb;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.android.gms.common.api.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f14533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f14534b;

    public p(r rVar, com.google.android.gms.common.api.internal.a aVar) {
        this.f14534b = rVar;
        this.f14533a = aVar;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a() {
        this.f14534b.f14538a.remove(this.f14533a);
    }
}
