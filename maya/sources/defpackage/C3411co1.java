package defpackage;

/* renamed from: co1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3411co1 extends AbstractC3661do1 {
    public final C5804mM1 a;
    public final C0526Fb b;

    public C3411co1(C5804mM1 c5804mM1) {
        C0526Fb c0526Fb;
        this.a = c5804mM1;
        if (SX2.c(c5804mM1)) {
            c0526Fb = null;
        } else {
            c0526Fb = TS2.a();
            InterfaceC5424kq1.c(c0526Fb, c5804mM1);
        }
        this.b = c0526Fb;
    }

    @Override // defpackage.AbstractC3661do1
    public final WF1 a() {
        C5804mM1 c5804mM1 = this.a;
        return new WF1(c5804mM1.a, c5804mM1.b, c5804mM1.c, c5804mM1.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3411co1) {
            return TX2.b(this.a, ((C3411co1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
