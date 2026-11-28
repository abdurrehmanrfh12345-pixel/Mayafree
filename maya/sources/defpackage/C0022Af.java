package defpackage;

import java.util.List;

/* renamed from: Af, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022Af {
    public final String a;
    public final String b;
    public final List c;

    public C0022Af(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0022Af)) {
            return false;
        }
        C0022Af c0022Af = (C0022Af) obj;
        return TX2.b(this.a, c0022Af.a) && TX2.b(this.b, c0022Af.b) && TX2.b(this.c, c0022Af.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatApp(pkg=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", sendLabels=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
