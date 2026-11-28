package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayDeque;
import java.util.Objects;

/* renamed from: De2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0333De2 implements Runnable {
    public final /* synthetic */ int N;
    public final C0541Fe2 O;

    public /* synthetic */ RunnableC0333De2(C0541Fe2 c0541Fe2, int i) {
        this.N = i;
        this.O = c0541Fe2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorC1143Kz0 executorC1143Kz0;
        RunnableC0333De2 runnableC0333De2;
        boolean z;
        boolean z2;
        int i = 1;
        switch (this.N) {
            case 0:
                synchronized (this.O.T) {
                    C0541Fe2 c0541Fe2 = this.O;
                    c0541Fe2.U = (Intent) c0541Fe2.T.get(0);
                }
                Intent intent = this.O.U;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.O.U.getIntExtra("KEY_START_ID", 0);
                    C7363sb1 m = C7363sb1.m();
                    int i2 = C0541Fe2.X;
                    Objects.toString(this.O.U);
                    m.getClass();
                    PowerManager.WakeLock a = AbstractC6211nz2.a(this.O.N, action + " (" + intExtra + ")");
                    try {
                        try {
                            C7363sb1 m2 = C7363sb1.m();
                            a.toString();
                            m2.getClass();
                            a.acquire();
                            C0541Fe2 c0541Fe22 = this.O;
                            c0541Fe22.S.a(c0541Fe22.U, intExtra, c0541Fe22);
                            C7363sb1 m3 = C7363sb1.m();
                            a.toString();
                            m3.getClass();
                            a.release();
                            C0541Fe2 c0541Fe23 = this.O;
                            executorC1143Kz0 = c0541Fe23.O.d;
                            runnableC0333De2 = new RunnableC0333De2(c0541Fe23, i);
                        } catch (Throwable unused) {
                            C7363sb1 m4 = C7363sb1.m();
                            int i3 = C0541Fe2.X;
                            m4.getClass();
                            C7363sb1 m5 = C7363sb1.m();
                            a.toString();
                            m5.getClass();
                            a.release();
                            C0541Fe2 c0541Fe24 = this.O;
                            executorC1143Kz0 = c0541Fe24.O.d;
                            runnableC0333De2 = new RunnableC0333De2(c0541Fe24, i);
                        }
                        executorC1143Kz0.execute(runnableC0333De2);
                        return;
                    } catch (Throwable th) {
                        C7363sb1 m6 = C7363sb1.m();
                        int i4 = C0541Fe2.X;
                        a.toString();
                        m6.getClass();
                        a.release();
                        C0541Fe2 c0541Fe25 = this.O;
                        c0541Fe25.O.d.execute(new RunnableC0333De2(c0541Fe25, i));
                        throw th;
                    }
                }
                return;
            default:
                C0541Fe2 c0541Fe26 = this.O;
                c0541Fe26.getClass();
                C7363sb1.m().getClass();
                C0541Fe2.b();
                synchronized (c0541Fe26.T) {
                    try {
                        if (c0541Fe26.U != null) {
                            C7363sb1 m7 = C7363sb1.m();
                            Objects.toString(c0541Fe26.U);
                            m7.getClass();
                            if (!((Intent) c0541Fe26.T.remove(0)).equals(c0541Fe26.U)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            c0541Fe26.U = null;
                        }
                        ExecutorC3331cU1 executorC3331cU1 = c0541Fe26.O.a;
                        DL dl = c0541Fe26.S;
                        synchronized (dl.P) {
                            z = !dl.O.isEmpty();
                        }
                        if (!z && c0541Fe26.T.isEmpty()) {
                            synchronized (executorC3331cU1.R) {
                                z2 = !((ArrayDeque) executorC3331cU1.P).isEmpty();
                            }
                            if (!z2) {
                                C7363sb1.m().getClass();
                                InterfaceC0437Ee2 interfaceC0437Ee2 = c0541Fe26.V;
                                if (interfaceC0437Ee2 != null) {
                                    ((SystemAlarmService) interfaceC0437Ee2).c();
                                }
                            }
                        }
                        if (!c0541Fe26.T.isEmpty()) {
                            c0541Fe26.c();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
