package a7;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w7.b f173b = new w7.b();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        int i10 = 0;
        while (true) {
            w7.b bVar = this.f173b;
            if (i10 >= bVar.f16212c) {
                return;
            }
            d dVar = (d) bVar.h(i10);
            V vL = this.f173b.l(i10);
            d.b<T> bVar2 = dVar.f171b;
            if (dVar.d == null) {
                dVar.d = dVar.f172c.getBytes(b.f167a);
            }
            bVar2.a(dVar.d, vL, messageDigest);
            i10++;
        }
    }

    public final <T> T c(d<T> dVar) {
        w7.b bVar = this.f173b;
        return bVar.containsKey(dVar) ? (T) bVar.getOrDefault(dVar, null) : dVar.f170a;
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f173b.equals(((e) obj).f173b);
        }
        return false;
    }

    @Override // a7.b
    public final int hashCode() {
        return this.f173b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f173b + '}';
    }
}
