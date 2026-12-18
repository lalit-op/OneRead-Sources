package ia;

import android.net.wifi.ScanResult;
import com.my.target.g1;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12485a;

    public /* synthetic */ c(int i10) {
        this.f12485a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12485a) {
            case 0:
                return ((d.f) ((List) obj).get(0)).compareTo((d.f) ((List) obj2).get(0));
            case 1:
                return ((d.a) Collections.max((List) obj)).compareTo((d.a) Collections.max((List) obj2));
            case 2:
                return d.h.d((d.h) obj, (d.h) obj2);
            case 3:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            default:
                return g1.e.a((ScanResult) obj, (ScanResult) obj2);
        }
    }
}
