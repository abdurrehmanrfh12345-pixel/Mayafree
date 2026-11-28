package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: eB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3757eB2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;

    public C3757eB2(int i, String str, String str2, String str3, ArrayList arrayList) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3757eB2)) {
            return false;
        }
        C3757eB2 c3757eB2 = (C3757eB2) obj;
        return this.a == c3757eB2.a && TX2.b(this.b, c3757eB2.b) && TX2.b(this.c, c3757eB2.c) && TX2.b(this.d, c3757eB2.d) && TX2.b(this.e, c3757eB2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebForm(index=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", method=");
        sb.append(this.c);
        sb.append(", role=");
        sb.append(this.d);
        sb.append(", inputs=");
        return AbstractC5894mj.o(sb, this.e, ")");
    }
}
