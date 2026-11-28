package defpackage;

/* renamed from: dB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3505dB0 {
    public final EnumC3254cB0 a;
    public final int b;
    public final String c;

    public C3505dB0(EnumC3254cB0 enumC3254cB0, int i, String str) {
        this.a = enumC3254cB0;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3505dB0)) {
            return false;
        }
        C3505dB0 c3505dB0 = (C3505dB0) obj;
        return this.a == c3505dB0.a && this.b == c3505dB0.b && TX2.b(this.c, c3505dB0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(key=");
        sb.append(this.a);
        sb.append(", times=");
        sb.append(this.b);
        sb.append(", said=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
