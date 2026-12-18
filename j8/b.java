package j8;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ge.c<m8.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f12924a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ge.b f12925b;

    static {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, Protobuf.IntEncoding.DEFAULT);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f12925b = new ge.b("storageMetrics", Collections.unmodifiableMap(new HashMap(map)));
    }

    @Override // ge.a
    public final void a(Object obj, ge.d dVar) {
        dVar.a(f12925b, ((m8.b) obj).f14396a);
    }
}
