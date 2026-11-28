package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: e40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3727e40 implements InterfaceC2269Vv {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4480h40 O;

    public /* synthetic */ C3727e40(C4480h40 c4480h40, int i) {
        this.N = i;
        this.O = c4480h40;
    }

    @Override // defpackage.InterfaceC2269Vv
    public final Object p(final C2165Uv c2165Uv) {
        switch (this.N) {
            case 0:
                final C4480h40 c4480h40 = this.O;
                final int i = 0;
                c4480h40.Q.h.execute(new Runnable() { // from class: f40
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                c2165Uv.b(c4480h40.O);
                                return;
                            default:
                                final C4480h40 c4480h402 = c4480h40;
                                EnumC2361Ws enumC2361Ws = c4480h402.O;
                                EnumC2361Ws enumC2361Ws2 = EnumC2361Ws.N;
                                C2165Uv c2165Uv2 = c2165Uv;
                                if (enumC2361Ws != enumC2361Ws2) {
                                    if (enumC2361Ws == EnumC2361Ws.O) {
                                        c2165Uv2.c(new IllegalStateException("BufferProvider is not active."));
                                        return;
                                    }
                                    c2165Uv2.c(new IllegalStateException("Unknown state: " + c4480h402.O));
                                    return;
                                }
                                C5731m40 c5731m40 = c4480h402.Q;
                                final InterfaceFutureC8790yJ0 a = c5731m40.a();
                                OJ2.h(true, a, c2165Uv2, AbstractC7102rY2.k());
                                final int i2 = 0;
                                c2165Uv2.a(new Runnable() { // from class: g40
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i2) {
                                            case 0:
                                                C4480h40 c4480h403 = c4480h402;
                                                c4480h403.getClass();
                                                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = a;
                                                if (interfaceFutureC8790yJ0.cancel(true)) {
                                                    return;
                                                }
                                                AbstractC9082zT2.h(null, interfaceFutureC8790yJ0.isDone());
                                                try {
                                                    ((C5701lx0) interfaceFutureC8790yJ0.get()).a();
                                                    return;
                                                } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                    String str = c4480h403.Q.a;
                                                    e.toString();
                                                    return;
                                                }
                                            default:
                                                c4480h402.P.remove(a);
                                                return;
                                        }
                                    }
                                }, AbstractC7102rY2.k());
                                c4480h402.P.add(a);
                                final int i3 = 1;
                                a.a(new Runnable() { // from class: g40
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i3) {
                                            case 0:
                                                C4480h40 c4480h403 = c4480h402;
                                                c4480h403.getClass();
                                                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = a;
                                                if (interfaceFutureC8790yJ0.cancel(true)) {
                                                    return;
                                                }
                                                AbstractC9082zT2.h(null, interfaceFutureC8790yJ0.isDone());
                                                try {
                                                    ((C5701lx0) interfaceFutureC8790yJ0.get()).a();
                                                    return;
                                                } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                    String str = c4480h403.Q.a;
                                                    e.toString();
                                                    return;
                                                }
                                            default:
                                                c4480h402.P.remove(a);
                                                return;
                                        }
                                    }
                                }, c5731m40.h);
                                return;
                        }
                    }
                });
                return "fetchData";
            default:
                final C4480h40 c4480h402 = this.O;
                final int i2 = 1;
                c4480h402.Q.h.execute(new Runnable() { // from class: f40
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                c2165Uv.b(c4480h402.O);
                                return;
                            default:
                                final C4480h40 c4480h4022 = c4480h402;
                                EnumC2361Ws enumC2361Ws = c4480h4022.O;
                                EnumC2361Ws enumC2361Ws2 = EnumC2361Ws.N;
                                C2165Uv c2165Uv2 = c2165Uv;
                                if (enumC2361Ws != enumC2361Ws2) {
                                    if (enumC2361Ws == EnumC2361Ws.O) {
                                        c2165Uv2.c(new IllegalStateException("BufferProvider is not active."));
                                        return;
                                    }
                                    c2165Uv2.c(new IllegalStateException("Unknown state: " + c4480h4022.O));
                                    return;
                                }
                                C5731m40 c5731m40 = c4480h4022.Q;
                                final InterfaceFutureC8790yJ0 a = c5731m40.a();
                                OJ2.h(true, a, c2165Uv2, AbstractC7102rY2.k());
                                final int i22 = 0;
                                c2165Uv2.a(new Runnable() { // from class: g40
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i22) {
                                            case 0:
                                                C4480h40 c4480h403 = c4480h4022;
                                                c4480h403.getClass();
                                                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = a;
                                                if (interfaceFutureC8790yJ0.cancel(true)) {
                                                    return;
                                                }
                                                AbstractC9082zT2.h(null, interfaceFutureC8790yJ0.isDone());
                                                try {
                                                    ((C5701lx0) interfaceFutureC8790yJ0.get()).a();
                                                    return;
                                                } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                    String str = c4480h403.Q.a;
                                                    e.toString();
                                                    return;
                                                }
                                            default:
                                                c4480h4022.P.remove(a);
                                                return;
                                        }
                                    }
                                }, AbstractC7102rY2.k());
                                c4480h4022.P.add(a);
                                final int i3 = 1;
                                a.a(new Runnable() { // from class: g40
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i3) {
                                            case 0:
                                                C4480h40 c4480h403 = c4480h4022;
                                                c4480h403.getClass();
                                                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = a;
                                                if (interfaceFutureC8790yJ0.cancel(true)) {
                                                    return;
                                                }
                                                AbstractC9082zT2.h(null, interfaceFutureC8790yJ0.isDone());
                                                try {
                                                    ((C5701lx0) interfaceFutureC8790yJ0.get()).a();
                                                    return;
                                                } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                    String str = c4480h403.Q.a;
                                                    e.toString();
                                                    return;
                                                }
                                            default:
                                                c4480h4022.P.remove(a);
                                                return;
                                        }
                                    }
                                }, c5731m40.h);
                                return;
                        }
                    }
                });
                return "acquireBuffer";
        }
    }
}
