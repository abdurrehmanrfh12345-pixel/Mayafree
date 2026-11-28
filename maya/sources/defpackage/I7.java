package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class I7 extends J7 {
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    public I7(String str, ArrayList arrayList, String str2, String str3) {
        this.a = str;
        this.b = arrayList;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I7)) {
            return false;
        }
        I7 i7 = (I7) obj;
        return TX2.b(this.a, i7.a) && TX2.b(this.b, i7.b) && TX2.b(this.c, i7.c) && TX2.b(this.d, i7.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reply(text=");
        sb.append(this.a);
        sb.append(", calls=");
        sb.append(this.b);
        sb.append(", finish=");
        sb.append(this.c);
        sb.append(", served=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
