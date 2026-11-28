package defpackage;

import java.util.List;

/* renamed from: o91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6252o91 {
    public final String a;
    public final boolean b;
    public final List c;
    public final long d;
    public final long e;
    public final String f;
    public final boolean g;

    public C6252o91(String str, boolean z, List list, long j, long j2, String str2, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = j;
        this.e = j2;
        this.f = str2;
        this.g = z2;
    }

    public static C6252o91 a(C6252o91 c6252o91, String str, List list, long j, boolean z, int i) {
        return new C6252o91((i & 1) != 0 ? c6252o91.a : str, c6252o91.b, list, c6252o91.d, j, c6252o91.f, (i & 64) != 0 ? c6252o91.g : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6252o91)) {
            return false;
        }
        C6252o91 c6252o91 = (C6252o91) obj;
        return TX2.b(this.a, c6252o91.a) && this.b == c6252o91.b && TX2.b(this.c, c6252o91.c) && this.d == c6252o91.d && this.e == c6252o91.e && TX2.b(this.f, c6252o91.f) && this.g == c6252o91.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC2628Zg2.i(YK1.b(this.e, YK1.b(this.d, AbstractC8232w42.d(this.c, AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31), 31), 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(sender=");
        sb.append(this.a);
        sb.append(", business=");
        sb.append(this.b);
        sb.append(", texts=");
        sb.append(this.c);
        sb.append(", firstAt=");
        sb.append(this.d);
        sb.append(", lastAt=");
        sb.append(this.e);
        sb.append(", app=");
        sb.append(this.f);
        sb.append(", withheld=");
        return YK1.c(sb, this.g, ")");
    }
}
