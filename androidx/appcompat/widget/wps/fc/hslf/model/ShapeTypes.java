package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.hslf.exceptions.HSLFException;
import java.lang.reflect.Field;
import java.util.HashMap;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class ShapeTypes implements j {
    public static HashMap types = new HashMap();

    static {
        try {
            Field[] fields = j.class.getFields();
            for (int i10 = 0; i10 < fields.length; i10++) {
                Object obj = fields[i10].get(null);
                if (obj instanceof Integer) {
                    types.put(obj, fields[i10].getName());
                }
            }
        } catch (IllegalAccessException unused) {
            throw new HSLFException("Failed to initialize shape types");
        }
    }

    public static String typeName(int i10) {
        return (String) types.get(Integer.valueOf(i10));
    }
}
