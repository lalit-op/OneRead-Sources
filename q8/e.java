package q8;

import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15475a;

    static {
        Long l10 = 10485760L;
        Integer num = 200;
        Integer numValueOf = Integer.valueOf(Constants.CP_MAC_ROMAN);
        Long l11 = 604800000L;
        Integer num2 = 81920;
        String strH = l10 == null ? " maxStorageSizeInBytes" : "";
        if (num == null) {
            strH = strH.concat(" loadBatchSize");
        }
        if (numValueOf == null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " criticalSectionEnterTimeoutMs");
        }
        if (l11 == null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " eventCleanUpAge");
        }
        if (num2 == null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " maxBlobByteSizePerRow");
        }
        if (!strH.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
        f15475a = new a(l10.longValue(), num.intValue(), numValueOf.intValue(), l11.longValue(), num2.intValue());
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
