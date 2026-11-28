package defpackage;

/* renamed from: xI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8537xI1 extends AI1 {
    public final String a;
    public final int b;

    public C8537xI1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8537xI1)) {
            return false;
        }
        C8537xI1 c8537xI1 = (C8537xI1) obj;
        return TX2.b(this.a, c8537xI1.a) && this.b == c8537xI1.b;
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
