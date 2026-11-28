package defpackage;

import java.util.List;

/* renamed from: Ci2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0245Ci2 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;

    public C0245Ci2(String str, String str2, String str3, List list, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0245Ci2)) {
            return false;
        }
        C0245Ci2 c0245Ci2 = (C0245Ci2) obj;
        return TX2.b(this.a, c0245Ci2.a) && TX2.b(this.b, c0245Ci2.b) && TX2.b(this.c, c0245Ci2.c) && TX2.b(this.d, c0245Ci2.d) && TX2.b(this.e, c0245Ci2.e) && TX2.b(this.f, c0245Ci2.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC2628Zg2.i(AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Recipe(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", summary=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", afterwards=");
        sb.append(this.e);
        sb.append(", needs=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
