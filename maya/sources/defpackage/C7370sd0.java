package defpackage;

/* renamed from: sd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7370sd0 implements InterfaceC8370wd0 {
    public final C6121nd0 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public C7370sd0(C6121nd0 c6121nd0, int i, int i2, int i3, boolean z) {
        this.a = c6121nd0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7370sd0)) {
            return false;
        }
        C7370sd0 c7370sd0 = (C7370sd0) obj;
        return TX2.b(this.a, c7370sd0.a) && this.b == c7370sd0.b && this.c == c7370sd0.c && this.d == c7370sd0.d && this.e == c7370sd0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(req=");
        sb.append(this.a);
        sb.append(", scanned=");
        sb.append(this.b);
        sb.append(", found=");
        sb.append(this.c);
        sb.append(", inAlbum=");
        sb.append(this.d);
        sb.append(", copyFailed=");
        return YK1.c(sb, this.e, ")");
    }
}
