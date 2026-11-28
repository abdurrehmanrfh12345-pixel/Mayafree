package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: x42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8482x42 {
    public final A42 a;
    public final List b;
    public final boolean c;

    public C8482x42(A42 a42, ArrayList arrayList, boolean z) {
        this.a = a42;
        this.b = arrayList;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8482x42)) {
            return false;
        }
        C8482x42 c8482x42 = (C8482x42) obj;
        return TX2.b(this.a, c8482x42.a) && TX2.b(this.b, c8482x42.b) && this.c == c8482x42.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Replayed(state=");
        sb.append(this.a);
        sb.append(", steps=");
        sb.append(this.b);
        sb.append(", ok=");
        return YK1.c(sb, this.c, ")");
    }
}
