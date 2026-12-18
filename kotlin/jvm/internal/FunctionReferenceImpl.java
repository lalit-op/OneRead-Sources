package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i10, Class cls, String str, String str2, int i11) {
        super(i10, CallableReference.NO_RECEIVER, cls, str, str2, i11);
    }

    public FunctionReferenceImpl(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(i10, obj, cls, str, str2, i11);
    }

    public FunctionReferenceImpl(int i10, qh.d dVar, String str, String str2) {
        super(i10, CallableReference.NO_RECEIVER, ((b) dVar).a(), str, str2, !(dVar instanceof qh.c) ? 1 : 0);
    }
}
