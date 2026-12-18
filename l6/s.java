package l6;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes.dex */
public final class s implements d0<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f13783a = new s();

    @Override // l6.d0
    public final PointF j(JsonReader jsonReader, float f10) {
        JsonReader.Token tokenJ = jsonReader.J();
        if (tokenJ == JsonReader.Token.BEGIN_ARRAY || tokenJ == JsonReader.Token.BEGIN_OBJECT) {
            return m.b(jsonReader, f10);
        }
        if (tokenJ != JsonReader.Token.NUMBER) {
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenJ);
        }
        PointF pointF = new PointF(((float) jsonReader.D()) * f10, ((float) jsonReader.D()) * f10);
        while (jsonReader.r()) {
            jsonReader.R();
        }
        return pointF;
    }
}
