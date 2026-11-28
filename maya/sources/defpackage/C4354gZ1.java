package defpackage;

/* renamed from: gZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4354gZ1 implements InterfaceC6578pS1 {
    public final boolean a;
    public final int b;
    public final int c;
    public final WR1 d;
    public final SR1 e;

    public C4354gZ1(boolean z, int i, int i2, WR1 wr1, SR1 sr1) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = wr1;
        this.e = sr1;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final boolean a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 b() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final WR1 c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 d() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 e() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int f() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final boolean g(InterfaceC6578pS1 interfaceC6578pS1) {
        if (this.d != null && interfaceC6578pS1 != null && (interfaceC6578pS1 instanceof C4354gZ1)) {
            C4354gZ1 c4354gZ1 = (C4354gZ1) interfaceC6578pS1;
            if (this.b == c4354gZ1.b && this.c == c4354gZ1.c && this.a == c4354gZ1.a) {
                SR1 sr1 = this.e;
                sr1.getClass();
                SR1 sr12 = c4354gZ1.e;
                if (sr1.a == sr12.a && sr1.c == sr12.c && sr1.d == sr12.d) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final C7871ud1 h(WR1 wr1) {
        boolean z = wr1.c;
        VR1 vr1 = wr1.b;
        VR1 vr12 = wr1.a;
        if ((!z && vr12.b > vr1.b) || (z && vr12.b <= vr1.b)) {
            wr1 = WR1.a(wr1, null, null, !z, 3);
        }
        long j = this.e.a;
        C7871ud1 c7871ud1 = AbstractC3799eM0.a;
        C7871ud1 c7871ud12 = new C7871ud1();
        int c = c7871ud12.c(j);
        c7871ud12.b[c] = j;
        c7871ud12.c[c] = wr1;
        return c7871ud12;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int i() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 j() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int k() {
        int i = this.b;
        int i2 = this.c;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return this.e.b();
    }

    @Override // defpackage.InterfaceC6578pS1
    public final void l(InterfaceC0543Ff0 interfaceC0543Ff0) {
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int m() {
        return 1;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.a + ", crossed=" + AbstractC6454oy.o(k()) + ", info=\n\t" + this.e + ')';
    }
}
