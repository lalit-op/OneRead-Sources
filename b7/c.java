package b7;

import android.content.ContentResolver;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.b f4726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ContentResolver f4727c;
    public final List<ImageHeaderParser> d;

    static {
        new fd.b();
    }

    public c(List<ImageHeaderParser> list, b bVar, d7.b bVar2, ContentResolver contentResolver) {
        this.f4725a = bVar;
        this.f4726b = bVar2;
        this.f4727c = contentResolver;
        this.d = list;
    }
}
