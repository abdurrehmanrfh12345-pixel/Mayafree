package defpackage;

/* renamed from: xD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8515xD extends AbstractC8856yZ2 {
    public final int a;
    public final int b;

    public C8515xD(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8515xD)) {
            return false;
        }
        C8515xD c8515xD = (C8515xD) obj;
        return this.a == c8515xD.a && this.b == c8515xD.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
