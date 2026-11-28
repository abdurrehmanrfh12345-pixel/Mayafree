package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: uF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC7775uF1 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ EF1 O;
    public final /* synthetic */ C5373kd2 P;
    public final /* synthetic */ int Q;

    public /* synthetic */ RunnableC7775uF1(EF1 ef1, C5373kd2 c5373kd2, int i, int i2) {
        this.N = i2;
        this.O = ef1;
        this.P = c5373kd2;
        this.Q = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r0.n() == false) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        InterfaceFutureC8790yJ0 g;
        switch (this.N) {
            case 0:
                EF1 ef1 = this.O;
                C5373kd2 c5373kd2 = ef1.v;
                if (c5373kd2 != null && !c5373kd2.a()) {
                    ef1.v.d();
                }
                C5373kd2 c5373kd22 = this.P;
                ef1.v = c5373kd22;
                int i = this.Q;
                ef1.Y = i;
                ef1.g(c5373kd22, i);
                return;
            default:
                EF1 ef12 = this.O;
                ef12.getClass();
                final C5373kd2 c5373kd23 = this.P;
                if (!c5373kd23.a()) {
                    C1017Jt2 c1017Jt2 = ef12.V;
                    int C = AbstractC8195vw.C(c1017Jt2.O);
                    if (C != 0) {
                        if (C != 1) {
                            if (C != 2) {
                                if (C != 3) {
                                    if (C != 4) {
                                        throw new IllegalStateException("State " + AbstractC2628Zg2.w(c1017Jt2.O) + " is not handled");
                                    }
                                }
                            }
                        }
                        if (((C5373kd2) c1017Jt2.U) == c5373kd23) {
                            break;
                        }
                    }
                    Executor executor = ef12.b;
                    C1961Sw c1961Sw = ef12.d;
                    ExecutorC3081bU1 executorC3081bU1 = ef12.c;
                    final C1017Jt2 c1017Jt22 = new C1017Jt2(c1961Sw, executorC3081bU1, executor);
                    final C7401sl c7401sl = (C7401sl) EF1.k(ef12.z);
                    final C2900am c2900am = ef12.r;
                    if (AbstractC8195vw.C(c1017Jt22.O) != 0) {
                        g = new C5196jw0(new IllegalStateException("configure() shouldn't be called in ".concat(AbstractC2628Zg2.w(c1017Jt22.O))), 1);
                    } else {
                        c1017Jt22.O = 2;
                        c1017Jt22.U = c5373kd23;
                        c1017Jt22.toString();
                        final int i2 = 0;
                        c1017Jt22.X = AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: Lu2
                            @Override // defpackage.InterfaceC2269Vv
                            public final Object p(C2165Uv c2165Uv) {
                                switch (i2) {
                                    case 0:
                                        C1017Jt2 c1017Jt23 = c1017Jt22;
                                        c1017Jt23.Y = c2165Uv;
                                        return "ReleasedFuture " + c1017Jt23;
                                    default:
                                        C1017Jt2 c1017Jt24 = c1017Jt22;
                                        c1017Jt24.a0 = c2165Uv;
                                        return "ReadyToReleaseFuture " + c1017Jt24;
                                }
                            }
                        });
                        final int i3 = 1;
                        c1017Jt22.Z = AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: Lu2
                            @Override // defpackage.InterfaceC2269Vv
                            public final Object p(C2165Uv c2165Uv) {
                                switch (i3) {
                                    case 0:
                                        C1017Jt2 c1017Jt23 = c1017Jt22;
                                        c1017Jt23.Y = c2165Uv;
                                        return "ReleasedFuture " + c1017Jt23;
                                    default:
                                        C1017Jt2 c1017Jt24 = c1017Jt22;
                                        c1017Jt24.a0 = c2165Uv;
                                        return "ReadyToReleaseFuture " + c1017Jt24;
                                }
                            }
                        });
                        final int i4 = this.Q;
                        C2477Xv b = AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: Mu2
                            @Override // defpackage.InterfaceC2269Vv
                            public final Object p(C2165Uv c2165Uv) {
                                Surface surface;
                                C1017Jt2 c1017Jt23 = C1017Jt2.this;
                                C5373kd2 c5373kd24 = c5373kd23;
                                int i5 = i4;
                                C2900am c2900am2 = c2900am;
                                C7401sl c7401sl2 = c7401sl;
                                c1017Jt23.getClass();
                                V10 v10 = c5373kd24.c;
                                C2541Yl b2 = AbstractC0605Fu2.b(c7401sl2, v10, c2900am2);
                                C2645Zl c2645Zl = c7401sl2.a;
                                Size size = c5373kd24.b;
                                Range range = c5373kd24.d;
                                C3898el c3898el = b2.c;
                                C2333Wl c2333Wl = (C2333Wl) (c3898el != null ? new C6169np0(b2.a, i5, c2645Zl, size, c3898el, v10, range) : new C0709Gu2(b2.a, i5, c2645Zl, size, v10, range)).get();
                                try {
                                    C1961Sw c1961Sw2 = (C1961Sw) c1017Jt23.R;
                                    Executor executor2 = (Executor) c1017Jt23.P;
                                    c1961Sw2.getClass();
                                    C5731m40 c5731m40 = new C5731m40(executor2, c2333Wl);
                                    c1017Jt23.S = c5731m40;
                                    S30 s30 = c5731m40.f;
                                    if (s30 instanceof C5481l40) {
                                        C5481l40 c5481l40 = (C5481l40) s30;
                                        Executor executor3 = (Executor) c1017Jt23.Q;
                                        C6958qz c6958qz = new C6958qz(c1017Jt23, c2165Uv, c5373kd24, 5);
                                        synchronized (c5481l40.N) {
                                            c5481l40.Q = c6958qz;
                                            executor3.getClass();
                                            c5481l40.R = executor3;
                                            surface = c5481l40.O;
                                        }
                                        if (surface != null) {
                                            try {
                                                executor3.execute(new RunnableC4731i40(3, c6958qz, surface));
                                            } catch (RejectedExecutionException unused) {
                                                String str = c5481l40.S.a;
                                            }
                                        }
                                    } else {
                                        c2165Uv.c(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
                                    }
                                } catch (C8458wz0 e) {
                                    c2165Uv.c(e);
                                }
                                return "ConfigureVideoEncoderFuture " + c1017Jt23;
                            }
                        });
                        OJ2.a(b, new C9126ze2(c1017Jt22, 7), (Executor) c1017Jt22.Q);
                        g = OJ2.g(b);
                    }
                    ef12.V = c1017Jt22;
                    OJ2.a(g, new C6510pB1(ef12, c1017Jt22, false, 14), executorC3081bU1);
                    return;
                }
                c5373kd23.a();
                Objects.toString(ef12.V);
                return;
        }
    }
}
