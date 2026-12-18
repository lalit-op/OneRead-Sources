package uc;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f16725i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f16726j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f16727k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f16728l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f16730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f16731c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f16734g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f16735h;

    public a() {
        Paint paint = new Paint();
        this.f16735h = paint;
        this.f16729a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f16730b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f16731c = new Paint(paint2);
    }

    public final void a(int i10) {
        this.d = g4.a.d(i10, 68);
        this.f16732e = g4.a.d(i10, 20);
        this.f16733f = g4.a.d(i10, 0);
        this.f16729a.setColor(this.d);
    }
}
