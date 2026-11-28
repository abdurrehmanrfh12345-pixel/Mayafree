package defpackage;

import java.util.List;

/* renamed from: fH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4029fH {
    public final String a;
    public final String b;
    public final List c;

    public C4029fH(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4029fH)) {
            return false;
        }
        C4029fH c4029fH = (C4029fH) obj;
        return TX2.b(this.a, c4029fH.a) && TX2.b(this.b, c4029fH.b) && TX2.b(this.c, c4029fH.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lesson(id=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", steps=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
