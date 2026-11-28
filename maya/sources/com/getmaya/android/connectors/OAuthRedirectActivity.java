package com.getmaya.android.connectors;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.getmaya.android.R;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC5315kP0;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC8320wQ2;
import defpackage.C2423Xh1;
import defpackage.C6425oq2;
import defpackage.C7314sP0;
import defpackage.KX2;
import defpackage.RV;
import defpackage.SK;
import defpackage.W5;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/connectors/OAuthRedirectActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OAuthRedirectActivity extends Activity {
    public static final /* synthetic */ int N = 0;

    public final void a(Intent intent) {
        try {
            try {
                b(intent);
            } catch (Exception e) {
                File file = W5.a;
                W5.c("CONNECTOR oauth redirect unreadable: " + e.getMessage());
            }
        } finally {
            finish();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    public final void b(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        if (!data.isHierarchical()) {
            W5.c("CONNECTOR oauth redirect ignored — not a hierarchical URI");
            return;
        }
        String queryParameter = data.getQueryParameter("error");
        if (queryParameter != null && !AbstractC2396Xa2.p(queryParameter)) {
            File file = W5.a;
            W5.c("CONNECTOR oauth redirect declined: ".concat(queryParameter));
            c(AbstractC8320wQ2.h(this, R.string.system_oauth_cancelled, new Object[0]));
            return;
        }
        String queryParameter2 = data.getQueryParameter("code");
        String queryParameter3 = data.getQueryParameter("state");
        String str = queryParameter3 == null ? "" : queryParameter3;
        if (queryParameter2 == null || AbstractC2396Xa2.p(queryParameter2)) {
            c(AbstractC8320wQ2.h(this, R.string.system_oauth_incomplete, new Object[0]));
            return;
        }
        List<String> pathSegments = data.getPathSegments();
        String str2 = pathSegments != null ? (String) SK.T(pathSegments) : null;
        String str3 = str2 == null ? "" : str2;
        C7314sP0 c7314sP0 = new C7314sP0();
        String queryParameter4 = data.getQueryParameter("picked_file_ids");
        if (queryParameter4 != null) {
            if (!(!AbstractC2396Xa2.p(queryParameter4))) {
                queryParameter4 = null;
            }
            if (queryParameter4 != null) {
                c7314sP0.put("picked_file_ids", queryParameter4);
            }
        }
        C7314sP0 b = c7314sP0.b();
        RV rv = AbstractC7349sY.a;
        KX2.d(AbstractC5815mP0.a(AbstractC5315kP0.a), null, 0, new C2423Xh1(this, str3, queryParameter2, str, b, null), 3);
    }

    public final void c(String str) {
        Toast.makeText(getApplicationContext(), str, 0).show();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a(getIntent());
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a(intent);
    }
}
