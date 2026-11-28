package defpackage;

/* loaded from: classes.dex */
public final class V2 implements OD2 {
    public final OD2 a;
    public final OD2 b;

    public V2(C0064Ap1 c0064Ap1, OD2 od2) {
        this.a = c0064Ap1;
        this.b = od2;
    }

    @Override // defpackage.OD2
    public final int a(PW pw) {
        return this.b.a(pw) + this.a.a(pw);
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        return this.b.b(pw) + this.a.b(pw);
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        return this.b.c(pw, hd0) + this.a.c(pw, hd0);
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        return this.b.d(pw, hd0) + this.a.d(pw, hd0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V2)) {
            return false;
        }
        V2 v2 = (V2) obj;
        return TX2.b(v2.a, this.a) && TX2.b(v2.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " + " + this.b + ')';
    }
}
