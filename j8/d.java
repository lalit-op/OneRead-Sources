package j8;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ge.c<m8.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12929a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ge.b f12930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ge.b f12931c;

    static {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, Protobuf.IntEncoding.DEFAULT);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f12930b = new ge.b("logSource", Collections.unmodifiableMap(new HashMap(map)));
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a(2, Protobuf.IntEncoding.DEFAULT);
        HashMap map2 = new HashMap();
        map2.put(Protobuf.class, aVar2);
        f12931c = new ge.b("logEventDropped", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // ge.a
    public final void a(Object obj, ge.d dVar) {
        m8.c cVar = (m8.c) obj;
        ge.d dVar2 = dVar;
        dVar2.a(f12930b, cVar.f14398a);
        dVar2.a(f12931c, cVar.f14399b);
    }
}
