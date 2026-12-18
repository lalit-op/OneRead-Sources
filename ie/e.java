package ie;

import com.google.firebase.encoders.EncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements he.a<e> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ie.a f12623e = new ge.c() { // from class: ie.a
        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f12624f = new ge.e() { // from class: ie.b
        @Override // ge.a
        public final void a(Object obj, ge.f fVar) {
            fVar.e((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f12625g = new ge.e() { // from class: ie.c
        @Override // ge.a
        public final void a(Object obj, ge.f fVar) {
            fVar.f(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f12626h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f12627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f12628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ie.a f12629c;
    public boolean d;

    public static final class a implements ge.e<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SimpleDateFormat f12630a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f12630a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // ge.a
        public final void a(Object obj, ge.f fVar) {
            fVar.e(f12630a.format((Date) obj));
        }
    }

    public e() {
        HashMap map = new HashMap();
        this.f12627a = map;
        HashMap map2 = new HashMap();
        this.f12628b = map2;
        this.f12629c = f12623e;
        this.d = false;
        map2.put(String.class, f12624f);
        map.remove(String.class);
        map2.put(Boolean.class, f12625g);
        map.remove(Boolean.class);
        map2.put(Date.class, f12626h);
        map.remove(Date.class);
    }

    public final he.a a(Class cls, ge.c cVar) {
        this.f12627a.put(cls, cVar);
        this.f12628b.remove(cls);
        return this;
    }
}
