package defpackage;

/* renamed from: Kx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1134Kx {
    public final boolean a;
    public final String b;
    public final String c;

    public C1134Kx(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134Kx)) {
            return false;
        }
        C1134Kx c1134Kx = (C1134Kx) obj;
        return this.a == c1134Kx.a && TX2.b(this.b, c1134Kx.b) && TX2.b(this.c, c1134Kx.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaptureResult(success=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", uri=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
