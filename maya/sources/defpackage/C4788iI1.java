package defpackage;

/* renamed from: iI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4788iI1 extends AbstractC7098rX2 {
    public final String a;
    public final int b;

    public C4788iI1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4788iI1)) {
            return false;
        }
        C4788iI1 c4788iI1 = (C4788iI1) obj;
        return TX2.b(this.a, c4788iI1.a) && this.b == c4788iI1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
