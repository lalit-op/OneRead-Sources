package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference0 extends PropertyReference implements qh.g {
    public PropertyReference0() {
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public qh.b computeReflected() {
        h.f13515a.getClass();
        return this;
    }

    public abstract /* synthetic */ Object get();

    @Override // qh.g
    public Object getDelegate() {
        return ((qh.g) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ qh.f.a getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public qh.g.a getGetter() {
        ((qh.g) getReflected()).getGetter();
        return null;
    }

    @Override // lh.a
    public Object invoke() {
        return get();
    }
}
