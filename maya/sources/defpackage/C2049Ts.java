package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Ts, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2049Ts implements InterfaceC2269Vv {
    public final /* synthetic */ int N;
    public final /* synthetic */ AtomicReference O;

    public /* synthetic */ C2049Ts(AtomicReference atomicReference, int i) {
        this.N = i;
        this.O = atomicReference;
    }

    @Override // defpackage.InterfaceC2269Vv
    public final Object p(C2165Uv c2165Uv) {
        switch (this.N) {
            case 0:
                this.O.set(c2165Uv);
                return "Data closed";
            case 1:
                this.O.set(c2165Uv);
                return "Data closed";
            case 2:
                this.O.set(c2165Uv);
                return "acquireInputBuffer";
            case 3:
                this.O.set(c2165Uv);
                return "mReleasedFuture";
            default:
                this.O.set(c2165Uv);
                return "Terminate InputBuffer";
        }
    }
}
