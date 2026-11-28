package defpackage;

/* renamed from: Xl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2437Xl {
    public static final C2437Xl d = new C2437Xl(0, 0, 0);
    public static final C2437Xl e = new C2437Xl(1, 3, 2);
    public static final C2437Xl f = new C2437Xl(6, 7, 1);
    public static final C2437Xl g = new C2437Xl(6, 6, 1);
    public final int a;
    public final int b;
    public final int c;

    public C2437Xl(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2437Xl)) {
            return false;
        }
        C2437Xl c2437Xl = (C2437Xl) obj;
        return this.a == c2437Xl.a && this.b == c2437Xl.b && this.c == c2437Xl.c;
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderDataSpace{standard=");
        sb.append(this.a);
        sb.append(", transfer=");
        sb.append(this.b);
        sb.append(", range=");
        return AbstractC5894mj.m(sb, this.c, "}");
    }
}
