package defpackage;

/* renamed from: Sl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1918Sl0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1569Pc P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1918Sl0(C1569Pc c1569Pc, int i) {
        super(1);
        this.O = i;
        this.P = c1569Pc;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0463El0 c0463El0;
        switch (this.O) {
            case 0:
                TK1 tk1 = (TK1) obj;
                float k = BU2.k(((Number) this.P.d()).floatValue(), 0.0f, 1.0f);
                if (k < 0.6f) {
                    float d = AbstractC7582tT2.d(0.2f, 0.9f, 0.3f, 1.2f, k / 0.6f);
                    c0463El0 = new C0463El0(((-1.48f) * d) + 2.4f, BU2.k(d, 0.0f, 1.0f));
                } else {
                    c0463El0 = new C0463El0((0.07999998f * AbstractC7582tT2.d(0.2f, 0.9f, 0.3f, 1.2f, (k - 0.6f) / 0.39999998f)) + 0.92f, 1.0f);
                }
                float f = c0463El0.a;
                tk1.h(f);
                tk1.i(f);
                tk1.b(c0463El0.b);
                tk1.g(-8.0f);
                tk1.p(C0269Co2.b);
                return C0589Fq2.a;
            case 1:
                TK1 tk12 = (TK1) obj;
                float floatValue = ((Number) this.P.d()).floatValue();
                float d2 = AbstractC6114nb1.d(tk12, floatValue);
                float e = AbstractC6114nb1.e(tk12, floatValue);
                tk12.i(e == 0.0f ? 1.0f : d2 / e);
                tk12.p(AbstractC6114nb1.c);
                return C0589Fq2.a;
            default:
                TK1 tk13 = (TK1) obj;
                tk13.q(tk13.a() * 7 * ((Number) this.P.d()).floatValue());
                return C0589Fq2.a;
        }
    }
}
