package androidx.work.impl.utils.futures;

/* JADX INFO: loaded from: classes.dex */
public final class a<V> extends AbstractFuture<V> {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean i(V v10) {
        if (v10 == null) {
            v10 = (V) AbstractFuture.f4481g;
        }
        if (!AbstractFuture.f4480f.b(this, null, v10)) {
            return false;
        }
        AbstractFuture.c(this);
        return true;
    }

    public final boolean j(Throwable th2) {
        th2.getClass();
        if (!AbstractFuture.f4480f.b(this, null, new AbstractFuture.Failure(th2))) {
            return false;
        }
        AbstractFuture.c(this);
        return true;
    }

    public final boolean k(ed.a<? extends V> aVar) {
        AbstractFuture.Failure failure;
        aVar.getClass();
        Object obj = this.f4482a;
        if (obj == null) {
            if (aVar.isDone()) {
                if (!AbstractFuture.f4480f.b(this, null, AbstractFuture.f(aVar))) {
                    return false;
                }
                AbstractFuture.c(this);
            } else {
                AbstractFuture.e eVar = new AbstractFuture.e(this, aVar);
                if (AbstractFuture.f4480f.b(this, null, eVar)) {
                    try {
                        aVar.a(eVar, DirectExecutor.INSTANCE);
                    } catch (Throwable th2) {
                        try {
                            failure = new AbstractFuture.Failure(th2);
                        } catch (Throwable unused) {
                            failure = AbstractFuture.Failure.f4485b;
                        }
                        AbstractFuture.f4480f.b(this, eVar, failure);
                    }
                } else {
                    obj = this.f4482a;
                }
            }
            return true;
        }
        if (!(obj instanceof AbstractFuture.b)) {
            return false;
        }
        aVar.cancel(((AbstractFuture.b) obj).f4488a);
        return false;
    }
}
