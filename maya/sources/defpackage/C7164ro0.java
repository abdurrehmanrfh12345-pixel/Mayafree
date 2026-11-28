package defpackage;

import java.util.List;

/* renamed from: ro0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7164ro0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final boolean f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final String j;

    public C7164ro0(String str, String str2, String str3, String str4, C5040jJ0 c5040jJ0, boolean z, int i, boolean z2, boolean z3, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = c5040jJ0;
        this.f = z;
        this.g = i;
        this.h = z2;
        this.i = z3;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7164ro0)) {
            return false;
        }
        C7164ro0 c7164ro0 = (C7164ro0) obj;
        return TX2.b(this.a, c7164ro0.a) && TX2.b(this.b, c7164ro0.b) && TX2.b(this.c, c7164ro0.c) && TX2.b(this.d, c7164ro0.d) && TX2.b(this.e, c7164ro0.e) && this.f == c7164ro0.f && this.g == c7164ro0.g && this.h == c7164ro0.h && this.i == c7164ro0.i && TX2.b(this.j, c7164ro0.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.g, AbstractC2628Zg2.h(AbstractC8232w42.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31, this.f), 31), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeInfo(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", firmware=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", channels=");
        sb.append(this.e);
        sb.append(", cloudConnected=");
        sb.append(this.f);
        sb.append(", protocol=");
        sb.append(this.g);
        sb.append(", passwordDefault=");
        sb.append(this.h);
        sb.append(", member=");
        sb.append(this.i);
        sb.append(", bleAddress=");
        return AbstractC6454oy.g(sb, this.j, ")");
    }
}
