package defpackage;

/* renamed from: xh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8638xh2 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ C3134bh2 O;
    public final /* synthetic */ C6655pl2 P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8638xh2(C3134bh2 c3134bh2, C6655pl2 c6655pl2, int i) {
        super(4);
        this.O = c3134bh2;
        this.P = c6655pl2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        TO to = (TO) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 112) == 0) {
            intValue2 |= to.e(intValue) ? 32 : 16;
        }
        if ((intValue2 & 721) == 144 && to.F()) {
            to.V();
        } else {
            AbstractC1073Kh2.k(this.O.i.c(intValue), this.P, intValue == this.Q, to, 8);
        }
        return C0589Fq2.a;
    }
}
