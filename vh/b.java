package vh;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import lib.zj.pdfeditor.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f17310c;
    public int d;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17311a;

        static {
            int[] iArr = new int[Annotation.Type.values().length];
            f17311a = iArr;
            try {
                iArr[Annotation.Type.UNDERLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17311a[Annotation.Type.HIGHLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17311a[Annotation.Type.STRIKEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17311a[Annotation.Type.INK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static ArrayList<b> b(int i10, PointF[][] pointFArr, int[] iArr, float[] fArr, PointF pointF) {
        boolean z10;
        PointF[][] pointFArr2 = pointFArr;
        ArrayList<b> arrayList = new ArrayList<>();
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        int length = pointFArr2.length;
        b bVar = null;
        int i11 = -1;
        float f10 = -1.0f;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            PointF[] pointFArr3 = pointFArr2[i12];
            float f11 = i13 < fArr.length ? fArr[i13] : 0.0f;
            int i14 = i13 < iArr.length ? iArr[i13] : 0;
            boolean z11 = true;
            if (f11 != f10) {
                f10 = f11;
                z10 = true;
            } else {
                z10 = false;
            }
            if (i14 != i11) {
                i11 = i14;
            } else {
                z11 = z10;
            }
            if (z11) {
                rectF = new RectF();
                bVar = new b();
                bVar.f17308a = i10;
                bVar.f17310c = new Rect();
                bVar.f17309b = 4;
                bVar.d = 0;
                arrayList.add(bVar);
            }
            rectF2.setEmpty();
            int length2 = pointFArr3.length;
            int i15 = 0;
            while (i15 < length2) {
                int i16 = length2;
                PointF pointF2 = pointFArr3[i15];
                float f12 = rectF2.left;
                rectF2.left = f12 == 0.0f ? pointF2.x : Math.min(f12, pointF2.x);
                float f13 = rectF2.top;
                rectF2.top = f13 == 0.0f ? pointF2.y : Math.min(f13, pointF2.y);
                rectF2.right = Math.max(rectF2.right, pointF2.x);
                rectF2.bottom = Math.max(rectF2.bottom, pointF2.y);
                i15++;
                length2 = i16;
                length = length;
            }
            int i17 = length;
            float f14 = (-f11) * 2.0f;
            rectF2.inset(f14, f14);
            rectF.union(rectF2);
            if (rectF.left < 0.0f) {
                rectF.left = 0.0f;
            }
            if (rectF.top < 0.0f) {
                rectF.top = 0.0f;
            }
            float f15 = rectF.right;
            float f16 = pointF.x;
            if (f15 > f16) {
                rectF.right = f16;
            }
            float f17 = rectF.bottom;
            float f18 = pointF.y;
            if (f17 > f18) {
                rectF.bottom = f18;
            }
            if (bVar != null) {
                rectF.round(bVar.f17310c);
            }
            i13++;
            i12++;
            pointFArr2 = pointFArr;
            length = i17;
        }
        return arrayList;
    }

    public final boolean a(b bVar) {
        if (this.f17308a == bVar.f17308a && this.f17309b == bVar.f17309b) {
            Rect rect = this.f17310c;
            int i10 = rect.left;
            Rect rect2 = bVar.f17310c;
            if (i10 == rect2.left && rect.top == rect2.top && rect.right == rect2.right && rect.bottom == rect2.bottom) {
                return true;
            }
        }
        return false;
    }
}
