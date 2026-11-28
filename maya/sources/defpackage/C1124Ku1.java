package defpackage;

/* renamed from: Ku1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1124Ku1 {
    public final C1227Lu1 a;
    public final int b;
    public final int c;
    public final String d;

    public C1124Ku1(C1227Lu1 c1227Lu1, int i, int i2, String str) {
        this.a = c1227Lu1;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1124Ku1)) {
            return false;
        }
        C1124Ku1 c1124Ku1 = (C1124Ku1) obj;
        return TX2.b(this.a, c1124Ku1.a) && this.b == c1124Ku1.b && this.c == c1124Ku1.c && TX2.b(this.d, c1124Ku1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sent(who=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", failed=");
        sb.append(this.c);
        sb.append(", firstError=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
