package com.getmaya.android.relay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import com.getmaya.android.R;
import defpackage.AbstractC5315kP0;
import defpackage.AbstractC5565lP0;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC6588pV;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC8320wQ2;
import defpackage.C1631Pr1;
import defpackage.C2192Vb2;
import defpackage.C4971j2;
import defpackage.C6425oq2;
import defpackage.H30;
import defpackage.KX2;
import defpackage.PT1;
import defpackage.RV;
import defpackage.SK;
import defpackage.TK;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/relay/SendToPcActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SendToPcActivity extends Activity {
    public static final /* synthetic */ int N = 0;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String action;
        Uri uri;
        Object parcelableExtra;
        super.onCreate(bundle);
        Intent intent = getIntent();
        List list = H30.N;
        if (intent != null && (action = intent.getAction()) != null) {
            int hashCode = action.hashCode();
            if (hashCode != -1173264947) {
                if (hashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) {
                    ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class) : intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    if (parcelableArrayListExtra != null) {
                        list = parcelableArrayListExtra;
                    }
                    list = SK.l0(list, 10);
                }
            } else if (action.equals("android.intent.action.SEND")) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class);
                    uri = (Uri) parcelableExtra;
                } else {
                    uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
                }
                list = TK.n(uri);
            }
        }
        List list2 = list;
        if (!C4971j2.f.t(this).i()) {
            Toast.makeText(this, AbstractC8320wQ2.h(this, R.string.system_pcwork_share_not_linked, new Object[0]), 1).show();
            finish();
        } else {
            if (list2.isEmpty()) {
                Toast.makeText(this, AbstractC8320wQ2.h(this, R.string.system_pcwork_share_nothing, new Object[0]), 0).show();
                finish();
                return;
            }
            C1631Pr1 p = C1631Pr1.s.p(this);
            Context applicationContext = getApplicationContext();
            Toast.makeText(this, AbstractC8320wQ2.h(this, R.string.system_pcwork_share_copying, new Object[0]), 0).show();
            C2192Vb2 a = AbstractC5565lP0.a();
            RV rv = AbstractC7349sY.a;
            KX2.d(AbstractC5815mP0.a(AbstractC6588pV.c(a, AbstractC5315kP0.a)), null, 0, new PT1(list2, p, applicationContext, this, null), 3);
        }
    }
}
