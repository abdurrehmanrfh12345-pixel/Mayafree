package defpackage;

import java.util.Set;

/* renamed from: Ow, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1545Ow implements InterfaceC2269Vv, InterfaceC0138Bi {
    public final /* synthetic */ C1649Pw N;

    @Override // defpackage.InterfaceC0138Bi
    public InterfaceFutureC8790yJ0 apply(Object obj) {
        C3229c5 c3229c5 = new C3229c5(2);
        long j = C1649Pw.e;
        C6446ow c6446ow = this.N.a;
        Set set = C1753Qw.h;
        C1441Nw c1441Nw = new C1441Nw(j, c3229c5);
        c6446ow.a(c1441Nw);
        return c1441Nw.b;
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        this.N.a.V.b(c2165Uv, true);
        return "TorchOn";
    }
}
