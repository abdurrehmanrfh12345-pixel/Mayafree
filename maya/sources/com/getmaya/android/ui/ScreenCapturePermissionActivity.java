package com.getmaya.android.ui;

import android.content.Context;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import defpackage.AbstractActivityC3798eM;
import defpackage.BD1;
import defpackage.C6425oq2;
import defpackage.EnumC8267wD1;
import defpackage.H2;
import defpackage.M2;
import defpackage.N2;
import defpackage.W5;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ui/ScreenCapturePermissionActivity;", "LeM;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ScreenCapturePermissionActivity extends AbstractActivityC3798eM {
    public static final /* synthetic */ int i0 = 0;
    public final M2 h0 = k(new H2(7), new N2(this, 23));

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BD1 bd1 = BD1.a;
        long currentTimeMillis = System.currentTimeMillis();
        EnumC8267wD1 enumC8267wD1 = EnumC8267wD1.P;
        EnumC8267wD1 enumC8267wD12 = EnumC8267wD1.O;
        bd1.c(currentTimeMillis, enumC8267wD1, enumC8267wD12);
        try {
            this.h0.b(((MediaProjectionManager) getSystemService("media_projection")).createScreenCaptureIntent());
        } catch (Exception e) {
            File file = W5.a;
            W5.c("SCREEN consent dialog could not start: ".concat(e.getClass().getSimpleName()));
            BD1.a.c(System.currentTimeMillis(), EnumC8267wD1.S, enumC8267wD12, enumC8267wD1);
            finish();
        }
    }
}
