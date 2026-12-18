package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ConstraintAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AttributeType f3357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3358c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3361g;

    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3363a;

        static {
            int[] iArr = new int[AttributeType.values().length];
            f3363a = iArr;
            try {
                iArr[AttributeType.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3363a[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3363a[AttributeType.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3363a[AttributeType.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3363a[AttributeType.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3363a[AttributeType.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3363a[AttributeType.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.f3356a = constraintAttribute.f3356a;
        this.f3357b = constraintAttribute.f3357b;
        h(obj);
    }

    public ConstraintAttribute(String str, AttributeType attributeType, Object obj) {
        this.f3356a = str;
        this.f3357b = attributeType;
        h(obj);
    }

    public static int a(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + FunctionEval.FunctionID.EXTERNAL_FUNC;
    }

    public static void e(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        AttributeType attributeType;
        Object string;
        int integer;
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.f18508f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        AttributeType attributeType2 = null;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                attributeType2 = AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    attributeType = AttributeType.COLOR_TYPE;
                } else if (index == 2) {
                    attributeType = AttributeType.COLOR_DRAWABLE_TYPE;
                } else {
                    if (index == 7) {
                        attributeType = AttributeType.DIMENSION_TYPE;
                        dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == 4) {
                        attributeType = AttributeType.DIMENSION_TYPE;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == 5) {
                        attributeType = AttributeType.FLOAT_TYPE;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, Float.NaN);
                    } else if (index == 6) {
                        attributeType = AttributeType.INT_TYPE;
                        integer = typedArrayObtainStyledAttributes.getInteger(index, -1);
                        string = Integer.valueOf(integer);
                        Object obj = string;
                        attributeType2 = attributeType;
                        objValueOf = obj;
                    } else if (index == 8) {
                        attributeType = AttributeType.STRING_TYPE;
                        string = typedArrayObtainStyledAttributes.getString(index);
                        Object obj2 = string;
                        attributeType2 = attributeType;
                        objValueOf = obj2;
                    }
                    string = Float.valueOf(dimension);
                    Object obj3 = string;
                    attributeType2 = attributeType;
                    objValueOf = obj3;
                }
                integer = typedArrayObtainStyledAttributes.getColor(index, 0);
                string = Integer.valueOf(integer);
                Object obj4 = string;
                attributeType2 = attributeType;
                objValueOf = obj4;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new ConstraintAttribute(string2, attributeType2, objValueOf));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void f(View view, HashMap<String, ConstraintAttribute> map) {
        StringBuilder sb2;
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = map.get(str);
            String strD = a.a.d("set", str);
            try {
                switch (a.f3363a[constraintAttribute.f3357b.ordinal()]) {
                    case 1:
                        cls.getMethod(strD, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f3361g));
                        break;
                    case 2:
                        Method method = cls.getMethod(strD, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(constraintAttribute.f3361g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(strD, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f3358c));
                        break;
                    case 4:
                        cls.getMethod(strD, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.d));
                        break;
                    case 5:
                        cls.getMethod(strD, CharSequence.class).invoke(view, constraintAttribute.f3359e);
                        break;
                    case 6:
                        cls.getMethod(strD, Boolean.TYPE).invoke(view, Boolean.valueOf(constraintAttribute.f3360f));
                        break;
                    case 7:
                        cls.getMethod(strD, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.d));
                        break;
                }
            } catch (IllegalAccessException e4) {
                e = e4;
                sb2 = new StringBuilder(" Custom Attribute \"");
                sb2.append(str);
                sb2.append("\" not found on ");
                sb2.append(cls.getName());
                Log.e("TransitionLayout", sb2.toString());
                e.printStackTrace();
            } catch (NoSuchMethodException e10) {
                Log.e("TransitionLayout", e10.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strD);
            } catch (InvocationTargetException e11) {
                e = e11;
                sb2 = new StringBuilder(" Custom Attribute \"");
                sb2.append(str);
                sb2.append("\" not found on ");
                sb2.append(cls.getName());
                Log.e("TransitionLayout", sb2.toString());
                e.printStackTrace();
            }
        }
    }

    public final float b() {
        switch (a.f3363a[this.f3357b.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return this.f3358c;
            case 4:
                return this.d;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.f3360f ? 0.0f : 1.0f;
            case 7:
                return this.d;
            default:
                return Float.NaN;
        }
    }

    public final void c(float[] fArr) {
        switch (a.f3363a[this.f3357b.ordinal()]) {
            case 1:
            case 2:
                int i10 = this.f3361g;
                int i11 = (i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i12 = (i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i13 = (i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i14 = i10 & FunctionEval.FunctionID.EXTERNAL_FUNC;
                float fPow = (float) Math.pow(i12 / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(i13 / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow(i14 / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i11 / 255.0f;
                return;
            case 3:
                fArr[0] = this.f3358c;
                return;
            case 4:
                fArr[0] = this.d;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.f3360f ? 0.0f : 1.0f;
                return;
            case 7:
                fArr[0] = this.d;
                return;
            default:
                return;
        }
    }

    public final int d() {
        int i10 = a.f3363a[this.f3357b.ordinal()];
        return (i10 == 1 || i10 == 2) ? 4 : 1;
    }

    public final void g(View view, float[] fArr) {
        StringBuilder sb2;
        Class<?> cls = view.getClass();
        StringBuilder sb3 = new StringBuilder("set");
        String str = this.f3356a;
        sb3.append(str);
        String string = sb3.toString();
        try {
            boolean z10 = true;
            switch (a.f3363a[this.f3357b.ordinal()]) {
                case 1:
                    cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf((a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 2:
                    Method method = cls.getMethod(string, Drawable.class);
                    int iA = (a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iA);
                    method.invoke(view, colorDrawable);
                    return;
                case 3:
                    cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 4:
                    cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + str);
                case 6:
                    Method method2 = cls.getMethod(string, Boolean.TYPE);
                    Object[] objArr = new Object[1];
                    if (fArr[0] <= 0.5f) {
                        z10 = false;
                    }
                    objArr[0] = Boolean.valueOf(z10);
                    method2.invoke(view, objArr);
                    return;
                case 7:
                    cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e4) {
            e = e4;
            sb2 = new StringBuilder("cannot access method ");
            sb2.append(string);
            sb2.append("on View \"");
            sb2.append(v3.a.c(view));
            sb2.append("\"");
            Log.e("TransitionLayout", sb2.toString());
            e.printStackTrace();
        } catch (NoSuchMethodException e10) {
            e = e10;
            sb2 = new StringBuilder("no method ");
            sb2.append(string);
            sb2.append("on View \"");
            sb2.append(v3.a.c(view));
            sb2.append("\"");
            Log.e("TransitionLayout", sb2.toString());
            e.printStackTrace();
        } catch (InvocationTargetException e11) {
            e = e11;
            e.printStackTrace();
        }
    }

    public final void h(Object obj) {
        switch (a.f3363a[this.f3357b.ordinal()]) {
            case 1:
            case 2:
                this.f3361g = ((Integer) obj).intValue();
                break;
            case 3:
                this.f3358c = ((Integer) obj).intValue();
                break;
            case 4:
            case 7:
                this.d = ((Float) obj).floatValue();
                break;
            case 5:
                this.f3359e = (String) obj;
                break;
            case 6:
                this.f3360f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
