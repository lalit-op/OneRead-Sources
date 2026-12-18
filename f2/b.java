package f2;

import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f10836b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10837a;

    public b() {
        try {
            this.f10837a = new HashMap();
            for (Field field : a.class.getDeclaredFields()) {
                this.f10837a.put(field.getName(), (String) field.get(null));
            }
        } catch (Exception unused) {
        }
    }
}
