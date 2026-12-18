package u8;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements ka.l.a, zb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f16500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16502c;

    public /* synthetic */ l(ConfigFetchHandler configFetchHandler, long j10, HashMap map) {
        this.f16501b = configFetchHandler;
        this.f16500a = j10;
        this.f16502c = map;
    }

    public /* synthetic */ l(b.a aVar, Object obj, long j10) {
        this.f16501b = aVar;
        this.f16502c = obj;
        this.f16500a = j10;
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((b) obj).onRenderedFirstFrame();
    }

    @Override // zb.a
    public final Object then(zb.g gVar) {
        ConfigFetchHandler configFetchHandler = (ConfigFetchHandler) this.f16501b;
        Map map = (Map) this.f16502c;
        int[] iArr = ConfigFetchHandler.f8530j;
        return configFetchHandler.b(this.f16500a, gVar, map);
    }
}
