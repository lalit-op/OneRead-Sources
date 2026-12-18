package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import b0.p;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class AlertController {
    public TextView A;
    public TextView B;
    public View C;
    public ListAdapter D;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final boolean J;
    public final c K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f1608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f1609c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f1610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f1611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecycleListView f1612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f1613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1614i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Button f1616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f1617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Message f1618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f1619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f1620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f1621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f1622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f1623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f1624s;
    public CharSequence t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f1625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f1626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public NestedScrollView f1627w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f1628y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ImageView f1629z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1615j = false;
    public int x = 0;
    public int E = -1;
    public final a L = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1631b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.f107u);
            this.f1631b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f1630a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            if ((view != alertController.f1616k || (message2 = alertController.f1618m) == null) && (view != alertController.f1620o || (message2 = alertController.f1622q) == null)) {
                messageObtain = (view != alertController.f1624s || (message = alertController.f1625u) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            alertController.K.obtainMessage(1, alertController.f1608b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f1634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Drawable f1635c;
        public CharSequence d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f1636e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f1637f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f1638g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public DialogInterface.OnClickListener f1639h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f1640i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public DialogInterface.OnClickListener f1641j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public DialogInterface.OnKeyListener f1643l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public ListAdapter f1644m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f1645n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f1646o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1647p = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1642k = true;

        public b(ContextThemeWrapper contextThemeWrapper) {
            this.f1633a = contextThemeWrapper;
            this.f1634b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        }
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<DialogInterface> f1648a;

        public c(DialogInterface dialogInterface) {
            this.f1648a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f1648a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i10) {
            super(context, i10, R.id.text1, (Object[]) null);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, p pVar, Window window) {
        this.f1607a = context;
        this.f1608b = pVar;
        this.f1609c = window;
        this.K = new c(pVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, a0.b.f93f, alldocumentreader.office.viewer.filereader.R.attr.alertDialogStyle, 0);
        this.F = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.G = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.H = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.I = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.J = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        pVar.c().v(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void d(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.K.obtainMessage(i10, onClickListener) : null;
        if (i10 == -3) {
            this.t = charSequence;
            this.f1625u = messageObtainMessage;
            this.f1626v = null;
        } else if (i10 == -2) {
            this.f1621p = charSequence;
            this.f1622q = messageObtainMessage;
            this.f1623r = null;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f1617l = charSequence;
            this.f1618m = messageObtainMessage;
            this.f1619n = null;
        }
    }
}
