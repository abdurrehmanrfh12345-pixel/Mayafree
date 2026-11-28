package defpackage;

/* renamed from: Eq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0485Eq2 implements OD2 {
    public final OD2 a;
    public final OD2 b;

    public C0485Eq2(OD2 od2, OD2 od22) {
        this.a = od2;
        this.b = od22;
    }

    @Override // defpackage.OD2
    public final int a(PW pw) {
        return Math.max(this.a.a(pw), this.b.a(pw));
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        return Math.max(this.a.b(pw), this.b.b(pw));
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        return Math.max(this.a.c(pw, hd0), this.b.c(pw, hd0));
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        return Math.max(this.a.d(pw, hd0), this.b.d(pw, hd0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0485Eq2)) {
            return false;
        }
        C0485Eq2 c0485Eq2 = (C0485Eq2) obj;
        return TX2.b(c0485Eq2.a, this.a) && TX2.b(c0485Eq2.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
