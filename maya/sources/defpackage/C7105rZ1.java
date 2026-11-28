package defpackage;

import java.util.List;

/* renamed from: rZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7105rZ1 implements InterfaceC7355sZ1 {
    public final String a;
    public final List b;
    public final String c;

    public C7105rZ1(String str, String str2, List list) {
        this.a = str;
        this.b = list;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7105rZ1)) {
            return false;
        }
        C7105rZ1 c7105rZ1 = (C7105rZ1) obj;
        return TX2.b(this.a, c7105rZ1.a) && TX2.b(this.b, c7105rZ1.b) && TX2.b(this.c, c7105rZ1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rows(collection=");
        sb.append(this.a);
        sb.append(", rows=");
        sb.append(this.b);
        sb.append(", next=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
