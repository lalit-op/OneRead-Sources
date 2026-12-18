package c6;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable<q<e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f4899b;

    public c(LottieAnimationView lottieAnimationView, int i10) {
        this.f4899b = lottieAnimationView;
        this.f4898a = i10;
    }

    @Override // java.util.concurrent.Callable
    public final q<e> call() {
        LottieAnimationView lottieAnimationView = this.f4899b;
        boolean z10 = lottieAnimationView.f5191o;
        Context context = lottieAnimationView.getContext();
        int i10 = this.f4898a;
        return z10 ? f.e(i10, f.h(context, i10), context) : f.e(i10, null, context);
    }
}
