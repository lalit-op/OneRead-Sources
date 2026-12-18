package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CallableReference implements qh.b, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.f13509a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient qh.b f13508a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public static class NoReceiver implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NoReceiver f13509a = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() {
            return f13509a;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }

    @Override // qh.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // qh.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public qh.b compute() {
        qh.b bVar = this.f13508a;
        if (bVar != null) {
            return bVar;
        }
        qh.b bVarComputeReflected = computeReflected();
        this.f13508a = bVarComputeReflected;
        return bVarComputeReflected;
    }

    public abstract qh.b computeReflected();

    @Override // qh.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public qh.d getOwner() {
        qh.d cVar;
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            h.f13515a.getClass();
            cVar = new g(cls);
        } else {
            h.f13515a.getClass();
            cVar = new c(cls);
        }
        return cVar;
    }

    @Override // qh.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public qh.b getReflected() {
        qh.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // qh.b
    public qh.h getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // qh.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // qh.b
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // qh.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // qh.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // qh.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // qh.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
