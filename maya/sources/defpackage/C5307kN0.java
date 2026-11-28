package defpackage;

/* renamed from: kN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5307kN0 {
    public final int a;
    public final int b;
    public final boolean c;

    public C5307kN0(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        if (z) {
            return;
        }
        if (i2 < 0 || i2 >= 4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5307kN0)) {
            return false;
        }
        C5307kN0 c5307kN0 = (C5307kN0) obj;
        return this.a == c5307kN0.a && this.b == c5307kN0.b && this.c == c5307kN0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoMove(roll=");
        sb.append(this.a);
        sb.append(", token=");
        sb.append(this.b);
        sb.append(", pass=");
        return YK1.c(sb, this.c, ")");
    }
}
