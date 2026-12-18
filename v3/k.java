package v3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16891e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16892f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16893g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16894h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16895i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16896j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16897k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16898l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16899m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16900n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16901o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16902p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16903q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16904r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f16905s = Float.NaN;
    public float t = 0.0f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f16906a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f16906a = sparseIntArray;
            sparseIntArray.append(0, 1);
            sparseIntArray.append(9, 2);
            sparseIntArray.append(5, 4);
            sparseIntArray.append(6, 5);
            sparseIntArray.append(7, 6);
            sparseIntArray.append(3, 7);
            sparseIntArray.append(15, 8);
            sparseIntArray.append(14, 9);
            sparseIntArray.append(13, 10);
            sparseIntArray.append(11, 12);
            sparseIntArray.append(10, 13);
            sparseIntArray.append(4, 14);
            sparseIntArray.append(1, 15);
            sparseIntArray.append(2, 16);
            sparseIntArray.append(8, 17);
            sparseIntArray.append(12, 18);
            sparseIntArray.append(18, 20);
            sparseIntArray.append(17, 21);
            sparseIntArray.append(19, 19);
        }
    }

    public k() {
        this.d = new HashMap<>();
    }

    @Override // v3.c
    public final void a(HashMap<String, q> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // v3.c
    public final void b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f16892f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f16893g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f16894h)) {
            hashSet.add(CellUtil.ROTATION);
        }
        if (!Float.isNaN(this.f16895i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f16896j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f16900n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f16901o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f16902p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f16897k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f16898l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f16899m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f16903q)) {
            hashSet.add("progress");
        }
        if (this.d.size() > 0) {
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ce  */
    @Override // v3.c
    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18513k);
        SparseIntArray sparseIntArray = a.f16906a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f16906a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f16892f = typedArrayObtainStyledAttributes.getFloat(index, this.f16892f);
                    break;
                case 2:
                    this.f16893g = typedArrayObtainStyledAttributes.getDimension(index, this.f16893g);
                    break;
                case 3:
                case 11:
                default:
                    Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.f16894h = typedArrayObtainStyledAttributes.getFloat(index, this.f16894h);
                    break;
                case 5:
                    this.f16895i = typedArrayObtainStyledAttributes.getFloat(index, this.f16895i);
                    break;
                case 6:
                    this.f16896j = typedArrayObtainStyledAttributes.getFloat(index, this.f16896j);
                    break;
                case 7:
                    this.f16898l = typedArrayObtainStyledAttributes.getFloat(index, this.f16898l);
                    break;
                case 8:
                    this.f16897k = typedArrayObtainStyledAttributes.getFloat(index, this.f16897k);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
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
                    }
                    break;
                case 12:
                    this.f16824a = typedArrayObtainStyledAttributes.getInt(index, this.f16824a);
                    break;
                case 13:
                    this.f16891e = typedArrayObtainStyledAttributes.getInteger(index, this.f16891e);
                    break;
                case 14:
                    this.f16899m = typedArrayObtainStyledAttributes.getFloat(index, this.f16899m);
                    break;
                case 15:
                    this.f16900n = typedArrayObtainStyledAttributes.getDimension(index, this.f16900n);
                    break;
                case 16:
                    this.f16901o = typedArrayObtainStyledAttributes.getDimension(index, this.f16901o);
                    break;
                case 17:
                    this.f16902p = typedArrayObtainStyledAttributes.getDimension(index, this.f16902p);
                    break;
                case 18:
                    this.f16903q = typedArrayObtainStyledAttributes.getFloat(index, this.f16903q);
                    break;
                case 19:
                    this.f16904r = typedArrayObtainStyledAttributes.getInt(index, this.f16904r);
                    break;
                case 20:
                    this.f16905s = typedArrayObtainStyledAttributes.getFloat(index, this.f16905s);
                    break;
                case 21:
                    this.t = typedArrayObtainStyledAttributes.peekValue(index).type == 5 ? typedArrayObtainStyledAttributes.getDimension(index, this.t) : typedArrayObtainStyledAttributes.getFloat(index, this.t);
                    break;
            }
        }
    }

    @Override // v3.c
    public final void d(HashMap<String, Integer> map) {
        if (this.f16891e == -1) {
            return;
        }
        if (!Float.isNaN(this.f16892f)) {
            map.put("alpha", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16893g)) {
            map.put("elevation", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16894h)) {
            map.put(CellUtil.ROTATION, Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16895i)) {
            map.put("rotationX", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16896j)) {
            map.put("rotationY", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16900n)) {
            map.put("translationX", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16901o)) {
            map.put("translationY", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16902p)) {
            map.put("translationZ", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16897k)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16898l)) {
            map.put("scaleX", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16898l)) {
            map.put("scaleY", Integer.valueOf(this.f16891e));
        }
        if (!Float.isNaN(this.f16903q)) {
            map.put("progress", Integer.valueOf(this.f16891e));
        }
        if (this.d.size() > 0) {
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                map.put(a.a.d("CUSTOM,", it.next()), Integer.valueOf(this.f16891e));
            }
        }
    }
}
