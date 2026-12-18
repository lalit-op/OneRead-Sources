package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.common.menu.Menu;
import com.my.target.common.menu.MenuAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public final class g extends FrameLayout implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListView f9115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f9116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9117c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<MenuAction> f9118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference<Menu.Listener> f9119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f9120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<k> f9121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MenuAction f9122i;

    public static class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<MenuAction> f9123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<Menu.Listener> f9124b;

        public a(List<MenuAction> list, WeakReference<Menu.Listener> weakReference) {
            this.f9123a = list;
            this.f9124b = weakReference;
        }

        public static Drawable a(d9 d9Var, boolean z10) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1, -1});
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3158065, -3158065});
            if (z10) {
                float fB = d9Var.b(8);
                float[] fArr = {fB, fB, fB, fB, 0.0f, 0.0f, 0.0f, 0.0f};
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable2.setCornerRadii(fArr);
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
            stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
            return new RippleDrawable(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, StateSet.WILD_CARD}, new int[]{d9.a(-3158065), d9.a(-1)}), stateListDrawable, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10, View view) {
            if (i10 < 0 || i10 >= this.f9123a.size()) {
                return;
            }
            MenuAction menuAction = this.f9123a.get(i10);
            Menu.Listener listener = this.f9124b.get();
            if (listener == null) {
                return;
            }
            listener.onActionClick(menuAction);
        }

        public View a(String str, boolean z10, Context context, View.OnClickListener onClickListener) {
            Button button = new Button(context);
            button.setOnClickListener(onClickListener);
            d9 d9VarE = d9.e(context);
            int iB = d9VarE.b(24);
            button.setPadding(iB, button.getPaddingTop(), iB, button.getPaddingBottom());
            button.setAllCaps(false);
            button.setStateListAnimator(null);
            button.setLines(1);
            button.setTextColor(-16777216);
            button.setEllipsize(TextUtils.TruncateAt.END);
            button.setTypeface(null, 0);
            button.setGravity(8388627);
            button.setLayoutParams(new RecyclerView.p(-1, -2));
            button.setBackground(a(d9VarE, z10));
            button.setText(str);
            return button;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f9123a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return this.f9123a.get(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(final int i10, View view, ViewGroup viewGroup) {
            return a(this.f9123a.get(i10).title, i10 == 0, viewGroup.getContext(), new View.OnClickListener() { // from class: ye.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f19580a.a(i10, view2);
                }
            });
        }
    }

    public g(Context context, List<MenuAction> list, WeakReference<Menu.Listener> weakReference) {
        super(context);
        this.f9122i = null;
        this.f9118e = new ArrayList(list);
        this.f9119f = weakReference;
        d9 d9VarE = d9.e(context);
        this.f9117c = d9VarE.b(500);
        this.d = d9VarE.a(0.5f);
        ListView listView = new ListView(context);
        this.f9115a = listView;
        listView.setDivider(null);
        addView(listView);
        View view = new View(context);
        this.f9116b = view;
        view.setBackgroundColor(-5131855);
        addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(MenuAction menuAction, View view) {
        Menu.Listener listener = this.f9119f.get();
        if (listener == null) {
            c9.a("AdChoicesOptionsView: listener is null, can't call on action click.");
        } else {
            listener.onActionClick(menuAction);
        }
    }

    public final View a(View.OnClickListener onClickListener, Context context) {
        ImageButton imageButton = new ImageButton(context);
        imageButton.setImageBitmap(c0.a(context));
        d9.a(imageButton, -1, -3158065);
        imageButton.setOnClickListener(onClickListener);
        return imageButton;
    }

    public void a() {
        k kVar;
        WeakReference<k> weakReference = this.f9121h;
        if (weakReference == null || (kVar = weakReference.get()) == null) {
            return;
        }
        kVar.dismiss();
    }

    @Override // com.my.target.k.a
    public void a(k kVar, FrameLayout frameLayout) {
        frameLayout.addView(this, -1, -1);
        c();
    }

    public void b() {
        if (this.f9118e.size() == 0 || (this.f9118e.size() == 1 && this.f9118e.get(0).style == 1)) {
            c9.a("AdChoicesOptionsView: there are no actions. Can't open dialog");
            return;
        }
        for (MenuAction menuAction : this.f9118e) {
            if (menuAction.style != 0) {
                this.f9122i = menuAction;
                alldocumentreader.office.viewer.filereader.main.e eVar = new alldocumentreader.office.viewer.filereader.main.e(4, this, menuAction);
                View viewA = a(eVar, getContext());
                this.f9120g = viewA;
                addView(viewA);
                setOnClickListener(eVar);
                break;
            }
        }
        MenuAction menuAction2 = this.f9122i;
        if (menuAction2 != null) {
            this.f9118e.remove(menuAction2);
        }
        this.f9115a.setAdapter((ListAdapter) new a(this.f9118e, this.f9119f));
        try {
            k kVarA = k.a(this, getContext());
            this.f9121h = new WeakReference<>(kVarA);
            kVarA.show();
        } catch (Throwable th2) {
            th2.printStackTrace();
            c9.b("AdChoicesOptionsController: Unable to start adchoices dialog");
            q();
        }
    }

    @Override // com.my.target.k.a
    public void b(boolean z10) {
    }

    public void c() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 512.0f, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.f9115a.startAnimation(translateAnimation);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax = Math.max((i12 - this.f9115a.getMeasuredWidth()) / 2, getPaddingLeft());
        View view = this.f9120g;
        if (view != null) {
            view.layout(iMax, (i13 - getPaddingBottom()) - this.f9120g.getMeasuredHeight(), this.f9120g.getMeasuredWidth() + iMax, i13 - getPaddingBottom());
        }
        this.f9116b.layout(iMax, this.f9120g.getTop() - this.f9116b.getMeasuredHeight(), this.f9116b.getMeasuredWidth() + iMax, this.f9120g.getTop());
        this.f9115a.layout(iMax, this.f9116b.getTop() - this.f9115a.getMeasuredHeight(), this.f9115a.getMeasuredWidth() + iMax, this.f9116b.getTop());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int iMin = (Math.min(size, this.f9117c) - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        View view = this.f9120g;
        if (view != null) {
            view.measure(iMakeMeasureSpec, paddingTop);
        }
        this.f9116b.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.d, 1073741824));
        this.f9115a.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec((paddingTop - this.d) - this.f9120g.getMeasuredHeight(), Integer.MIN_VALUE));
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.k.a
    public void q() {
        MenuAction menuAction;
        WeakReference<k> weakReference = this.f9121h;
        if (weakReference != null) {
            weakReference.clear();
            this.f9121h = null;
            Menu.Listener listener = this.f9119f.get();
            if (listener == null || (menuAction = this.f9122i) == null) {
                return;
            }
            listener.onActionClick(menuAction);
        }
    }
}
