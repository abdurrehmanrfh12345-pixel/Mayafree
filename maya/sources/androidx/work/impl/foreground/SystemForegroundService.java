package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.C0853Ie2;
import defpackage.C1345My;
import defpackage.C3022bF2;
import defpackage.C7363sb1;
import defpackage.CI0;
import defpackage.InterfaceC0749He2;
import defpackage.RunnableC2622Zf0;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public class SystemForegroundService extends CI0 implements InterfaceC0749He2 {
    public static final /* synthetic */ int S = 0;
    public Handler O;
    public boolean P;
    public C0853Ie2 Q;
    public NotificationManager R;

    static {
        C7363sb1.t("SystemFgService");
    }

    public final void c() {
        this.O = new Handler(Looper.getMainLooper());
        this.R = (NotificationManager) getApplicationContext().getSystemService("notification");
        C0853Ie2 c0853Ie2 = new C0853Ie2(getApplicationContext());
        this.Q = c0853Ie2;
        if (c0853Ie2.V != null) {
            C7363sb1.m().getClass();
        } else {
            c0853Ie2.V = this;
        }
    }

    @Override // defpackage.CI0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        c();
    }

    @Override // defpackage.CI0, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.Q.f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.P) {
            C7363sb1.m().getClass();
            this.Q.f();
            c();
            this.P = false;
        }
        if (intent == null) {
            return 3;
        }
        C0853Ie2 c0853Ie2 = this.Q;
        c0853Ie2.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            C7363sb1 m = C7363sb1.m();
            Objects.toString(intent);
            m.getClass();
            c0853Ie2.O.a(new RunnableC2622Zf0((Object) c0853Ie2, (Object) intent.getStringExtra("KEY_WORKSPEC_ID"), false, 13));
            c0853Ie2.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            c0853Ie2.e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            C7363sb1.m().getClass();
            InterfaceC0749He2 interfaceC0749He2 = c0853Ie2.V;
            if (interfaceC0749He2 == null) {
                return 3;
            }
            SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0749He2;
            systemForegroundService.P = true;
            C7363sb1.m().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        C7363sb1 m2 = C7363sb1.m();
        Objects.toString(intent);
        m2.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        UUID fromString = UUID.fromString(stringExtra);
        C3022bF2 c3022bF2 = c0853Ie2.N;
        c3022bF2.getClass();
        c3022bF2.l.a(new C1345My(c3022bF2, fromString));
        return 3;
    }
}
