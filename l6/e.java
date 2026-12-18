package l6;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f13756a = new e();

    @Override // l6.d0
    public final Integer j(JsonReader jsonReader, float f10) {
        boolean z10 = jsonReader.J() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.a();
        }
        double D = jsonReader.D();
        double D2 = jsonReader.D();
        double D3 = jsonReader.D();
        double D4 = jsonReader.J() == JsonReader.Token.NUMBER ? jsonReader.D() : 1.0d;
        if (z10) {
            jsonReader.h();
        }
        if (D <= 1.0d && D2 <= 1.0d && D3 <= 1.0d) {
            D *= 255.0d;
            D2 *= 255.0d;
            D3 *= 255.0d;
            if (D4 <= 1.0d) {
                D4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) D4, (int) D, (int) D2, (int) D3));
    }
}
