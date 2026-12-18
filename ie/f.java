package ie;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements ge.d, ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12631a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f12632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, ge.c<?>> f12633c;
    public final Map<Class<?>, ge.e<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ge.c<Object> f12634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12635f;

    public f(Writer writer, HashMap map, HashMap map2, a aVar, boolean z10) {
        this.f12632b = new JsonWriter(writer);
        this.f12633c = map;
        this.d = map2;
        this.f12634e = aVar;
        this.f12635f = z10;
    }

    @Override // ge.d
    public final ge.d a(ge.b bVar, Object obj) {
        return h(obj, bVar.f11637a);
    }

    @Override // ge.d
    public final ge.d b(ge.b bVar, long j10) throws IOException {
        String str = bVar.f11637a;
        i();
        JsonWriter jsonWriter = this.f12632b;
        jsonWriter.name(str);
        i();
        jsonWriter.value(j10);
        return this;
    }

    @Override // ge.d
    public final ge.d c(ge.b bVar, int i10) throws IOException {
        String str = bVar.f11637a;
        i();
        JsonWriter jsonWriter = this.f12632b;
        jsonWriter.name(str);
        i();
        jsonWriter.value(i10);
        return this;
    }

    @Override // ge.d
    public final ge.d d(ge.b bVar, boolean z10) throws IOException {
        String str = bVar.f11637a;
        i();
        JsonWriter jsonWriter = this.f12632b;
        jsonWriter.name(str);
        i();
        jsonWriter.value(z10);
        return this;
    }

    @Override // ge.f
    public final ge.f e(String str) throws IOException {
        i();
        this.f12632b.value(str);
        return this;
    }

    @Override // ge.f
    public final ge.f f(boolean z10) throws IOException {
        i();
        this.f12632b.value(z10);
        return this;
    }

    public final f g(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f12632b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    g(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        h(entry.getValue(), (String) key);
                    } catch (ClassCastException e4) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e4);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            ge.c<?> cVar = this.f12633c.get(obj.getClass());
            if (cVar != null) {
                jsonWriter.beginObject();
                cVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            ge.e<?> eVar = this.d.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (obj instanceof Enum) {
                String strName = ((Enum) obj).name();
                i();
                jsonWriter.value(strName);
                return this;
            }
            jsonWriter.beginObject();
            this.f12634e.a(obj, this);
            jsonWriter.endObject();
            return this;
        }
        if (obj instanceof byte[]) {
            i();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                jsonWriter.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                long j10 = jArr[i10];
                i();
                jsonWriter.value(j10);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                jsonWriter.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                jsonWriter.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i10 < length5) {
                g(numberArr[i10]);
                i10++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i10 < length6) {
                g(objArr[i10]);
                i10++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final f h(Object obj, String str) throws IOException {
        boolean z10 = this.f12635f;
        JsonWriter jsonWriter = this.f12632b;
        if (z10) {
            if (obj == null) {
                return this;
            }
            i();
            jsonWriter.name(str);
            return g(obj);
        }
        i();
        jsonWriter.name(str);
        if (obj != null) {
            return g(obj);
        }
        jsonWriter.nullValue();
        return this;
    }

    public final void i() {
        if (!this.f12631a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
