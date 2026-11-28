package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: Pw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1649Pw implements InterfaceC1337Mw {
    public static final long e = TimeUnit.SECONDS.toNanos(2);
    public static final /* synthetic */ int f = 0;
    public final C6446ow a;
    public final int b;
    public boolean c = false;
    public final Executor d;

    public C1649Pw(C6446ow c6446ow, int i, Executor executor) {
        this.a = c6446ow;
        this.b = i;
        this.d = executor;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final boolean a() {
        return this.b == 0;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final InterfaceFutureC8790yJ0 b(TotalCaptureResult totalCaptureResult) {
        if (!C1753Qw.b(this.b, totalCaptureResult) || this.a.b0) {
            return OJ2.f(Boolean.FALSE);
        }
        this.c = true;
        C2414Xf0 b = C2414Xf0.b(AbstractC4853iY2.b(new C1545Ow(this)));
        C1545Ow c1545Ow = new C1545Ow(this);
        Executor executor = this.d;
        b.getClass();
        RunnableC3508dC j = OJ2.j(b, c1545Ow, executor);
        C0574Fn c0574Fn = new C0574Fn(3);
        return OJ2.j(j, new C0123Be0(c0574Fn, 1), AbstractC7102rY2.k());
    }

    @Override // defpackage.InterfaceC1337Mw
    public final void c() {
        if (this.c) {
            this.a.V.b(null, false);
        }
    }
}
