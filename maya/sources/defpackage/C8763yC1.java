package defpackage;

import java.util.List;

/* renamed from: yC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8763yC1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public C8763yC1(String str, String str2, String str3, List list, int i, int i2, int i3, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = j;
    }

    public final int a() {
        if (this.g >= 2) {
            return 3;
        }
        return this.e >= 3 ? 2 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8763yC1)) {
            return false;
        }
        C8763yC1 c8763yC1 = (C8763yC1) obj;
        return TX2.b(this.a, c8763yC1.a) && TX2.b(this.b, c8763yC1.b) && TX2.b(this.c, c8763yC1.c) && TX2.b(this.d, c8763yC1.d) && this.e == c8763yC1.e && this.f == c8763yC1.f && this.g == c8763yC1.g && this.h == c8763yC1.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + IB0.d(this.g, IB0.d(this.f, IB0.d(this.e, AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Procedure(id=");
        sb.append(this.a);
        sb.append(", goalPattern=");
        sb.append(this.b);
        sb.append(", shapeKey=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", successCount=");
        sb.append(this.e);
        sb.append(", failCount=");
        sb.append(this.f);
        sb.append(", consecutiveFails=");
        sb.append(this.g);
        sb.append(", lastUsedAt=");
        return AbstractC5894mj.h(this.h, ")", sb);
    }
}
