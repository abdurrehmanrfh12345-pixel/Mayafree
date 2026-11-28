package defpackage;

import java.util.List;

/* renamed from: rI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7035rI {
    public final String a;
    public final int b;
    public final int c;
    public final List d;
    public final boolean e;

    public C7035rI(String str, int i, int i2, List list, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = list;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7035rI)) {
            return false;
        }
        C7035rI c7035rI = (C7035rI) obj;
        return TX2.b(this.a, c7035rI.a) && this.b == c7035rI.b && this.c == c7035rI.c && TX2.b(this.d, c7035rI.d) && this.e == c7035rI.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC8232w42.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Map(path=");
        sb.append(this.a);
        sb.append(", lines=");
        sb.append(this.b);
        sb.append(", chars=");
        sb.append(this.c);
        sb.append(", anchors=");
        sb.append(this.d);
        sb.append(", thinned=");
        return YK1.c(sb, this.e, ")");
    }
}
