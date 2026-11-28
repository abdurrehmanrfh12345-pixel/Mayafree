package defpackage;

/* renamed from: yV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8838yV0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;

    public /* synthetic */ C8838yV0(int i, int i2, String str, String str2, boolean z) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (String) null, (i2 & 8) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z);
    }

    public static C8838yV0 a(C8838yV0 c8838yV0, String str, String str2, boolean z, int i, String str3, int i2) {
        if ((i2 & 1) != 0) {
            str = c8838yV0.a;
        }
        String str4 = str;
        if ((i2 & 2) != 0) {
            str2 = c8838yV0.b;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            z = c8838yV0.c;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            i = c8838yV0.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str3 = c8838yV0.e;
        }
        c8838yV0.getClass();
        return new C8838yV0(str4, str5, str3, i3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8838yV0)) {
            return false;
        }
        C8838yV0 c8838yV0 = (C8838yV0) obj;
        return TX2.b(this.a, c8838yV0.a) && TX2.b(this.b, c8838yV0.b) && this.c == c8838yV0.c && this.d == c8838yV0.d && TX2.b(this.e, c8838yV0.e);
    }

    public final int hashCode() {
        int d = IB0.d(this.d, AbstractC2628Zg2.h(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31, this.c), 31);
        String str = this.e;
        return d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(url=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", loading=");
        sb.append(this.c);
        sb.append(", progress=");
        sb.append(this.d);
        sb.append(", error=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }

    public C8838yV0(String str, String str2, String str3, int i, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
    }
}
