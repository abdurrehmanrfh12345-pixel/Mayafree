package defpackage;

/* renamed from: Cf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0233Cf2 {
    public final int a;
    public final int b;

    public C0233Cf2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0233Cf2)) {
            return false;
        }
        C0233Cf2 c0233Cf2 = (C0233Cf2) obj;
        return this.a == c0233Cf2.a && this.b == c0233Cf2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImagePoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
