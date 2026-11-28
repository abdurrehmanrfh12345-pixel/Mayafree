package defpackage;

/* renamed from: zI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9037zI1 extends AI1 {
    public final String a;
    public final int b;

    public C9037zI1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9037zI1)) {
            return false;
        }
        C9037zI1 c9037zI1 = (C9037zI1) obj;
        return TX2.b(this.a, c9037zI1.a) && this.b == c9037zI1.b;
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
