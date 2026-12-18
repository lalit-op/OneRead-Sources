package androidx.appcompat.widget;

import android.app.AlertDialog;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r implements bb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2474b;

    public r(int i10) {
        if (i10 == 2) {
            this.f2473a = new ConcurrentHashMap();
            this.f2474b = new AtomicInteger(0);
        } else if (i10 != 5) {
            this.f2473a = new AtomicReference();
            this.f2474b = new t3.b();
        } else {
            this.f2473a = new AtomicInteger();
            this.f2474b = new AtomicInteger();
        }
    }

    public final TextClassifier a() {
        Object obj = this.f2474b;
        if (((TextClassifier) obj) != null) {
            return (TextClassifier) obj;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((TextView) this.f2473a).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public final void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (((t3.b) this.f2474b)) {
            ((t3.b) this.f2474b).put(new w7.i(cls, cls2, cls3), list);
        }
    }

    public r(TextView textView) {
        textView.getClass();
        this.f2473a = textView;
    }

    public /* synthetic */ r(Object obj, Object obj2) {
        this.f2473a = obj;
        this.f2474b = obj2;
    }

    public r(mb.w0 w0Var, AlertDialog alertDialog) {
        this.f2474b = w0Var;
        this.f2473a = alertDialog;
    }
}
