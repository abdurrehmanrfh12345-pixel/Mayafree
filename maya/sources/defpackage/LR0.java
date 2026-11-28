package defpackage;

/* loaded from: classes.dex */
public final class LR0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ UR P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LR0(UR ur, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = ur;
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
                    StringBuilder i = AbstractC1815Rl1.i(p13.g(WR0.p(this.P), to), " ");
                    i.append(this.Q);
                    AbstractC2020Tk2.b(i.toString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                WR0.n(this.P, (TO) obj, h);
                return C0589Fq2.a;
        }
    }
}
