package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public final class u0 extends ResourceCursorAdapter implements View.OnClickListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f2478n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchView f2479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SearchableInfo f2480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2481c;
    public final WeakHashMap<String, Drawable.ConstantState> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2488k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2490m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f2491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f2492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f2493c;
        public final ImageView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f2494e;

        public a(View view) {
            this.f2491a = (TextView) view.findViewById(R.id.text1);
            this.f2492b = (TextView) view.findViewById(R.id.text2);
            this.f2493c = (ImageView) view.findViewById(R.id.icon1);
            this.d = (ImageView) view.findViewById(R.id.icon2);
            this.f2494e = (ImageView) view.findViewById(alldocumentreader.office.viewer.filereader.R.id.edit_query);
        }
    }

    public u0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f2483f = 1;
        this.f2485h = -1;
        this.f2486i = -1;
        this.f2487j = -1;
        this.f2488k = -1;
        this.f2489l = -1;
        this.f2490m = -1;
        this.f2479a = searchView;
        this.f2480b = searchableInfo;
        this.f2482e = searchView.getSuggestionCommitIconResId();
        this.f2481c = context;
        this.d = weakHashMap;
    }

    public static String e(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e4);
            return null;
        }
    }

    public final Drawable b(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.mContext.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final void bindView(View view, Context context, Cursor cursor) throws FileNotFoundException {
        Drawable drawableC;
        String string;
        Drawable drawable;
        CharSequence charSequenceE;
        a aVar = (a) view.getTag();
        int i10 = this.f2490m;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        TextView textView = aVar.f2491a;
        if (textView != null) {
            String strE = e(cursor, this.f2485h);
            textView.setText(strE);
            textView.setVisibility(TextUtils.isEmpty(strE) ? 8 : 0);
        }
        TextView textView2 = aVar.f2492b;
        if (textView2 != null) {
            String strE2 = e(cursor, this.f2487j);
            if (strE2 != null) {
                if (this.f2484g == null) {
                    TypedValue typedValue = new TypedValue();
                    this.mContext.getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.textColorSearchUrl, typedValue, true);
                    this.f2484g = this.mContext.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strE2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2484g, null), 0, strE2.length(), 33);
                charSequenceE = spannableString;
            } else {
                charSequenceE = e(cursor, this.f2486i);
            }
            if (TextUtils.isEmpty(charSequenceE)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceE);
            textView2.setVisibility(TextUtils.isEmpty(charSequenceE) ? 8 : 0);
        }
        ImageView imageView = aVar.f2493c;
        if (imageView != null) {
            int i12 = this.f2488k;
            if (i12 == -1) {
                drawableC = null;
            } else {
                drawableC = c(cursor.getString(i12));
                if (drawableC == null) {
                    ComponentName searchActivity = this.f2480b.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.d;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = weakHashMap.get(strFlattenToShortString);
                        drawableC = constantState == null ? null : constantState.newDrawable(this.f2481c.getResources());
                    } else {
                        PackageManager packageManager = this.mContext.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    StringBuilder sbI = a.a.i("Invalid icon resource ", iconResource, " for ");
                                    sbI.append(searchActivity.flattenToShortString());
                                    string = sbI.toString();
                                    Log.w("SuggestionsAdapter", string);
                                    drawable = null;
                                }
                            } else {
                                drawable = null;
                            }
                        } catch (PackageManager.NameNotFoundException e4) {
                            string = e4.toString();
                        }
                        weakHashMap.put(strFlattenToShortString, drawable == null ? null : drawable.getConstantState());
                        drawableC = drawable;
                    }
                    if (drawableC == null) {
                        drawableC = this.mContext.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableC);
            if (drawableC == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableC.setVisible(false, false);
                drawableC.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.d;
        if (imageView2 != null) {
            int i13 = this.f2489l;
            Drawable drawableC2 = i13 == -1 ? null : c(cursor.getString(i13));
            imageView2.setImageDrawable(drawableC2);
            if (drawableC2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableC2.setVisible(false, false);
                drawableC2.setVisible(true, false);
            }
        }
        int i14 = this.f2483f;
        ImageView imageView3 = aVar.f2494e;
        if (i14 != 2 && (i14 != 1 || (i11 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    public final Drawable c(String str) throws FileNotFoundException {
        WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.d;
        Context context = this.f2481c;
        Drawable drawableB = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i10 = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + PackagingURIHelper.FORWARD_SLASH_STRING + i10;
                Drawable.ConstantState constantState = weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Object obj = androidx.core.content.a.f3557a;
                Drawable drawableB2 = androidx.core.content.a.c.b(context, i10);
                if (drawableB2 != null) {
                    weakHashMap.put(str2, drawableB2.getConstantState());
                }
                return drawableB2;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableB = b(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e4) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e4);
                            }
                            drawableB = drawableCreateFromStream;
                        } catch (Throwable th2) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e10) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                            }
                            throw th2;
                        }
                    }
                } catch (FileNotFoundException e11) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e11.getMessage());
                }
                if (drawableB != null) {
                    weakHashMap.put(str, drawableB.getConstantState());
                }
            }
        }
        return drawableB;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.a.InterfaceC0023a
    public final void changeCursor(Cursor cursor) {
        try {
            super.changeCursor(cursor);
            if (cursor != null) {
                this.f2485h = cursor.getColumnIndex("suggest_text_1");
                this.f2486i = cursor.getColumnIndex("suggest_text_2");
                this.f2487j = cursor.getColumnIndex("suggest_text_2_url");
                this.f2488k = cursor.getColumnIndex("suggest_icon_1");
                this.f2489l = cursor.getColumnIndex("suggest_icon_2");
                this.f2490m = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e4);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.a.InterfaceC0023a
    public final CharSequence convertToString(Cursor cursor) {
        String strE;
        String strE2;
        if (cursor == null) {
            return null;
        }
        String strE3 = e(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strE3 != null) {
            return strE3;
        }
        SearchableInfo searchableInfo = this.f2480b;
        if (searchableInfo.shouldRewriteQueryFromData() && (strE2 = e(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strE2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strE = e(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strE;
    }

    public final Cursor d(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.mContext.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr, null);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View viewNewDropDownView = newDropDownView(this.mContext, this.mCursor, viewGroup);
            if (viewNewDropDownView != null) {
                ((a) viewNewDropDownView.getTag()).f2491a.setText(e4.toString());
            }
            return viewNewDropDownView;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View viewNewView = newView(this.mContext, this.mCursor, viewGroup);
            ((a) viewNewView.getTag()).f2491a.setText(e4.toString());
            return viewNewView;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewNewView = super.newView(context, cursor, viewGroup);
        viewNewView.setTag(new a(viewNewView));
        ((ImageView) viewNewView.findViewById(alldocumentreader.office.viewer.filereader.R.id.edit_query)).setImageResource(this.f2482e);
        return viewNewView;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = getCursor();
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = getCursor();
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2479a.p((CharSequence) tag);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.a.InterfaceC0023a
    public final Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        SearchView searchView = this.f2479a;
        if (searchView.getVisibility() != 0 || searchView.getWindowVisibility() != 0) {
            return null;
        }
        try {
            Cursor cursorD = d(this.f2480b, string);
            if (cursorD == null) {
                return null;
            }
            cursorD.getCount();
            return cursorD;
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e4);
            return null;
        }
    }
}
