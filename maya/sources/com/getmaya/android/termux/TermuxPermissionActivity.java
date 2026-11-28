package com.getmaya.android.termux;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import defpackage.C2112Uh2;
import defpackage.C2320Wh2;
import defpackage.C6425oq2;
import defpackage.NL;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/termux/TermuxPermissionActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TermuxPermissionActivity extends Activity {
    public boolean N;
    public long O;
    public boolean P;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0) {
            C2112Uh2 c2112Uh2 = C2112Uh2.a;
            this.P = C2112Uh2.e(this);
            this.O = SystemClock.elapsedRealtime();
            requestPermissions(new String[]{"com.termux.permission.RUN_COMMAND"}, 4107);
            return;
        }
        C2320Wh2 c2320Wh2 = new C2320Wh2(true, 0L, false, false, 0);
        this.N = true;
        C2112Uh2 c2112Uh22 = C2112Uh2.a;
        NL nl = C2112Uh2.c;
        if (nl != null) {
            nl.h0(c2320Wh2);
        }
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (!this.N) {
            C2112Uh2 c2112Uh2 = C2112Uh2.a;
            NL nl = C2112Uh2.c;
            if (nl != null) {
                nl.h0(null);
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        NL nl;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 4107) {
            return;
        }
        if (iArr.length == 0) {
            this.N = true;
            C2112Uh2 c2112Uh2 = C2112Uh2.a;
            NL nl2 = C2112Uh2.c;
            if (nl2 != null) {
                nl2.h0(null);
            }
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        boolean z2 = iArr[0] == 0;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.O;
        boolean z3 = this.P;
        if (!z2) {
            C2112Uh2 c2112Uh22 = C2112Uh2.a;
            if (C2112Uh2.e(this)) {
                z = true;
                C2320Wh2 c2320Wh2 = new C2320Wh2(z2, elapsedRealtime, z3, z, 0);
                this.N = true;
                C2112Uh2 c2112Uh23 = C2112Uh2.a;
                nl = C2112Uh2.c;
                if (nl != null) {
                    nl.h0(c2320Wh2);
                }
                finish();
                overridePendingTransition(0, 0);
            }
        }
        z = false;
        C2320Wh2 c2320Wh22 = new C2320Wh2(z2, elapsedRealtime, z3, z, 0);
        this.N = true;
        C2112Uh2 c2112Uh232 = C2112Uh2.a;
        nl = C2112Uh2.c;
        if (nl != null) {
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
