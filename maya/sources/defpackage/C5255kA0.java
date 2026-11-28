package defpackage;

import java.util.List;

/* renamed from: kA0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5255kA0 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;
    public final List e;
    public final String f;
    public final double g;
    public final boolean h;
    public final String i;
    public final String j;

    public C5255kA0(String str, int i, String str2, int i2, List list, String str3, double d, boolean z, String str4, String str5) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = list;
        this.f = str3;
        this.g = d;
        this.h = z;
        this.i = str4;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5255kA0)) {
            return false;
        }
        C5255kA0 c5255kA0 = (C5255kA0) obj;
        return TX2.b(this.a, c5255kA0.a) && this.b == c5255kA0.b && TX2.b(this.c, c5255kA0.c) && this.d == c5255kA0.d && TX2.b(this.e, c5255kA0.e) && TX2.b(this.f, c5255kA0.f) && Double.compare(this.g, c5255kA0.g) == 0 && this.h == c5255kA0.h && TX2.b(this.i, c5255kA0.i) && TX2.b(this.j, c5255kA0.j);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.g(this.g, AbstractC2628Zg2.i(AbstractC8232w42.d(this.e, IB0.d(this.d, AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31), 31), this.f, 31), 31), 31, this.h), this.i, 31);
        String str = this.j;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JobUpdate(jobId=");
        sb.append(this.a);
        sb.append(", seq=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", text=");
        sb.append(this.f);
        sb.append(", tookSec=");
        sb.append(this.g);
        sb.append(", told=");
        sb.append(this.h);
        sb.append(", task=");
        sb.append(this.i);
        sb.append(", toldReq=");
        return AbstractC6454oy.g(sb, this.j, ")");
    }
}
