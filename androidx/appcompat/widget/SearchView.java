package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.cursoradapter.widget.CursorAdapter;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements w0.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final n f2098n0;
    public final Rect A;
    public final int[] B;
    public final int[] C;
    public final ImageView D;
    public final Drawable E;
    public final int F;
    public final int G;
    public final Intent H;
    public final Intent I;
    public final CharSequence J;
    public View.OnFocusChangeListener K;
    public View.OnClickListener L;
    public boolean M;
    public boolean N;
    public CursorAdapter O;
    public boolean P;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CharSequence f2099a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f2100b0;
    public boolean c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f2101d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f2102e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CharSequence f2103f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f2104g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f2105h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SearchableInfo f2106i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Bundle f2107j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f2108k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final c f2109l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f2110m0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchAutoComplete f2111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f2112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f2113r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f2114s;
    public final ImageView t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f2115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f2116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f2117w;
    public final View x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p f2118y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f2119z;

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public SearchView f2120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2121f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final a f2122g;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f2121f) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f2121f = false;
                }
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f2122g = new a();
            this.d = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            n nVar = SearchView.f2098n0;
            nVar.getClass();
            n.a();
            Method method = nVar.f2136c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.d <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2121f) {
                a aVar = this.f2122g;
                removeCallbacks(aVar);
                post(aVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            SearchView searchView = this.f2120e;
            searchView.w(searchView.N);
            searchView.post(searchView.f2108k0);
            if (searchView.f2111p.hasFocus()) {
                searchView.l();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2120e.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f2120e.hasFocus() && getVisibility() == 0) {
                this.f2121f = true;
                Context context = getContext();
                n nVar = SearchView.f2098n0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            a aVar = this.f2122g;
            if (!z10) {
                this.f2121f = false;
                removeCallbacks(aVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2121f = true;
                    return;
                }
                this.f2121f = false;
                removeCallbacks(aVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f2120e = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.d = i10;
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f2111p.getText();
            searchView.f2103f0 = text;
            boolean z10 = !TextUtils.isEmpty(text);
            searchView.v(z10);
            boolean z11 = !z10;
            int i13 = 8;
            if (searchView.f2102e0 && !searchView.N && z11) {
                searchView.f2115u.setVisibility(8);
                i13 = 0;
            }
            searchView.f2117w.setVisibility(i13);
            searchView.r();
            searchView.u();
            charSequence.toString();
            searchView.getClass();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchView.this.s();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CursorAdapter cursorAdapter = SearchView.this.O;
            if (cursorAdapter instanceof u0) {
                cursorAdapter.changeCursor(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.K;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int dimensionPixelSize;
            SearchView searchView = SearchView.this;
            View view2 = searchView.x;
            if (view2.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f2113r.getPaddingLeft();
                Rect rect = new Rect();
                boolean zA = i1.a(searchView);
                if (searchView.M) {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
                } else {
                    dimensionPixelSize = 0;
                }
                SearchAutoComplete searchAutoComplete = searchView.f2111p;
                searchAutoComplete.getDropDownBackground().getPadding(rect);
                searchAutoComplete.setDropDownHorizontalOffset(zA ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchView searchView = SearchView.this;
            ImageView imageView = searchView.t;
            SearchAutoComplete searchAutoComplete = searchView.f2111p;
            if (view == imageView) {
                searchView.w(false);
                searchAutoComplete.requestFocus();
                searchAutoComplete.setImeVisibility(true);
                View.OnClickListener onClickListener = searchView.L;
                if (onClickListener != null) {
                    onClickListener.onClick(searchView);
                    return;
                }
                return;
            }
            if (view == searchView.f2116v) {
                searchView.m();
                return;
            }
            if (view == searchView.f2115u) {
                searchView.q();
                return;
            }
            if (view != searchView.f2117w) {
                if (view == searchAutoComplete) {
                    searchView.l();
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f2106i0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.k(searchView.I, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.H);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f2106i0 == null) {
                return false;
            }
            SearchAutoComplete searchAutoComplete = searchView.f2111p;
            if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                if ((TextUtils.getTrimmedLength(searchAutoComplete.getText()) == 0) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                    return false;
                }
                view.cancelLongPress();
                searchView.getContext().startActivity(searchView.j("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                return true;
            }
            if (searchView.f2106i0 == null || searchView.O == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
                return false;
            }
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                searchView.n(searchAutoComplete.getListSelection());
            } else {
                if (i10 != 21 && i10 != 22) {
                    if (i10 != 19) {
                        return false;
                    }
                    searchAutoComplete.getListSelection();
                    return false;
                }
                searchAutoComplete.setSelection(i10 == 21 ? 0 : searchAutoComplete.length());
                searchAutoComplete.setListSelection(0);
                searchAutoComplete.clearListSelection();
                searchAutoComplete.a();
            }
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.q();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.n(i10);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.o(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public interface k {
    }

    public interface l {
    }

    public interface m {
    }

    public static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f2134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f2135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f2136c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public n() {
            this.f2134a = null;
            this.f2135b = null;
            this.f2136c = null;
            a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f2134a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f2135b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f2136c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public static class o extends q4.a {
        public static final Parcelable.Creator<o> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2137c;

        public class a implements Parcelable.ClassLoaderCreator<o> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new o(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new o[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new o(parcel, classLoader);
            }
        }

        public o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2137c = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public o(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f2137c + "}";
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeValue(Boolean.valueOf(this.f2137c));
        }
    }

    public static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f2139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f2140c;
        public final Rect d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2142f;

        public p(Rect rect, Rect rect2, SearchAutoComplete searchAutoComplete) {
            super(rect, searchAutoComplete);
            int scaledTouchSlop = ViewConfiguration.get(searchAutoComplete.getContext()).getScaledTouchSlop();
            this.f2141e = scaledTouchSlop;
            Rect rect3 = new Rect();
            this.f2139b = rect3;
            Rect rect4 = new Rect();
            this.d = rect4;
            Rect rect5 = new Rect();
            this.f2140c = rect5;
            rect3.set(rect);
            rect4.set(rect);
            int i10 = -scaledTouchSlop;
            rect4.inset(i10, i10);
            rect5.set(rect2);
            this.f2138a = searchAutoComplete;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        @Override // android.view.TouchDelegate
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            float width;
            int height;
            boolean z11;
            int x = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f2142f;
                    if (z11 && !this.d.contains(x, y7)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f2142f;
                    this.f2142f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f2139b.contains(x, y7)) {
                this.f2142f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            Rect rect = this.f2140c;
            View view = this.f2138a;
            if (!z10 || rect.contains(x, y7)) {
                width = x - rect.left;
                height = y7 - rect.top;
            } else {
                width = view.getWidth() / 2;
                height = view.getHeight() / 2;
            }
            motionEvent.setLocation(width, height);
            return view.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f2098n0 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2119z = new Rect();
        this.A = new Rect();
        this.B = new int[2];
        this.C = new int[2];
        this.f2108k0 = new b();
        this.f2109l0 = new c();
        this.f2110m0 = new WeakHashMap<>();
        f fVar = new f();
        g gVar = new g();
        h hVar = new h();
        i iVar = new i();
        j jVar = new j();
        a aVar = new a();
        a1 a1Var = new a1(context, context.obtainStyledAttributes(attributeSet, a0.b.f108v, i10, 0));
        LayoutInflater.from(context).inflate(a1Var.i(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f2111p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f2112q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f2113r = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f2114s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f2115u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f2116v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f2117w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.D = imageView5;
        Drawable drawableE = a1Var.e(10);
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(viewFindViewById, drawableE);
        n4.n.c.q(viewFindViewById2, a1Var.e(14));
        imageView.setImageDrawable(a1Var.e(13));
        imageView2.setImageDrawable(a1Var.e(7));
        imageView3.setImageDrawable(a1Var.e(4));
        imageView4.setImageDrawable(a1Var.e(16));
        imageView5.setImageDrawable(a1Var.e(13));
        this.E = a1Var.e(12);
        e1.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.F = a1Var.i(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.G = a1Var.i(5, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(aVar);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(gVar);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(a1Var.a(8, true));
        int iD = a1Var.d(1, -1);
        if (iD != -1) {
            setMaxWidth(iD);
        }
        this.J = a1Var.k(6);
        this.f2099a0 = a1Var.k(11);
        int iH = a1Var.h(3, -1);
        if (iH != -1) {
            setImeOptions(iH);
        }
        int iH2 = a1Var.h(2, -1);
        if (iH2 != -1) {
            setInputType(iH2);
        }
        setFocusable(a1Var.a(0, true));
        a1Var.n();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        w(this.M);
        t();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f2111p;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.c0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f2111p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.c0 = false;
    }

    public int getImeOptions() {
        return this.f2111p.getImeOptions();
    }

    public int getInputType() {
        return this.f2111p.getInputType();
    }

    public int getMaxWidth() {
        return this.f2101d0;
    }

    public CharSequence getQuery() {
        return this.f2111p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f2099a0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2106i0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.J : getContext().getText(this.f2106i0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.G;
    }

    public int getSuggestionRowLayout() {
        return this.F;
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.O;
    }

    public final Intent j(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2103f0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2107j0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f2106i0.getSearchActivity());
        return intent;
    }

    public final Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2107j0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void l() {
        int i10 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f2111p;
        if (i10 >= 29) {
            searchAutoComplete.refreshAutoCompleteResults();
            return;
        }
        n nVar = f2098n0;
        nVar.getClass();
        n.a();
        Method method = nVar.f2134a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        nVar.getClass();
        n.a();
        Method method2 = nVar.f2135b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void m() {
        SearchAutoComplete searchAutoComplete = this.f2111p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.M) {
            clearFocus();
            w(true);
        }
    }

    public final void n(int i10) {
        int position;
        String strE;
        Cursor cursor = this.O.getCursor();
        if (cursor != null && cursor.moveToPosition(i10)) {
            Intent intentJ = null;
            try {
                int i11 = u0.f2478n;
                String strE2 = u0.e(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strE2 == null) {
                    strE2 = this.f2106i0.getSuggestIntentAction();
                }
                if (strE2 == null) {
                    strE2 = "android.intent.action.SEARCH";
                }
                String strE3 = u0.e(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strE3 == null) {
                    strE3 = this.f2106i0.getSuggestIntentData();
                }
                if (strE3 != null && (strE = u0.e(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strE3 = strE3 + PackagingURIHelper.FORWARD_SLASH_STRING + Uri.encode(strE);
                }
                intentJ = j(strE2, strE3 == null ? null : Uri.parse(strE3), u0.e(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), u0.e(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e4) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e4);
            }
            if (intentJ != null) {
                try {
                    getContext().startActivity(intentJ);
                } catch (RuntimeException e10) {
                    Log.e("SearchView", "Failed launch activity: " + intentJ, e10);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f2111p;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void o(int i10) {
        CharSequence charSequenceConvertToString;
        Editable text = this.f2111p.getText();
        Cursor cursor = this.O.getCursor();
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i10) || (charSequenceConvertToString = this.O.convertToString(cursor)) == null) {
            setQuery(text);
        } else {
            setQuery(charSequenceConvertToString);
        }
    }

    @Override // w0.b
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.f2111p;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f2103f0 = "";
        clearFocus();
        w(true);
        searchAutoComplete.setImeOptions(this.f2105h0);
        this.f2104g0 = false;
    }

    @Override // w0.b
    public final void onActionViewExpanded() {
        if (this.f2104g0) {
            return;
        }
        this.f2104g0 = true;
        SearchAutoComplete searchAutoComplete = this.f2111p;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f2105h0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f2108k0);
        post(this.f2109l0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            SearchAutoComplete searchAutoComplete = this.f2111p;
            int[] iArr = this.B;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.C;
            getLocationInWindow(iArr2);
            int i14 = iArr[1] - iArr2[1];
            int i15 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i15;
            int height = searchAutoComplete.getHeight() + i14;
            Rect rect = this.f2119z;
            rect.set(i15, i14, width, height);
            int i16 = rect.left;
            int i17 = rect.right;
            int i18 = i13 - i11;
            Rect rect2 = this.A;
            rect2.set(i16, 0, i17, i18);
            p pVar = this.f2118y;
            if (pVar == null) {
                p pVar2 = new p(rect2, rect, searchAutoComplete);
                this.f2118y = pVar2;
                setTouchDelegate(pVar2);
            } else {
                pVar.f2139b.set(rect2);
                Rect rect3 = pVar.d;
                rect3.set(rect2);
                int i19 = -pVar.f2141e;
                rect3.inset(i19, i19);
                pVar.f2140c.set(rect);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i10, int i11) {
        int preferredWidth;
        int mode;
        int size;
        if (this.N) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = this.f2101d0;
                if (size2 <= 0) {
                    size2 = getPreferredWidth();
                }
            } else if (mode2 == 1073741824 && (preferredWidth = this.f2101d0) > 0) {
            }
            mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode != Integer.MIN_VALUE) {
                size = Math.min(getPreferredHeight(), size);
            } else if (mode == 0) {
                size = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        }
        preferredWidth = this.f2101d0;
        if (preferredWidth <= 0) {
            preferredWidth = getPreferredWidth();
        }
        size2 = Math.min(preferredWidth, size2);
        mode = View.MeasureSpec.getMode(i11);
        size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
            size = Math.min(getPreferredHeight(), size);
        } else if (mode == 0) {
            size = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o oVar = (o) parcelable;
        super.onRestoreInstanceState(oVar.f15396a);
        w(oVar.f2137c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        o oVar = new o(super.onSaveInstanceState());
        oVar.f2137c = this.N;
        return oVar;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.f2108k0);
    }

    public final void p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void q() {
        SearchAutoComplete searchAutoComplete = this.f2111p;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f2106i0 != null) {
            getContext().startActivity(j("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void r() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f2111p.getText());
        if (!z11 && (!this.M || this.f2104g0)) {
            z10 = false;
        }
        int i10 = z10 ? 0 : 8;
        ImageView imageView = this.f2116v;
        imageView.setVisibility(i10);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z11 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (this.c0 || !isFocusable()) {
            return false;
        }
        if (this.N) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f2111p.requestFocus(i10, rect);
        if (zRequestFocus) {
            w(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        int[] iArr = this.f2111p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f2113r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f2114s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f2107j0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            m();
            return;
        }
        w(false);
        SearchAutoComplete searchAutoComplete = this.f2111p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.L;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.M == z10) {
            return;
        }
        this.M = z10;
        w(z10);
        t();
    }

    public void setImeOptions(int i10) {
        this.f2111p.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f2111p.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f2101d0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.K = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.L = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f2099a0 = charSequence;
        t();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f2100b0 = z10;
        CursorAdapter cursorAdapter = this.O;
        if (cursorAdapter instanceof u0) {
            ((u0) cursorAdapter).f2483f = z10 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z10;
        this.f2106i0 = searchableInfo;
        SearchAutoComplete searchAutoComplete = this.f2111p;
        Intent intent = null;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f2106i0.getImeOptions());
            int inputType = this.f2106i0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f2106i0.getSuggestAuthority() != null) {
                    inputType = inputType | 65536 | 524288;
                }
            }
            searchAutoComplete.setInputType(inputType);
            CursorAdapter cursorAdapter = this.O;
            if (cursorAdapter != null) {
                cursorAdapter.changeCursor(null);
            }
            if (this.f2106i0.getSuggestAuthority() != null) {
                u0 u0Var = new u0(getContext(), this, this.f2106i0, this.f2110m0);
                this.O = u0Var;
                searchAutoComplete.setAdapter(u0Var);
                ((u0) this.O).f2483f = this.f2100b0 ? 2 : 1;
            }
            t();
        }
        SearchableInfo searchableInfo2 = this.f2106i0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f2106i0.getVoiceSearchLaunchWebSearch()) {
                intent = this.H;
            } else if (this.f2106i0.getVoiceSearchLaunchRecognizer()) {
                intent = this.I;
            }
            z10 = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.f2102e0 = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        w(this.N);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.P = z10;
        w(this.N);
    }

    public void setSuggestionsAdapter(CursorAdapter cursorAdapter) {
        this.O = cursorAdapter;
        this.f2111p.setAdapter(cursorAdapter);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z10 = this.M;
        SearchAutoComplete searchAutoComplete = this.f2111p;
        CharSequence charSequence2 = charSequence;
        if (z10) {
            Drawable drawable = this.E;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void u() {
        int i10 = 0;
        if (!((this.P || this.f2102e0) && !this.N) || (this.f2115u.getVisibility() != 0 && this.f2117w.getVisibility() != 0)) {
            i10 = 8;
        }
        this.f2114s.setVisibility(i10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0021  */
    public final void v(boolean z10) {
        int i10;
        boolean z11 = this.P;
        if (z11) {
            i10 = 0;
            if (!((z11 || this.f2102e0) && !this.N) || !hasFocus() || (!z10 && this.f2102e0)) {
                i10 = 8;
            }
        } else {
            i10 = 8;
        }
        this.f2115u.setVisibility(i10);
    }

    public final void w(boolean z10) {
        this.N = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean z11 = !TextUtils.isEmpty(this.f2111p.getText());
        this.t.setVisibility(i11);
        v(z11);
        this.f2112q.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.D;
        imageView.setVisibility((imageView.getDrawable() == null || this.M) ? 8 : 0);
        r();
        boolean z12 = !z11;
        if (this.f2102e0 && !this.N && z12) {
            this.f2115u.setVisibility(8);
            i10 = 0;
        }
        this.f2117w.setVisibility(i10);
        u();
    }
}
