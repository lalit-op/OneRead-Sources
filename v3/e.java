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
public final class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16843e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16844f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16845g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16846h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16847i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16848j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16849k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16850l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16851m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16852n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16853o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16854p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16855q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f16856r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f16857s = Float.NaN;
    public float t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f16858u = Float.NaN;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f16859a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f16859a = sparseIntArray;
            sparseIntArray.append(13, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(14, 3);
            sparseIntArray.append(10, 4);
            sparseIntArray.append(18, 5);
            sparseIntArray.append(17, 6);
            sparseIntArray.append(16, 7);
            sparseIntArray.append(19, 8);
            sparseIntArray.append(0, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(5, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(7, 13);
            sparseIntArray.append(15, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(1, 17);
            sparseIntArray.append(2, 18);
            sparseIntArray.append(8, 19);
            sparseIntArray.append(12, 20);
        }
    }

    public e() {
        this.d = new HashMap<>();
    }

    @Override // v3.c
    public final void a(HashMap<String, q> map) {
        int i10;
        float f10;
        String str = "add " + map.size() + " values";
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(2, stackTrace.length - 1);
        String strH = " ";
        for (int i11 = 1; i11 <= iMin; i11++) {
            StackTraceElement stackTraceElement = stackTrace[i11];
            String str2 = ".(" + stackTrace[i11].getFileName() + ":" + stackTrace[i11].getLineNumber() + ") " + stackTrace[i11].getMethodName();
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " ");
            Log.v("KeyCycle", str + strH + str2 + strH);
        }
        for (String str3 : map.keySet()) {
            q qVar = map.get(str3);
            str3.getClass();
            str3.hashCode();
            switch (str3) {
                case "rotationX":
                    i10 = this.f16824a;
                    f10 = this.f16853o;
                    break;
                case "rotationY":
                    i10 = this.f16824a;
                    f10 = this.f16854p;
                    break;
                case "translationX":
                    i10 = this.f16824a;
                    f10 = this.f16857s;
                    break;
                case "translationY":
                    i10 = this.f16824a;
                    f10 = this.t;
                    break;
                case "translationZ":
                    i10 = this.f16824a;
                    f10 = this.f16858u;
                    break;
                case "progress":
                    i10 = this.f16824a;
                    f10 = this.f16847i;
                    break;
                case "scaleX":
                    i10 = this.f16824a;
                    f10 = this.f16855q;
                    break;
                case "scaleY":
                    i10 = this.f16824a;
                    f10 = this.f16856r;
                    break;
                case "rotation":
                    i10 = this.f16824a;
                    f10 = this.f16851m;
                    break;
                case "elevation":
                    i10 = this.f16824a;
                    f10 = this.f16850l;
                    break;
                case "transitionPathRotate":
                    i10 = this.f16824a;
                    f10 = this.f16852n;
                    break;
                case "alpha":
                    i10 = this.f16824a;
                    f10 = this.f16849k;
                    break;
                case "waveOffset":
                    i10 = this.f16824a;
                    f10 = this.f16846h;
                    break;
                default:
                    Log.v("WARNING KeyCycle", "  UNKNOWN  ".concat(str3));
                    continue;
                    break;
            }
            qVar.b(f10, i10);
        }
    }

    @Override // v3.c
    public final void b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f16849k)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f16850l)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f16851m)) {
            hashSet.add(CellUtil.ROTATION);
        }
        if (!Float.isNaN(this.f16853o)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f16854p)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f16855q)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f16856r)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f16852n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f16857s)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f16858u)) {
            hashSet.add("translationZ");
        }
        if (this.d.size() > 0) {
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x011d  */
    @Override // v3.c
    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18511i);
        SparseIntArray sparseIntArray = a.f16859a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f16859a;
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
                    }
                    break;
                case 2:
                    this.f16824a = typedArrayObtainStyledAttributes.getInt(index, this.f16824a);
                    break;
                case 3:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f16843e = typedArrayObtainStyledAttributes.getInteger(index, this.f16843e);
                    break;
                case 5:
                    this.f16844f = typedArrayObtainStyledAttributes.getInt(index, this.f16844f);
                    break;
                case 6:
                    this.f16845g = typedArrayObtainStyledAttributes.getFloat(index, this.f16845g);
                    break;
                case 7:
                    this.f16846h = typedArrayObtainStyledAttributes.peekValue(index).type == 5 ? typedArrayObtainStyledAttributes.getDimension(index, this.f16846h) : typedArrayObtainStyledAttributes.getFloat(index, this.f16846h);
                    break;
                case 8:
                    this.f16848j = typedArrayObtainStyledAttributes.getInt(index, this.f16848j);
                    break;
                case 9:
                    this.f16849k = typedArrayObtainStyledAttributes.getFloat(index, this.f16849k);
                    break;
                case 10:
                    this.f16850l = typedArrayObtainStyledAttributes.getDimension(index, this.f16850l);
                    break;
                case 11:
                    this.f16851m = typedArrayObtainStyledAttributes.getFloat(index, this.f16851m);
                    break;
                case 12:
                    this.f16853o = typedArrayObtainStyledAttributes.getFloat(index, this.f16853o);
                    break;
                case 13:
                    this.f16854p = typedArrayObtainStyledAttributes.getFloat(index, this.f16854p);
                    break;
                case 14:
                    this.f16852n = typedArrayObtainStyledAttributes.getFloat(index, this.f16852n);
                    break;
                case 15:
                    this.f16855q = typedArrayObtainStyledAttributes.getFloat(index, this.f16855q);
                    break;
                case 16:
                    this.f16856r = typedArrayObtainStyledAttributes.getFloat(index, this.f16856r);
                    break;
                case 17:
                    this.f16857s = typedArrayObtainStyledAttributes.getDimension(index, this.f16857s);
                    break;
                case 18:
                    this.t = typedArrayObtainStyledAttributes.getDimension(index, this.t);
                    break;
                case 19:
                    this.f16858u = typedArrayObtainStyledAttributes.getDimension(index, this.f16858u);
                    break;
                case 20:
                    this.f16847i = typedArrayObtainStyledAttributes.getFloat(index, this.f16847i);
                    break;
                default:
                    Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
    }
}
