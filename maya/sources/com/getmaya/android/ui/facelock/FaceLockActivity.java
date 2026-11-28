package com.getmaya.android.ui.facelock;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.AbstractActivityC3798eM;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC4049fM;
import defpackage.AbstractC6217o03;
import defpackage.AbstractC7381sg;
import defpackage.C3419cq1;
import defpackage.C5802mM;
import defpackage.C6425oq2;
import defpackage.C7562tO2;
import defpackage.TX2;
import defpackage.X70;
import defpackage.Z70;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ui/facelock/FaceLockActivity;", "LeM;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FaceLockActivity extends AbstractActivityC3798eM {
    public static final /* synthetic */ int k0 = 0;
    public final C3419cq1 h0;
    public final C3419cq1 i0;
    public boolean j0;

    public FaceLockActivity() {
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.h0 = AbstractC6217o03.g("", c7562tO2);
        this.i0 = AbstractC6217o03.g("", c7562tO2);
    }

    public static final void l(FaceLockActivity faceLockActivity) {
        faceLockActivity.getClass();
        try {
            faceLockActivity.startActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME").addFlags(268435456));
        } catch (Throwable unused) {
        }
        faceLockActivity.finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    public final String m() {
        return (String) this.h0.getValue();
    }

    public final void n(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("pkg") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.h0.setValue(stringExtra);
        String stringExtra2 = intent != null ? intent.getStringExtra("label") : null;
        this.i0.setValue(stringExtra2 != null ? stringExtra2 : "");
        if (AbstractC2396Xa2.p(m())) {
            finish();
        }
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n(getIntent());
        a().a(this, new X70(this));
        AbstractC4049fM.a(this, new C5802mM(new Z70(this, 1), true, -811746688));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (!this.j0) {
            String str = AbstractC7381sg.a;
            AbstractC7381sg.b = null;
            AbstractC7381sg.d = null;
        }
        super.onDestroy();
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        n(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        String str = AbstractC7381sg.a;
        if (TX2.b(AbstractC7381sg.d, m())) {
            AbstractC7381sg.d = null;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        String str = AbstractC7381sg.a;
        AbstractC7381sg.d = m();
    }

    @Override // android.app.Activity
    public final void onStop() {
        if (!this.j0) {
            String str = AbstractC7381sg.a;
            AbstractC7381sg.b = null;
            AbstractC7381sg.d = null;
        }
        super.onStop();
    }
}
