package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Ci1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0244Ci1 {
    public final int a;
    public final long b;
    public final int c;
    public final int d;
    public final List e;
    public final boolean f;

    public C0244Ci1(int i, long j, int i2, int i3, ArrayList arrayList, boolean z) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = arrayList;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0244Ci1)) {
            return false;
        }
        C0244Ci1 c0244Ci1 = (C0244Ci1) obj;
        return this.a == c0244Ci1.a && this.b == c0244Ci1.b && this.c == c0244Ci1.c && this.d == c0244Ci1.d && TX2.b(this.e, c0244Ci1.e) && this.f == c0244Ci1.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC8232w42.d(this.e, IB0.d(this.d, IB0.d(this.c, YK1.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Page(headerType=");
        sb.append(this.a);
        sb.append(", granule=");
        sb.append(this.b);
        sb.append(", serial=");
        sb.append(this.c);
        sb.append(", sequence=");
        sb.append(this.d);
        sb.append(", packets=");
        sb.append(this.e);
        sb.append(", crcOk=");
        return YK1.c(sb, this.f, ")");
    }
}
