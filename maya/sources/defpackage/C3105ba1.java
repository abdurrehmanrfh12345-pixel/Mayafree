package defpackage;

/* renamed from: ba1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3105ba1 {
    public final int a;
    public final int b;

    public C3105ba1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3105ba1)) {
            return false;
        }
        C3105ba1 c3105ba1 = (C3105ba1) obj;
        return this.a == c3105ba1.a && this.b == c3105ba1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scored(move=");
        sb.append(this.a);
        sb.append(", score=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
