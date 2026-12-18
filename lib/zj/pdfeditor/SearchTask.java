package lib.zj.pdfeditor;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SearchTask implements androidx.lifecycle.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ZjPDFCore f14189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f14190c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f14192f;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14195c;

        /* JADX INFO: renamed from: lib.zj.pdfeditor.SearchTask$a$a, reason: collision with other inner class name */
        public class RunnableC0161a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ s2.b f14196a;

            public RunnableC0161a(s2.b bVar) {
                this.f14196a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                s2.b bVar = this.f14196a;
                if (bVar != null) {
                    SearchTask.this.g(bVar, aVar.f14194b);
                } else {
                    SearchTask.this.getClass();
                    SearchTask.this.g(null, aVar.f14194b);
                }
            }
        }

        public a(String str, boolean z10, int i10) {
            this.f14193a = str;
            this.f14194b = z10;
            this.f14195c = i10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            int i10;
            s2.b bVar;
            String str = this.f14193a;
            SearchTask searchTask = SearchTask.this;
            try {
                boolean zHasMessages = searchTask.f14190c.hasMessages(10);
                b bVar2 = searchTask.f14190c;
                if (zHasMessages) {
                    bVar2.removeMessages(10);
                }
                bVar2.sendEmptyMessageDelayed(10, 200L);
                int i11 = searchTask.d;
                while (true) {
                    i10 = this.f14195c;
                    if (i11 >= 0 && i11 < searchTask.f14189b.countPages() && !Thread.currentThread().isInterrupted()) {
                        Message messageObtainMessage = searchTask.f14190c.obtainMessage();
                        messageObtainMessage.what = 11;
                        messageObtainMessage.arg1 = i11;
                        messageObtainMessage.arg2 = i10;
                        messageObtainMessage.sendToTarget();
                        RectF[] rectFArrSearchPage = searchTask.f14189b.searchPage(i11, str);
                        if (rectFArrSearchPage != null && rectFArrSearchPage.length > 0) {
                            bVar = new s2.b(str, i11, rectFArrSearchPage);
                            break;
                        }
                        boolean z10 = this.f14194b;
                        if (!z10) {
                            i11 += i10;
                        }
                        if (z10) {
                            bVar = null;
                            break;
                        }
                    } else {
                        bVar = null;
                        break;
                    }
                }
                Context context = searchTask.f14188a;
                if (context != null && (context instanceof Activity) && !Thread.currentThread().isInterrupted()) {
                    if (bVar2.hasMessages(10)) {
                        bVar2.removeMessages(10);
                    }
                    bVar2.sendEmptyMessage(13);
                    int i12 = searchTask.f14191e;
                    Message messageObtainMessage2 = searchTask.f14190c.obtainMessage();
                    messageObtainMessage2.what = 11;
                    messageObtainMessage2.arg1 = i12;
                    messageObtainMessage2.arg2 = i10;
                    messageObtainMessage2.sendToTarget();
                    ((Activity) context).runOnUiThread(new RunnableC0161a(bVar));
                }
                if (bVar2.hasMessages(10)) {
                    bVar2.removeMessages(10);
                }
                if (bVar2.hasMessages(13)) {
                    bVar2.sendEmptyMessage(13);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Context> f14198a;

        public b(Context context) {
            this.f14198a = new WeakReference<>(context);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            WeakReference<Context> weakReference;
            if (message == null || (weakReference = this.f14198a) == null || weakReference.get() == null || message.what != 11) {
                return;
            }
            int i10 = message.arg1;
            boolean z10 = message.arg2 > 0;
            SearchTask searchTask = SearchTask.this;
            searchTask.f(i10, searchTask.f14191e, z10);
        }
    }

    public SearchTask(Context context, ZjPDFCore zjPDFCore) {
        this.f14188a = context;
        this.f14189b = zjPDFCore;
        this.f14190c = new b(context);
        if (context instanceof b0.g) {
            ((b0.g) context).getLifecycle().a(this);
        }
    }

    public final void e(String str, int i10, int i11, int i12, boolean z10) {
        if (this.f14189b == null) {
            return;
        }
        h();
        if (i12 != -1) {
            i11 = i12 + i10;
        }
        this.d = i11;
        this.f14191e = this.f14189b.countPages();
        a aVar = new a(str, z10, i10);
        this.f14192f = aVar;
        aVar.start();
    }

    public abstract void f(int i10, int i11, boolean z10);

    public abstract void g(s2.b bVar, boolean z10);

    public final void h() {
        a aVar = this.f14192f;
        if (aVar != null) {
            try {
                aVar.interrupt();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @l(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        h();
        this.f14190c.removeCallbacksAndMessages(null);
        Context context = this.f14188a;
        if (context instanceof b0.g) {
            ((b0.g) context).getLifecycle().b(this);
        }
    }
}
