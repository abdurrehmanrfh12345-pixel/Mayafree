package defpackage;

/* renamed from: oj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6394oj {
    public final String a;
    public final int b;

    public C6394oj(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6394oj)) {
            return false;
        }
        C6394oj c6394oj = (C6394oj) obj;
        return TX2.b(this.a, c6394oj.a) && this.b == c6394oj.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Gated(text=");
        sb.append(this.a);
        sb.append(", dropped=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
