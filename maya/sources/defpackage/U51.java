package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class U51 {
    public final String a;
    public final List b;
    public final int c;
    public final int d;
    public final String e;

    public U51(int i, int i2, String str, String str2, List list) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U51)) {
            return false;
        }
        U51 u51 = (U51) obj;
        return TX2.b(this.a, u51.a) && TX2.b(this.b, u51.b) && this.c == u51.c && this.d == u51.d && TX2.b(this.e, u51.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + IB0.d(this.d, IB0.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(state=");
        sb.append(this.a);
        sb.append(", offers=");
        sb.append(this.b);
        sb.append(", maxSites=");
        sb.append(this.c);
        sb.append(", dbMb=");
        sb.append(this.d);
        sb.append(", buyUrl=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
