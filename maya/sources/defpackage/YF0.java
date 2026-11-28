package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class YF0 {
    public final int a;
    public final int b;
    public final List c;

    public YF0(int i, int i2, ArrayList arrayList) {
        this.a = i;
        this.b = i2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YF0)) {
            return false;
        }
        YF0 yf0 = (YF0) obj;
        return this.a == yf0.a && this.b == yf0.b && TX2.b(this.c, yf0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3637di0.i(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scored(points=");
        sb.append(this.a);
        sb.append(", band=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "LOW" : "MEDIUM" : "HIGH");
        sb.append(", reasons=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
