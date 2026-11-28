package defpackage;

/* renamed from: hI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4535hI {
    public final String a;
    public final int b;
    public final int c;

    public C4535hI(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4535hI)) {
            return false;
        }
        C4535hI c4535hI = (C4535hI) obj;
        return TX2.b(this.a, c4535hI.a) && this.b == c4535hI.b && this.c == c4535hI.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cleaned(text=");
        sb.append(this.a);
        sb.append(", blocks=");
        sb.append(this.b);
        sb.append(", strayLines=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
