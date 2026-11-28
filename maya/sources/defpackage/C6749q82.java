package defpackage;

/* renamed from: q82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6749q82 extends AbstractC6998r82 {
    public final int a;
    public final String b;

    public C6749q82(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6749q82)) {
            return false;
        }
        C6749q82 c6749q82 = (C6749q82) obj;
        return this.a == c6749q82.a && TX2.b(this.b, c6749q82.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Played(move=");
        sb.append(this.a);
        sb.append(", san=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
