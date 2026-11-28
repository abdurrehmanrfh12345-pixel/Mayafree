package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import java.io.File;
import java.util.Collections;
import java.util.concurrent.TimeoutException;

/* renamed from: kW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC5342kW implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ long O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ RunnableC5342kW(C6041nJ0 c6041nJ0, C2165Uv c2165Uv) {
        this.N = 0;
        this.P = c6041nJ0;
        this.Q = c2165Uv;
        this.O = 5000L;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object rk1;
        boolean z = true;
        switch (this.N) {
            case 0:
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) this.P;
                if (interfaceFutureC8790yJ0.isDone()) {
                    return;
                }
                ((C2165Uv) this.Q).c(new TimeoutException("Cannot complete surfaceList within " + this.O));
                interfaceFutureC8790yJ0.cancel(true);
                return;
            case 1:
                Context context = (Context) this.P;
                SharedPreferences sharedPreferences = (SharedPreferences) this.Q;
                long j = this.O;
                try {
                    C7567tQ r = C7567tQ.f.r(context);
                    EnumC4457gz0 enumC4457gz0 = EnumC4457gz0.P;
                    synchronized (r.d) {
                        if (H03.a(r.m()).b) {
                            r.d(enumC4457gz0, "", false, false, "review_cleared");
                        } else {
                            z = false;
                        }
                    }
                    rk1 = Boolean.valueOf(z);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (SK1.a(rk1) == null) {
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    try {
                        sharedPreferences.edit().putLong("review_cleared_applied", j).commit();
                    } catch (Throwable unused) {
                    }
                    if (booleanValue) {
                        W5.c("[intimacy] REVIEW_CLEARED hold lifted by the owner");
                        try {
                            C4911in1.g.f(context).a(new C3658dn1(System.currentTimeMillis(), "intimacy", "REVIEW_CLEARED", Boolean.TRUE, Collections.singletonMap("stamp", String.valueOf(j)), 16));
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                Context context2 = (Context) this.P;
                long j2 = this.O;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.Q;
                int i = TaskAlarmReceiver.a;
                try {
                    try {
                        C8811yO1 c = AbstractC6293oJ2.c(j2, context2);
                        if (c == null) {
                            File file = W5.a;
                            W5.c("TASK alarm id=" + j2 + ": gone or cancelled, nothing run");
                        } else {
                            C3160bo0 c3160bo0 = MayaForegroundService.p5;
                            long j3 = c.a;
                            MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                            if (mayaForegroundService == null) {
                                AbstractC7542tJ2.c(context2, c);
                            } else {
                                KX2.d(mayaForegroundService.N, null, 0, new WV0(j3, null, mayaForegroundService), 3);
                            }
                        }
                    } catch (Throwable th2) {
                        pendingResult.finish();
                        throw th2;
                    }
                } catch (Exception e) {
                    File file2 = W5.a;
                    W5.c("TASK alarm id=" + j2 + " failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                }
                pendingResult.finish();
                return;
        }
    }

    public /* synthetic */ RunnableC5342kW(Context context, long j, BroadcastReceiver.PendingResult pendingResult) {
        this.N = 2;
        this.P = context;
        this.O = j;
        this.Q = pendingResult;
    }

    public /* synthetic */ RunnableC5342kW(Context context, SharedPreferences sharedPreferences, long j) {
        this.N = 1;
        this.P = context;
        this.Q = sharedPreferences;
        this.O = j;
    }
}
