package v3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16827e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16828f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16829g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16830h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16831i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16832j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16833k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16834l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16835m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16836n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16837o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16838p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16839q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f16840r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f16841s = Float.NaN;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f16842a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f16842a = sparseIntArray;
            sparseIntArray.append(0, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(7, 4);
            sparseIntArray.append(8, 5);
            sparseIntArray.append(9, 6);
            sparseIntArray.append(1, 19);
            sparseIntArray.append(2, 20);
            sparseIntArray.append(5, 7);
            sparseIntArray.append(17, 8);
            sparseIntArray.append(16, 9);
            sparseIntArray.append(15, 10);
            sparseIntArray.append(13, 12);
            sparseIntArray.append(12, 13);
            sparseIntArray.append(6, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(10, 17);
            sparseIntArray.append(14, 18);
        }
    }

    public d() {
        this.d = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee  */
    @Override // v3.c
    public final void a(HashMap<String, q> map) {
        int i10;
        float f10;
        for (String str : map.keySet()) {
            q qVar = map.get(str);
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.d.get(str.substring(7));
                if (constraintAttribute != null) {
                    ((q.b) qVar).f16983f.append(this.f16824a, constraintAttribute);
                }
            } else {
                switch (str) {
                    case "rotationX":
                        if (Float.isNaN(this.f16831i)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16831i;
                            break;
                        }
                        break;
                    case "rotationY":
                        if (Float.isNaN(this.f16832j)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16832j;
                            break;
                        }
                        break;
                    case "translationX":
                        if (Float.isNaN(this.f16838p)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16838p;
                            break;
                        }
                        break;
                    case "translationY":
                        if (Float.isNaN(this.f16839q)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16839q;
                            break;
                        }
                        break;
                    case "translationZ":
                        if (Float.isNaN(this.f16840r)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16840r;
                            break;
                        }
                        break;
                    case "progress":
                        if (Float.isNaN(this.f16841s)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16841s;
                            break;
                        }
                        break;
                    case "scaleX":
                        if (Float.isNaN(this.f16836n)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16836n;
                            break;
                        }
                        break;
                    case "scaleY":
                        if (Float.isNaN(this.f16837o)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16837o;
                            break;
                        }
                        break;
                    case "transformPivotX":
                        if (Float.isNaN(this.f16831i)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16833k;
                            break;
                        }
                        break;
                    case "transformPivotY":
                        if (Float.isNaN(this.f16832j)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16834l;
                            break;
                        }
                        break;
                    case "rotation":
                        if (Float.isNaN(this.f16830h)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16830h;
                            break;
                        }
                        break;
                    case "elevation":
                        if (Float.isNaN(this.f16829g)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16829g;
                            break;
                        }
                        break;
                    case "transitionPathRotate":
                        if (Float.isNaN(this.f16835m)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16835m;
                            break;
                        }
                        break;
                    case "alpha":
                        if (Float.isNaN(this.f16828f)) {
                            break;
                        } else {
                            i10 = this.f16824a;
                            f10 = this.f16828f;
                            break;
                        }
                        break;
                    default:
                        Log.v("KeyAttributes", "UNKNOWN addValues \"" + str + "\"");
                        continue;
                        break;
                }
                qVar.b(f10, i10);
            }
        }
    }

    @Override // v3.c
    public final void b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f16828f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f16829g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f16830h)) {
            hashSet.add(CellUtil.ROTATION);
        }
        if (!Float.isNaN(this.f16831i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f16832j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f16833k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f16834l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f16838p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f16839q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f16840r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f16835m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f16836n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f16836n)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f16841s)) {
            hashSet.add("progress");
        }
        if (this.d.size() > 0) {
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    @Override // v3.c
    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18510h);
        SparseIntArray sparseIntArray = a.f16842a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f16842a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f16828f = typedArrayObtainStyledAttributes.getFloat(index, this.f16828f);
                    break;
                case 2:
                    this.f16829g = typedArrayObtainStyledAttributes.getDimension(index, this.f16829g);
                    break;
                case 3:
                case 11:
                default:
                    Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.f16830h = typedArrayObtainStyledAttributes.getFloat(index, this.f16830h);
                    break;
                case 5:
                    this.f16831i = typedArrayObtainStyledAttributes.getFloat(index, this.f16831i);
                    break;
                case 6:
                    this.f16832j = typedArrayObtainStyledAttributes.getFloat(index, this.f16832j);
                    break;
                case 7:
                    this.f16836n = typedArrayObtainStyledAttributes.getFloat(index, this.f16836n);
                    break;
                case 8:
                    this.f16835m = typedArrayObtainStyledAttributes.getFloat(index, this.f16835m);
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
                    this.f16827e = typedArrayObtainStyledAttributes.getInteger(index, this.f16827e);
                    break;
                case 14:
                    this.f16837o = typedArrayObtainStyledAttributes.getFloat(index, this.f16837o);
                    break;
                case 15:
                    this.f16838p = typedArrayObtainStyledAttributes.getDimension(index, this.f16838p);
                    break;
                case 16:
                    this.f16839q = typedArrayObtainStyledAttributes.getDimension(index, this.f16839q);
                    break;
                case 17:
                    this.f16840r = typedArrayObtainStyledAttributes.getDimension(index, this.f16840r);
                    break;
                case 18:
                    this.f16841s = typedArrayObtainStyledAttributes.getFloat(index, this.f16841s);
                    break;
                case 19:
                    this.f16833k = typedArrayObtainStyledAttributes.getDimension(index, this.f16833k);
                    break;
                case 20:
                    this.f16834l = typedArrayObtainStyledAttributes.getDimension(index, this.f16834l);
                    break;
            }
        }
    }

    @Override // v3.c
    public final void d(HashMap<String, Integer> map) {
        if (this.f16827e == -1) {
            return;
        }
        if (!Float.isNaN(this.f16828f)) {
            map.put("alpha", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16829g)) {
            map.put("elevation", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16830h)) {
            map.put(CellUtil.ROTATION, Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16831i)) {
            map.put("rotationX", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16832j)) {
            map.put("rotationY", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16833k)) {
            map.put("transformPivotX", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16834l)) {
            map.put("transformPivotY", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16838p)) {
            map.put("translationX", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16839q)) {
            map.put("translationY", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16840r)) {
            map.put("translationZ", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16835m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16836n)) {
            map.put("scaleX", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16837o)) {
            map.put("scaleY", Integer.valueOf(this.f16827e));
        }
        if (!Float.isNaN(this.f16841s)) {
            map.put("progress", Integer.valueOf(this.f16827e));
        }
        if (this.d.size() > 0) {
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                map.put(a.a.d("CUSTOM,", it.next()), Integer.valueOf(this.f16827e));
            }
        }
    }
}
