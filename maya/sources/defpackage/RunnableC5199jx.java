package defpackage;

import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* renamed from: jx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC5199jx implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ long O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ RunnableC5199jx(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.N = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
        this.O = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.N) {
            case 0:
                AbstractC5123je.a((CameraCaptureSession.CaptureCallback) ((C5946mw) this.P).b, (CameraCaptureSession) this.Q, (CaptureRequest) this.R, (Surface) this.S, this.O);
                return;
            default:
                C0722Gy c0722Gy = (C0722Gy) this.P;
                Context context = (Context) this.Q;
                Executor executor = (Executor) this.R;
                C2165Uv c2165Uv = (C2165Uv) this.S;
                long j = this.O;
                c0722Gy.getClass();
                try {
                    Application b = p13.b(context);
                    c0722Gy.i = b;
                    if (b == null) {
                        c0722Gy.i = p13.a(context);
                    }
                    if (c0722Gy.c.g() == null) {
                        throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                    }
                    C2225Vk c2225Vk = new C2225Vk(c0722Gy.d, c0722Gy.e);
                    C6204ny e = c0722Gy.c.e();
                    c0722Gy.f = new C6402ol(c0722Gy.i, c2225Vk, e);
                    if (c0722Gy.c.m() == null) {
                        throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                    }
                    Context context2 = c0722Gy.i;
                    C6402ol c6402ol = c0722Gy.f;
                    c0722Gy.g = C2065Tw.a(context2, (C4452gy) c6402ol.Q, new LinkedHashSet((ArrayList) c6402ol.R));
                    if (c0722Gy.c.o() == null) {
                        throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                    }
                    c0722Gy.h = new C2585Yw(c0722Gy.i);
                    if (executor instanceof ExecutorC0718Gx) {
                        ((ExecutorC0718Gx) executor).a(c0722Gy.f);
                    }
                    c0722Gy.a.b(c0722Gy.f);
                    AbstractC6853qY2.a(c0722Gy.i, c0722Gy.a, e);
                    c0722Gy.a();
                    c2165Uv.b(null);
                    return;
                } catch (C0514Ey e2) {
                    e = e2;
                    if (SystemClock.elapsedRealtime() - j < 2500) {
                        SystemClock.elapsedRealtime();
                        Handler handler = c0722Gy.e;
                        RunnableC0618Fy runnableC0618Fy = new RunnableC0618Fy(0, j, c0722Gy, executor, c2165Uv);
                        if (Build.VERSION.SDK_INT >= 28) {
                            AbstractC3337cW.c(handler, runnableC0618Fy);
                            return;
                        }
                        Message obtain = Message.obtain(handler, runnableC0618Fy);
                        obtain.obj = "retry_token";
                        handler.sendMessageDelayed(obtain, 500L);
                        return;
                    }
                    synchronized (c0722Gy.b) {
                        c0722Gy.k = 3;
                    }
                    if (e instanceof C0514Ey) {
                        c2165Uv.b(null);
                        return;
                    } else if (e instanceof C4198fx0) {
                        c2165Uv.c(e);
                        return;
                    } else {
                        c2165Uv.c(new Exception(e));
                        return;
                    }
                } catch (C4198fx0 e3) {
                    e = e3;
                    if (SystemClock.elapsedRealtime() - j < 2500) {
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    if (SystemClock.elapsedRealtime() - j < 2500) {
                    }
                }
        }
    }
}
