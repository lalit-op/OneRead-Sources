package p8;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.my.target.s5;
import com.my.target.v0;
import j8.r;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements r8.a.InterfaceC0188a, ka.l.a, zb.a, v0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15264c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f15262a = i10;
        this.f15263b = obj;
        this.f15264c = obj2;
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        i iVar = (i) this.f15263b;
        return Boolean.valueOf(iVar.f15276c.H((r) this.f15264c));
    }

    @Override // com.my.target.v0.a
    public final void d() {
        ((s5) this.f15263b).b((com.my.target.k) this.f15264c);
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        switch (this.f15262a) {
            case 1:
                ((u8.b) obj).T();
                break;
            case 2:
                ((u8.b) obj).a0();
                break;
            default:
                ((u8.b) obj).Z();
                break;
        }
    }

    @Override // zb.a
    public final Object then(zb.g gVar) {
        ConfigFetchHandler configFetchHandler = (ConfigFetchHandler) this.f15263b;
        Map map = (Map) this.f15264c;
        int[] iArr = ConfigFetchHandler.f8530j;
        return configFetchHandler.b(0L, gVar, map);
    }
}
