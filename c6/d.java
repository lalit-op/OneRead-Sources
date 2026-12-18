package c6;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable<q<e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f4901b;

    public d(LottieAnimationView lottieAnimationView, String str) {
        this.f4901b = lottieAnimationView;
        this.f4900a = str;
    }

    @Override // java.util.concurrent.Callable
    public final q<e> call() {
        LottieAnimationView lottieAnimationView = this.f4901b;
        boolean z10 = lottieAnimationView.f5191o;
        Context context = lottieAnimationView.getContext();
        String str = this.f4900a;
        if (!z10) {
            return f.b(context, str, null);
        }
        HashMap map = f.f4916a;
        return f.b(context, str, "asset_" + str);
    }
}
