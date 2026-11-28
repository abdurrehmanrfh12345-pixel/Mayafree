package defpackage;

import java.util.List;

/* renamed from: hE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4520hE0 extends SD0 {
    public final /* synthetic */ C5271kE0 b;
    public final /* synthetic */ InterfaceC0959Jf0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4520hE0(C5271kE0 c5271kE0, InterfaceC0959Jf0 interfaceC0959Jf0, String str) {
        super(str);
        this.b = c5271kE0;
        this.c = interfaceC0959Jf0;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        C5271kE0 c5271kE0 = this.b;
        c5271kE0.U.N = k61.getLayoutDirection();
        c5271kE0.U.O = k61.a();
        c5271kE0.U.P = k61.n();
        boolean u = k61.u();
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.c;
        if (u || c5271kE0.N.P == null) {
            c5271kE0.Q = 0;
            J61 j61 = (J61) interfaceC0959Jf0.j(c5271kE0.U, new JQ(j));
            return new C4269gE0(j61, c5271kE0, c5271kE0.Q, j61, 1);
        }
        c5271kE0.R = 0;
        J61 j612 = (J61) interfaceC0959Jf0.j(c5271kE0.V, new JQ(j));
        return new C4269gE0(j612, c5271kE0, c5271kE0.R, j612, 0);
    }
}
