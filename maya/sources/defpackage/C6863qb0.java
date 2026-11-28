package defpackage;

/* renamed from: qb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6863qb0 implements OD2 {
    public final int a = 0;
    public final int b = 0;
    public final int c = 0;
    public final int d = 0;

    @Override // defpackage.OD2
    public final int a(PW pw) {
        return this.d;
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        return this.b;
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        return this.c;
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6863qb0)) {
            return false;
        }
        C6863qb0 c6863qb0 = (C6863qb0) obj;
        return this.a == c6863qb0.a && this.b == c6863qb0.b && this.c == c6863qb0.c && this.d == c6863qb0.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC5894mj.l(sb, this.d, ')');
    }
}
