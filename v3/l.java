package v3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Method f16919q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Method f16920r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Method f16921s;
    public float t;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16907e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16908f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16909g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f16910h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16911i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16912j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f16913k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16914l = 0.1f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16915m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16916n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16917o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16918p = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16922u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f16923v = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f16924w = new RectF();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f16925a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f16925a = sparseIntArray;
            sparseIntArray.append(0, 8);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 1);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(7, 6);
            sparseIntArray.append(9, 5);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(2, 10);
            sparseIntArray.append(8, 11);
        }
    }

    public l() {
        this.d = new HashMap<>();
    }

    public static void e(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // v3.c
    public final void a(HashMap<String, q> map) {
    }

    @Override // v3.c
    public final void b(HashSet<String> hashSet) {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    @Override // v3.c
    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18514l);
        SparseIntArray sparseIntArray = a.f16925a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f16925a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f16909g = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 2:
                    this.f16910h = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 4:
                    this.f16907e = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 5:
                    this.f16914l = typedArrayObtainStyledAttributes.getFloat(index, this.f16914l);
                    continue;
                    break;
                case 6:
                    this.f16911i = typedArrayObtainStyledAttributes.getResourceId(index, this.f16911i);
                    continue;
                    break;
                case 7:
                    if (MotionLayout.G0) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f16825b);
                        this.f16825b = resourceId;
                        if (resourceId == -1) {
                            this.f16826c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            continue;
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f16826c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f16825b = typedArrayObtainStyledAttributes.getResourceId(index, this.f16825b);
                    }
                    break;
                case 8:
                    int integer = typedArrayObtainStyledAttributes.getInteger(index, this.f16824a);
                    this.f16824a = integer;
                    this.f16918p = (integer + 0.5f) / 100.0f;
                    continue;
                    break;
                case 9:
                    this.f16912j = typedArrayObtainStyledAttributes.getResourceId(index, this.f16912j);
                    continue;
                    break;
                case 10:
                    this.f16922u = typedArrayObtainStyledAttributes.getBoolean(index, this.f16922u);
                    continue;
                    break;
                case 11:
                    this.f16908f = typedArrayObtainStyledAttributes.getResourceId(index, this.f16908f);
                    break;
            }
            Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
        }
    }
}
