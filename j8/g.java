package j8;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ge.c<m8.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f12937a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ge.b f12938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ge.b f12939c;

    static {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, Protobuf.IntEncoding.DEFAULT);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f12938b = new ge.b("startMs", Collections.unmodifiableMap(new HashMap(map)));
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a(2, Protobuf.IntEncoding.DEFAULT);
        HashMap map2 = new HashMap();
        map2.put(Protobuf.class, aVar2);
        f12939c = new ge.b("endMs", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // ge.a
    public final void a(Object obj, ge.d dVar) {
        m8.e eVar = (m8.e) obj;
        ge.d dVar2 = dVar;
        dVar2.b(f12938b, eVar.f14402a);
        dVar2.b(f12939c, eVar.f14403b);
    }
}
