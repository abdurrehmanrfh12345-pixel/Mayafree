package defpackage;

import java.util.Map;

/* renamed from: Fz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0624Fz1 {
    public final Integer a;
    public final Integer b;
    public final Map c;
    public final Map d;

    public C0624Fz1(Integer num, Integer num2, Map map, Map map2) {
        this.a = num;
        this.b = num2;
        this.c = map;
        this.d = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0624Fz1)) {
            return false;
        }
        C0624Fz1 c0624Fz1 = (C0624Fz1) obj;
        return TX2.b(this.a, c0624Fz1.a) && TX2.b(this.b, c0624Fz1.b) && TX2.b(this.c, c0624Fz1.c) && TX2.b(this.d, c0624Fz1.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PlayStats(online=" + this.a + ", playing=" + this.b + ", queued=" + this.c + ", queued4=" + this.d + ")";
    }
}
