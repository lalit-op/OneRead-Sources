package ch;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Message;
import androidx.appcompat.widget.StarCheckView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<StarCheckView> f5132b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f5134e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerC0047a f5131a = new HandlerC0047a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5133c = -1;
    public boolean d = false;

    /* JADX INFO: renamed from: ch.a$a, reason: collision with other inner class name */
    public class HandlerC0047a extends Handler {
        public HandlerC0047a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            a.this.d(message.arg1, message.arg2, ((Boolean) message.obj).booleanValue());
        }
    }

    public class b implements StarCheckView.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f5136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ StarCheckView f5137b;

        public b(boolean z10, StarCheckView starCheckView) {
            this.f5136a = z10;
            this.f5137b = starCheckView;
        }
    }

    public a(ArrayList arrayList) {
        this.f5132b = arrayList;
    }

    public final void a() {
        List<StarCheckView> list = this.f5132b;
        if (list == null) {
            return;
        }
        for (StarCheckView starCheckView : list) {
            if (starCheckView != null) {
                starCheckView.setCheck(false);
            }
        }
    }

    public final void b(boolean z10) {
        StarCheckView starCheckView;
        List<StarCheckView> list = this.f5132b;
        if (list == null || list.size() <= 0 || (starCheckView = list.get(list.size() - 1)) == null) {
            return;
        }
        starCheckView.setOnAnimationEnd(new b(z10, starCheckView));
    }

    public final void c(int i10) {
        if (this.f5133c == i10) {
            return;
        }
        this.f5133c = i10;
        this.f5131a.removeMessages(1);
        this.d = true;
        ObjectAnimator objectAnimator = this.f5134e;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        int i11 = 0;
        while (true) {
            List<StarCheckView> list = this.f5132b;
            if (i11 >= list.size()) {
                return;
            }
            list.get(i11).c(i11 <= i10, false);
            i11++;
        }
    }

    public final void d(int i10, int i11, boolean z10) {
        List<StarCheckView> list;
        if (i11 < i10 || (list = this.f5132b) == null || list.size() <= i10 || i10 < 0) {
            b(z10);
            return;
        }
        StarCheckView starCheckView = list.get(i10);
        if (starCheckView == null) {
            b(z10);
            return;
        }
        starCheckView.setPosition(i10);
        starCheckView.c(true, true);
        Message message = new Message();
        message.what = 1;
        message.arg1 = i10 + 1;
        message.arg2 = i11;
        message.obj = Boolean.valueOf(z10);
        this.f5131a.sendMessageDelayed(message, 160L);
    }
}
