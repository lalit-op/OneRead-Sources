package j8;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ge.c<LogEventDropped> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f12926a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ge.b f12927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ge.b f12928c;

    static {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, Protobuf.IntEncoding.DEFAULT);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f12927b = new ge.b("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(map)));
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a(3, Protobuf.IntEncoding.DEFAULT);
        HashMap map2 = new HashMap();
        map2.put(Protobuf.class, aVar2);
        f12928c = new ge.b("reason", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // ge.a
    public final void a(Object obj, ge.d dVar) {
        LogEventDropped logEventDropped = (LogEventDropped) obj;
        ge.d dVar2 = dVar;
        dVar2.b(f12927b, logEventDropped.f5777a);
        dVar2.a(f12928c, logEventDropped.f5778b);
    }
}
