package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: fj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4141fj implements InterfaceC3638di1 {
    public final /* synthetic */ C4480h40 a;
    public final /* synthetic */ C4392gj b;

    public C4141fj(C4392gj c4392gj, C4480h40 c4480h40) {
        this.b = c4392gj;
        this.a = c4480h40;
    }

    @Override // defpackage.InterfaceC3638di1
    public final void a(Throwable th) {
        C4392gj c4392gj = this.b;
        if (c4392gj.l == this.a) {
            Executor executor = c4392gj.j;
            C6527pF2 c6527pF2 = c4392gj.k;
            if (executor == null || c6527pF2 == null) {
                return;
            }
            executor.execute(new D7(4, c6527pF2, th));
        }
    }

    @Override // defpackage.InterfaceC3638di1
    public final void b(Object obj) {
        EnumC2361Ws enumC2361Ws = (EnumC2361Ws) obj;
        Objects.requireNonNull(enumC2361Ws);
        C4392gj c4392gj = this.b;
        if (c4392gj.l == this.a) {
            Objects.toString(c4392gj.h);
            enumC2361Ws.toString();
            if (c4392gj.h != enumC2361Ws) {
                c4392gj.h = enumC2361Ws;
                c4392gj.d();
            }
        }
    }
}
