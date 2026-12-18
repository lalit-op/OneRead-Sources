package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.home.HomePageItemType;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.view.CountDownProgressView;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$recoverFiles$1", f = "RecycleBinActivity.kt", l = {236, 241}, m = "invokeSuspend")
final class RecycleBinActivity$recoverFiles$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ List<e0.d> $fileModels;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ RecycleBinActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecycleBinActivity$recoverFiles$1(List<e0.d> list, RecycleBinActivity recycleBinActivity, kotlin.coroutines.c<? super RecycleBinActivity$recoverFiles$1> cVar) {
        super(2, cVar);
        this.$fileModels = list;
        this.this$0 = recycleBinActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecycleBinActivity$recoverFiles$1(this.$fileModels, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((RecycleBinActivity$recoverFiles$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0147  */
    /* JADX WARN: Code duplicated, block: B:104:0x015f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0181  */
    /* JADX WARN: Code duplicated, block: B:110:0x018d  */
    /* JADX WARN: Code duplicated, block: B:113:0x019b  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:130:0x0219  */
    /* JADX WARN: Code duplicated, block: B:133:0x0220  */
    /* JADX WARN: Code duplicated, block: B:137:0x0228  */
    /* JADX WARN: Code duplicated, block: B:141:0x0230  */
    /* JADX WARN: Code duplicated, block: B:145:0x0238  */
    /* JADX WARN: Code duplicated, block: B:149:0x0240  */
    /* JADX WARN: Code duplicated, block: B:153:0x0248  */
    /* JADX WARN: Code duplicated, block: B:156:0x0256  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0136  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        long jCurrentTimeMillis;
        final List list;
        List list2;
        View view;
        View view2;
        View view3;
        RecycleBinActivity recycleBinActivity;
        View view4;
        View view5;
        View view6;
        View view7;
        View view8;
        AppCompatTextView appCompatTextView;
        View view9;
        final RecycleBinActivity recycleBinActivity2;
        View view10;
        View view11;
        View view12;
        View view13;
        String string;
        AppCompatTextView appCompatTextView2;
        final Ref$BooleanRef ref$BooleanRef;
        CountDownProgressView countDownProgressView;
        AppCompatImageView appCompatImageView;
        int i10;
        String string2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        String str;
        String str2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                jCurrentTimeMillis = this.J$0;
                rb.a.n0(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgX2kndhZrFydEdyR0DCAub0JvOHQ9bmU=", "vTegxIyr"));
                }
                list2 = (List) this.L$0;
                rb.a.n0(obj);
            }
            list = list2;
            RecycleBinActivity recycleBinActivity3 = this.this$0;
            recycleBinActivity3.f607w = false;
            fd.b.f11340n = false;
            view = recycleBinActivity3.f597l;
            if (view != null) {
                view.setVisibility(8);
            }
            view2 = recycleBinActivity3.f597l;
            if (view2 != null) {
                view2.setClickable(false);
            }
            view3 = recycleBinActivity3.f603r;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            if (!list.isEmpty()) {
                a0.a.f45b0 = true;
                a0.a.f51f0 = true;
                recycleBinActivity2 = this.this$0;
                view10 = recycleBinActivity2.f597l;
                if (view10 != null) {
                    view10.setVisibility(0);
                }
                view11 = recycleBinActivity2.f597l;
                if (view11 != null) {
                    view11.setClickable(true);
                }
                view12 = recycleBinActivity2.f603r;
                if (view12 != null) {
                    view12.setVisibility(8);
                }
                view13 = recycleBinActivity2.f598m;
                if (view13 != null) {
                    view13.setVisibility(0);
                }
                if (list.size() == 1) {
                    string = recycleBinActivity2.getString(R.string.all_reader1_restored_x_file_gpt, String.valueOf(((e0.d) list.get(0)).f10475f));
                } else {
                    string = recycleBinActivity2.getString(R.string.all_reader1_restored_x_files_gpt, String.valueOf(list.size()));
                }
                kotlin.jvm.internal.f.e(string, fd.b.t("G2ZOKANpNmUdbxxlP3NGc1p6VyB+PW0xpYDhaU9lR3QdUxpyDG49KHkpciBzIEggEyASfQ==", "GG5i4o3M"));
                appCompatTextView2 = recycleBinActivity2.f599n;
                if (appCompatTextView2 != null) {
                    a.m.u0(appCompatTextView2, string);
                }
                ref$BooleanRef = new Ref$BooleanRef();
                countDownProgressView = recycleBinActivity2.f600o;
                if (countDownProgressView != null) {
                    countDownProgressView.a(new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showRecoverSuccessDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // lh.a
                        public /* bridge */ /* synthetic */ eh.d invoke() {
                            invoke2();
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            if (ref$BooleanRef.element) {
                                return;
                            }
                            RecycleBinActivity.M(recycleBinActivity2);
                        }
                    });
                }
                appCompatImageView = recycleBinActivity2.f601p;
                if (appCompatImageView != null) {
                    a.m.r(appCompatImageView, 600L, new lh.l<AppCompatImageView, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showRecoverSuccessDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(AppCompatImageView appCompatImageView2) {
                            invoke2(appCompatImageView2);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(AppCompatImageView appCompatImageView2) {
                            kotlin.jvm.internal.f.f(appCompatImageView2, fd.b.t("WnQ=", "733eGRn6"));
                            ref$BooleanRef.element = true;
                            RecycleBinActivity.M(recycleBinActivity2);
                            String strT = fd.b.t("EGkAXxdlOW8mZQpfMGwHc1ZfUWwqY2s=", "BjqaCdRp");
                            fd.b.t("DXQobS1k", "iF6WQeUe");
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                        }
                    });
                }
                if (list.size() == 1) {
                    i10 = R.string.action_open;
                } else {
                    i10 = R.string.check_period;
                }
                string2 = recycleBinActivity2.getString(i10);
                kotlin.jvm.internal.f.e(string2, fd.b.t("G2ZOKANpNmUdbxxlP3NGc1p6VyB+PW0xpoDwZ21jBWURazFwAHIzbzQpciBzIEggEyASfQ==", "DVCmpaDV"));
                appCompatTextView3 = recycleBinActivity2.f602q;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setText(string2.concat(fd.b.t("Uj4=", "ccI8PG6S")));
                }
                appCompatTextView4 = recycleBinActivity2.f602q;
                if (appCompatTextView4 != null) {
                    a.m.r(appCompatTextView4, 600L, new lh.l<AppCompatTextView, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showRecoverSuccessDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(AppCompatTextView appCompatTextView5) {
                            invoke2(appCompatTextView5);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(AppCompatTextView appCompatTextView5) {
                            kotlin.jvm.internal.f.f(appCompatTextView5, fd.b.t("G3Q=", "STTPrwsZ"));
                            ref$BooleanRef.element = true;
                            RecycleBinActivity.M(recycleBinActivity2);
                            if (list.size() == 1) {
                                String strT = fd.b.t("EGkAXxdlOW8mZQpfPHANbmxjXmkgaw==", "mI4S616W");
                                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                                ProcessFileUtil.f922a.l(recycleBinActivity2, list.get(0));
                                return;
                            }
                            String strT2 = fd.b.t("EGkAXxdlOW8mZQpfIGgHd2xjXmkgaw==", "xn7e0sCg");
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT2);
                            MainActivity.a aVar = MainActivity.L;
                            RecycleBinActivity recycleBinActivity4 = recycleBinActivity2;
                            aVar.getClass();
                            MainActivity.a.a(recycleBinActivity4);
                            FileListActivity.a aVar2 = FileListActivity.O;
                            RecycleBinActivity recycleBinActivity5 = recycleBinActivity2;
                            HomePageItemType homePageItemType = HomePageItemType.ALL_FILE;
                            aVar2.getClass();
                            FileListActivity.a.b(recycleBinActivity5, homePageItemType);
                        }
                    });
                }
                String strT = fd.b.t("EGkAXxdlOW8mZQpfN28GZWxzWm80Xw==", "A5hD7SIT");
                if (list.size() == 1) {
                    str = "AWkAZwll";
                    str2 = "5K1py2jY";
                } else {
                    str = "JXUIdGk=";
                    str2 = "7VHdLyr9";
                }
                String strConcat = strT.concat(fd.b.t(str, str2));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "iF6WQeUe", strConcat, "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
            } else {
                recycleBinActivity = this.this$0;
                view4 = recycleBinActivity.f597l;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                view5 = recycleBinActivity.f597l;
                if (view5 != null) {
                    view5.setClickable(false);
                }
                view6 = recycleBinActivity.f598m;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                view7 = recycleBinActivity.f603r;
                if (view7 != null) {
                    view7.setVisibility(0);
                }
                view8 = recycleBinActivity.f604s;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                appCompatTextView = recycleBinActivity.t;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(recycleBinActivity.getString(R.string.restore_failed));
                }
                view9 = recycleBinActivity.f603r;
                if (view9 != null) {
                    view9.postDelayed(new defpackage.a(recycleBinActivity, 2), 1500L);
                }
            }
            this.this$0.P();
            return eh.d.f10775a;
        }
        rb.a.n0(obj);
        List<e0.d> list3 = this.$fileModels;
        if (list3 != null) {
            if (list3.size() <= 50) {
                Iterator<T> it = list3.iterator();
                long j10 = 0;
                while (it.hasNext()) {
                    j10 += ((e0.d) it.next()).f10477h;
                }
                if (j10 <= 209715200) {
                    z10 = false;
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            RecycleBinActivity recycleBinActivity4 = this.this$0;
            View view14 = recycleBinActivity4.f597l;
            if (view14 != null) {
                view14.setVisibility(0);
            }
            View view15 = recycleBinActivity4.f597l;
            if (view15 != null) {
                view15.setClickable(true);
            }
            View view16 = recycleBinActivity4.f598m;
            if (view16 != null) {
                view16.setVisibility(8);
            }
            View view17 = recycleBinActivity4.f603r;
            if (view17 != null) {
                view17.setVisibility(0);
            }
            View view18 = recycleBinActivity4.f604s;
            if (view18 != null) {
                view18.setVisibility(0);
            }
            AppCompatTextView appCompatTextView5 = recycleBinActivity4.t;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setText(recycleBinActivity4.getString(R.string.restoring));
            }
            this.this$0.f607w = true;
            jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = j11 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
        } else {
            jCurrentTimeMillis = 0;
        }
        fd.b.f11340n = true;
        RecycleBinActivity recycleBinActivity5 = this.this$0;
        List<e0.d> list4 = this.$fileModels;
        this.J$0 = jCurrentTimeMillis;
        this.label = 1;
        obj = alldocumentreader.office.viewer.filereader.utils.e.g(recycleBinActivity5, list4, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        list = (List) obj;
        if (jCurrentTimeMillis > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j12) {
                jCurrentTimeMillis2 = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            long jAbs = Math.abs(jCurrentTimeMillis2 - jCurrentTimeMillis);
            long j13 = 500;
            if (jAbs < j13) {
                this.L$0 = list;
                this.label = 2;
                if (rb.a.v(j13 - jAbs, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                list2 = list;
                list = list2;
            }
        }
        RecycleBinActivity recycleBinActivity6 = this.this$0;
        recycleBinActivity6.f607w = false;
        fd.b.f11340n = false;
        view = recycleBinActivity6.f597l;
        if (view != null) {
            view.setVisibility(8);
        }
        view2 = recycleBinActivity6.f597l;
        if (view2 != null) {
            view2.setClickable(false);
        }
        view3 = recycleBinActivity6.f603r;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (!list.isEmpty()) {
            a0.a.f45b0 = true;
            a0.a.f51f0 = true;
            recycleBinActivity2 = this.this$0;
            view10 = recycleBinActivity2.f597l;
            if (view10 != null) {
                view10.setVisibility(0);
            }
            view11 = recycleBinActivity2.f597l;
            if (view11 != null) {
                view11.setClickable(true);
            }
            view12 = recycleBinActivity2.f603r;
            if (view12 != null) {
                view12.setVisibility(8);
            }
            view13 = recycleBinActivity2.f598m;
            if (view13 != null) {
                view13.setVisibility(0);
            }
            if (list.size() == 1) {
                string = recycleBinActivity2.getString(R.string.all_reader1_restored_x_file_gpt, String.valueOf(((e0.d) list.get(0)).f10475f));
            } else {
                string = recycleBinActivity2.getString(R.string.all_reader1_restored_x_files_gpt, String.valueOf(list.size()));
            }
            kotlin.jvm.internal.f.e(string, fd.b.t("G2ZOKANpNmUdbxxlP3NGc1p6VyB+PW0xpYDhaU9lR3QdUxpyDG49KHkpciBzIEggEyASfQ==", "GG5i4o3M"));
            appCompatTextView2 = recycleBinActivity2.f599n;
            if (appCompatTextView2 != null) {
                a.m.u0(appCompatTextView2, string);
            }
            ref$BooleanRef = new Ref$BooleanRef();
            countDownProgressView = recycleBinActivity2.f600o;
            if (countDownProgressView != null) {
                countDownProgressView.a(new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showRecoverSuccessDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // lh.a
                    public /* bridge */ /* synthetic */ eh.d invoke() {
                        invoke2();
                        return eh.d.f10775a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (ref$BooleanRef.element) {
                            return;
                        }
                        RecycleBinActivity.M(recycleBinActivity2);
                    }
                });
            }
            appCompatImageView = recycleBinActivity2.f601p;
            if (appCompatImageView != null) {
                a.m.r(appCompatImageView, 600L, new lh.l<AppCompatImageView, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showRecoverSuccessDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // lh.l
                    public /* bridge */ /* synthetic */ eh.d invoke(AppCompatImageView appCompatImageView2) {
                        invoke2(appCompatImageView2);
                        return eh.d.f10775a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(AppCompatImageView appCompatImageView2) {
                        kotlin.jvm.internal.f.f(appCompatImageView2, fd.b.t("WnQ=", "733eGRn6"));
                        ref$BooleanRef.element = true;
                        RecycleBinActivity.M(recycleBinActivity2);
                        String strT2 = fd.b.t("EGkAXxdlOW8mZQpfMGwHc1ZfUWwqY2s=", "BjqaCdRp");
                        fd.b.t("DXQobS1k", "iF6WQeUe");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT2);
                    }
                });
            }
            if (list.size() == 1) {
                i10 = R.string.action_open;
            } else {
                i10 = R.string.check_period;
            }
            string2 = recycleBinActivity2.getString(i10);
            kotlin.jvm.internal.f.e(string2, fd.b.t("G2ZOKANpNmUdbxxlP3NGc1p6VyB+PW0xpoDwZ21jBWURazFwAHIzbzQpciBzIEggEyASfQ==", "DVCmpaDV"));
            appCompatTextView3 = recycleBinActivity2.f602q;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setText(string2.concat(fd.b.t("Uj4=", "ccI8PG6S")));
            }
            appCompatTextView4 = recycleBinActivity2.f602q;
            if (appCompatTextView4 != null) {
                a.m.r(appCompatTextView4, 600L, new lh.l<AppCompatTextView, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showRecoverSuccessDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // lh.l
                    public /* bridge */ /* synthetic */ eh.d invoke(AppCompatTextView appCompatTextView6) {
                        invoke2(appCompatTextView6);
                        return eh.d.f10775a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(AppCompatTextView appCompatTextView6) {
                        kotlin.jvm.internal.f.f(appCompatTextView6, fd.b.t("G3Q=", "STTPrwsZ"));
                        ref$BooleanRef.element = true;
                        RecycleBinActivity.M(recycleBinActivity2);
                        if (list.size() == 1) {
                            String strT2 = fd.b.t("EGkAXxdlOW8mZQpfPHANbmxjXmkgaw==", "mI4S616W");
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT2);
                            ProcessFileUtil.f922a.l(recycleBinActivity2, list.get(0));
                            return;
                        }
                        String strT3 = fd.b.t("EGkAXxdlOW8mZQpfIGgHd2xjXmkgaw==", "xn7e0sCg");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT3);
                        MainActivity.a aVar = MainActivity.L;
                        RecycleBinActivity recycleBinActivity7 = recycleBinActivity2;
                        aVar.getClass();
                        MainActivity.a.a(recycleBinActivity7);
                        FileListActivity.a aVar2 = FileListActivity.O;
                        RecycleBinActivity recycleBinActivity8 = recycleBinActivity2;
                        HomePageItemType homePageItemType = HomePageItemType.ALL_FILE;
                        aVar2.getClass();
                        FileListActivity.a.b(recycleBinActivity8, homePageItemType);
                    }
                });
            }
            String strT2 = fd.b.t("EGkAXxdlOW8mZQpfN28GZWxzWm80Xw==", "A5hD7SIT");
            if (list.size() == 1) {
                str = "AWkAZwll";
                str2 = "5K1py2jY";
            } else {
                str = "JXUIdGk=";
                str2 = "7VHdLyr9";
            }
            String strConcat2 = strT2.concat(fd.b.t(str, str2));
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "iF6WQeUe", strConcat2, "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat2);
        } else {
            recycleBinActivity = this.this$0;
            view4 = recycleBinActivity.f597l;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            view5 = recycleBinActivity.f597l;
            if (view5 != null) {
                view5.setClickable(false);
            }
            view6 = recycleBinActivity.f598m;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            view7 = recycleBinActivity.f603r;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            view8 = recycleBinActivity.f604s;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            appCompatTextView = recycleBinActivity.t;
            if (appCompatTextView != null) {
                appCompatTextView.setText(recycleBinActivity.getString(R.string.restore_failed));
            }
            view9 = recycleBinActivity.f603r;
            if (view9 != null) {
                view9.postDelayed(new defpackage.a(recycleBinActivity, 2), 1500L);
            }
        }
        this.this$0.P();
        return eh.d.f10775a;
    }
}
