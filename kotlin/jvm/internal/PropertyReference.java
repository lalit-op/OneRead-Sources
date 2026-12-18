package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference extends CallableReference implements qh.f {
    public PropertyReference() {
    }

    public PropertyReference(Object obj) {
        super(obj);
    }

    public PropertyReference(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return getOwner().equals(propertyReference.getOwner()) && getName().equals(propertyReference.getName()) && getSignature().equals(propertyReference.getSignature()) && f.a(getBoundReceiver(), propertyReference.getBoundReceiver());
        }
        if (obj instanceof qh.f) {
            return obj.equals(compute());
        }
        return false;
    }

    public abstract /* synthetic */ qh.f.a getGetter();

    @Override // kotlin.jvm.internal.CallableReference
    public qh.f getReflected() {
        return (qh.f) super.getReflected();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // qh.f
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // qh.f
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        qh.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
