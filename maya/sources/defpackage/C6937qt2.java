package defpackage;

/* renamed from: qt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6937qt2 implements OD2 {
    public final String a;
    public final C3419cq1 b;

    public C6937qt2(C0615Fx0 c0615Fx0, String str) {
        this.a = str;
        this.b = AbstractC6217o03.g(c0615Fx0, C7562tO2.d0);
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

    public final C0615Fx0 e() {
        return (C0615Fx0) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6937qt2) {
            return TX2.b(e(), ((C6937qt2) obj).e());
        }
        return false;
    }

    public final void f(C0615Fx0 c0615Fx0) {
        this.b.setValue(c0615Fx0);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("(left=");
        sb.append(e().a);
        sb.append(", top=");
        sb.append(e().b);
        sb.append(", right=");
        sb.append(e().c);
        sb.append(", bottom=");
        return AbstractC5894mj.l(sb, e().d, ')');
    }
}
