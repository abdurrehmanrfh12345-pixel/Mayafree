package defpackage;

/* loaded from: classes.dex */
public final class XV implements InterfaceC8069vQ1 {
    public final InterfaceC0543Ff0 a;
    public final WV b = new WV(this);
    public final C3371ce1 c = new C3371ce1();
    public final C3419cq1 d;
    public final C3419cq1 e;
    public final C3419cq1 f;

    public XV(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = interfaceC0543Ff0;
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.d = AbstractC6217o03.g(bool, c7562tO2);
        this.e = AbstractC6217o03.g(bool, c7562tO2);
        this.f = AbstractC6217o03.g(bool, c7562tO2);
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean b() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final float d(float f) {
        return ((Number) this.a.l(Float.valueOf(f))).floatValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final Object e(EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        Object c = AbstractC5815mP0.c(new VV(this, enumC2407Xd1, interfaceC0959Jf0, null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }
}
