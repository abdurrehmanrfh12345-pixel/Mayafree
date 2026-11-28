package defpackage;

/* loaded from: classes.dex */
public final class P50 implements OD2 {
    public final OD2 a;
    public final OD2 b;

    public P50(OD2 od2, OD2 od22) {
        this.a = od2;
        this.b = od22;
    }

    @Override // defpackage.OD2
    public final int a(PW pw) {
        int a = this.a.a(pw) - this.b.a(pw);
        if (a < 0) {
            return 0;
        }
        return a;
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        int b = this.a.b(pw) - this.b.b(pw);
        if (b < 0) {
            return 0;
        }
        return b;
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        int c = this.a.c(pw, hd0) - this.b.c(pw, hd0);
        if (c < 0) {
            return 0;
        }
        return c;
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        int d = this.a.d(pw, hd0) - this.b.d(pw, hd0);
        if (d < 0) {
            return 0;
        }
        return d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P50)) {
            return false;
        }
        P50 p50 = (P50) obj;
        return TX2.b(p50.a, this.a) && TX2.b(p50.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
