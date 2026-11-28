package defpackage;

/* renamed from: lI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5538lI1 extends AbstractC7348sX2 {
    public final String a;
    public final int b;

    public C5538lI1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5538lI1)) {
            return false;
        }
        C5538lI1 c5538lI1 = (C5538lI1) obj;
        return TX2.b(this.a, c5538lI1.a) && this.b == c5538lI1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(word=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
