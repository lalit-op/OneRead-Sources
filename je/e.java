package je;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, ge.c<?>> f13172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, ge.e<?>> f13173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ge.c<Object> f13174c;

    public static final class a implements he.a<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13175a = new ge.c() { // from class: je.d
            @Override // ge.a
            public final void a(Object obj, ge.d dVar) {
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            }
        };
    }

    public e(HashMap map, HashMap map2, d dVar) {
        this.f13172a = map;
        this.f13173b = map2;
        this.f13174c = dVar;
    }

    public final void a(m8.a aVar, ByteArrayOutputStream byteArrayOutputStream) {
        Map<Class<?>, ge.c<?>> map = this.f13172a;
        com.google.firebase.encoders.proto.b bVar = new com.google.firebase.encoders.proto.b(byteArrayOutputStream, map, this.f13173b, this.f13174c);
        ge.c<?> cVar = map.get(m8.a.class);
        if (cVar != null) {
            cVar.a(aVar, bVar);
        } else {
            throw new EncodingException("No encoder for " + m8.a.class);
        }
    }
}
