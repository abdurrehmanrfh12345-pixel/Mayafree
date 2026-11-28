package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* renamed from: tW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7591tW implements InterfaceC6396oj1, InterfaceC6777qF2 {
    public final Context N;
    public final int O;
    public final SE2 P;
    public final C0541Fe2 Q;
    public final C9126ze2 R;
    public final Object S;
    public int T;
    public final ExecutorC3331cU1 U;
    public final ExecutorC1143Kz0 V;
    public PowerManager.WakeLock W;
    public boolean X;
    public final C92 Y;
    public final W50 Z;
    public volatile C2494Xz0 a0;

    static {
        C7363sb1.t("DelayMetCommandHandler");
    }

    public C7591tW(Context context, int i, C0541Fe2 c0541Fe2, C92 c92) {
        this.N = context;
        this.O = i;
        this.Q = c0541Fe2;
        this.P = c92.a;
        this.Y = c92;
        C2032Tn2 c2032Tn2 = c0541Fe2.R.r;
        C3773eF2 c3773eF2 = c0541Fe2.O;
        this.U = c3773eF2.a;
        this.V = c3773eF2.d;
        this.Z = c3773eF2.b;
        this.R = new C9126ze2(c2032Tn2);
        this.X = false;
        this.T = 0;
        this.S = new Object();
    }

    public static void a(C7591tW c7591tW) {
        SE2 se2 = c7591tW.P;
        String str = se2.a;
        if (c7591tW.T >= 2) {
            C7363sb1.m().getClass();
            return;
        }
        c7591tW.T = 2;
        C7363sb1.m().getClass();
        Context context = c7591tW.N;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        DL.c(intent, se2);
        C0541Fe2 c0541Fe2 = c7591tW.Q;
        int i = c7591tW.O;
        RunnableC5127jf runnableC5127jf = new RunnableC5127jf(c0541Fe2, intent, i, 2);
        ExecutorC1143Kz0 executorC1143Kz0 = c7591tW.V;
        executorC1143Kz0.execute(runnableC5127jf);
        if (!c0541Fe2.Q.e(se2.a)) {
            C7363sb1.m().getClass();
            return;
        }
        C7363sb1.m().getClass();
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        DL.c(intent2, se2);
        executorC1143Kz0.execute(new RunnableC5127jf(c0541Fe2, intent2, i, 2));
    }

    public static void c(C7591tW c7591tW) {
        if (c7591tW.T != 0) {
            C7363sb1 m = C7363sb1.m();
            Objects.toString(c7591tW.P);
            m.getClass();
            return;
        }
        c7591tW.T = 1;
        C7363sb1 m2 = C7363sb1.m();
        Objects.toString(c7591tW.P);
        m2.getClass();
        if (!c7591tW.Q.Q.h(c7591tW.Y, null)) {
            c7591tW.d();
            return;
        }
        C7276sF2 c7276sF2 = c7591tW.Q.P;
        SE2 se2 = c7591tW.P;
        synchronized (c7276sF2.d) {
            C7363sb1 m3 = C7363sb1.m();
            Objects.toString(se2);
            m3.getClass();
            c7276sF2.a(se2);
            RunnableC7026rF2 runnableC7026rF2 = new RunnableC7026rF2(c7276sF2, se2);
            c7276sF2.b.put(se2, runnableC7026rF2);
            c7276sF2.c.put(se2, c7591tW);
            ((Handler) c7276sF2.a.O).postDelayed(runnableC7026rF2, 600000L);
        }
    }

    @Override // defpackage.InterfaceC6396oj1
    public final void b(C5777mF2 c5777mF2, NQ nq) {
        boolean z = nq instanceof LQ;
        ExecutorC3331cU1 executorC3331cU1 = this.U;
        if (z) {
            executorC3331cU1.execute(new RunnableC7341sW(this, 1));
        } else {
            executorC3331cU1.execute(new RunnableC7341sW(this, 0));
        }
    }

    public final void d() {
        synchronized (this.S) {
            try {
                if (this.a0 != null) {
                    this.a0.g(null);
                }
                this.Q.P.a(this.P);
                PowerManager.WakeLock wakeLock = this.W;
                if (wakeLock != null && wakeLock.isHeld()) {
                    C7363sb1 m = C7363sb1.m();
                    Objects.toString(this.W);
                    Objects.toString(this.P);
                    m.getClass();
                    this.W.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        String str = this.P.a;
        Context context = this.N;
        StringBuilder i = AbstractC1815Rl1.i(str, " (");
        i.append(this.O);
        i.append(")");
        this.W = AbstractC6211nz2.a(context, i.toString());
        C7363sb1 m = C7363sb1.m();
        Objects.toString(this.W);
        m.getClass();
        this.W.acquire();
        C5777mF2 o = this.Q.R.k.u().o(str);
        if (o == null) {
            this.U.execute(new RunnableC7341sW(this, 0));
            return;
        }
        boolean b = o.b();
        this.X = b;
        if (b) {
            this.a0 = KE2.a(this.R, o, this.Z, this);
        } else {
            C7363sb1.m().getClass();
            this.U.execute(new RunnableC7341sW(this, 1));
        }
    }

    public final void f(boolean z) {
        C7363sb1 m = C7363sb1.m();
        SE2 se2 = this.P;
        Objects.toString(se2);
        m.getClass();
        d();
        int i = this.O;
        C0541Fe2 c0541Fe2 = this.Q;
        ExecutorC1143Kz0 executorC1143Kz0 = this.V;
        Context context = this.N;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            DL.c(intent, se2);
            executorC1143Kz0.execute(new RunnableC5127jf(c0541Fe2, intent, i, 2));
        }
        if (this.X) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            executorC1143Kz0.execute(new RunnableC5127jf(c0541Fe2, intent2, i, 2));
        }
    }
}
