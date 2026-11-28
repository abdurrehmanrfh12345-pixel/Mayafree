package com.getmaya.android;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.Window;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AbstractActivityC3798eM;
import defpackage.AbstractC1564Pa2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC4049fM;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC7356sZ2;
import defpackage.AbstractC7381sg;
import defpackage.AbstractC7746u80;
import defpackage.AbstractC8066vP2;
import defpackage.C0030Ah;
import defpackage.C0204By1;
import defpackage.C0538Fe;
import defpackage.C0723Gy0;
import defpackage.C1310Mp0;
import defpackage.C2258Vs0;
import defpackage.C2360Wr2;
import defpackage.C3160bo0;
import defpackage.C3310cP0;
import defpackage.C3561dP0;
import defpackage.C3811eP0;
import defpackage.C4062fP0;
import defpackage.C4313gP0;
import defpackage.C4536hI0;
import defpackage.C4815iP0;
import defpackage.C5104jZ0;
import defpackage.C5773mE2;
import defpackage.C5802mM;
import defpackage.C5925mq2;
import defpackage.C6023nE2;
import defpackage.C6139nh2;
import defpackage.C6425oq2;
import defpackage.C6509pB0;
import defpackage.C7996v80;
import defpackage.C8139vi;
import defpackage.C8246w80;
import defpackage.C8389wi;
import defpackage.EnumC5425kq2;
import defpackage.EnumC7246s80;
import defpackage.EnumC7496t80;
import defpackage.F82;
import defpackage.H2;
import defpackage.H30;
import defpackage.IW1;
import defpackage.K8;
import defpackage.KX2;
import defpackage.M2;
import defpackage.M92;
import defpackage.N2;
import defpackage.RK1;
import defpackage.RQ2;
import defpackage.SK;
import defpackage.SK1;
import defpackage.TK;
import defpackage.TT2;
import defpackage.TX2;
import defpackage.UG;
import defpackage.VT2;
import defpackage.W5;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/MainActivity;", "LeM;", "<init>", "()V", "Mp0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC3798eM {
    public static final C1310Mp0 k0 = new C1310Mp0(3);
    public static volatile boolean l0;
    public static final M92 m0;
    public static final M92 n0;
    public static volatile String o0;
    public C4536hI0 h0;
    public EnumC5425kq2 i0 = EnumC5425kq2.Q;
    public final M2 j0 = k(new H2(5), new N2(this, 15));

    static {
        M92 b = AbstractC8066vP2.b(null);
        m0 = b;
        n0 = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Context rk1;
        Object obj = C6425oq2.a;
        EnumC5425kq2 c = C6425oq2.c(context);
        this.i0 = c;
        try {
            Locale forLanguageTag = Locale.forLanguageTag(c.N);
            Configuration configuration = new Configuration();
            configuration.setLocale(forLanguageTag);
            configuration.setLayoutDirection(forLanguageTag);
            rk1 = context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) == null) {
            context = rk1;
        }
        super.attachBaseContext(context);
    }

    public final void l(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("play_accept_invite")) == null) {
            return;
        }
        intent.removeExtra("play_accept_invite");
        if (AbstractC2396Xa2.p(stringExtra)) {
            return;
        }
        C0030Ah.N.i("play_accept", new C6509pB0(1, getApplicationContext(), stringExtra));
    }

    public final void m(Intent intent) {
        List I;
        Object rk1;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TX2.b(action, "android.intent.action.SEND") || TX2.b(action, "android.intent.action.SEND_MULTIPLE")) {
            if (TX2.b(action, "android.intent.action.SEND")) {
                I = TK.n(intent.getParcelableExtra("android.intent.extra.STREAM"));
            } else {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                I = parcelableArrayListExtra != null ? SK.I(parcelableArrayListExtra) : null;
                if (I == null) {
                    I = H30.N;
                }
            }
            List list = I;
            String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
            String obj = stringExtra != null ? AbstractC1564Pa2.s0(stringExtra).toString() : null;
            if (obj == null) {
                obj = "";
            }
            String str = obj;
            intent.setAction("android.intent.action.MAIN");
            intent.removeExtra("android.intent.extra.STREAM");
            if (list.isEmpty()) {
                return;
            }
            try {
                Uri referrer = getReferrer();
                rk1 = referrer != null ? referrer.getHost() : null;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            String str2 = (String) rk1;
            M92 m92 = m0;
            m92.getClass();
            m92.j(null, "chat");
            KX2.d(AbstractC7356sZ2.b(this), null, 0, new C3310cP0(this, list, str, str2, null), 3);
        }
    }

    public final void n() {
        if (RQ2.b(this, "android.permission.RECORD_AUDIO") == 0) {
            KX2.d(AbstractC7356sZ2.b(this), null, 0, new C4815iP0(this, null), 3);
            return;
        }
        ArrayList o = TK.o("android.permission.RECORD_AUDIO");
        if (Build.VERSION.SDK_INT >= 33) {
            o.add("android.permission.POST_NOTIFICATIONS");
        }
        this.j0.b(o.toArray(new String[0]));
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        TT2.e(getWindow(), false);
        Window window = getWindow();
        C2258Vs0 c2258Vs0 = new C2258Vs0(getWindow().getDecorView());
        VT2 c6023nE2 = Build.VERSION.SDK_INT >= 30 ? new C6023nE2(window, c2258Vs0) : new C5773mE2(window, c2258Vs0);
        c6023nE2.a();
        c6023nE2.e();
        IW1 d = IW1.g.d(getApplicationContext());
        this.h0 = C4536hI0.w.r(getApplicationContext());
        int[] iArr = C0723Gy0.a;
        List<byte[]> e = C0723Gy0.e(this);
        if (!e.isEmpty()) {
            String str = (String) C0723Gy0.b.getValue();
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (Character.digit(str.charAt(i2 + 1), 16) + (Character.digit(str.charAt(i2), 16) << 4));
            }
            String f = C0723Gy0.f(C0723Gy0.c(bArr));
            if (!e.isEmpty()) {
                for (byte[] bArr2 : e) {
                    int[] iArr2 = C0723Gy0.a;
                    if (C0723Gy0.f(C0723Gy0.c(C0723Gy0.c(bArr2))).equalsIgnoreCase(f)) {
                        break;
                    }
                }
            }
            C0723Gy0.c = true;
        }
        KX2.d(AbstractC7356sZ2.b(this), AbstractC7349sY.b, 0, new C3561dP0(this, null), 2);
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("open_route")) != null) {
            M92 m92 = m0;
            m92.getClass();
            m92.j(null, stringExtra);
            intent.removeExtra("open_route");
        }
        m(getIntent());
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getBooleanExtra("open_assistant_picker", false)) {
            intent2.removeExtra("open_assistant_picker");
            C8139vi.a.d(this, "notification");
        }
        l(getIntent());
        KX2.d(AbstractC7356sZ2.b(this), null, 0, new C3811eP0(this, null), 3);
        Object obj = C6425oq2.a;
        KX2.d(AbstractC7356sZ2.b(this), null, 0, new C5925mq2(this, null, this.i0), 3);
        AbstractC4049fM.a(this, new C5802mM(new K8(21, d, this), true, -124920430));
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("open_route");
        if (stringExtra != null) {
            M92 m92 = m0;
            m92.getClass();
            m92.j(null, stringExtra);
            intent.removeExtra("open_route");
        }
        m(intent);
        if (intent.getBooleanExtra("open_assistant_picker", false)) {
            intent.removeExtra("open_assistant_picker");
            C8139vi.a.d(this, "notification");
        }
        l(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        l0 = false;
        C6139nh2 c6139nh2 = C6139nh2.a;
        C6139nh2.n(getApplicationContext());
    }

    @Override // android.app.Activity
    public final void onResume() {
        boolean z;
        C8389wi c8389wi;
        int i;
        C8389wi c8389wi2;
        boolean z2;
        F82 f82;
        F82 f822;
        super.onResume();
        l0 = true;
        C6139nh2 c6139nh2 = C6139nh2.a;
        C6139nh2.n(getApplicationContext());
        C0538Fe c0538Fe = UG.X;
        long currentTimeMillis = System.currentTimeMillis();
        if (c0538Fe != null && c0538Fe.c == null && currentTimeMillis - c0538Fe.b >= 1500) {
            c0538Fe = new C0538Fe(c0538Fe.a, c0538Fe.b, Long.valueOf(currentTimeMillis), c0538Fe.d);
        }
        UG.X = c0538Fe;
        C2360Wr2.m.q(getApplicationContext()).i();
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
        if (mayaForegroundService != null) {
            C7996v80 F = C7996v80.b.F(mayaForegroundService.getApplicationContext());
            boolean z3 = F.a.getBoolean("open_greet_on", false);
            long currentTimeMillis2 = System.currentTimeMillis();
            long j = F.a.getLong("open_greet_at", 0L);
            if (z3 && ((j <= 0 || currentTimeMillis2 < j || currentTimeMillis2 - j >= 14400000) && !mayaForegroundService.t0 && (((f82 = mayaForegroundService.x4) == null || !f82.c()) && ((f822 = mayaForegroundService.A4) == null || !f822.c())))) {
                String str = AbstractC7381sg.a;
                if (AbstractC7381sg.d == null) {
                    mayaForegroundService.A4 = KX2.d(mayaForegroundService.N, null, 0, new C5104jZ0(mayaForegroundService, F, null), 3);
                }
            }
        }
        C0204By1.Y.n(getApplicationContext()).t("app open");
        if (this.h0 != null) {
            KX2.d(AbstractC7356sZ2.b(this), null, 0, new C4062fP0(this, null), 3);
        }
        C8139vi c8139vi = C8139vi.a;
        Context applicationContext = getApplicationContext();
        synchronized (c8139vi) {
            int i2 = Build.VERSION.SDK_INT;
            C8389wi e = C8139vi.e(applicationContext);
            if (i2 >= 34 && e.a != 0) {
                long currentTimeMillis3 = System.currentTimeMillis();
                boolean b = C8139vi.b(applicationContext);
                if (!b || e.a <= 0) {
                    c8389wi = e;
                    i = 34;
                    c8389wi2 = null;
                } else {
                    i = 34;
                    c8389wi = e;
                    c8389wi2 = C8389wi.a(e, 0, 0L, 0L, 0, 0, 0L, 0L, currentTimeMillis3, 0L, 380);
                }
                if (c8389wi2 == null) {
                    M92 m92 = C8139vi.d;
                    if (i2 >= i && !b) {
                        C8389wi c8389wi3 = c8389wi;
                        if (c8389wi3.a > 0) {
                            long j2 = c8389wi3.b;
                            if (j2 > 0 && currentTimeMillis3 - j2 < 604800000 && c8389wi3.i == 0) {
                                z2 = true;
                                Boolean valueOf = Boolean.valueOf(z2);
                                m92.getClass();
                                m92.j(null, valueOf);
                                z = false;
                            }
                        }
                    }
                    z2 = false;
                    Boolean valueOf2 = Boolean.valueOf(z2);
                    m92.getClass();
                    m92.j(null, valueOf2);
                    z = false;
                } else {
                    C8389wi c8389wi4 = c8389wi;
                    C8139vi.f(applicationContext, c8389wi2);
                    M92 m922 = C8139vi.d;
                    Boolean bool = Boolean.FALSE;
                    m922.getClass();
                    m922.j(null, bool);
                    try {
                        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService(NotificationManager.class);
                        if (notificationManager != null) {
                            notificationManager.cancel(28);
                        }
                    } catch (Throwable unused) {
                    }
                    long j3 = c8389wi4.f;
                    boolean z4 = j3 > 0 && j3 > c8389wi4.h;
                    File file = W5.a;
                    W5.c("ASSISTANT default=true after nudge blocked=" + c8389wi4.a + " notices=" + c8389wi4.d + " tapped=" + (z4 ? "yes" : "no"));
                    z = true;
                }
            }
            M92 m923 = C8139vi.d;
            Boolean bool2 = Boolean.FALSE;
            m923.getClass();
            m923.j(null, bool2);
            z = false;
        }
        if (RQ2.b(this, "android.permission.RECORD_AUDIO") == 0) {
            if (z) {
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C3160bo0.s(4, this, null, true);
            } else {
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                C3160bo0.k(this, true);
            }
        }
        KX2.d(AbstractC7356sZ2.b(this), AbstractC7349sY.b, 0, new C4313gP0(getApplicationContext(), null), 2);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        M92 m92 = C8246w80.c;
        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
        if (powerManager != null && !powerManager.isInteractive()) {
            C8246w80.a.d();
            return;
        }
        C8246w80 c8246w80 = C8246w80.a;
        EnumC7496t80 b = C7996v80.b.F(this).b();
        synchronized (c8246w80) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            for (EnumC7246s80 enumC7246s80 : TK.m(EnumC7246s80.SETTINGS, EnumC7246s80.CHATS, EnumC7246s80.MEMORIES)) {
                Long l = (Long) C8246w80.b.get(enumC7246s80.N);
                if (l != null) {
                    long longValue = l.longValue();
                    C8246w80.e(AbstractC7746u80.b(longValue, elapsedRealtime, b), enumC7246s80.N);
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            Window window = getWindow();
            C2258Vs0 c2258Vs0 = new C2258Vs0(getWindow().getDecorView());
            VT2 c6023nE2 = Build.VERSION.SDK_INT >= 30 ? new C6023nE2(window, c2258Vs0) : new C5773mE2(window, c2258Vs0);
            c6023nE2.a();
            c6023nE2.e();
        }
    }
}
