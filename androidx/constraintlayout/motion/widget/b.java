package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final float[][] f3094v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float[][] f3095w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3098c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3105k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f3106l = new float[2];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MotionLayout f3109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3113s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3114u;

    public b(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f3096a = 0;
        this.f3097b = 0;
        this.f3098c = 0;
        this.d = -1;
        this.f3099e = -1;
        this.f3100f = -1;
        this.f3101g = 0.5f;
        this.f3102h = 0.5f;
        this.f3103i = 0.0f;
        this.f3104j = 1.0f;
        this.f3110p = 4.0f;
        this.f3111q = 1.2f;
        this.f3112r = true;
        this.f3113s = 1.0f;
        this.t = 0;
        this.f3114u = 10.0f;
        this.f3109o = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.f18522u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 9) {
                this.d = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
            } else if (index == 10) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f3096a);
                this.f3096a = i11;
                float[] fArr = f3094v[i11];
                this.f3102h = fArr[0];
                this.f3101g = fArr[1];
            } else if (index == 0) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f3097b);
                this.f3097b = i12;
                float[] fArr2 = f3095w[i12];
                this.f3103i = fArr2[0];
                this.f3104j = fArr2[1];
            } else if (index == 5) {
                this.f3110p = typedArrayObtainStyledAttributes.getFloat(index, this.f3110p);
            } else if (index == 4) {
                this.f3111q = typedArrayObtainStyledAttributes.getFloat(index, this.f3111q);
            } else if (index == 6) {
                this.f3112r = typedArrayObtainStyledAttributes.getBoolean(index, this.f3112r);
            } else if (index == 1) {
                this.f3113s = typedArrayObtainStyledAttributes.getFloat(index, this.f3113s);
            } else if (index == 2) {
                this.f3114u = typedArrayObtainStyledAttributes.getFloat(index, this.f3114u);
            } else if (index == 11) {
                this.f3099e = typedArrayObtainStyledAttributes.getResourceId(index, this.f3099e);
            } else if (index == 8) {
                this.f3098c = typedArrayObtainStyledAttributes.getInt(index, this.f3098c);
            } else if (index == 7) {
                this.t = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 3) {
                this.f3100f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f3099e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void b(boolean z10) {
        float[][] fArr = f3094v;
        float[][] fArr2 = f3095w;
        if (z10) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f3096a];
        this.f3102h = fArr3[0];
        this.f3101g = fArr3[1];
        float[] fArr4 = fArr2[this.f3097b];
        this.f3103i = fArr4[0];
        this.f3104j = fArr4[1];
    }

    public final String toString() {
        return this.f3103i + " , " + this.f3104j;
    }
}
