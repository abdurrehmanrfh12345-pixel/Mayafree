package defpackage;

/* renamed from: Wd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2304Wd2 extends AbstractC2871ae2 {
    public final EnumC6462p a;
    public final boolean b;
    public final String c;

    public C2304Wd2(EnumC6462p enumC6462p, boolean z, String str) {
        this.a = enumC6462p;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2304Wd2)) {
            return false;
        }
        C2304Wd2 c2304Wd2 = (C2304Wd2) obj;
        return this.a == c2304Wd2.a && this.b == c2304Wd2.b && TX2.b(this.c, c2304Wd2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NeedsAccessibility(state=");
        sb.append(this.a);
        sb.append(", panelOpen=");
        sb.append(this.b);
        sb.append(", hint=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
