package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: Kd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1055Kd0 implements InterfaceC4727i30 {
    public final Context N;
    public final C6484p5 O;
    public final C3841eW2 P;
    public final Object Q;
    public Handler R;
    public Executor S;
    public ThreadPoolExecutor T;
    public AbstractC9062zO2 U;

    public C1055Kd0(Context context, C6484p5 c6484p5) {
        C3841eW2 c3841eW2 = C1159Ld0.d;
        this.Q = new Object();
        AbstractC9082zT2.g(context, "Context cannot be null");
        this.N = context.getApplicationContext();
        this.O = c6484p5;
        this.P = c3841eW2;
    }

    @Override // defpackage.InterfaceC4727i30
    public final void a(AbstractC9062zO2 abstractC9062zO2) {
        synchronized (this.Q) {
            this.U = abstractC9062zO2;
        }
        c();
    }

    public final void b() {
        synchronized (this.Q) {
            try {
                this.U = null;
                Handler handler = this.R;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.R = null;
                ThreadPoolExecutor threadPoolExecutor = this.T;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.S = null;
                this.T = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.Q) {
            try {
                if (this.U == null) {
                    return;
                }
                if (this.S == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC4563hP("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.T = threadPoolExecutor;
                    this.S = threadPoolExecutor;
                }
                this.S.execute(new Q9(this, 23));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C3871ee0 d() {
        try {
            C3841eW2 c3841eW2 = this.P;
            Context context = this.N;
            C6484p5 c6484p5 = this.O;
            c3841eW2.getClass();
            C8155vm d = NJ2.d(context, c6484p5);
            int i = d.a;
            if (i != 0) {
                throw new RuntimeException(AbstractC5894mj.i("fetchFonts failed (", i, ")"));
            }
            C3871ee0[] c3871ee0Arr = (C3871ee0[]) d.b;
            if (c3871ee0Arr == null || c3871ee0Arr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c3871ee0Arr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
