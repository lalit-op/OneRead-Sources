package z3;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f19699b = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f19701b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19702c;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f19702c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.f18524w);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f19700a = typedArrayObtainStyledAttributes.getResourceId(index, this.f19700a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f19702c);
                    this.f19702c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    "layout".equals(resourceTypeName);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f19703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f19704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f19705c;
        public final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f19706e;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f19703a = Float.NaN;
            this.f19704b = Float.NaN;
            this.f19705c = Float.NaN;
            this.d = Float.NaN;
            this.f19706e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.A);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f19706e);
                    this.f19706e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    "layout".equals(resourceTypeName);
                } else if (index == 1) {
                    this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
                } else if (index == 2) {
                    this.f19704b = typedArrayObtainStyledAttributes.getDimension(index, this.f19704b);
                } else if (index == 3) {
                    this.f19705c = typedArrayObtainStyledAttributes.getDimension(index, this.f19705c);
                } else if (index == 4) {
                    this.f19703a = typedArrayObtainStyledAttributes.getDimension(index, this.f19703a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean a(float f10, float f11) {
            float f12 = this.f19703a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f19704b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f19705c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.d;
            return Float.isNaN(f15) || f11 <= f15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public d(Context context, XmlResourceParser xmlResourceParser) {
        byte b10;
        this.f19698a = -1;
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.x);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f19698a = typedArrayObtainStyledAttributes.getResourceId(index, this.f19698a);
            }
        }
        try {
            int eventType = xmlResourceParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 != 0 && b10 != 1) {
                        if (b10 == 2) {
                            a aVar2 = new a(context, xmlResourceParser);
                            this.f19699b.put(aVar2.f19700a, aVar2);
                            aVar = aVar2;
                        } else if (b10 != 3) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b bVar = new b(context, xmlResourceParser);
                            if (aVar != null) {
                                aVar.f19701b.add(bVar);
                            }
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a A[PHI: r6
  0x005a: PHI (r6v3 z3.d$a) = (r6v2 z3.d$a), (r6v13 z3.d$a) binds: [B:31:0x0058, B:19:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x005d A[PHI: r3 r6
  0x005d: PHI (r3v5 int) = (r3v3 int), (r3v8 int) binds: [B:31:0x0058, B:19:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x005d: PHI (r6v6 z3.d$a) = (r6v2 z3.d$a), (r6v13 z3.d$a) binds: [B:31:0x0058, B:19:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    public final int a(int i10) {
        a aVarValueAt;
        int i11;
        float f10 = -1;
        SparseArray<a> sparseArray = this.f19699b;
        int i12 = 0;
        if (-1 == i10) {
            aVarValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(-1);
            if (aVarValueAt == null) {
                return -1;
            }
            while (true) {
                ArrayList<b> arrayList = aVarValueAt.f19701b;
                if (i12 >= arrayList.size()) {
                    i12 = -1;
                    break;
                }
                if (arrayList.get(i12).a(f10, f10)) {
                    break;
                }
                i12++;
            }
            if (-1 == i12) {
                return -1;
            }
            if (i12 == -1) {
                i11 = aVarValueAt.f19702c;
            } else {
                i11 = aVarValueAt.f19701b.get(i12).f19706e;
            }
        } else {
            aVarValueAt = sparseArray.get(i10);
            if (aVarValueAt == null) {
                return -1;
            }
            while (true) {
                ArrayList<b> arrayList2 = aVarValueAt.f19701b;
                if (i12 >= arrayList2.size()) {
                    i12 = -1;
                    break;
                }
                if (arrayList2.get(i12).a(f10, f10)) {
                    break;
                }
                i12++;
            }
            if (i12 == -1) {
                i11 = aVarValueAt.f19702c;
            } else {
                i11 = aVarValueAt.f19701b.get(i12).f19706e;
            }
        }
        return i11;
    }
}
