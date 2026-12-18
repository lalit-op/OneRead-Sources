package ma;

import java.nio.FloatBuffer;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[] f14426i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f14427j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float[] f14428k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f14430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i.b f14431c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14435h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FloatBuffer f14437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final FloatBuffer f14438c;
        public final int d;

        public a(d.b bVar) {
            float[] fArr = bVar.f14425c;
            this.f14436a = fArr.length / 3;
            this.f14437b = i.c(fArr);
            this.f14438c = i.c(bVar.d);
            int i10 = bVar.f14424b;
            this.d = i10 != 1 ? i10 != 2 ? 4 : 6 : 5;
        }
    }

    public static boolean a(d dVar) {
        d.b[] bVarArr = dVar.f14419a.f14422a;
        if (bVarArr.length != 1 || bVarArr[0].f14423a != 0) {
            return false;
        }
        d.b[] bVarArr2 = dVar.f14420b.f14422a;
        return bVarArr2.length == 1 && bVarArr2[0].f14423a == 0;
    }
}
