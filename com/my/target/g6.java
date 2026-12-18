package com.my.target;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.my.target.common.MyTargetActivity;
import com.my.target.nativeads.NativeAppwallAd;
import com.my.target.nativeads.factories.NativeAppwallViewsFactory;
import com.my.target.nativeads.views.AppwallAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class g6 implements MyTargetActivity.ActivityEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAppwallAd f9175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<MyTargetActivity> f9176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9177c;

    public g6(NativeAppwallAd nativeAppwallAd) {
        this.f9175a = nativeAppwallAd;
    }

    public static g6 a(NativeAppwallAd nativeAppwallAd) {
        return new g6(nativeAppwallAd);
    }

    public void a() {
        b();
    }

    public final void a(ActionBar actionBar, int i10) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(actionBar.getTitle());
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), 0, actionBar.getTitle().length(), 18);
        actionBar.setTitle(spannableStringBuilder);
    }

    public void a(Context context) {
        if (this.f9177c) {
            c9.a("NativeAppwallAdEngine: Unable to open Appwall Ad twice, please dismiss currently showing ad first");
            return;
        }
        this.f9177c = true;
        MyTargetActivity.activityEngine = this;
        Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final void a(ViewGroup viewGroup) {
        s sVar = new s(viewGroup.getContext());
        sVar.setTitle(this.f9175a.getTitle());
        sVar.setStripeColor(this.f9175a.getTitleSupplementaryColor());
        sVar.setMainColor(this.f9175a.getTitleBackgroundColor());
        sVar.setTitleColor(this.f9175a.getTitleTextColor());
        sVar.setLayoutParams(new ViewGroup.LayoutParams(-1, d9.e(viewGroup.getContext()).b(52)));
        viewGroup.addView(sVar);
        sVar.setOnCloseClickListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.g0(this, 11));
    }

    public final void a(MyTargetActivity myTargetActivity) {
        Window window = myTargetActivity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        myTargetActivity.setTheme(android.R.style.Theme.Material.Light.DarkActionBar);
        ActionBar actionBar = myTargetActivity.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(this.f9175a.getTitle());
            actionBar.setIcon(android.R.color.transparent);
            actionBar.setDisplayShowTitleEnabled(true);
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setBackgroundDrawable(new ColorDrawable(this.f9175a.getTitleBackgroundColor()));
            a(actionBar, this.f9175a.getTitleTextColor());
            actionBar.setElevation(d9.e(myTargetActivity).b(4));
        }
        window.setStatusBarColor(this.f9175a.getTitleSupplementaryColor());
    }

    public void b() {
        this.f9177c = false;
        WeakReference<MyTargetActivity> weakReference = this.f9176b;
        MyTargetActivity myTargetActivity = weakReference == null ? null : weakReference.get();
        if (myTargetActivity != null) {
            myTargetActivity.finish();
        }
    }

    public final void b(ViewGroup viewGroup) {
        AppwallAdView appwallView = NativeAppwallViewsFactory.getAppwallView(this.f9175a, viewGroup.getContext());
        this.f9175a.registerAppwallAdView(appwallView);
        appwallView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(appwallView);
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityAttach(MyTargetActivity myTargetActivity) {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public boolean onActivityBackPressed() {
        return true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        this.f9176b = new WeakReference<>(myTargetActivity);
        a(myTargetActivity);
        if (myTargetActivity.getActionBar() == null) {
            LinearLayout linearLayout = new LinearLayout(myTargetActivity);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(linearLayout);
            a(linearLayout);
            b(linearLayout);
        } else {
            b(frameLayout);
        }
        NativeAppwallAd.AppwallAdListener listener = this.f9175a.getListener();
        if (listener != null) {
            listener.onDisplay(this.f9175a);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        this.f9177c = false;
        this.f9176b = null;
        NativeAppwallAd.AppwallAdListener listener = this.f9175a.getListener();
        if (listener != null) {
            listener.onDismiss(this.f9175a);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
        WeakReference<MyTargetActivity> weakReference;
        MyTargetActivity myTargetActivity;
        if (menuItem.getItemId() != 16908332 || (weakReference = this.f9176b) == null || (myTargetActivity = weakReference.get()) == null) {
            return false;
        }
        myTargetActivity.finish();
        return true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStart() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStop() {
    }
}
