package v3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16879f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16880g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16881h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16882i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16883j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16884k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16885l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f16886m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f16887n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16888o = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f16889a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f16889a = sparseIntArray;
            sparseIntArray.append(4, 1);
            sparseIntArray.append(2, 2);
            sparseIntArray.append(11, 3);
            sparseIntArray.append(0, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(8, 6);
            sparseIntArray.append(9, 7);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(10, 8);
            sparseIntArray.append(7, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(5, 10);
        }
    }

    @Override // v3.c
    public final void a(HashMap<String, q> map) {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
    @Override // v3.c
    public final void c(Context context, AttributeSet attributeSet) {
        float f10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18512j);
        SparseIntArray sparseIntArray = a.f16889a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f16889a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.G0) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f16825b);
                        this.f16825b = resourceId;
                        if (resourceId == -1) {
                            this.f16826c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f16826c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f16825b = typedArrayObtainStyledAttributes.getResourceId(index, this.f16825b);
                        continue;
                    }
                    break;
                case 2:
                    this.f16824a = typedArrayObtainStyledAttributes.getInt(index, this.f16824a);
                    continue;
                    break;
                case 3:
                    this.f16879f = typedArrayObtainStyledAttributes.peekValue(index).type == 3 ? typedArrayObtainStyledAttributes.getString(index) : u3.c.f16439c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    continue;
                    break;
                case 4:
                    this.f16890e = typedArrayObtainStyledAttributes.getInteger(index, this.f16890e);
                    continue;
                    break;
                case 5:
                    this.f16881h = typedArrayObtainStyledAttributes.getInt(index, this.f16881h);
                    continue;
                    break;
                case 6:
                    this.f16884k = typedArrayObtainStyledAttributes.getFloat(index, this.f16884k);
                    continue;
                    break;
                case 7:
                    this.f16885l = typedArrayObtainStyledAttributes.getFloat(index, this.f16885l);
                    continue;
                    break;
                case 8:
                    f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f16883j);
                    this.f16882i = f10;
                    break;
                case 9:
                    this.f16888o = typedArrayObtainStyledAttributes.getInt(index, this.f16888o);
                    continue;
                    break;
                case 10:
                    this.f16880g = typedArrayObtainStyledAttributes.getInt(index, this.f16880g);
                    continue;
                    break;
                case 11:
                    this.f16882i = typedArrayObtainStyledAttributes.getFloat(index, this.f16882i);
                    continue;
                    break;
                case 12:
                    f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f16883j);
                    break;
                default:
                    Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    continue;
                    break;
            }
            this.f16883j = f10;
        }
        if (this.f16824a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }
}
