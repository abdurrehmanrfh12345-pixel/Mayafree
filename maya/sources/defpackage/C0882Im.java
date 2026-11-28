package defpackage;

/* renamed from: Im, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0882Im implements InterfaceC1090Km {
    public final int a;
    public final int b;
    public final String c;
    public final int d;

    public C0882Im(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0882Im)) {
            return false;
        }
        C0882Im c0882Im = (C0882Im) obj;
        return this.a == c0882Im.a && this.b == c0882Im.b && TX2.b(this.c, c0882Im.c) && this.d == c0882Im.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC2628Zg2.i(IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(done=");
        sb.append(this.a);
        sb.append(", total=");
        sb.append(this.b);
        sb.append(", clip=");
        sb.append(this.c);
        sb.append(", percent=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
