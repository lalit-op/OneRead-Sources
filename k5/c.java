package k5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import f4.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    public static class a implements TypeEvaluator<g4.c.a[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g4.c.a[] f13273a;

        @Override // android.animation.TypeEvaluator
        public final g4.c.a[] evaluate(float f10, g4.c.a[] aVarArr, g4.c.a[] aVarArr2) {
            g4.c.a[] aVarArr3 = aVarArr;
            g4.c.a[] aVarArr4 = aVarArr2;
            if (!g4.c.a(aVarArr3, aVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!g4.c.a(this.f13273a, aVarArr3)) {
                this.f13273a = g4.c.e(aVarArr3);
            }
            for (int i10 = 0; i10 < aVarArr3.length; i10++) {
                g4.c.a aVar = this.f13273a[i10];
                g4.c.a aVar2 = aVarArr3[i10];
                g4.c.a aVar3 = aVarArr4[i10];
                aVar.getClass();
                aVar.f11450a = aVar2.f11450a;
                int i11 = 0;
                while (true) {
                    float[] fArr = aVar2.f11451b;
                    if (i11 < fArr.length) {
                        aVar.f11451b[i11] = (aVar3.f11451b[i11] * f10) + ((1.0f - f10) * fArr[i11]);
                        i11++;
                    }
                }
            }
            return this.f13273a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x030a  */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i10) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        PropertyValuesHolder propertyValuesHolderC;
        int size;
        int i11;
        float f10;
        Keyframe keyframeOfFloat;
        Animator animatorE;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        int depth = xmlResourceParser.getDepth();
        Animator animator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            int i12 = 3;
            boolean z10 = false;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i13 = 1;
            if (next == 1) {
                break;
            }
            int i14 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    e(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    animatorE = objectAnimator;
                } else {
                    if (name.equals("animator")) {
                        animatorE = e(context, resources, theme, attributeSet, null, xmlResourceParser);
                    } else if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray typedArrayF = j.f(resources2, theme2, attributeSet, k5.a.f13262h);
                        a(context, resources, theme, xmlResourceParser, attributeSet, animatorSet2, j.c(typedArrayF, xmlResourceParser, "ordering", 0, 0));
                        typedArrayF.recycle();
                        animator = animatorSet2;
                    } else {
                        String str2 = "propertyValuesHolder";
                        if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                        }
                        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                        ArrayList arrayList2 = null;
                        while (true) {
                            int eventType = xmlResourceParser.getEventType();
                            if (eventType == i12 || eventType == i13) {
                                break;
                            }
                            if (eventType != i14) {
                                xmlResourceParser.next();
                            } else {
                                if (xmlResourceParser.getName().equals(str2)) {
                                    TypedArray typedArrayF2 = j.f(resources2, theme2, attributeSetAsAttributeSet, k5.a.f13263i);
                                    String strD = j.d(typedArrayF2, xmlResourceParser, "propertyName", i12);
                                    int iC = j.c(typedArrayF2, xmlResourceParser, "valueType", i14, 4);
                                    int i15 = iC;
                                    ArrayList arrayList3 = null;
                                    while (true) {
                                        int next2 = xmlResourceParser.next();
                                        attributeSet2 = attributeSetAsAttributeSet;
                                        if (next2 == i12 || next2 == 1) {
                                            break;
                                        }
                                        if (xmlResourceParser.getName().equals("keyframe")) {
                                            int[] iArr = k5.a.f13264j;
                                            if (i15 == 4) {
                                                TypedArray typedArrayF3 = j.f(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                TypedValue typedValuePeekValue = !j.e(xmlResourceParser, "value") ? null : typedArrayF3.peekValue(0);
                                                i15 = ((typedValuePeekValue != null) && d(typedValuePeekValue.type)) ? 3 : 0;
                                                typedArrayF3.recycle();
                                            }
                                            TypedArray typedArrayF4 = j.f(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                            float fB = j.b(typedArrayF4, xmlResourceParser, "fraction", 3, -1.0f);
                                            TypedValue typedValuePeekValue2 = !j.e(xmlResourceParser, "value") ? null : typedArrayF4.peekValue(0);
                                            boolean z11 = typedValuePeekValue2 != null;
                                            int i16 = i15 == 4 ? (z11 && d(typedValuePeekValue2.type)) ? 3 : 0 : i15;
                                            if (!z11) {
                                                keyframeOfFloat = i16 == 0 ? Keyframe.ofFloat(fB) : Keyframe.ofInt(fB);
                                            } else if (i16 != 0) {
                                                keyframeOfFloat = (i16 == 1 || i16 == 3) ? Keyframe.ofInt(fB, j.c(typedArrayF4, xmlResourceParser, "value", 0, 0)) : null;
                                            } else {
                                                keyframeOfFloat = Keyframe.ofFloat(fB, j.b(typedArrayF4, xmlResourceParser, "value", 0, 0.0f));
                                            }
                                            int resourceId = !j.e(xmlResourceParser, "interpolator") ? 0 : typedArrayF4.getResourceId(1, 0);
                                            if (resourceId > 0) {
                                                keyframeOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                            }
                                            typedArrayF4.recycle();
                                            ArrayList arrayList4 = arrayList3;
                                            if (keyframeOfFloat != null) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(keyframeOfFloat);
                                                arrayList3 = arrayList4;
                                            }
                                            xmlResourceParser.next();
                                        }
                                        resources2 = resources;
                                        theme2 = theme;
                                        attributeSetAsAttributeSet = attributeSet2;
                                        str2 = str2;
                                        i12 = 3;
                                    }
                                    str = str2;
                                    ArrayList arrayList5 = arrayList3;
                                    if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                                        i12 = 3;
                                        propertyValuesHolderC = null;
                                    } else {
                                        Keyframe keyframe = (Keyframe) arrayList5.get(0);
                                        Keyframe keyframe2 = (Keyframe) arrayList5.get(size - 1);
                                        float fraction = keyframe2.getFraction();
                                        if (fraction < 1.0f) {
                                            if (fraction < 0.0f) {
                                                keyframe2.setFraction(1.0f);
                                            } else {
                                                arrayList5.add(arrayList5.size(), b(keyframe2, 1.0f));
                                                size++;
                                            }
                                        }
                                        float fraction2 = keyframe.getFraction();
                                        if (fraction2 != 0.0f) {
                                            if (fraction2 < 0.0f) {
                                                keyframe.setFraction(0.0f);
                                            } else {
                                                arrayList5.add(0, b(keyframe, 0.0f));
                                                size++;
                                            }
                                        }
                                        Keyframe[] keyframeArr = new Keyframe[size];
                                        arrayList5.toArray(keyframeArr);
                                        int i17 = 0;
                                        while (i17 < size) {
                                            Keyframe keyframe3 = keyframeArr[i17];
                                            if (keyframe3.getFraction() >= 0.0f) {
                                                i11 = size;
                                            } else {
                                                if (i17 == 0) {
                                                    f10 = 0.0f;
                                                } else {
                                                    int i18 = size - 1;
                                                    if (i17 == i18) {
                                                        f10 = 1.0f;
                                                    } else {
                                                        int i19 = i17 + 1;
                                                        int i20 = i17;
                                                        while (i19 < i18 && keyframeArr[i19].getFraction() < 0.0f) {
                                                            int i21 = i19;
                                                            i19++;
                                                            i20 = i21;
                                                        }
                                                        float fraction3 = (keyframeArr[i20 + 1].getFraction() - keyframeArr[i17 - 1].getFraction()) / ((i20 - i17) + 2);
                                                        int i22 = i17;
                                                        while (true) {
                                                            i11 = size;
                                                            if (i22 <= i20) {
                                                                keyframeArr[i22].setFraction(keyframeArr[i22 - 1].getFraction() + fraction3);
                                                                i22++;
                                                                size = i11;
                                                                i20 = i20;
                                                            }
                                                        }
                                                    }
                                                }
                                                keyframe3.setFraction(f10);
                                                i11 = size;
                                            }
                                            i17++;
                                            size = i11;
                                        }
                                        propertyValuesHolderC = PropertyValuesHolder.ofKeyframe(strD, keyframeArr);
                                        i12 = 3;
                                        if (i15 == 3) {
                                            propertyValuesHolderC.setEvaluator(d.f13274a);
                                        }
                                    }
                                    if (propertyValuesHolderC == null) {
                                        propertyValuesHolderC = c(typedArrayF2, iC, 0, 1, strD);
                                    }
                                    if (propertyValuesHolderC != null) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(propertyValuesHolderC);
                                    }
                                    typedArrayF2.recycle();
                                } else {
                                    attributeSet2 = attributeSetAsAttributeSet;
                                    str = str2;
                                }
                                xmlResourceParser.next();
                                resources2 = resources;
                                theme2 = theme;
                                attributeSetAsAttributeSet = attributeSet2;
                                str2 = str;
                                i13 = 1;
                                i14 = 2;
                            }
                        }
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            propertyValuesHolderArr = new PropertyValuesHolder[size2];
                            for (int i23 = 0; i23 < size2; i23++) {
                                propertyValuesHolderArr[i23] = (PropertyValuesHolder) arrayList2.get(i23);
                            }
                        } else {
                            propertyValuesHolderArr = null;
                        }
                        if (propertyValuesHolderArr != null && (animator instanceof ValueAnimator)) {
                            ((ValueAnimator) animator).setValues(propertyValuesHolderArr);
                        }
                        z10 = true;
                        animator = animator;
                    }
                    if (animatorSet != null && !z10) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(animator);
                    }
                    resources2 = resources;
                    theme2 = theme;
                }
                animator = animatorE;
                if (animatorSet != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animator);
                }
                resources2 = resources;
                theme2 = theme;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i24 = 0;
            while (it.hasNext()) {
                animatorArr[i24] = (Animator) it.next();
                i24++;
            }
            if (i10 == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animator;
    }

    public static Keyframe b(Keyframe keyframe, float f10) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f10);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f10) : Keyframe.ofObject(f10);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i10, int i11, int i12, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        boolean z10 = typedValuePeekValue != null;
        int i13 = z10 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i12);
        boolean z11 = typedValuePeekValue2 != null;
        int i14 = z11 ? typedValuePeekValue2.type : 0;
        if (i10 == 4) {
            i10 = ((z10 && d(i13)) || (z11 && d(i14))) ? 3 : 0;
        }
        boolean z12 = i10 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i10 == 2) {
            String string = typedArray.getString(i11);
            String string2 = typedArray.getString(i12);
            g4.c.a[] aVarArrC = g4.c.c(string);
            g4.c.a[] aVarArrC2 = g4.c.c(string2);
            if (aVarArrC == null && aVarArrC2 == null) {
                return null;
            }
            if (aVarArrC == null) {
                if (aVarArrC2 != null) {
                    return PropertyValuesHolder.ofObject(str, new a(), aVarArrC2);
                }
                return null;
            }
            a aVar = new a();
            if (aVarArrC2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC);
            } else {
                if (!g4.c.a(aVarArrC, aVarArrC2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC, aVarArrC2);
            }
            return propertyValuesHolderOfObject;
        }
        d dVar = i10 == 3 ? d.f13274a : null;
        if (z12) {
            if (z10) {
                float dimension = i13 == 5 ? typedArray.getDimension(i11, 0.0f) : typedArray.getFloat(i11, 0.0f);
                if (z11) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i14 == 5 ? typedArray.getDimension(i12, 0.0f) : typedArray.getFloat(i12, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i14 == 5 ? typedArray.getDimension(i12, 0.0f) : typedArray.getFloat(i12, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z10) {
            if (i13 == 5) {
                color2 = (int) typedArray.getDimension(i11, 0.0f);
            } else {
                color2 = d(i13) ? typedArray.getColor(i11, 0) : typedArray.getInt(i11, 0);
            }
            if (z11) {
                if (i14 == 5) {
                    color3 = (int) typedArray.getDimension(i12, 0.0f);
                } else {
                    color3 = d(i14) ? typedArray.getColor(i12, 0) : typedArray.getInt(i12, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z11) {
            if (i14 == 5) {
                color = (int) typedArray.getDimension(i12, 0.0f);
            } else {
                color = d(i14) ? typedArray.getColor(i12, 0) : typedArray.getInt(i12, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || dVar == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(dVar);
        return propertyValuesHolderOfInt;
    }

    public static boolean d(int i10) {
        return i10 >= 28 && i10 <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator2;
        TypedArray typedArrayF = j.f(resources, theme, attributeSet, k5.a.f13261g);
        TypedArray typedArrayF2 = j.f(resources, theme, attributeSet, k5.a.f13265k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long jC = j.c(typedArrayF, xmlResourceParser, "duration", 1, 300);
        int resourceId = 0;
        long jC2 = j.c(typedArrayF, xmlResourceParser, "startOffset", 2, 0);
        int iC = j.c(typedArrayF, xmlResourceParser, "valueType", 7, 4);
        if (j.e(xmlResourceParser, "valueFrom") && j.e(xmlResourceParser, "valueTo")) {
            if (iC == 4) {
                TypedValue typedValuePeekValue = typedArrayF.peekValue(5);
                boolean z10 = typedValuePeekValue != null;
                int i10 = z10 ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayF.peekValue(6);
                boolean z11 = typedValuePeekValue2 != null;
                iC = ((z10 && d(i10)) || (z11 && d(z11 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderC = c(typedArrayF, iC, 5, 6, "");
            if (propertyValuesHolderC != null) {
                valueAnimator3.setValues(propertyValuesHolderC);
            }
        }
        valueAnimator3.setDuration(jC);
        valueAnimator3.setStartDelay(jC2);
        valueAnimator3.setRepeatCount(j.c(typedArrayF, xmlResourceParser, "repeatCount", 3, 0));
        valueAnimator3.setRepeatMode(j.c(typedArrayF, xmlResourceParser, "repeatMode", 4, 1));
        if (typedArrayF2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String strD = j.d(typedArrayF2, xmlResourceParser, "pathData", 1);
            if (strD != null) {
                String strD2 = j.d(typedArrayF2, xmlResourceParser, "propertyXName", 2);
                String strD3 = j.d(typedArrayF2, xmlResourceParser, "propertyYName", 3);
                if (strD2 == null && strD3 == null) {
                    throw new InflateException(typedArrayF2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathD = g4.c.d(strD);
                PathMeasure pathMeasure = new PathMeasure(pathD, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathD, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f10 = length / (iMin - 1);
                valueAnimator = valueAnimator3;
                typedArray = typedArrayF;
                int i11 = 0;
                float f11 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i12 = iMin;
                    pathMeasure2.getPosTan(f11 - ((Float) arrayList.get(i11)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f11 += f10;
                    int i13 = i11 + 1;
                    if (i13 < arrayList.size() && f11 > ((Float) arrayList.get(i13)).floatValue()) {
                        pathMeasure2.nextContour();
                        i11 = i13;
                    }
                    resourceId++;
                    iMin = i12;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strD2 != null ? PropertyValuesHolder.ofFloat(strD2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strD3 != null ? PropertyValuesHolder.ofFloat(strD3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator2.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator = valueAnimator3;
                typedArray = typedArrayF;
                objectAnimator2.setPropertyName(j.d(typedArrayF2, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
            typedArray = typedArrayF;
        }
        if (j.e(xmlResourceParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator2 = valueAnimator;
        }
        typedArray2.recycle();
        if (typedArrayF2 != null) {
            typedArrayF2.recycle();
        }
        return valueAnimator2;
    }
}
