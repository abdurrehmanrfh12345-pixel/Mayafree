package defpackage;

/* renamed from: Mc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1257Mc implements OD2 {
    public final int a;
    public final String b;
    public final C3419cq1 c;
    public final C3419cq1 d;

    public C1257Mc(int i, String str) {
        this.a = i;
        this.b = str;
        C0095Ax0 c0095Ax0 = C0095Ax0.e;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.c = AbstractC6217o03.g(c0095Ax0, c7562tO2);
        this.d = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
    }

    @Override // defpackage.OD2
    public final int a(PW pw) {
        return e().d;
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        return e().b;
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        return e().c;
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        return e().a;
    }

    public final C0095Ax0 e() {
        return (C0095Ax0) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1257Mc) {
            return this.a == ((C1257Mc) obj).a;
        }
        return false;
    }

    public final void f(C5523lE2 c5523lE2, int i) {
        int i2 = this.a;
        if (i == 0 || (i & i2) != 0) {
            this.c.setValue(c5523lE2.a.f(i2));
            this.d.setValue(Boolean.valueOf(c5523lE2.a.p(i2)));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append('(');
        sb.append(e().a);
        sb.append(", ");
        sb.append(e().b);
        sb.append(", ");
        sb.append(e().c);
        sb.append(", ");
        return AbstractC5894mj.l(sb, e().d, ')');
    }
}
