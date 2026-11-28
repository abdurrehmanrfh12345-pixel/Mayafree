package defpackage;

/* renamed from: Wq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2353Wq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2353Wq(int i, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z) {
        super(2);
        this.O = i;
        this.P = interfaceC0439Ef0;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    RX2.c(this.P, null, !this.Q, null, null, null, null, null, null, EM.e, to, 805306368, 506);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    RX2.c(this.P, null, !this.Q, null, null, null, null, null, null, EM.b, to2, 805306368, 506);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    RX2.c(this.P, null, !this.Q, null, null, null, null, null, null, EM.k, to3, 805306368, 506);
                }
                return C0589Fq2.a;
            default:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    LU2.a(this.P, null, false, null, null, AbstractC1416Np2.o(138121613, to4, new C3671dr(this.Q, 3)), to4, 196608, 30);
                }
                return C0589Fq2.a;
        }
    }
}
