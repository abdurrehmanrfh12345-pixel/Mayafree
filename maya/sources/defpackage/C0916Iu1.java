package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Iu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0916Iu1 {
    public final String a;
    public final String b;
    public final List c;
    public final int d;
    public final int e;
    public final int f;

    public C0916Iu1(String str, String str2, ArrayList arrayList, int i, int i2, int i3) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0916Iu1)) {
            return false;
        }
        C0916Iu1 c0916Iu1 = (C0916Iu1) obj;
        return TX2.b(this.a, c0916Iu1.a) && TX2.b(this.b, c0916Iu1.b) && TX2.b(this.c, c0916Iu1.c) && this.d == c0916Iu1.d && this.e == c0916Iu1.e && this.f == c0916Iu1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + IB0.d(this.e, IB0.d(this.d, AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoFaces(name=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", sure=");
        sb.append(this.c);
        sb.append(", unsure=");
        sb.append(this.d);
        sb.append(", unknown=");
        sb.append(this.e);
        sb.append(", tooSmall=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
