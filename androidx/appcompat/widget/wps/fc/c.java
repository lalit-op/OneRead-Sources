package androidx.appcompat.widget.wps.fc;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.ddf.AbstractEscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherArrayProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherComplexProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.hslf.model.Sheet;
import androidx.appcompat.widget.wps.fc.hslf.record.ColorSchemeAtom;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.fc.util.StringUtil;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import m2.e;
import w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f2501a = x1.a.f18672h * 72.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2502b = {0, 64};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f2503c = {0, -84};
    public static final byte[] d = {0, -80};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f2504e = {1, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f2505f = {3, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f2506g = {1, 32};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f2507h = {0, -83};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f2508i = {0, -81};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f2509j = {0, -77};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f2510k = {1, 96};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f2511l = {0, -128};

    public static d1.a A(EscherContainerRecord escherContainerRecord, Rectangle rectangle) {
        Path path;
        float f10;
        int i10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        int i11;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 16709);
        if (escherArrayProperty == null) {
            escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 325);
        }
        EscherArrayProperty escherArrayProperty2 = (EscherArrayProperty) i(escherOptRecord, 16710);
        if (escherArrayProperty2 == null) {
            escherArrayProperty2 = (EscherArrayProperty) i(escherOptRecord, 326);
        }
        d1.a aVarD = null;
        if (escherArrayProperty == null || escherArrayProperty2 == null) {
            return null;
        }
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 322);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 323);
        float propertyValue = escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() : 0.0f;
        float propertyValue2 = escherSimpleProperty2 != null ? escherSimpleProperty2.getPropertyValue() : 0.0f;
        Matrix matrix = new Matrix();
        if (propertyValue > 0.0f && propertyValue2 > 0.0f) {
            matrix.postScale(rectangle.width / propertyValue, rectangle.height / propertyValue2);
        }
        EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) i(escherOptRecord, 464);
        if (escherSimpleProperty3 != null && escherSimpleProperty3.getPropertyValue() > 0) {
            d dVar = new d((byte) escherSimpleProperty3.getPropertyValue(), B(escherContainerRecord), z(escherContainerRecord));
            int iRound = Math.round(u(escherContainerRecord) * x1.a.f18670f);
            int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
            escherArrayProperty2.getNumberOfElementsInArray();
            byte[] element = escherArrayProperty.getElement(0);
            if (element.length == 8) {
                f10 = LittleEndian.getInt(element, 0);
                i10 = LittleEndian.getInt(element, 4);
            } else {
                f10 = LittleEndian.getShort(element, 0);
                i10 = LittleEndian.getShort(element, 2);
            }
            float f18 = i10;
            float f19 = f10;
            byte[] element2 = escherArrayProperty2.getElement(1);
            if (Arrays.equals(element2, f2507h) || Arrays.equals(element2, f2508i) || Arrays.equals(element2, f2509j) || Arrays.equals(element2, f2506g)) {
                if (4 <= numberOfElementsInArray) {
                    byte[] element3 = escherArrayProperty.getElement(1);
                    byte[] element4 = escherArrayProperty.getElement(2);
                    byte[] element5 = escherArrayProperty.getElement(3);
                    if (element3.length == 8 && element4.length == 8 && element5.length == 8) {
                        float f20 = LittleEndian.getInt(element3, 0);
                        float f21 = LittleEndian.getInt(element3, 4);
                        float f22 = LittleEndian.getInt(element4, 0);
                        float f23 = LittleEndian.getInt(element4, 4);
                        f11 = LittleEndian.getInt(element5, 0);
                        f12 = f21;
                        f13 = LittleEndian.getInt(element5, 4);
                        f14 = f23;
                        f15 = f20;
                        f16 = f22;
                    } else {
                        float f24 = LittleEndian.getShort(element3, 0);
                        float f25 = LittleEndian.getShort(element3, 2);
                        float f26 = LittleEndian.getShort(element4, 0);
                        float f27 = LittleEndian.getShort(element4, 2);
                        f11 = LittleEndian.getShort(element5, 0);
                        f12 = f25;
                        f13 = LittleEndian.getShort(element5, 2);
                        f14 = f27;
                        f15 = f24;
                        f16 = f26;
                    }
                    aVarD = d1.b.d(f11, f13, f16, f14, f15, f12, f19, f18, dVar, (int) ((iRound * propertyValue) / rectangle.width));
                }
            } else if ((Arrays.equals(element2, f2503c) || Arrays.equals(element2, d) || Arrays.equals(element2, f2504e) || Arrays.equals(element2, f2505f)) && 2 <= numberOfElementsInArray) {
                byte[] element6 = escherArrayProperty.getElement(1);
                if (element6.length == 8) {
                    f17 = LittleEndian.getInt(element6, 0);
                    i11 = LittleEndian.getInt(element6, 4);
                } else {
                    f17 = LittleEndian.getShort(element6, 0);
                    i11 = LittleEndian.getShort(element6, 2);
                }
                aVarD = d1.b.e(f17, i11, f19, f18, dVar, (int) ((iRound * propertyValue) / rectangle.width));
            }
        }
        if (aVarD != null && (path = aVarD.f10149a) != null) {
            path.transform(matrix);
        }
        return aVarD;
    }

    public static int B(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 466)) == null) {
            return 1;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public static float C(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), ShapeTypes.FLOW_CHART_PROCESS);
        return escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() / 9525.0f : f2501a;
    }

    public static float D(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 129);
        return escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() / 9525.0f : f2501a * 2.0f;
    }

    public static float E(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), ShapeTypes.PLUS);
        return escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() / 9525.0f : f2501a * 2.0f;
    }

    public static float F(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), ShapeTypes.DOUBLE_WAVE);
        return escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() / 9525.0f : f2501a;
    }

    public static String G(EscherContainerRecord escherContainerRecord) {
        EscherComplexProperty escherComplexProperty = (EscherComplexProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 192);
        if (escherComplexProperty != null) {
            return StringUtil.getFromUnicodeLE(escherComplexProperty.getComplexData());
        }
        return null;
    }

    public static boolean H(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 511);
        return escherSimpleProperty == null || (escherSimpleProperty.getPropertyValue() & FunctionEval.FunctionID.EXTERNAL_FUNC) != 0;
    }

    public static boolean I(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        return (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 959)) == null || escherSimpleProperty.getPropertyValue() != 131074) ? false : true;
    }

    public static boolean J(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 406);
        return escherSimpleProperty != null && escherSimpleProperty.getPropertyValue() > 0;
    }

    public static boolean K(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), ShapeTypes.FLOW_CHART_DECISION);
        return escherSimpleProperty == null || escherSimpleProperty.getPropertyValue() != 2;
    }

    public static Float[] a(EscherContainerRecord escherContainerRecord) {
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        if (escherOptRecord != null) {
            HashMap map = new HashMap();
            int i10 = 0;
            for (int i11 = 0; i11 < 10; i11++) {
                EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, i11 + 327);
                if (escherSimpleProperty != null) {
                    map.put(Integer.valueOf(i11), Integer.valueOf(escherSimpleProperty.getPropertyValue()));
                    if (i11 > i10) {
                        i10 = i11;
                    }
                }
            }
            if (map.size() > 0) {
                Float[] fArr = new Float[i10 + 1];
                for (int i12 = 0; i12 <= i10; i12++) {
                    Integer num = (Integer) map.get(Integer.valueOf(i12));
                    if (num != null) {
                        fArr[i12] = Float.valueOf(num.intValue() / 21600.0f);
                    }
                }
                return fArr;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008d A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[RETURN, SYNTHETIC] */
    public static int b(Object obj, int i10, int i11, boolean z10) {
        int i12;
        int i13;
        if (i10 >= 268435952) {
            return i11 == 2 ? -1 : -16777216;
        }
        if (i10 >= 134217728) {
            int color = i10 % 134217728;
            if (i11 != 2) {
                if (i11 == 1) {
                    if (i10 > 134217793) {
                        if (z10) {
                            return -16777216;
                        }
                        return -1;
                    }
                    if (color >= 64) {
                        color = (color % 64) + 8;
                    }
                    e eVar = (e) obj;
                    return eVar != null ? eVar.g(color, z10) : i10;
                }
                switch (color) {
                    case 1:
                        return -16777216;
                    case 2:
                    case 9:
                        return -16776961;
                    case 3:
                        return -16711681;
                    case 4:
                    case 11:
                        return -16711936;
                    case 5:
                    case 12:
                        return -65281;
                    case 6:
                    case 13:
                        return -65536;
                    case 7:
                    case 14:
                        return -256;
                    case 8:
                        return -1;
                    case 10:
                        return -12303292;
                    case 15:
                        return -7829368;
                    case 16:
                        return -3355444;
                    default:
                        return i10;
                }
            }
            Sheet sheet = (Sheet) obj;
            if (sheet == null || color < 0 || color > 7) {
                return i10;
            }
            ColorSchemeAtom colorScheme = sheet.getColorScheme();
            if (colorScheme != null) {
                color = colorScheme.getColor(color);
            }
            if (color > 16777215) {
                return i10;
            }
            i12 = (((color & FunctionEval.FunctionID.EXTERNAL_FUNC) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 16) | (-16777216) | ((((color & 65280) >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 8);
            i13 = ((color & 16711680) >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
        } else {
            if (i10 > 16777215) {
                return i10;
            }
            i12 = (((i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 16) | (-16777216) | ((((i10 & 65280) >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 8);
            i13 = ((i10 & 16711680) >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        return (i13 << 0) | i12;
    }

    public static int c(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 469)) == null) {
            return 1;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x011b A[PHI: r0
  0x011b: PHI (r0v35 int) = (r0v34 int), (r0v40 int) binds: [B:57:0x0119, B:54:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    public static d1.a d(EscherContainerRecord escherContainerRecord, Rectangle rectangle) {
        Matrix matrix;
        d1.a aVarD;
        Path path;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        d dVar;
        byte[] bArr7;
        byte[] bArr8;
        float f10;
        byte[] bArr9;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        int i10;
        int i11;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 16709);
        if (escherArrayProperty == null) {
            escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 325);
        }
        EscherArrayProperty escherArrayProperty2 = (EscherArrayProperty) i(escherOptRecord, 16710);
        if (escherArrayProperty2 == null) {
            escherArrayProperty2 = (EscherArrayProperty) i(escherOptRecord, 326);
        }
        if (escherArrayProperty == null || escherArrayProperty2 == null) {
            return null;
        }
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 322);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 323);
        float propertyValue = escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() : 0.0f;
        float propertyValue2 = escherSimpleProperty2 != null ? escherSimpleProperty2.getPropertyValue() : 0.0f;
        Matrix matrix2 = new Matrix();
        if (propertyValue > 0.0f && propertyValue2 > 0.0f) {
            matrix2.postScale(rectangle.width / propertyValue, rectangle.height / propertyValue2);
        }
        EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) i(escherOptRecord, 465);
        if (escherSimpleProperty3 != null && escherSimpleProperty3.getPropertyValue() > 0) {
            d dVar2 = new d((byte) escherSimpleProperty3.getPropertyValue(), f(escherContainerRecord), c(escherContainerRecord));
            int iRound = Math.round(u(escherContainerRecord) * x1.a.f18670f);
            int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
            int numberOfElementsInArray2 = escherArrayProperty2.getNumberOfElementsInArray();
            int i12 = 0;
            int i13 = 0;
            while (true) {
                bArr = f2505f;
                bArr2 = f2504e;
                bArr3 = d;
                bArr4 = f2503c;
                bArr5 = f2506g;
                matrix = matrix2;
                bArr6 = f2509j;
                dVar = dVar2;
                bArr7 = f2508i;
                bArr8 = f2507h;
                f10 = propertyValue;
                bArr9 = f2502b;
                if (i12 >= numberOfElementsInArray2 || i13 >= numberOfElementsInArray) {
                    break;
                }
                int i14 = numberOfElementsInArray2;
                byte[] element = escherArrayProperty2.getElement(i12);
                if (Arrays.equals(element, bArr9)) {
                    i13++;
                } else if (Arrays.equals(element, bArr8) || Arrays.equals(element, bArr7) || Arrays.equals(element, bArr6) || Arrays.equals(element, bArr5)) {
                    i11 = i13 + 3;
                    if (i11 <= numberOfElementsInArray) {
                        i13 = i11;
                    }
                } else if ((Arrays.equals(element, bArr4) || Arrays.equals(element, bArr3) || Arrays.equals(element, bArr2) || Arrays.equals(element, bArr)) && (i11 = i13 + 1) <= numberOfElementsInArray) {
                    i13 = i11;
                }
                i12++;
                propertyValue = f10;
                dVar2 = dVar;
                numberOfElementsInArray2 = i14;
                matrix2 = matrix;
            }
            byte[] element2 = escherArrayProperty2.getElement(i12);
            while (true) {
                if ((!Arrays.equals(element2, f2510k) && !Arrays.equals(element2, f2511l)) || i12 <= 0) {
                    break;
                }
                int i15 = i12 - 1;
                byte[] element3 = escherArrayProperty2.getElement(i12);
                i12 = i15;
                element2 = element3;
            }
            if (Arrays.equals(element2, bArr8) || Arrays.equals(element2, bArr7) || Arrays.equals(element2, bArr6) || Arrays.equals(element2, bArr5)) {
                byte[] element4 = escherArrayProperty.getElement(numberOfElementsInArray - 4);
                byte[] element5 = escherArrayProperty.getElement(numberOfElementsInArray - 3);
                byte[] element6 = escherArrayProperty.getElement(numberOfElementsInArray - 2);
                byte[] element7 = escherArrayProperty.getElement(numberOfElementsInArray - 1);
                if (element4.length == 8 && element5.length == 8 && element6.length == 8 && element7.length == 8) {
                    float f22 = LittleEndian.getInt(element4, 0);
                    float f23 = LittleEndian.getInt(element4, 4);
                    float f24 = LittleEndian.getInt(element5, 0);
                    float f25 = LittleEndian.getInt(element5, 4);
                    float f26 = LittleEndian.getInt(element6, 0);
                    float f27 = LittleEndian.getInt(element6, 4);
                    float f28 = LittleEndian.getInt(element7, 0);
                    f11 = LittleEndian.getInt(element7, 4);
                    f12 = f23;
                    f13 = f28;
                    f14 = f22;
                    f15 = f25;
                    f16 = f27;
                    f17 = f24;
                    f18 = f26;
                } else {
                    float f29 = LittleEndian.getShort(element4, 0);
                    float f30 = LittleEndian.getShort(element4, 2);
                    float f31 = LittleEndian.getShort(element5, 0);
                    float f32 = LittleEndian.getShort(element5, 2);
                    float f33 = LittleEndian.getShort(element6, 0);
                    float f34 = LittleEndian.getShort(element6, 2);
                    float f35 = LittleEndian.getShort(element7, 0);
                    f11 = LittleEndian.getShort(element7, 2);
                    f12 = f30;
                    f13 = f35;
                    f14 = f29;
                    f15 = f32;
                    f16 = f34;
                    f17 = f31;
                    f18 = f33;
                }
                aVarD = d1.b.d(f14, f12, f17, f15, f18, f16, f13, f11, dVar, (int) ((iRound * f10) / rectangle.width));
            } else if (Arrays.equals(element2, bArr9) || Arrays.equals(element2, bArr4) || Arrays.equals(element2, bArr3) || Arrays.equals(element2, bArr2) || Arrays.equals(element2, bArr)) {
                byte[] element8 = escherArrayProperty.getElement(numberOfElementsInArray - 2);
                byte[] element9 = escherArrayProperty.getElement(numberOfElementsInArray - 1);
                if (element8.length == 8 && element9.length == 8) {
                    f19 = LittleEndian.getInt(element8, 0);
                    f20 = LittleEndian.getInt(element8, 4);
                    f21 = LittleEndian.getInt(element9, 0);
                    i10 = LittleEndian.getInt(element9, 4);
                } else {
                    f19 = LittleEndian.getShort(element8, 0);
                    f20 = LittleEndian.getShort(element8, 2);
                    f21 = LittleEndian.getShort(element9, 0);
                    i10 = LittleEndian.getShort(element9, 2);
                }
                aVarD = d1.b.e(f19, f20, f21, i10, dVar, (int) ((iRound * f10) / rectangle.width));
            }
            if (aVarD != null && (path = aVarD.f10149a) != null) {
                path.transform(matrix);
            }
            return aVarD;
        }
        matrix = matrix2;
        aVarD = null;
        if (aVarD != null) {
            path.transform(matrix);
        }
        return aVarD;
    }

    public static int e(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 465)) == null || escherSimpleProperty.getPropertyValue() <= 0) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public static int f(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 468)) == null) {
            return 1;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public static EscherRecord g(EscherContainerRecord escherContainerRecord, int i10) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == i10) {
                return next;
            }
        }
        return null;
    }

    public static int h(EscherContainerRecord escherContainerRecord, short s10, int i10) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        return (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, s10)) == null) ? i10 : escherSimpleProperty.getPropertyValue();
    }

    public static EscherProperty i(AbstractEscherOptRecord abstractEscherOptRecord, int i10) {
        if (abstractEscherOptRecord == null) {
            return null;
        }
        for (EscherProperty escherProperty : abstractEscherOptRecord.getEscherProperties()) {
            if (escherProperty.getPropertyNumber() == i10) {
                return escherProperty;
            }
        }
        return null;
    }

    public static int j(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 395);
        if (escherSimpleProperty != null) {
            return (escherSimpleProperty.getPropertyValue() >> 16) % 360;
        }
        return 0;
    }

    public static int k(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 396);
        if (escherSimpleProperty != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        return 0;
    }

    public static int l(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 384);
        if (escherSimpleProperty == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public static Color m(EscherContainerRecord escherContainerRecord, Object obj, int i10) {
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 387);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 447);
        EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) i(escherOptRecord, 388);
        int propertyValue = escherSimpleProperty2 == null ? 0 : escherSimpleProperty2.getPropertyValue();
        int propertyValue2 = escherSimpleProperty3 == null ? FunctionEval.FunctionID.EXTERNAL_FUNC : (escherSimpleProperty3.getPropertyValue() >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (escherSimpleProperty != null && ((propertyValue & 16) != 0 || propertyValue == 0)) {
            return new Color(b(obj, escherSimpleProperty.getPropertyValue(), i10, false), propertyValue2);
        }
        if (propertyValue == 0 && i10 == 1) {
            return new Color(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC);
        }
        return null;
    }

    public static boolean n(EscherContainerRecord escherContainerRecord) {
        return (((EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID)).getFlags() & 64) != 0;
    }

    public static boolean o(EscherContainerRecord escherContainerRecord) {
        return (((EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID)).getFlags() & 128) != 0;
    }

    public static Color p(EscherContainerRecord escherContainerRecord, Object obj, int i10) {
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 385);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 447);
        EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) i(escherOptRecord, 386);
        EscherComplexProperty escherComplexProperty = (EscherComplexProperty) i(escherOptRecord, 261);
        int propertyValue = escherSimpleProperty2 == null ? 0 : escherSimpleProperty2.getPropertyValue();
        int propertyValue2 = escherSimpleProperty3 == null ? FunctionEval.FunctionID.EXTERNAL_FUNC : (escherSimpleProperty3.getPropertyValue() * FunctionEval.FunctionID.EXTERNAL_FUNC) / 65536;
        if (escherSimpleProperty != null && ((propertyValue & 16) != 0 || propertyValue == 0)) {
            return new Color(b(obj, escherSimpleProperty.getPropertyValue(), i10, false), propertyValue2);
        }
        if ((propertyValue & 16) == 0 || escherComplexProperty != null) {
            return null;
        }
        return new Color(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, propertyValue2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:111:0x0300  */
    /* JADX WARN: Code duplicated, block: B:137:0x036f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0373  */
    /* JADX WARN: Code duplicated, block: B:141:0x038a  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e9  */
    public static Path[] q(EscherContainerRecord escherContainerRecord, Rectangle rectangle, PointF pointF, byte b10, PointF pointF2, byte b11) {
        Matrix matrix;
        Object[] array;
        Path path;
        PointF pointFH;
        float f10;
        float f11;
        float f12;
        Path path2;
        float f13;
        float f14;
        float f15;
        Path path3;
        PointF pointF3;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        int i10;
        int i11;
        int i12;
        byte[] element;
        byte[] element2;
        byte[] element3;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        int i13;
        byte[] element4;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 16709);
        if (escherArrayProperty == null) {
            escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 325);
        }
        EscherArrayProperty escherArrayProperty2 = (EscherArrayProperty) i(escherOptRecord, 16710);
        if (escherArrayProperty2 == null) {
            escherArrayProperty2 = (EscherArrayProperty) i(escherOptRecord, 326);
        }
        if (escherArrayProperty == null || escherArrayProperty2 == null) {
            return null;
        }
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 322);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 323);
        if (escherSimpleProperty == null || escherSimpleProperty.getPropertyValue() != 1000 || escherSimpleProperty2 == null || escherSimpleProperty2.getPropertyValue() != 1000) {
            float propertyValue = escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() : 0.0f;
            float propertyValue2 = escherSimpleProperty2 != null ? escherSimpleProperty2.getPropertyValue() : 0.0f;
            Matrix matrix2 = new Matrix();
            if (propertyValue > 0.0f && propertyValue2 > 0.0f) {
                matrix2.postScale(rectangle.width / propertyValue, rectangle.height / propertyValue2);
            }
            ArrayList arrayList = new ArrayList();
            int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
            int numberOfElementsInArray2 = escherArrayProperty2.getNumberOfElementsInArray();
            Path path4 = new Path();
            PointF pointF4 = pointF;
            PointF pointF5 = pointF2;
            int i14 = 0;
            int i15 = 0;
            while (i14 < numberOfElementsInArray2 && i15 <= numberOfElementsInArray) {
                int i16 = numberOfElementsInArray2;
                byte[] element5 = escherArrayProperty2.getElement(i14);
                EscherArrayProperty escherArrayProperty3 = escherArrayProperty2;
                byte[] bArr4 = f2505f;
                ArrayList arrayList2 = arrayList;
                byte[] bArr5 = f2504e;
                Matrix matrix3 = matrix2;
                byte[] bArr6 = f2506g;
                byte[] bArr7 = d;
                float f22 = propertyValue2;
                byte[] bArr8 = f2509j;
                float f23 = propertyValue;
                byte[] bArr9 = f2503c;
                int i17 = i14;
                byte[] bArr10 = f2508i;
                byte[] bArr11 = bArr4;
                byte[] bArr12 = f2507h;
                byte[] bArr13 = f2502b;
                if (i15 != 0 || pointF4 == null) {
                    if (pointF5 != null) {
                        if ((!Arrays.equals(element5, bArr12) && !Arrays.equals(element5, bArr10) && !Arrays.equals(element5, bArr8) && !Arrays.equals(element5, bArr6)) || i15 != numberOfElementsInArray - 3) {
                            pointF3 = pointF4;
                            path3 = path4;
                            if (Arrays.equals(element5, bArr9)) {
                                bArr = bArr11;
                                bArr2 = bArr5;
                                bArr3 = bArr7;
                            } else {
                                bArr3 = bArr7;
                                if (Arrays.equals(element5, bArr3)) {
                                    bArr = bArr11;
                                    bArr2 = bArr5;
                                } else {
                                    bArr2 = bArr5;
                                    bArr = bArr11;
                                    if (!Arrays.equals(element5, bArr2) && !Arrays.equals(element5, bArr)) {
                                        bArr11 = bArr;
                                    }
                                    if (Arrays.equals(element5, bArr13)) {
                                        i13 = i15 + 1;
                                        element4 = escherArrayProperty.getElement(i15);
                                        if (element4.length == 8) {
                                            path3.moveTo(LittleEndian.getInt(element4, 0), LittleEndian.getInt(element4, 4));
                                        } else {
                                            path3.moveTo(LittleEndian.getShort(element4, 0), LittleEndian.getShort(element4, 2));
                                        }
                                    } else {
                                        if (!Arrays.equals(element5, bArr12) || Arrays.equals(element5, bArr10) || Arrays.equals(element5, bArr8) || Arrays.equals(element5, bArr6)) {
                                            if (i15 + 3 <= numberOfElementsInArray) {
                                                int i18 = i15 + 1;
                                                element = escherArrayProperty.getElement(i15);
                                                int i19 = i18 + 1;
                                                element2 = escherArrayProperty.getElement(i18);
                                                int i20 = i19 + 1;
                                                element3 = escherArrayProperty.getElement(i19);
                                                if (element.length != 8 && element2.length == 8 && element3.length == 8) {
                                                    int i21 = LittleEndian.getInt(element, 0);
                                                    int i22 = LittleEndian.getInt(element, 4);
                                                    int i23 = LittleEndian.getInt(element2, 0);
                                                    int i24 = LittleEndian.getInt(element2, 4);
                                                    f19 = i22;
                                                    f16 = i23;
                                                    float f24 = LittleEndian.getInt(element3, 0);
                                                    f17 = LittleEndian.getInt(element3, 4);
                                                    f18 = i21;
                                                    f20 = i24;
                                                    f21 = f24;
                                                } else {
                                                    short s10 = LittleEndian.getShort(element, 0);
                                                    short s11 = LittleEndian.getShort(element, 2);
                                                    short s12 = LittleEndian.getShort(element2, 0);
                                                    short s13 = LittleEndian.getShort(element2, 2);
                                                    f16 = s12;
                                                    float f25 = LittleEndian.getShort(element3, 0);
                                                    f17 = LittleEndian.getShort(element3, 2);
                                                    f18 = s10;
                                                    f19 = s11;
                                                    f20 = s13;
                                                    f21 = f25;
                                                }
                                                path3.cubicTo(f18, f19, f16, f20, f21, f17);
                                                i15 = i20;
                                            }
                                            pointF5 = pointF5;
                                            pointF4 = pointF3;
                                            i14 = i17 + 1;
                                            path4 = path3;
                                            numberOfElementsInArray2 = i16;
                                            escherArrayProperty2 = escherArrayProperty3;
                                            arrayList = arrayList2;
                                            matrix2 = matrix3;
                                            propertyValue2 = f22;
                                            propertyValue = f23;
                                        } else if (Arrays.equals(element5, bArr9) || Arrays.equals(element5, bArr3) || Arrays.equals(element5, bArr2) || Arrays.equals(element5, bArr11)) {
                                            i13 = i15 + 1;
                                            if (i13 <= numberOfElementsInArray) {
                                                byte[] element6 = escherArrayProperty.getElement(i15);
                                                if (element6.length == 8) {
                                                    path3.lineTo(LittleEndian.getInt(element6, 0), LittleEndian.getInt(element6, 4));
                                                } else {
                                                    path3.lineTo(LittleEndian.getShort(element6, 0), LittleEndian.getShort(element6, 2));
                                                }
                                            }
                                        } else if (Arrays.equals(element5, f2510k)) {
                                            path3.close();
                                        } else {
                                            Arrays.equals(element5, f2511l);
                                        }
                                        pointF5 = pointF5;
                                        pointF5 = pointF5;
                                        pointF4 = pointF3;
                                        i14 = i17 + 1;
                                        path4 = path3;
                                        numberOfElementsInArray2 = i16;
                                        escherArrayProperty2 = escherArrayProperty3;
                                        arrayList = arrayList2;
                                        matrix2 = matrix3;
                                        propertyValue2 = f22;
                                        propertyValue = f23;
                                    }
                                    i15 = i13;
                                    pointF4 = pointF3;
                                }
                            }
                            bArr11 = bArr;
                            if (i15 != numberOfElementsInArray - 1 || (i10 = i15 + 1) > numberOfElementsInArray) {
                                if (Arrays.equals(element5, bArr13)) {
                                    i13 = i15 + 1;
                                    element4 = escherArrayProperty.getElement(i15);
                                    if (element4.length == 8) {
                                        path3.moveTo(LittleEndian.getInt(element4, 0), LittleEndian.getInt(element4, 4));
                                    } else {
                                        path3.moveTo(LittleEndian.getShort(element4, 0), LittleEndian.getShort(element4, 2));
                                    }
                                } else {
                                    if (Arrays.equals(element5, bArr12)) {
                                        if (i15 + 3 <= numberOfElementsInArray) {
                                            int i110 = i15 + 1;
                                            element = escherArrayProperty.getElement(i15);
                                            int i111 = i110 + 1;
                                            element2 = escherArrayProperty.getElement(i110);
                                            int i25 = i111 + 1;
                                            element3 = escherArrayProperty.getElement(i111);
                                            if (element.length != 8) {
                                                short s14 = LittleEndian.getShort(element, 0);
                                                short s15 = LittleEndian.getShort(element, 2);
                                                short s16 = LittleEndian.getShort(element2, 0);
                                                short s17 = LittleEndian.getShort(element2, 2);
                                                f16 = s16;
                                                float f26 = LittleEndian.getShort(element3, 0);
                                                f17 = LittleEndian.getShort(element3, 2);
                                                f18 = s14;
                                                f19 = s15;
                                                f20 = s17;
                                                f21 = f26;
                                            } else {
                                                short s18 = LittleEndian.getShort(element, 0);
                                                short s19 = LittleEndian.getShort(element, 2);
                                                short s110 = LittleEndian.getShort(element2, 0);
                                                short s111 = LittleEndian.getShort(element2, 2);
                                                f16 = s110;
                                                float f27 = LittleEndian.getShort(element3, 0);
                                                f17 = LittleEndian.getShort(element3, 2);
                                                f18 = s18;
                                                f19 = s19;
                                                f20 = s111;
                                                f21 = f27;
                                            }
                                            path3.cubicTo(f18, f19, f16, f20, f21, f17);
                                            i15 = i25;
                                        } else {
                                            pointF5 = pointF5;
                                        }
                                    } else if (i15 + 3 <= numberOfElementsInArray) {
                                        int i112 = i15 + 1;
                                        element = escherArrayProperty.getElement(i15);
                                        int i113 = i112 + 1;
                                        element2 = escherArrayProperty.getElement(i112);
                                        int i26 = i113 + 1;
                                        element3 = escherArrayProperty.getElement(i113);
                                        if (element.length != 8) {
                                            short s112 = LittleEndian.getShort(element, 0);
                                            short s113 = LittleEndian.getShort(element, 2);
                                            short s114 = LittleEndian.getShort(element2, 0);
                                            short s115 = LittleEndian.getShort(element2, 2);
                                            f16 = s114;
                                            float f28 = LittleEndian.getShort(element3, 0);
                                            f17 = LittleEndian.getShort(element3, 2);
                                            f18 = s112;
                                            f19 = s113;
                                            f20 = s115;
                                            f21 = f28;
                                        } else {
                                            short s116 = LittleEndian.getShort(element, 0);
                                            short s117 = LittleEndian.getShort(element, 2);
                                            short s118 = LittleEndian.getShort(element2, 0);
                                            short s119 = LittleEndian.getShort(element2, 2);
                                            f16 = s118;
                                            float f29 = LittleEndian.getShort(element3, 0);
                                            f17 = LittleEndian.getShort(element3, 2);
                                            f18 = s116;
                                            f19 = s117;
                                            f20 = s119;
                                            f21 = f29;
                                        }
                                        path3.cubicTo(f18, f19, f16, f20, f21, f17);
                                        i15 = i26;
                                    } else {
                                        pointF5 = pointF5;
                                    }
                                    pointF5 = pointF5;
                                    pointF4 = pointF3;
                                    i14 = i17 + 1;
                                    path4 = path3;
                                    numberOfElementsInArray2 = i16;
                                    escherArrayProperty2 = escherArrayProperty3;
                                    arrayList = arrayList2;
                                    matrix2 = matrix3;
                                    propertyValue2 = f22;
                                    propertyValue = f23;
                                }
                                i15 = i13;
                            } else {
                                byte[] element7 = escherArrayProperty.getElement(i15);
                                if (element7.length == 8) {
                                    i11 = LittleEndian.getInt(element7, 0);
                                    i12 = LittleEndian.getInt(element7, 4);
                                } else {
                                    i11 = LittleEndian.getShort(element7, 0);
                                    i12 = LittleEndian.getShort(element7, 2);
                                }
                                PointF pointFH2 = d1.b.h(i11, i12, pointF5.x, pointF5.y, b11);
                                path3.lineTo(pointFH2.x, pointFH2.y);
                                i15 = i10;
                                pointF5 = pointFH2;
                            }
                            pointF4 = pointF3;
                        } else if (i15 + 3 <= numberOfElementsInArray) {
                            int i27 = i15 + 1;
                            byte[] element8 = escherArrayProperty.getElement(i15);
                            int i28 = i27 + 1;
                            byte[] element9 = escherArrayProperty.getElement(i27);
                            int i29 = i28 + 1;
                            byte[] element10 = escherArrayProperty.getElement(i28);
                            if (element8.length == 8 && element9.length == 8 && element10.length == 8) {
                                int i30 = LittleEndian.getInt(element8, 0);
                                int i31 = LittleEndian.getInt(element8, 4);
                                int i32 = LittleEndian.getInt(element9, 0);
                                int i33 = LittleEndian.getInt(element9, 4);
                                pointFH = d1.b.h(LittleEndian.getInt(element10, 0), LittleEndian.getInt(element10, 4), pointF5.x, pointF5.y, b11);
                                f10 = i31;
                                float f30 = i32;
                                float f31 = pointFH.x;
                                f12 = pointFH.y;
                                path2 = path4;
                                f13 = i30;
                                path = path4;
                                f11 = f30;
                                f14 = i33;
                                f15 = f31;
                            } else {
                                path = path4;
                                short s20 = LittleEndian.getShort(element8, 0);
                                short s21 = LittleEndian.getShort(element8, 2);
                                short s22 = LittleEndian.getShort(element9, 0);
                                short s23 = LittleEndian.getShort(element9, 2);
                                pointFH = d1.b.h(LittleEndian.getShort(element10, 0), LittleEndian.getShort(element10, 2), pointF5.x, pointF5.y, b11);
                                f10 = s21;
                                f11 = s22;
                                float f32 = pointFH.x;
                                f12 = pointFH.y;
                                path2 = path;
                                f13 = s20;
                                f14 = s23;
                                f15 = f32;
                            }
                            path2.cubicTo(f13, f10, f11, f14, f15, f12);
                            pointF5 = pointFH;
                            i15 = i29;
                            path3 = path;
                            pointF4 = pointF4;
                        }
                    }
                    i14 = i17 + 1;
                    path4 = path3;
                    numberOfElementsInArray2 = i16;
                    escherArrayProperty2 = escherArrayProperty3;
                    arrayList = arrayList2;
                    matrix2 = matrix3;
                    propertyValue2 = f22;
                    propertyValue = f23;
                } else {
                    if (Arrays.equals(element5, bArr13)) {
                        int i34 = i15 + 1;
                        byte[] element11 = escherArrayProperty.getElement(i15);
                        PointF pointFH3 = element11.length == 8 ? d1.b.h(LittleEndian.getInt(element11, 0), LittleEndian.getInt(element11, 4), pointF4.x, pointF4.y, b10) : d1.b.h(LittleEndian.getShort(element11, 0), LittleEndian.getShort(element11, 2), pointF4.x, pointF4.y, b10);
                        path4.moveTo(pointFH3.x, pointFH3.y);
                        i15 = i34;
                        pointF4 = pointFH3;
                        path3 = path4;
                    }
                    i14 = i17 + 1;
                    path4 = path3;
                    numberOfElementsInArray2 = i16;
                    escherArrayProperty2 = escherArrayProperty3;
                    arrayList = arrayList2;
                    matrix2 = matrix3;
                    propertyValue2 = f22;
                    propertyValue = f23;
                }
                pointF3 = pointF4;
                path3 = path4;
                bArr2 = bArr5;
                bArr3 = bArr7;
                if (Arrays.equals(element5, bArr13)) {
                    i13 = i15 + 1;
                    element4 = escherArrayProperty.getElement(i15);
                    if (element4.length == 8) {
                        path3.moveTo(LittleEndian.getInt(element4, 0), LittleEndian.getInt(element4, 4));
                    } else {
                        path3.moveTo(LittleEndian.getShort(element4, 0), LittleEndian.getShort(element4, 2));
                    }
                } else {
                    if (Arrays.equals(element5, bArr12)) {
                        if (i15 + 3 <= numberOfElementsInArray) {
                            int i114 = i15 + 1;
                            element = escherArrayProperty.getElement(i15);
                            int i115 = i114 + 1;
                            element2 = escherArrayProperty.getElement(i114);
                            int i210 = i115 + 1;
                            element3 = escherArrayProperty.getElement(i115);
                            if (element.length != 8) {
                                short s1110 = LittleEndian.getShort(element, 0);
                                short s1111 = LittleEndian.getShort(element, 2);
                                short s1112 = LittleEndian.getShort(element2, 0);
                                short s1113 = LittleEndian.getShort(element2, 2);
                                f16 = s1112;
                                float f210 = LittleEndian.getShort(element3, 0);
                                f17 = LittleEndian.getShort(element3, 2);
                                f18 = s1110;
                                f19 = s1111;
                                f20 = s1113;
                                f21 = f210;
                            } else {
                                short s1114 = LittleEndian.getShort(element, 0);
                                short s1115 = LittleEndian.getShort(element, 2);
                                short s1116 = LittleEndian.getShort(element2, 0);
                                short s1117 = LittleEndian.getShort(element2, 2);
                                f16 = s1116;
                                float f211 = LittleEndian.getShort(element3, 0);
                                f17 = LittleEndian.getShort(element3, 2);
                                f18 = s1114;
                                f19 = s1115;
                                f20 = s1117;
                                f21 = f211;
                            }
                            path3.cubicTo(f18, f19, f16, f20, f21, f17);
                            i15 = i210;
                        } else {
                            pointF5 = pointF5;
                        }
                    } else if (i15 + 3 <= numberOfElementsInArray) {
                        int i116 = i15 + 1;
                        element = escherArrayProperty.getElement(i15);
                        int i117 = i116 + 1;
                        element2 = escherArrayProperty.getElement(i116);
                        int i211 = i117 + 1;
                        element3 = escherArrayProperty.getElement(i117);
                        if (element.length != 8) {
                            short s1118 = LittleEndian.getShort(element, 0);
                            short s1119 = LittleEndian.getShort(element, 2);
                            short s11110 = LittleEndian.getShort(element2, 0);
                            short s11111 = LittleEndian.getShort(element2, 2);
                            f16 = s11110;
                            float f212 = LittleEndian.getShort(element3, 0);
                            f17 = LittleEndian.getShort(element3, 2);
                            f18 = s1118;
                            f19 = s1119;
                            f20 = s11111;
                            f21 = f212;
                        } else {
                            short s11112 = LittleEndian.getShort(element, 0);
                            short s11113 = LittleEndian.getShort(element, 2);
                            short s11114 = LittleEndian.getShort(element2, 0);
                            short s11115 = LittleEndian.getShort(element2, 2);
                            f16 = s11114;
                            float f213 = LittleEndian.getShort(element3, 0);
                            f17 = LittleEndian.getShort(element3, 2);
                            f18 = s11112;
                            f19 = s11113;
                            f20 = s11115;
                            f21 = f213;
                        }
                        path3.cubicTo(f18, f19, f16, f20, f21, f17);
                        i15 = i211;
                    } else {
                        pointF5 = pointF5;
                    }
                    pointF5 = pointF5;
                    pointF4 = pointF3;
                    i14 = i17 + 1;
                    path4 = path3;
                    numberOfElementsInArray2 = i16;
                    escherArrayProperty2 = escherArrayProperty3;
                    arrayList = arrayList2;
                    matrix2 = matrix3;
                    propertyValue2 = f22;
                    propertyValue = f23;
                }
                i15 = i13;
                pointF4 = pointF3;
                i14 = i17 + 1;
                path4 = path3;
                numberOfElementsInArray2 = i16;
                escherArrayProperty2 = escherArrayProperty3;
                arrayList = arrayList2;
                matrix2 = matrix3;
                propertyValue2 = f22;
                propertyValue = f23;
            }
            float f33 = propertyValue2;
            Matrix matrix4 = matrix2;
            ArrayList arrayList3 = arrayList;
            Path path5 = path4;
            if (Math.abs(propertyValue) < 1.0f || Math.abs(f33) < 1.0f) {
                RectF rectF = new RectF();
                path5.computeBounds(rectF, false);
                float fWidth = rectangle.width / rectF.width();
                float fHeight = rectangle.height / rectF.height();
                matrix = matrix4;
                matrix.postScale(fWidth, fHeight);
            } else {
                matrix = matrix4;
            }
            path5.transform(matrix);
            arrayList3.add(path5);
            array = arrayList3.toArray(new Path[arrayList3.size()]);
        } else {
            EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) i(escherOptRecord, 327);
            float propertyValue3 = escherSimpleProperty3 != null ? escherSimpleProperty3.getPropertyValue() / 1000.0f : 0.0f;
            EscherSimpleProperty escherSimpleProperty4 = (EscherSimpleProperty) i(escherOptRecord, 329);
            float propertyValue4 = escherSimpleProperty4 != null ? escherSimpleProperty4.getPropertyValue() / 1000.0f : 0.0f;
            ArrayList arrayList4 = new ArrayList();
            Path path6 = new Path();
            path6.moveTo(0.0f, 0.0f);
            path6.lineTo(rectangle.width, 0.0f);
            path6.lineTo(rectangle.width, rectangle.height * propertyValue4);
            path6.lineTo(rectangle.width * propertyValue3, rectangle.height * propertyValue4);
            path6.lineTo(rectangle.width * propertyValue3, rectangle.height);
            path6.lineTo(0.0f, rectangle.height);
            path6.close();
            arrayList4.add(path6);
            array = arrayList4.toArray(new Path[arrayList4.size()]);
        }
        return (Path[]) array;
    }

    public static boolean r(EscherContainerRecord escherContainerRecord) {
        EscherSpRecord escherSpRecord;
        EscherContainerRecord escherContainerRecord2 = (EscherContainerRecord) escherContainerRecord.getChild(0);
        return (escherContainerRecord2 == null || (escherSpRecord = (EscherSpRecord) escherContainerRecord2.getChildById(EscherSpRecord.RECORD_ID)) == null || (escherSpRecord.getFlags() & 64) == 0) ? false : true;
    }

    public static boolean s(EscherContainerRecord escherContainerRecord) {
        EscherSpRecord escherSpRecord;
        EscherContainerRecord escherContainerRecord2 = (EscherContainerRecord) escherContainerRecord.getChild(0);
        return (escherContainerRecord2 == null || (escherSpRecord = (EscherSpRecord) escherContainerRecord2.getChildById(EscherSpRecord.RECORD_ID)) == null || (escherSpRecord.getFlags() & 128) == 0) ? false : true;
    }

    public static Color t(EscherContainerRecord escherContainerRecord, Object obj, int i10) {
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 448);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 511);
        if (((escherSimpleProperty2 == null ? 0 : escherSimpleProperty2.getPropertyValue()) & 8) != 0) {
            return escherSimpleProperty != null ? new Color(b(obj, escherSimpleProperty.getPropertyValue(), i10, true)) : new Color(0, 0, 0);
        }
        if (i10 == 2) {
            return null;
        }
        if (escherSimpleProperty == null && i10 != 0) {
            return null;
        }
        int propertyValue = escherSimpleProperty != null ? escherSimpleProperty.getPropertyValue() : 0;
        if (propertyValue >= 134217728) {
            propertyValue = b(obj, propertyValue % 134217728, i10, true);
        }
        Color color = new Color(propertyValue, true);
        return new Color(color.getBlue(), color.getGreen(), color.getRed());
    }

    public static int u(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 459);
        if (escherSimpleProperty == null) {
            return 1;
        }
        return escherSimpleProperty.getPropertyValue() / 9525;
    }

    public static int v(EscherContainerRecord escherContainerRecord) {
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 397);
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) i(escherOptRecord, 398);
        EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) i(escherOptRecord, 399);
        EscherSimpleProperty escherSimpleProperty4 = (EscherSimpleProperty) i(escherOptRecord, 400);
        if (escherSimpleProperty != null && escherSimpleProperty.getPropertyValue() == 65536 && escherSimpleProperty3 != null && escherSimpleProperty3.getPropertyValue() == 65536 && escherSimpleProperty2 != null && escherSimpleProperty2.getPropertyValue() == 65536 && escherSimpleProperty4 != null && escherSimpleProperty4.getPropertyValue() == 65536) {
            return 3;
        }
        if (escherSimpleProperty != null && escherSimpleProperty.getPropertyValue() == 32768 && escherSimpleProperty3 != null && escherSimpleProperty3.getPropertyValue() == 32768 && escherSimpleProperty2 != null && escherSimpleProperty2.getPropertyValue() == 32768 && escherSimpleProperty4 != null && escherSimpleProperty4.getPropertyValue() == 32768) {
            return 4;
        }
        if (escherSimpleProperty == null || escherSimpleProperty.getPropertyValue() != 65536 || escherSimpleProperty3 == null || escherSimpleProperty3.getPropertyValue() != 65536) {
            return (escherSimpleProperty2 == null || escherSimpleProperty2.getPropertyValue() != 65536 || escherSimpleProperty4 == null || escherSimpleProperty4.getPropertyValue() != 65536) ? 0 : 2;
        }
        return 1;
    }

    public static int[] w(EscherContainerRecord escherContainerRecord) {
        if (!J(escherContainerRecord)) {
            return null;
        }
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) i(escherOptRecord, 407);
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 447);
        int propertyValue = escherSimpleProperty == null ? 0 : escherSimpleProperty.getPropertyValue();
        if (escherArrayProperty == null) {
            return null;
        }
        int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
        int[] iArr = new int[numberOfElementsInArray];
        for (int i10 = 0; i10 < numberOfElementsInArray; i10++) {
            byte[] element = escherArrayProperty.getElement(i10);
            if (element.length == 8) {
                if ((propertyValue & 16) == 0) {
                    iArr[i10] = -1;
                } else {
                    iArr[i10] = a0.b.q(element[0], element[1], element[2]);
                }
            }
        }
        return iArr;
    }

    public static float[] x(EscherContainerRecord escherContainerRecord) {
        EscherArrayProperty escherArrayProperty;
        if (!J(escherContainerRecord) || (escherArrayProperty = (EscherArrayProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 407)) == null) {
            return null;
        }
        int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
        float[] fArr = new float[numberOfElementsInArray];
        for (int i10 = 0; i10 < numberOfElementsInArray; i10++) {
            byte[] element = escherArrayProperty.getElement(i10);
            if (element.length == 8) {
                fArr[i10] = LittleEndian.getInt(element, 4) / 65536.0f;
            }
        }
        return fArr;
    }

    public static String y(EscherContainerRecord escherContainerRecord) {
        EscherComplexProperty escherComplexProperty = (EscherComplexProperty) i((EscherOptRecord) g(escherContainerRecord, -4085), 896);
        if (escherComplexProperty != null) {
            return StringUtil.getFromUnicodeLE(escherComplexProperty.getComplexData());
        }
        return null;
    }

    public static int z(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) g(escherContainerRecord, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) i(escherOptRecord, 467)) == null) {
            return 1;
        }
        return escherSimpleProperty.getPropertyValue();
    }
}
