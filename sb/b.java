package sb;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.os.IBinder;
import com.google.android.gms.common.internal.l;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class b<T> extends a.AbstractBinderC0195a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16046a;

    public b(Object obj) {
        this.f16046a = obj;
    }

    public static <T> T I(a aVar) {
        if (aVar instanceof b) {
            return (T) ((b) aVar).f16046a;
        }
        IBinder iBinderAsBinder = aVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            throw new IllegalArgumentException(d.b("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length));
        }
        l.h(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e4) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e4);
        } catch (NullPointerException e10) {
            throw new IllegalArgumentException("Binder object is null.", e10);
        }
    }
}
