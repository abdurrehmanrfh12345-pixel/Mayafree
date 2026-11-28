package defpackage;

import java.util.List;

/* renamed from: ut1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7935ut1 {
    public final EnumC0392Dt1 a;
    public final String b;
    public final int c;
    public final List d;
    public final String e;

    public C7935ut1(EnumC0392Dt1 enumC0392Dt1, String str, int i, List list, String str2) {
        this.a = enumC0392Dt1;
        this.b = str;
        this.c = i;
        this.d = list;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7935ut1)) {
            return false;
        }
        C7935ut1 c7935ut1 = (C7935ut1) obj;
        return this.a == c7935ut1.a && TX2.b(this.b, c7935ut1.b) && this.c == c7935ut1.c && TX2.b(this.d, c7935ut1.d) && TX2.b(this.e, c7935ut1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC8232w42.d(this.d, AbstractC3637di0.i(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Persona(id=");
        sb.append(this.a);
        sb.append(", displayName=");
        sb.append(this.b);
        sb.append(", gender=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? "null" : "MASCULINE" : "FEMININE");
        sb.append(", aliases=");
        sb.append(this.d);
        sb.append(", blurb=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
