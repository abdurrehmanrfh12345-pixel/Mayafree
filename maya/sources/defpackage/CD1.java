package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class CD1 {
    public final String a;
    public final ED1 b;
    public final boolean c;
    public final List d;
    public final int e;

    public CD1(String str, ED1 ed1, boolean z, ArrayList arrayList, int i) {
        this.a = str;
        this.b = ed1;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CD1)) {
            return false;
        }
        CD1 cd1 = (CD1) obj;
        return TX2.b(this.a, cd1.a) && TX2.b(this.b, cd1.b) && this.c == cd1.c && TX2.b(this.d, cd1.d) && this.e == cd1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC8232w42.d(this.d, AbstractC2628Zg2.h((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Built(text=");
        sb.append(this.a);
        sb.append(", epoch=");
        sb.append(this.b);
        sb.append(", rebuilt=");
        sb.append(this.c);
        sb.append(", included=");
        sb.append(this.d);
        sb.append(", overflow=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
