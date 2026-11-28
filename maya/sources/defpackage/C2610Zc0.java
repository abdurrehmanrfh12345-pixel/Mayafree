package defpackage;

/* renamed from: Zc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2610Zc0 extends AbstractC9091zW implements InterfaceC9116zc0, InterfaceC7081rT1, InterfaceC7144rj0, InterfaceC1570Pc0 {
    public EnumC1778Rc0 c0;
    public final C2402Xc0 d0;
    public final C2865ad0 e0;
    public final C3116bd0 f0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, wW, Xc0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [Bb1, wW, ad0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Bb1, wW, bd0] */
    public C2610Zc0(C7121rd1 c7121rd1) {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = c7121rd1;
        Q0(abstractC0112Bb1);
        this.d0 = abstractC0112Bb1;
        ?? abstractC0112Bb12 = new AbstractC0112Bb1();
        Q0(abstractC0112Bb12);
        this.e0 = abstractC0112Bb12;
        ?? abstractC0112Bb13 = new AbstractC0112Bb1();
        Q0(abstractC0112Bb13);
        this.f0 = abstractC0112Bb13;
        Q0(new AbstractC0112Bb1());
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        EnumC1778Rc0 enumC1778Rc0 = this.c0;
        boolean z = false;
        if (enumC1778Rc0 != null && enumC1778Rc0.a()) {
            z = true;
        }
        WA0[] wa0Arr = AbstractC9081zT1.a;
        AT1 at1 = C8581xT1.k;
        WA0 wa0 = AbstractC9081zT1.a[4];
        at1.a(c6332oT1, Boolean.valueOf(z));
        c6332oT1.f(AbstractC6082nT1.u, new I0(null, new C8461x(this, 23)));
    }

    public final void T0(C7121rd1 c7121rd1) {
        C0115Bc0 c0115Bc0;
        C2402Xc0 c2402Xc0 = this.d0;
        if (TX2.b(c2402Xc0.a0, c7121rd1)) {
            return;
        }
        C7121rd1 c7121rd12 = c2402Xc0.a0;
        if (c7121rd12 != null && (c0115Bc0 = c2402Xc0.b0) != null) {
            c7121rd12.b(new C0219Cc0(c0115Bc0));
        }
        c2402Xc0.b0 = null;
        c2402Xc0.a0 = c7121rd1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r4v4, types: [Ky0, java.lang.Object, Bc0] */
    @Override // defpackage.InterfaceC9116zc0
    public final void X(EnumC1778Rc0 enumC1778Rc0) {
        C3366cd0 Q0;
        if (TX2.b(this.c0, enumC1778Rc0)) {
            return;
        }
        boolean a = enumC1778Rc0.a();
        C5525lF0 c5525lF0 = null;
        if (a) {
            KX2.d(E0(), null, 0, new C2506Yc0(this, null), 3);
        }
        if (this.Z) {
            AbstractC3102bZ2.c(this);
        }
        C2402Xc0 c2402Xc0 = this.d0;
        C7121rd1 c7121rd1 = c2402Xc0.a0;
        if (c7121rd1 != null) {
            if (a) {
                C0115Bc0 c0115Bc0 = c2402Xc0.b0;
                if (c0115Bc0 != null) {
                    c2402Xc0.Q0(c7121rd1, new C0219Cc0(c0115Bc0));
                    c2402Xc0.b0 = null;
                }
                ?? obj = new Object();
                c2402Xc0.Q0(c7121rd1, obj);
                c2402Xc0.b0 = obj;
            } else {
                C0115Bc0 c0115Bc02 = c2402Xc0.b0;
                if (c0115Bc02 != null) {
                    c2402Xc0.Q0(c7121rd1, new C0219Cc0(c0115Bc02));
                    c2402Xc0.b0 = null;
                }
            }
        }
        C3116bd0 c3116bd0 = this.f0;
        if (a != c3116bd0.a0) {
            if (a) {
                GD0 gd0 = c3116bd0.b0;
                if (gd0 != null && gd0.I() && (Q0 = c3116bd0.Q0()) != null) {
                    Q0.Q0(c3116bd0.b0);
                }
            } else {
                C3366cd0 Q02 = c3116bd0.Q0();
                if (Q02 != null) {
                    Q02.Q0(null);
                }
            }
            c3116bd0.a0 = a;
        }
        C2865ad0 c2865ad0 = this.e0;
        if (a) {
            c2865ad0.getClass();
            ?? obj2 = new Object();
            BO2.a(c2865ad0, new B80(2, obj2, c2865ad0));
            C5525lF0 c5525lF02 = (C5525lF0) obj2.N;
            if (c5525lF02 != null) {
                c5525lF02.b();
                c5525lF0 = c5525lF02;
            }
            c2865ad0.a0 = c5525lF0;
        } else {
            C5525lF0 c5525lF03 = c2865ad0.a0;
            if (c5525lF03 != null) {
                c5525lF03.c();
            }
            c2865ad0.a0 = null;
        }
        c2865ad0.b0 = a;
        this.c0 = enumC1778Rc0;
    }

    @Override // defpackage.InterfaceC7144rj0
    public final void v(AbstractC8883yg1 abstractC8883yg1) {
        this.f0.v(abstractC8883yg1);
    }
}
