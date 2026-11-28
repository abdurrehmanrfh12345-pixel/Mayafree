package defpackage;

import java.util.List;

/* renamed from: o02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6216o02 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final List e;

    public C6216o02(int i, int i2, String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = list;
    }

    public final String a() {
        return this.c + "x" + this.d;
    }

    public final double b() {
        return this.c / this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6216o02)) {
            return false;
        }
        C6216o02 c6216o02 = (C6216o02) obj;
        return TX2.b(this.a, c6216o02.a) && TX2.b(this.b, c6216o02.b) && this.c == c6216o02.c && this.d == c6216o02.d && TX2.b(this.e, c6216o02.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + IB0.d(this.d, IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SizeSpec(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", aliases=");
        return AbstractC5894mj.o(sb, this.e, ")");
    }

    public /* synthetic */ C6216o02(int i, int i2, String str, String str2) {
        this(i, i2, str, str2, H30.N);
    }
}
