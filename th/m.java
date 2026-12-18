package th;

import android.graphics.PointF;
import android.util.SparseArray;
import lib.zj.pdfeditor.model.FitMode;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16363c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<vh.c> f16361a = new SparseArray<>();
    public FitMode d = FitMode.ANY;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16364a;

        static {
            int[] iArr = new int[FitMode.values().length];
            f16364a = iArr;
            try {
                iArr[FitMode.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16364a[FitMode.WIDTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16364a[FitMode.HEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final void a(vh.c cVar) {
        float fMin;
        float f10;
        float f11;
        int i10 = a.f16364a[this.d.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = this.f16362b;
                f11 = cVar.f17312a;
            } else {
                if (i10 != 3) {
                    return;
                }
                f10 = this.f16363c;
                f11 = cVar.f17313b;
            }
            fMin = f10 / f11;
        } else {
            fMin = Math.min(this.f16362b / cVar.f17312a, this.f16363c / cVar.f17313b);
        }
        cVar.a(fMin);
    }

    public final synchronized void b(int i10, PointF pointF) {
        vh.c cVar = this.f16361a.get(i10);
        if (cVar == null) {
            cVar = new vh.c();
            this.f16361a.put(i10, cVar);
        }
        cVar.f17312a = pointF.x;
        cVar.f17313b = pointF.y;
        a(cVar);
    }
}
