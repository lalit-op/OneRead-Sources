package com.google.firebase.encoders.proto;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.firebase.encoders.EncodingException;
import ge.d;
import ge.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import je.c;
import je.f;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f8471f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ge.b f8472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ge.b f8473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f8474i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f8475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, ge.c<?>> f8476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, e<?>> f8477c;
    public final ge.c<Object> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f8478e = new f(this);

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8479a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f8479a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8479a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8479a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [je.c] */
    static {
        Protobuf.IntEncoding intEncoding = Protobuf.IntEncoding.DEFAULT;
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a(1, intEncoding);
        HashMap map = new HashMap();
        map.put(Protobuf.class, aVar);
        f8472g = new ge.b("key", Collections.unmodifiableMap(new HashMap(map)));
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a(2, intEncoding);
        HashMap map2 = new HashMap();
        map2.put(Protobuf.class, aVar2);
        f8473h = new ge.b("value", Collections.unmodifiableMap(new HashMap(map2)));
        f8474i = new ge.c() { // from class: je.c
            @Override // ge.a
            public final void a(Object obj, ge.d dVar) {
                Map.Entry entry = (Map.Entry) obj;
                ge.d dVar2 = dVar;
                dVar2.a(com.google.firebase.encoders.proto.b.f8472g, entry.getKey());
                dVar2.a(com.google.firebase.encoders.proto.b.f8473h, entry.getValue());
            }
        };
    }

    public b(ByteArrayOutputStream byteArrayOutputStream, Map map, Map map2, ge.c cVar) {
        this.f8475a = byteArrayOutputStream;
        this.f8476b = map;
        this.f8477c = map2;
        this.d = cVar;
    }

    public static int i(ge.b bVar) {
        Protobuf protobuf = (Protobuf) ((Annotation) bVar.f11638b.get(Protobuf.class));
        if (protobuf != null) {
            return ((com.google.firebase.encoders.proto.a) protobuf).f8469a;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // ge.d
    public final d a(ge.b bVar, Object obj) {
        e(bVar, obj, true);
        return this;
    }

    @Override // ge.d
    public final d b(ge.b bVar, long j10) throws IOException {
        g(bVar, j10, true);
        return this;
    }

    @Override // ge.d
    public final d c(ge.b bVar, int i10) {
        f(bVar, i10, true);
        return this;
    }

    @Override // ge.d
    public final d d(ge.b bVar, boolean z10) {
        f(bVar, z10 ? 1 : 0, true);
        return this;
    }

    public final b e(ge.b bVar, Object obj, boolean z10) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return this;
            }
            j((i(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f8471f);
            j(bytes.length);
            this.f8475a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                e(bVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                h(f8474i, bVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (!z10 || dDoubleValue != 0.0d) {
                j((i(bVar) << 3) | 1);
                this.f8475a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            }
            return this;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (!z10 || fFloatValue != 0.0f) {
                j((i(bVar) << 3) | 5);
                this.f8475a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            }
            return this;
        }
        if (obj instanceof Number) {
            g(bVar, ((Number) obj).longValue(), z10);
            return this;
        }
        if (obj instanceof Boolean) {
            f(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
            return this;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return this;
            }
            j((i(bVar) << 3) | 2);
            j(bArr.length);
            this.f8475a.write(bArr);
            return this;
        }
        ge.c<?> cVar = this.f8476b.get(obj.getClass());
        if (cVar != null) {
            h(cVar, bVar, obj, z10);
            return this;
        }
        e<?> eVar = this.f8477c.get(obj.getClass());
        if (eVar != null) {
            f fVar = this.f8478e;
            fVar.f13176a = false;
            fVar.f13178c = bVar;
            fVar.f13177b = z10;
            eVar.a(obj, fVar);
            return this;
        }
        if (obj instanceof je.b) {
            f(bVar, ((je.b) obj).getNumber(), true);
            return this;
        }
        if (obj instanceof Enum) {
            f(bVar, ((Enum) obj).ordinal(), true);
            return this;
        }
        h(this.d, bVar, obj, z10);
        return this;
    }

    public final void f(ge.b bVar, int i10, boolean z10) {
        if (z10 && i10 == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) ((Annotation) bVar.f11638b.get(Protobuf.class));
        if (protobuf == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        com.google.firebase.encoders.proto.a aVar = (com.google.firebase.encoders.proto.a) protobuf;
        int i11 = a.f8479a[aVar.f8470b.ordinal()];
        int i12 = aVar.f8469a;
        if (i11 == 1) {
            j(i12 << 3);
            j(i10);
        } else if (i11 == 2) {
            j(i12 << 3);
            j((i10 << 1) ^ (i10 >> 31));
        } else {
            if (i11 != 3) {
                return;
            }
            j((i12 << 3) | 5);
            this.f8475a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
        }
    }

    public final void g(ge.b bVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) ((Annotation) bVar.f11638b.get(Protobuf.class));
        if (protobuf == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        com.google.firebase.encoders.proto.a aVar = (com.google.firebase.encoders.proto.a) protobuf;
        int i10 = a.f8479a[aVar.f8470b.ordinal()];
        int i11 = aVar.f8469a;
        if (i10 == 1) {
            j(i11 << 3);
            k(j10);
        } else if (i10 == 2) {
            j(i11 << 3);
            k((j10 >> 63) ^ (j10 << 1));
        } else {
            if (i10 != 3) {
                return;
            }
            j((i11 << 3) | 1);
            this.f8475a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
        }
    }

    public final void h(ge.c cVar, ge.b bVar, Object obj, boolean z10) throws IOException {
        je.a aVar = new je.a();
        try {
            OutputStream outputStream = this.f8475a;
            this.f8475a = aVar;
            try {
                cVar.a(obj, this);
                this.f8475a = outputStream;
                long j10 = aVar.f13171a;
                aVar.close();
                if (z10 && j10 == 0) {
                    return;
                }
                j((i(bVar) << 3) | 2);
                k(j10);
                cVar.a(obj, this);
            } catch (Throwable th2) {
                this.f8475a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                aVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void j(int i10) throws IOException {
        while (true) {
            long j10 = i10 & (-128);
            OutputStream outputStream = this.f8475a;
            if (j10 == 0) {
                outputStream.write(i10 & ShapeTypes.VERTICAL_SCROLL);
                return;
            } else {
                outputStream.write((i10 & ShapeTypes.VERTICAL_SCROLL) | 128);
                i10 >>>= 7;
            }
        }
    }

    public final void k(long j10) throws IOException {
        while (true) {
            long j11 = (-128) & j10;
            OutputStream outputStream = this.f8475a;
            if (j11 == 0) {
                outputStream.write(((int) j10) & ShapeTypes.VERTICAL_SCROLL);
                return;
            } else {
                outputStream.write((((int) j10) & ShapeTypes.VERTICAL_SCROLL) | 128);
                j10 >>>= 7;
            }
        }
    }
}
