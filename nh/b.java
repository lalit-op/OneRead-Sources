package nh;

import java.util.Random;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends nh.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14923b = new a();

    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // nh.a
    public final Random a() {
        Random random = this.f14923b.get();
        f.e(random, "implStorage.get()");
        return random;
    }
}
