package com.getmaya.android.ui.terminal;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import defpackage.AbstractActivityC3798eM;
import defpackage.AbstractC4049fM;
import defpackage.C0589Fq2;
import defpackage.C2258Vs0;
import defpackage.C5773mE2;
import defpackage.C5802mM;
import defpackage.C6023nE2;
import defpackage.C6139nh2;
import defpackage.C6389oh2;
import defpackage.C6425oq2;
import defpackage.TT2;
import defpackage.VT2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ui/terminal/TerminalReelActivity;", "LeM;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TerminalReelActivity extends AbstractActivityC3798eM {
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TT2.e(getWindow(), false);
        Window window = getWindow();
        C2258Vs0 c2258Vs0 = new C2258Vs0(getWindow().getDecorView());
        VT2 c6023nE2 = Build.VERSION.SDK_INT >= 30 ? new C6023nE2(window, c2258Vs0) : new C5773mE2(window, c2258Vs0);
        c6023nE2.a();
        c6023nE2.e();
        getWindow().addFlags(128);
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("terminal_record", 0L) : 0L;
        Intent intent2 = getIntent();
        AbstractC4049fM.a(this, new C5802mM(new C6389oh2(longExtra, intent2 != null ? intent2.getIntExtra("terminal_speed", 1) : 1, this, 1), true, -1073045520));
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C6139nh2 c6139nh2 = C6139nh2.a;
        C6139nh2.f = getApplicationContext().getApplicationContext();
        C6139nh2.p = false;
        C6139nh2.r.o(C0589Fq2.a);
        C6139nh2.n(getApplicationContext());
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        C6139nh2 c6139nh2 = C6139nh2.a;
        C6139nh2.f = getApplicationContext().getApplicationContext();
        C6139nh2.p = true;
        C6139nh2.i();
        C6139nh2.n(getApplicationContext());
    }
}
