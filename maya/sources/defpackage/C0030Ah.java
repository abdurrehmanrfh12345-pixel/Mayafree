package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: Ah, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0030Ah implements InterfaceC6632pg {
    public static volatile Context P;
    public static final M92 S;
    public static final ME1 T;
    public static volatile boolean U;
    public static final ArrayList V;
    public static final C8885yh W;
    public static final C9135zh X;
    public static final C0030Ah N = new Object();
    public static final Set O = AbstractC7835uU1.h("com.getmaya.android.MainActivity", "com.getmaya.android.ui.browser.BrowserActivity");
    public static final C2625Zg Q = new Object();
    public static final Handler R = new Handler(Looper.getMainLooper());

    /* JADX WARN: Type inference failed for: r0v0, types: [Ah, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, yh] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, Zg] */
    static {
        M92 b = AbstractC8066vP2.b(0);
        S = b;
        T = new ME1(b);
        V = new ArrayList();
        W = new Object();
        X = new C9135zh(0);
    }

    public static void g() {
        Context context = P;
        if (context != null) {
            C4625he1 c4625he1 = C6444ov1.a;
            U = C6444ov1.e(context) != null;
        }
        M92 m92 = S;
        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
    }

    public final void a(Application application) {
        Object rk1;
        if (P != null) {
            return;
        }
        P = application.getApplicationContext();
        try {
            C4625he1 c4625he1 = C6444ov1.a;
            rk1 = Boolean.valueOf(C6444ov1.e(application) != null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        U = ((Boolean) rk1).booleanValue();
        application.registerActivityLifecycleCallbacks(W);
        try {
            RQ2.d(application, X, new IntentFilter("android.intent.action.SCREEN_OFF"));
        } catch (Throwable unused) {
        }
        C7131rg c7131rg = C7131rg.a;
        C7131rg.b = this;
    }

    @Override // defpackage.InterfaceC6632pg
    public final EnumC6882qg b() {
        Context context = P;
        return context != null ? C2313Wg.b.s(context).b() : EnumC6882qg.P;
    }

    @Override // defpackage.InterfaceC6632pg
    public final boolean c() {
        Object rk1;
        boolean z;
        Context context = P;
        if (context == null) {
            return false;
        }
        try {
            rk1 = (EnumC4787iI0) C4536hI0.w.r(context).g.getValue();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        EnumC4787iI0 enumC4787iI0 = (EnumC4787iI0) rk1;
        if (enumC4787iI0 == null) {
            return false;
        }
        Set set = AbstractC2209Vg.a;
        boolean z2 = C2313Wg.b.s(context).a.getBoolean("on", false);
        boolean z3 = U;
        switch (enumC4787iI0.ordinal()) {
            case 0:
            case 2:
            case 4:
            case 5:
            case 6:
                z = true;
                break;
            case 1:
            case 3:
                z = false;
                break;
            default:
                throw new RuntimeException();
        }
        return z2 && z3 && z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r1 <= 60000) goto L14;
     */
    @Override // defpackage.InterfaceC6632pg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean d() {
        boolean z;
        if (c()) {
            C2625Zg c2625Zg = Q;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (c2625Zg.a != Long.MAX_VALUE) {
                long j = c2625Zg.b;
                if (j > 0) {
                    long j2 = elapsedRealtime - j;
                    if (0 <= j2) {
                    }
                }
            }
            z = true;
        }
        z = false;
        return z;
    }

    @Override // defpackage.InterfaceC6632pg
    public final synchronized boolean e() {
        boolean z;
        z = false;
        if (c()) {
            C2625Zg c2625Zg = Q;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c2625Zg.getClass();
            Set set = AbstractC7746u80.a;
            if (!(c2625Zg.a > elapsedRealtime)) {
                z = true;
            }
        }
        return z;
    }

    public final void f(String str) {
        synchronized (this) {
            C2625Zg c2625Zg = Q;
            c2625Zg.a = 0L;
            c2625Zg.b = 0L;
        }
        File file = W5.a;
        W5.c("APPLOCK lock why=".concat(str));
        M92 m92 = S;
        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
    }

    public final void h(String str) {
        ArrayList arrayList;
        synchronized (this) {
            C2625Zg c2625Zg = Q;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c2625Zg.a = Long.MAX_VALUE;
            c2625Zg.b = elapsedRealtime;
            ArrayList arrayList2 = V;
            arrayList = new ArrayList(arrayList2);
            arrayList2.clear();
        }
        Context context = P;
        if (context != null) {
            new Thread(new RunnableC2971b3(context, 1), "applock-strikes").start();
        }
        File file = W5.a;
        W5.c("APPLOCK open via=" + str + " deferred=" + arrayList.size());
        M92 m92 = S;
        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            R.post(new RunnableC3604da((InterfaceC0439Ef0) it.next(), 3));
        }
    }

    public final void i(String str, InterfaceC0439Ef0 interfaceC0439Ef0) {
        boolean e;
        synchronized (this) {
            e = N.e();
            if (e) {
                V.add(interfaceC0439Ef0);
            }
        }
        if (!e) {
            interfaceC0439Ef0.a();
        } else {
            File file = W5.a;
            W5.c("APPLOCK deferred ".concat(str));
        }
    }
}
