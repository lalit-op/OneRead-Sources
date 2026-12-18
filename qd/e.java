package qd;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements me.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15605b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f15604a = i10;
        this.f15605b = obj;
    }

    @Override // me.b
    public final Object get() {
        int i10 = this.f15604a;
        Object obj = this.f15605b;
        switch (i10) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                    throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
                    return null;
                } catch (IllegalAccessException e4) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e4);
                } catch (InstantiationException e10) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e10);
                } catch (NoSuchMethodException e11) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e11);
                } catch (InvocationTargetException e12) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e12);
                }
            default:
                Object obj2 = com.google.firebase.installations.a.f8481m;
                return new pe.a((fd.e) obj);
        }
    }
}
