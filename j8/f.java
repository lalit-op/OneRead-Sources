package j8;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ge.c<m8.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f12934a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ge.b f12935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ge.b f12936c;

    static {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, Protobuf.IntEncoding.DEFAULT);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f12935b = new ge.b("currentCacheSizeBytes", Collections.unmodifiableMap(new HashMap(map)));
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a(2, Protobuf.IntEncoding.DEFAULT);
        HashMap map2 = new HashMap();
        map2.put(Protobuf.class, aVar2);
        f12936c = new ge.b("maxCacheSizeBytes", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // ge.a
    public final void a(Object obj, ge.d dVar) {
        m8.d dVar2 = (m8.d) obj;
        ge.d dVar3 = dVar;
        dVar3.b(f12935b, dVar2.f14400a);
        dVar3.b(f12936c, dVar2.f14401b);
    }
}
