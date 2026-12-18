package f4;

import alldocumentreader.office.viewer.filereader.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f11013a = new ThreadLocal<>();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        boolean z10;
        boolean z11;
        int iA;
        float f10;
        resources = resources;
        attributeSet = attributeSet;
        theme = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r10 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr = new int[20];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == r10 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr2 = rb.a.f15845u;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr2) : theme.obtainStyledAttributes(attributeSet, iArr2, i10, i10);
                int resourceId = typedArrayObtainAttributes.getResourceId(i10, -1);
                if (resourceId == -1) {
                    color = typedArrayObtainAttributes.getColor(i10, -65281);
                } else {
                    ThreadLocal<TypedValue> threadLocal = f11013a;
                    TypedValue typedValue = threadLocal.get();
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    }
                    resources.getValue(resourceId, typedValue, (boolean) r10);
                    int i12 = typedValue.type;
                    if (i12 >= 28 && i12 <= 31) {
                        color = typedArrayObtainAttributes.getColor(i10, -65281);
                    } else {
                        try {
                            color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = typedArrayObtainAttributes.getColor(i10, -65281);
                        }
                    }
                }
                float f11 = typedArrayObtainAttributes.hasValue(r10) ? typedArrayObtainAttributes.getFloat(r10, 1.0f) : typedArrayObtainAttributes.hasValue(3) ? typedArrayObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                float f12 = (j4.a.a() && typedArrayObtainAttributes.hasValue(2)) ? typedArrayObtainAttributes.getFloat(2, -1.0f) : typedArrayObtainAttributes.getFloat(4, -1.0f);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i13 = 0;
                for (int i14 = 0; i14 < attributeCount; i14++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i14);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i15 = i13 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i14, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i13] = attributeNameResource;
                        i13 = i15;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i13);
                boolean z12 = f12 >= 0.0f && f12 <= 100.0f;
                if (f11 != 1.0f || z12) {
                    int iN = a0.a.n((int) ((Color.alpha(color) * f11) + 0.5f), 0, FunctionEval.FunctionID.EXTERNAL_FUNC);
                    if (z12) {
                        a aVarA = a.a(color);
                        k kVar = k.f11042k;
                        float f13 = aVarA.f11009b;
                        if (f13 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
                            depth2 = depth2;
                            i11 = i11;
                        } else {
                            float f14 = aVarA.f11008a;
                            float fMin = f14 < 0.0f ? 0.0f : Math.min(360.0f, f14);
                            float f15 = f13;
                            a aVar = null;
                            boolean z13 = true;
                            float f16 = 0.0f;
                            while (true) {
                                if (Math.abs(f16 - f13) >= 0.4f) {
                                    float f17 = 1000.0f;
                                    float f18 = 1000.0f;
                                    float f19 = 0.0f;
                                    float f20 = 100.0f;
                                    a aVar2 = null;
                                    while (true) {
                                        if (Math.abs(f19 - f20) <= 0.01f) {
                                            depth2 = depth2;
                                            i11 = i11;
                                            fMin = fMin;
                                            break;
                                        }
                                        float f21 = ((f20 - f19) / 2.0f) + f19;
                                        int iC = a.b(f21, f15, fMin).c(k.f11042k);
                                        float fO = a0.b.o(Color.red(iC));
                                        float fO2 = a0.b.o(Color.green(iC));
                                        float fO3 = a0.b.o(Color.blue(iC));
                                        float[] fArr = a0.b.H[1];
                                        float f22 = ((fO3 * fArr[2]) + ((fO2 * fArr[1]) + (fO * fArr[0]))) / 100.0f;
                                        float fCbrt = f22 <= 0.008856452f ? f22 * 903.2963f : (((float) Math.cbrt(f22)) * 116.0f) - 16.0f;
                                        float fAbs = Math.abs(f12 - fCbrt);
                                        if (fAbs < 0.2f) {
                                            a aVarA2 = a.a(iC);
                                            depth2 = depth2;
                                            a aVarB = a.b(aVarA2.f11010c, aVarA2.f11009b, fMin);
                                            float f23 = aVarA2.d - aVarB.d;
                                            f10 = f21;
                                            float f24 = aVarA2.f11011e - aVarB.f11011e;
                                            float f25 = aVarA2.f11012f - aVarB.f11012f;
                                            fMin = fMin;
                                            float fPow = (float) (Math.pow(Math.sqrt((f25 * f25) + (f24 * f24) + (f23 * f23)), 0.63d) * 1.41d);
                                            if (fPow <= 1.0f) {
                                                aVar2 = aVarA2;
                                                f18 = fPow;
                                                f17 = fAbs;
                                            }
                                        } else {
                                            depth2 = depth2;
                                            f10 = f21;
                                            fMin = fMin;
                                        }
                                        if (f17 == 0.0f && f18 == 0.0f) {
                                            break;
                                        }
                                        if (fCbrt < f12) {
                                            f19 = f10;
                                        } else {
                                            f20 = f10;
                                        }
                                        fMin = fMin;
                                        i11 = i11;
                                        depth2 = depth2;
                                    }
                                    a aVar3 = aVar2;
                                    if (!z13) {
                                        if (aVar3 == null) {
                                            f13 = f15;
                                        } else {
                                            aVar = aVar3;
                                            f16 = f15;
                                        }
                                        f15 = ((f13 - f16) / 2.0f) + f16;
                                    } else if (aVar3 != null) {
                                        color = aVar3.c(kVar);
                                    } else {
                                        f15 = ((f13 - f16) / 2.0f) + f16;
                                        z13 = false;
                                    }
                                } else {
                                    depth2 = depth2;
                                    i11 = i11;
                                    if (aVar != null) {
                                        color = aVar.c(kVar);
                                    }
                                    color = (16777215 & color) | (iN << 24);
                                    r10 = z10;
                                }
                            }
                        }
                        if (f12 < 1.0f) {
                            iA = -16777216;
                            z11 = true;
                        } else if (f12 > 99.0f) {
                            z11 = true;
                            iA = -1;
                        } else {
                            float f26 = (f12 + 16.0f) / 116.0f;
                            float f27 = (f12 > 8.0f ? 1 : (f12 == 8.0f ? 0 : -1)) > 0 ? f26 * f26 * f26 : f12 / 903.2963f;
                            float f28 = f26 * f26 * f26;
                            boolean z14 = f28 > 0.008856452f;
                            float f29 = z14 ? f28 : ((f26 * 116.0f) - 16.0f) / 903.2963f;
                            if (!z14) {
                                f28 = ((f26 * 116.0f) - 16.0f) / 903.2963f;
                            }
                            float[] fArr2 = a0.b.G;
                            z11 = true;
                            iA = g4.a.a(f29 * fArr2[0], f27 * fArr2[1], f28 * fArr2[2]);
                        }
                        color = iA;
                        z10 = z11;
                        color = (16777215 & color) | (iN << 24);
                        r10 = z10;
                    } else {
                        depth2 = depth2;
                        i11 = i11;
                    }
                    z10 = true;
                    color = (16777215 & color) | (iN << 24);
                    r10 = z10;
                } else {
                    depth2 = depth2;
                    i11 = i11;
                    r10 = 1;
                }
                int i16 = i11 + 1;
                int i17 = i11;
                if (i16 > iArr.length) {
                    int[] iArr4 = new int[i17 <= 4 ? 8 : i17 * 2];
                    System.arraycopy(iArr, 0, iArr4, 0, i17);
                    iArr = iArr4;
                }
                iArr[i17] = color;
                if (i16 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i17 > 4 ? i17 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i17);
                    objArr = objArr2;
                }
                objArr[i17] = iArrTrimStateSet;
                objArr = (int[][]) objArr;
                i11 = i16;
                depth2 = depth2;
                i10 = 0;
            } else {
                i11 = i11;
                depth2 = depth2;
                i10 = 0;
            }
        }
        int i18 = i11;
        int[] iArr5 = new int[i18];
        int[][] iArr6 = new int[i18][];
        System.arraycopy(iArr, 0, iArr5, 0, i18);
        System.arraycopy(objArr, 0, iArr6, 0, i18);
        return new ColorStateList(iArr6, iArr5);
    }
}
