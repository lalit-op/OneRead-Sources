package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LockFreeLinkedListNode f13596a;

    public k(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.f13596a = lockFreeLinkedListNode;
    }

    public final String toString() {
        return "Removed[" + this.f13596a + ']';
    }
}
