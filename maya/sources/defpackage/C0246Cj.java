package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Cj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0246Cj {
    public final List a;
    public final long b;
    public final long c;

    public C0246Cj(ArrayList arrayList, long j, long j2) {
        this.a = arrayList;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0246Cj)) {
            return false;
        }
        C0246Cj c0246Cj = (C0246Cj) obj;
        return TX2.b(this.a, c0246Cj.a) && this.b == c0246Cj.b && this.c == c0246Cj.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(texts=");
        sb.append(this.a);
        sb.append(", firstAt=");
        sb.append(this.b);
        sb.append(", lastAt=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
