package defpackage;

/* renamed from: nv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6192nv {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;

    public C6192nv(Object obj, String str, String str2, String str3, int i, int i2, boolean z) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = i2;
        this.g = z;
    }

    public static C6192nv a(C6192nv c6192nv, Object obj, String str, String str2, String str3, int i, int i2, boolean z, int i3) {
        Object obj2 = (i3 & 1) != 0 ? c6192nv.a : obj;
        String str4 = (i3 & 2) != 0 ? c6192nv.b : str;
        String str5 = (i3 & 4) != 0 ? c6192nv.c : str2;
        String str6 = (i3 & 8) != 0 ? c6192nv.d : str3;
        int i4 = (i3 & 16) != 0 ? c6192nv.e : i;
        int i5 = (i3 & 32) != 0 ? c6192nv.f : i2;
        boolean z2 = (i3 & 64) != 0 ? c6192nv.g : z;
        c6192nv.getClass();
        return new C6192nv(obj2, str4, str5, str6, i4, i5, z2);
    }

    public final boolean b() {
        return this.e >= 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6192nv)) {
            return false;
        }
        C6192nv c6192nv = (C6192nv) obj;
        return TX2.b(this.a, c6192nv.a) && TX2.b(this.b, c6192nv.b) && TX2.b(this.c, c6192nv.c) && TX2.b(this.d, c6192nv.d) && this.e == c6192nv.e && this.f == c6192nv.f && this.g == c6192nv.g;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.g) + IB0.d(this.f, IB0.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallPeer(device=");
        sb.append(this.a);
        sb.append(", voice=");
        sb.append(this.b);
        sb.append(", speaker=");
        sb.append(this.c);
        sb.append(", brain=");
        sb.append(this.d);
        sb.append(", proto=");
        sb.append(this.e);
        sb.append(", hbSec=");
        sb.append(this.f);
        sb.append(", linePartial=");
        return YK1.c(sb, this.g, ")");
    }
}
