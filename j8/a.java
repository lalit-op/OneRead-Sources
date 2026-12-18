package j8;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ge.c<m8.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12920a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ge.b f12921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ge.b f12922c;
    public static final ge.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ge.b f12923e;

    static {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, Protobuf.IntEncoding.DEFAULT);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f12921b = new ge.b("window", Collections.unmodifiableMap(new HashMap(map)));
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a(2, Protobuf.IntEncoding.DEFAULT);
        HashMap map2 = new HashMap();
        map2.put(Protobuf.class, aVar2);
        f12922c = new ge.b("logSourceMetrics", Collections.unmodifiableMap(new HashMap(map2)));
        com.google.firebase.encoders.proto.a aVar3 = new com.google.firebase.encoders.proto.a(3, Protobuf.IntEncoding.DEFAULT);
        HashMap map3 = new HashMap();
        map3.put(Protobuf.class, aVar3);
        d = new ge.b("globalMetrics", Collections.unmodifiableMap(new HashMap(map3)));
        com.google.firebase.encoders.proto.a aVar4 = new com.google.firebase.encoders.proto.a(4, Protobuf.IntEncoding.DEFAULT);
        HashMap map4 = new HashMap();
        map4.put(Protobuf.class, aVar4);
        f12923e = new ge.b("appNamespace", Collections.unmodifiableMap(new HashMap(map4)));
    }

    @Override // ge.a
    public final void a(Object obj, ge.d dVar) {
        m8.a aVar = (m8.a) obj;
        ge.d dVar2 = dVar;
        dVar2.a(f12921b, aVar.f14390a);
        dVar2.a(f12922c, aVar.f14391b);
        dVar2.a(d, aVar.f14392c);
        dVar2.a(f12923e, aVar.d);
    }
}
