package defpackage;

/* loaded from: classes.dex */
public final class AL extends H {
    public String u0;
    public InterfaceC0439Ef0 v0;
    public InterfaceC0439Ef0 w0;

    @Override // defpackage.H
    public final void T0(C6332oT1 c6332oT1) {
        if (this.v0 != null) {
            String str = this.u0;
            C8461x c8461x = new C8461x(this, 16);
            WA0[] wa0Arr = AbstractC9081zT1.a;
            c6332oT1.f(AbstractC6082nT1.c, new I0(str, c8461x));
        }
    }

    @Override // defpackage.H
    public final Object U0(C0329Dd2 c0329Dd2, CS cs) {
        boolean z = this.g0;
        C9047zL c9047zL = (!z || this.w0 == null) ? null : new C9047zL(this, 0);
        C9047zL c9047zL2 = (!z || this.v0 == null) ? null : new C9047zL(this, 1);
        LG lg = new LG(this, null, 1);
        C9047zL c9047zL3 = new C9047zL(this, 2);
        M00 m00 = AbstractC3380cg2.a;
        Object c = AbstractC5815mP0.c(new C2879ag2(c0329Dd2, lg, c9047zL2, c9047zL, c9047zL3, null), cs);
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c != enumC7579tT) {
            c = c0589Fq2;
        }
        return c == enumC7579tT ? c : c0589Fq2;
    }
}
