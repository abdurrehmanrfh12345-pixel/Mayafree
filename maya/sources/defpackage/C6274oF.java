package defpackage;

/* renamed from: oF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6274oF extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6274oF(int i, int i2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(2);
        this.O = i2;
        this.P = interfaceC0543Ff0;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC8582xT2.d(null, 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(-601075161, to, new C6024nF((A1) this.P, this.Q)), to, 14155776, 63);
                }
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                BP2.b(this.P, (TO) obj, h);
                return C0589Fq2.a;
        }
    }
}
