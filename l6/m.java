package l6;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13769a = JsonReader.a.a("x", "y");

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13770a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f13770a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13770a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13770a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static int a(JsonReader jsonReader) {
        jsonReader.a();
        int iD = (int) (jsonReader.D() * 255.0d);
        int iD2 = (int) (jsonReader.D() * 255.0d);
        int iD3 = (int) (jsonReader.D() * 255.0d);
        while (jsonReader.r()) {
            jsonReader.R();
        }
        jsonReader.h();
        return Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, iD, iD2, iD3);
    }

    public static PointF b(JsonReader jsonReader, float f10) {
        int i10 = a.f13770a[jsonReader.J().ordinal()];
        if (i10 == 1) {
            float fD = (float) jsonReader.D();
            float fD2 = (float) jsonReader.D();
            while (jsonReader.r()) {
                jsonReader.R();
            }
            return new PointF(fD * f10, fD2 * f10);
        }
        if (i10 == 2) {
            jsonReader.a();
            float fD3 = (float) jsonReader.D();
            float fD4 = (float) jsonReader.D();
            while (jsonReader.J() != JsonReader.Token.END_ARRAY) {
                jsonReader.R();
            }
            jsonReader.h();
            return new PointF(fD3 * f10, fD4 * f10);
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("Unknown point starts with " + jsonReader.J());
        }
        jsonReader.b();
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        while (jsonReader.r()) {
            int iN = jsonReader.N(f13769a);
            if (iN == 0) {
                fD5 = d(jsonReader);
            } else if (iN != 1) {
                jsonReader.P();
                jsonReader.R();
            } else {
                fD6 = d(jsonReader);
            }
        }
        jsonReader.m();
        return new PointF(fD5 * f10, fD6 * f10);
    }

    public static ArrayList c(JsonReader jsonReader, float f10) {
        ArrayList arrayList = new ArrayList();
        jsonReader.a();
        while (jsonReader.J() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.a();
            arrayList.add(b(jsonReader, f10));
            jsonReader.h();
        }
        jsonReader.h();
        return arrayList;
    }

    public static float d(JsonReader jsonReader) {
        JsonReader.Token tokenJ = jsonReader.J();
        int i10 = a.f13770a[tokenJ.ordinal()];
        if (i10 == 1) {
            return (float) jsonReader.D();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenJ);
        }
        jsonReader.a();
        float fD = (float) jsonReader.D();
        while (jsonReader.r()) {
            jsonReader.R();
        }
        jsonReader.h();
        return fD;
    }
}
