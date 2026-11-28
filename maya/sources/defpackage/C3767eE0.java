package defpackage;

import java.util.Map;

/* renamed from: eE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3767eE0 implements J61 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ InterfaceC0543Ff0 d = null;
    public final /* synthetic */ C4018fE0 e;
    public final /* synthetic */ C5271kE0 f;
    public final /* synthetic */ InterfaceC0543Ff0 g;

    public C3767eE0(int i, int i2, Map map, C4018fE0 c4018fE0, C5271kE0 c5271kE0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.e = c4018fE0;
        this.f = c5271kE0;
        this.g = interfaceC0543Ff0;
    }

    @Override // defpackage.J61
    public final int a() {
        return this.b;
    }

    @Override // defpackage.J61
    public final int b() {
        return this.a;
    }

    @Override // defpackage.J61
    public final Map c() {
        return this.c;
    }

    @Override // defpackage.J61
    public final void d() {
        AbstractC8552xM0 abstractC8552xM0;
        boolean u = this.e.u();
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.g;
        C5271kE0 c5271kE0 = this.f;
        if (!u || (abstractC8552xM0 = ((C5451kx0) c5271kE0.N.j0.c).z0) == null) {
            interfaceC0543Ff0.l(((C5451kx0) c5271kE0.N.j0.c).V);
        } else {
            interfaceC0543Ff0.l(abstractC8552xM0.V);
        }
    }

    @Override // defpackage.J61
    public final InterfaceC0543Ff0 e() {
        return this.d;
    }
}
