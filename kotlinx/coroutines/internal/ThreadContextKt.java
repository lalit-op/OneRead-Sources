package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.b1;

/* JADX INFO: loaded from: classes2.dex */
public final class ThreadContextKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xg.b f13574a = new xg.b("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lh.p<Object, CoroutineContext.a, Object> f13575b = new lh.p<Object, CoroutineContext.a, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // lh.p
        public final Object invoke(Object obj, CoroutineContext.a aVar) {
            if (!(aVar instanceof b1)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? aVar : Integer.valueOf(iIntValue + 1);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lh.p<b1<?>, CoroutineContext.a, b1<?>> f13576c = new lh.p<b1<?>, CoroutineContext.a, b1<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // lh.p
        public final b1<?> invoke(b1<?> b1Var, CoroutineContext.a aVar) {
            if (b1Var != null) {
                return b1Var;
            }
            if (aVar instanceof b1) {
                return (b1) aVar;
            }
            return null;
        }
    };
    public static final lh.p<q, CoroutineContext.a, q> d = new lh.p<q, CoroutineContext.a, q>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // lh.p
        public final q invoke(q qVar, CoroutineContext.a aVar) {
            if (aVar instanceof b1) {
                b1<Object> b1Var = (b1) aVar;
                String strS = b1Var.S(qVar.f13600a);
                int i10 = qVar.d;
                qVar.f13601b[i10] = strS;
                qVar.d = i10 + 1;
                qVar.f13602c[i10] = b1Var;
            }
            return qVar;
        }
    };

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == f13574a) {
            return;
        }
        if (!(obj instanceof q)) {
            Object objFold = coroutineContext.fold(null, f13576c);
            if (objFold == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            ((b1) objFold).G(obj);
            return;
        }
        q qVar = (q) obj;
        b1<Object>[] b1VarArr = qVar.f13602c;
        int length = b1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            b1<Object> b1Var = b1VarArr[length];
            kotlin.jvm.internal.f.c(b1Var);
            b1Var.G(qVar.f13601b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    public static final Object b(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = coroutineContext.fold(0, f13575b);
            kotlin.jvm.internal.f.c(obj);
        }
        if (obj == 0) {
            return f13574a;
        }
        return obj instanceof Integer ? coroutineContext.fold(new q(coroutineContext, ((Number) obj).intValue()), d) : ((b1) obj).S(coroutineContext);
    }
}
