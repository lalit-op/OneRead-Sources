package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.lifecycle.Lifecycle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e extends ComponentActivity implements d4.c.a, d4.c.b {
    static final String ALLOCATED_REQUEST_INDICIES_TAG = "android:support:request_indicies";
    static final String FRAGMENTS_TAG = "android:support:fragments";
    static final int MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS = 65534;
    static final String NEXT_CANDIDATE_REQUEST_INDEX_TAG = "android:support:next_request_index";
    static final String REQUEST_FRAGMENT_WHO_TAG = "android:support:request_fragment_who";
    private static final String TAG = "FragmentActivity";
    boolean mCreated;
    final androidx.lifecycle.g mFragmentLifecycleRegistry;
    final f mFragments;
    int mNextCandidateRequestIndex;
    t3.i<String> mPendingFragmentActivityResults;
    boolean mRequestedPermissionsFromFragment;
    boolean mResumed;
    boolean mStartedActivityFromFragment;
    boolean mStartedIntentSenderFromFragment;
    boolean mStopped;

    public class a extends h<e> implements androidx.lifecycle.r, androidx.activity.c {
        public a() {
            super(e.this);
        }

        @Override // androidx.appcompat.widget.wps.system.b
        public final View A(int i10) {
            return e.this.findViewById(i10);
        }

        @Override // androidx.appcompat.widget.wps.system.b
        public final boolean D() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.h
        public final void G(Fragment fragment) {
            e.this.onAttachFragment(fragment);
        }

        @Override // androidx.fragment.app.h
        public final void H(PrintWriter printWriter, String[] strArr) {
            e.this.dump("  ", null, printWriter, strArr);
        }

        @Override // androidx.fragment.app.h
        public final e I() {
            return e.this;
        }

        @Override // androidx.fragment.app.h
        public final LayoutInflater J() {
            e eVar = e.this;
            return eVar.getLayoutInflater().cloneInContext(eVar);
        }

        @Override // androidx.fragment.app.h
        public final void K() {
            Window window = e.this.getWindow();
            if (window == null) {
                return;
            }
            int i10 = window.getAttributes().windowAnimations;
        }

        @Override // androidx.fragment.app.h
        public final boolean L() {
            return e.this.getWindow() != null;
        }

        @Override // androidx.fragment.app.h
        public final boolean M() {
            return !e.this.isFinishing();
        }

        @Override // androidx.fragment.app.h
        public final void N(Fragment fragment, Intent intent, int i10) {
            e.this.startActivityFromFragment(fragment, intent, i10, (Bundle) null);
        }

        @Override // androidx.fragment.app.h
        public final void O() {
            e.this.supportInvalidateOptionsMenu();
        }

        @Override // androidx.lifecycle.f
        public final Lifecycle getLifecycle() {
            return e.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.c
        public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return e.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.lifecycle.r
        public final androidx.lifecycle.q getViewModelStore() {
            return e.this.getViewModelStore();
        }
    }

    public e() {
        this.mFragments = new f(new a());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.g(this);
        this.mStopped = true;
    }

    private int allocateRequestIndex(Fragment fragment) {
        if (this.mPendingFragmentActivityResults.f() >= MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS) {
            throw new IllegalStateException("Too many pending Fragment activity results.");
        }
        while (true) {
            t3.i<String> iVar = this.mPendingFragmentActivityResults;
            int i10 = this.mNextCandidateRequestIndex;
            if (iVar.f16214a) {
                iVar.c();
            }
            if (a.m.m(iVar.d, i10, iVar.f16215b) < 0) {
                int i11 = this.mNextCandidateRequestIndex;
                this.mPendingFragmentActivityResults.e(i11, fragment.d);
                this.mNextCandidateRequestIndex = (this.mNextCandidateRequestIndex + 1) % MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS;
                return i11;
            }
            this.mNextCandidateRequestIndex = (this.mNextCandidateRequestIndex + 1) % MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS;
        }
    }

    public static void checkForValidRequestCode(int i10) {
        if ((i10 & (-65536)) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    private void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), Lifecycle.State.CREATED)) {
        }
    }

    private static boolean markState(i iVar, Lifecycle.State state) {
        boolean zMarkState = false;
        for (Fragment fragment : iVar.c()) {
            if (fragment != null) {
                if (fragment.N.f3874b.isAtLeast(Lifecycle.State.STARTED)) {
                    androidx.lifecycle.g gVar = fragment.N;
                    gVar.d("setCurrentState");
                    gVar.f(state);
                    zMarkState = true;
                }
                h hVar = fragment.f3648r;
                if ((hVar == null ? null : hVar.I()) != null) {
                    zMarkState |= markState(fragment.J(), state);
                }
            }
        }
        return zMarkState;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f3701a.d.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            w4.a.a(this).b(str2, printWriter);
        }
        this.mFragments.f3701a.d.G(str, fileDescriptor, printWriter, strArr);
    }

    public i getSupportFragmentManager() {
        return this.mFragments.f3701a.d;
    }

    @Deprecated
    public w4.a getSupportLoaderManager() {
        return w4.a.a(this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.a();
        int i12 = i10 >> 16;
        if (i12 == 0) {
            int i13 = d4.c.f10169b;
            super.onActivityResult(i10, i11, intent);
            return;
        }
        int i14 = i12 - 1;
        String str = (String) this.mPendingFragmentActivityResults.d(i14, null);
        t3.i<String> iVar = this.mPendingFragmentActivityResults;
        int iM = a.m.m(iVar.d, i14, iVar.f16215b);
        if (iM >= 0) {
            Object[] objArr = iVar.f16216c;
            Object obj = objArr[iM];
            Object obj2 = t3.i.f16213e;
            if (obj != obj2) {
                objArr[iM] = obj2;
                iVar.f16214a = true;
            }
        }
        if (str == null) {
            Log.w(TAG, "Activity result delivered for unknown Fragment.");
            return;
        }
        Fragment fragmentN = this.mFragments.f3701a.d.N(str);
        if (fragmentN == null) {
            Log.w(TAG, "Activity result no fragment exists for who: ".concat(str));
        } else {
            fragmentN.O(i10 & Variant.VT_ILLEGAL, i11, intent);
        }
    }

    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mFragments.a();
        j jVar = this.mFragments.f3701a.d;
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = jVar.f3710f;
            if (i10 >= arrayList.size()) {
                return;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null) {
                fragment.c0(configuration);
            }
            i10++;
        }
    }

    @Override // androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        h<?> hVar = this.mFragments.f3701a;
        hVar.d.f(hVar, hVar, null);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable(FRAGMENTS_TAG);
            h<?> hVar2 = this.mFragments.f3701a;
            if (!(hVar2 instanceof androidx.lifecycle.r)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            hVar2.d.d0(parcelable);
            if (bundle.containsKey(NEXT_CANDIDATE_REQUEST_INDEX_TAG)) {
                this.mNextCandidateRequestIndex = bundle.getInt(NEXT_CANDIDATE_REQUEST_INDEX_TAG);
                int[] intArray = bundle.getIntArray(ALLOCATED_REQUEST_INDICIES_TAG);
                String[] stringArray = bundle.getStringArray(REQUEST_FRAGMENT_WHO_TAG);
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w(TAG, "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.mPendingFragmentActivityResults = new t3.i<>(intArray.length);
                    for (int i10 = 0; i10 < intArray.length; i10++) {
                        this.mPendingFragmentActivityResults.e(intArray[i10], stringArray[i10]);
                    }
                }
            }
        }
        if (this.mPendingFragmentActivityResults == null) {
            this.mPendingFragmentActivityResults = new t3.i<>();
            this.mNextCandidateRequestIndex = 0;
        }
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_CREATE);
        j jVar = this.mFragments.f3701a.d;
        jVar.f3724u = false;
        jVar.f3725v = false;
        jVar.F(1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, Menu menu) {
        if (i10 != 0) {
            return super.onCreatePanelMenu(i10, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i10, menu);
        f fVar = this.mFragments;
        getMenuInflater();
        return zOnCreatePanelMenu | fVar.f3701a.d.l();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f3701a.d.m();
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        j jVar = this.mFragments.f3701a.d;
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = jVar.f3710f;
            if (i10 >= arrayList.size()) {
                return;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null) {
                fragment.f0();
            }
            i10++;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            return this.mFragments.f3701a.d.B();
        }
        if (i10 != 6) {
            return false;
        }
        return this.mFragments.f3701a.d.k();
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        ArrayList<Fragment> arrayList = this.mFragments.f3701a.d.f3710f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            Fragment fragment = arrayList.get(size);
            if (fragment != null) {
                fragment.g0(z10);
            }
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.mFragments.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        if (i10 == 0) {
            this.mFragments.f3701a.d.C();
        }
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f3701a.d.F(3);
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        ArrayList<Fragment> arrayList = this.mFragments.f3701a.d.f3710f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            Fragment fragment = arrayList.get(size);
            if (fragment != null) {
                fragment.j0(z10);
            }
        }
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, View view, Menu menu) {
        return i10 == 0 ? onPrepareOptionsPanel(view, menu) | this.mFragments.f3701a.d.E() : super.onPreparePanel(i10, view, menu);
    }

    @Override // android.app.Activity, d4.c.a
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.a();
        int i11 = (i10 >> 16) & Variant.VT_ILLEGAL;
        if (i11 != 0) {
            int i12 = i11 - 1;
            String str = (String) this.mPendingFragmentActivityResults.d(i12, null);
            t3.i<String> iVar = this.mPendingFragmentActivityResults;
            int iM = a.m.m(iVar.d, i12, iVar.f16215b);
            if (iM >= 0) {
                Object[] objArr = iVar.f16216c;
                Object obj = objArr[iM];
                Object obj2 = t3.i.f16213e;
                if (obj != obj2) {
                    objArr[iM] = obj2;
                    iVar.f16214a = true;
                }
            }
            if (str == null) {
                Log.w(TAG, "Activity result delivered for unknown Fragment.");
            } else if (this.mFragments.f3701a.d.N(str) == null) {
                Log.w(TAG, "Activity result no fragment exists for who: ".concat(str));
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.mResumed = true;
        this.mFragments.a();
        this.mFragments.f3701a.d.J();
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_RESUME);
        j jVar = this.mFragments.f3701a.d;
        jVar.f3724u = false;
        jVar.f3725v = false;
        jVar.F(4);
    }

    @Override // androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        markFragmentsCreated();
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_STOP);
        n nVarE0 = this.mFragments.f3701a.d.e0();
        if (nVarE0 != null) {
            bundle.putParcelable(FRAGMENTS_TAG, nVarE0);
        }
        if (this.mPendingFragmentActivityResults.f() > 0) {
            bundle.putInt(NEXT_CANDIDATE_REQUEST_INDEX_TAG, this.mNextCandidateRequestIndex);
            int[] iArr = new int[this.mPendingFragmentActivityResults.f()];
            String[] strArr = new String[this.mPendingFragmentActivityResults.f()];
            for (int i10 = 0; i10 < this.mPendingFragmentActivityResults.f(); i10++) {
                t3.i<String> iVar = this.mPendingFragmentActivityResults;
                if (iVar.f16214a) {
                    iVar.c();
                }
                iArr[i10] = iVar.f16215b[i10];
                strArr[i10] = this.mPendingFragmentActivityResults.g(i10);
            }
            bundle.putIntArray(ALLOCATED_REQUEST_INDICIES_TAG, iArr);
            bundle.putStringArray(REQUEST_FRAGMENT_WHO_TAG, strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            j jVar = this.mFragments.f3701a.d;
            jVar.f3724u = false;
            jVar.f3725v = false;
            jVar.F(2);
        }
        this.mFragments.a();
        this.mFragments.f3701a.d.J();
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_START);
        j jVar2 = this.mFragments.f3701a.d;
        jVar2.f3724u = false;
        jVar2.f3725v = false;
        jVar2.F(3);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        j jVar = this.mFragments.f3701a.d;
        jVar.f3725v = true;
        jVar.F(2);
        this.mFragmentLifecycleRegistry.e(Lifecycle.Event.ON_STOP);
    }

    public void requestPermissionsFromFragment(Fragment fragment, String[] strArr, int i10) {
        if (i10 == -1) {
            d4.c.d(i10, this, strArr);
            return;
        }
        checkForValidRequestCode(i10);
        try {
            this.mRequestedPermissionsFromFragment = true;
            d4.c.d(((allocateRequestIndex(fragment) + 1) << 16) + (i10 & Variant.VT_ILLEGAL), this, strArr);
        } finally {
            this.mRequestedPermissionsFromFragment = false;
        }
    }

    public void setEnterSharedElementCallback(d4.r rVar) {
        int i10 = d4.c.f10169b;
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(d4.r rVar) {
        int i10 = d4.c.f10169b;
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i10) {
        if (!this.mStartedActivityFromFragment && i10 != -1) {
            checkForValidRequestCode(i10);
        }
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i10, Bundle bundle) {
        if (!this.mStartedActivityFromFragment && i10 != -1) {
            checkForValidRequestCode(i10);
        }
        super.startActivityForResult(intent, i10, bundle);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10, Bundle bundle) {
        this.mStartedActivityFromFragment = true;
        try {
            if (i10 == -1) {
                int i11 = d4.c.f10169b;
                startActivityForResult(intent, -1, bundle);
                this.mStartedActivityFromFragment = false;
            } else {
                checkForValidRequestCode(i10);
                int iAllocateRequestIndex = ((allocateRequestIndex(fragment) + 1) << 16) + (i10 & Variant.VT_ILLEGAL);
                int i12 = d4.c.f10169b;
                startActivityForResult(intent, iAllocateRequestIndex, bundle);
                this.mStartedActivityFromFragment = false;
            }
        } catch (Throwable th2) {
            this.mStartedActivityFromFragment = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        if (!this.mStartedIntentSenderFromFragment && i10 != -1) {
            checkForValidRequestCode(i10);
        }
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (!this.mStartedIntentSenderFromFragment && i10 != -1) {
            checkForValidRequestCode(i10);
        }
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public void startIntentSenderFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        this.mStartedIntentSenderFromFragment = true;
        try {
            if (i10 == -1) {
                int i14 = d4.c.f10169b;
                startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
                this.mStartedIntentSenderFromFragment = false;
            } else {
                checkForValidRequestCode(i10);
                int iAllocateRequestIndex = ((allocateRequestIndex(fragment) + 1) << 16) + (i10 & Variant.VT_ILLEGAL);
                int i15 = d4.c.f10169b;
                startIntentSenderForResult(intentSender, iAllocateRequestIndex, intent, i11, i12, i13, bundle);
                this.mStartedIntentSenderFromFragment = false;
            }
        } catch (Throwable th2) {
            this.mStartedIntentSenderFromFragment = false;
            throw th2;
        }
    }

    public void supportFinishAfterTransition() {
        int i10 = d4.c.f10169b;
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        int i10 = d4.c.f10169b;
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        int i10 = d4.c.f10169b;
        startPostponedEnterTransition();
    }

    @Override // d4.c.b
    public final void validateRequestPermissionsRequestCode(int i10) {
        if (this.mRequestedPermissionsFromFragment || i10 == -1) {
            return;
        }
        checkForValidRequestCode(i10);
    }

    public e(int i10) {
        super(i10);
        this.mFragments = new f(new a());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.g(this);
        this.mStopped = true;
    }
}
