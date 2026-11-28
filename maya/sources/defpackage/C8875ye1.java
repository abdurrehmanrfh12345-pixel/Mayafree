package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: ye1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8875ye1 extends AbstractC9125ze1 {
    public final String a;
    public final String b;
    public final List c;
    public final List d;

    public C8875ye1(String str, String str2, List list, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8875ye1)) {
            return false;
        }
        C8875ye1 c8875ye1 = (C8875ye1) obj;
        return TX2.b(this.a, c8875ye1.a) && TX2.b(this.b, c8875ye1.b) && TX2.b(this.c, c8875ye1.c) && TX2.b(this.d, c8875ye1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Valid(json=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", steps=");
        sb.append(this.c);
        sb.append(", repairs=");
        return AbstractC5894mj.o(sb, this.d, ")");
    }
}
