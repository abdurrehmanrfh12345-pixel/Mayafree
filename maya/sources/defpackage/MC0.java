package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class MC0 {
    public final List a;
    public final List b;
    public final List c;
    public final int d;
    public final int e;
    public final String f;
    public final boolean g;
    public final String h;

    public MC0(List list, List list2, List list3, int i, int i2, String str, boolean z, String str2) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = i;
        this.e = i2;
        this.f = str;
        this.g = z;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MC0)) {
            return false;
        }
        MC0 mc0 = (MC0) obj;
        return TX2.b(this.a, mc0.a) && TX2.b(this.b, mc0.b) && TX2.b(this.c, mc0.c) && this.d == mc0.d && this.e == mc0.e && TX2.b(this.f, mc0.f) && this.g == mc0.g && TX2.b(this.h, mc0.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.i(IB0.d(this.e, IB0.d(this.d, AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), this.f, 31), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Parsed(rows=");
        sb.append(this.a);
        sb.append(", mapped=");
        sb.append(this.b);
        sb.append(", ignored=");
        sb.append(this.c);
        sb.append(", badLines=");
        sb.append(this.d);
        sb.append(", badCells=");
        sb.append(this.e);
        sb.append(", header=");
        sb.append(this.f);
        sb.append(", truncated=");
        sb.append(this.g);
        sb.append(", problem=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}
