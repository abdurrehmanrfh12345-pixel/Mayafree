package defpackage;

import java.util.List;

/* renamed from: v41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7981v41 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7981v41(int i, C4230g41 c4230g41, int i2) {
        super(1);
        this.O = i2;
        this.P = i;
        this.Q = c4230g41;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.Q;
        int i = this.P;
        switch (this.O) {
            case 0:
                String c = AbstractC8828yS2.c(i, (C1548Ow2) obj);
                if (c != null) {
                    interfaceC0543Ff0.l(c);
                }
                return c0589Fq2;
            case 1:
                String c2 = AbstractC8828yS2.c(i, (C1548Ow2) obj);
                if (c2 != null) {
                    interfaceC0543Ff0.l(c2);
                }
                return c0589Fq2;
            case 2:
                String c3 = AbstractC8828yS2.c(i, (C1548Ow2) obj);
                if (c3 != null) {
                    interfaceC0543Ff0.l(c3);
                }
                return c0589Fq2;
            case 3:
                String c4 = AbstractC8828yS2.c(i, (C1548Ow2) obj);
                if (c4 != null) {
                    interfaceC0543Ff0.l(c4);
                }
                return c0589Fq2;
            default:
                C8576xS0 e = ((C3577dT0) obj).c.e(i);
                if (e == null || !((Boolean) interfaceC0543Ff0.l(e.a)).booleanValue()) {
                    return null;
                }
                List list = C6824qR1.a;
                C9204zy0 c9204zy0 = e.b;
                return new C6074nR1(c9204zy0.N, "••••••••", c9204zy0.O + 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7981v41(InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.O = 4;
        this.P = 1;
        this.Q = interfaceC0543Ff0;
    }
}
