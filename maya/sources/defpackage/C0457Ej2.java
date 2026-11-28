package defpackage;

import java.util.List;

/* renamed from: Ej2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0457Ej2 extends AbstractC3042bK2 {
    public final List b;
    public final EnumC0769Hj2 c;
    public final Integer d;

    public C0457Ej2(List list, EnumC0769Hj2 enumC0769Hj2, Integer num) {
        this.b = list;
        this.c = enumC0769Hj2;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0457Ej2)) {
            return false;
        }
        C0457Ej2 c0457Ej2 = (C0457Ej2) obj;
        return TX2.b(this.b, c0457Ej2.b) && this.c == c0457Ej2.c && TX2.b(this.d, c0457Ej2.d);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        Integer num = this.d;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Alive(pids=" + this.b + ", port=" + this.c + ", shellExit=" + this.d + ")";
    }
}
