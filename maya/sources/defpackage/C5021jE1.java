package defpackage;

/* renamed from: jE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5021jE1 extends AbstractC5086jU2 {
    public final int a;
    public final String b;

    public C5021jE1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5021jE1)) {
            return false;
        }
        C5021jE1 c5021jE1 = (C5021jE1) obj;
        return this.a == c5021jE1.a && TX2.b(this.b, c5021jE1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("End(id=");
        sb.append(this.a);
        sb.append(", words=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
