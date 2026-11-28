package defpackage;

/* renamed from: vd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8120vd0 implements InterfaceC8370wd0 {
    public final C6121nd0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public C8120vd0(C6121nd0 c6121nd0, int i, int i2, int i3, int i4) {
        this.a = c6121nd0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8120vd0)) {
            return false;
        }
        C8120vd0 c8120vd0 = (C8120vd0) obj;
        return TX2.b(this.a, c8120vd0.a) && this.b == c8120vd0.b && this.c == c8120vd0.c && this.d == c8120vd0.d && this.e == c8120vd0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(req=");
        sb.append(this.a);
        sb.append(", done=");
        sb.append(this.b);
        sb.append(", total=");
        sb.append(this.c);
        sb.append(", found=");
        sb.append(this.d);
        sb.append(", inAlbum=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
