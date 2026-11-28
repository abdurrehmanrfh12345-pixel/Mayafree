package defpackage;

import java.util.List;

/* renamed from: jN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5057jN1 {
    public final int a;
    public final List b;
    public final long c;

    public C5057jN1(int i, long j, List list) {
        this.a = i;
        this.b = list;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5057jN1)) {
            return false;
        }
        C5057jN1 c5057jN1 = (C5057jN1) obj;
        return this.a == c5057jN1.a && TX2.b(this.b, c5057jN1.b) && this.c == c5057jN1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC8232w42.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedSnakes(players=");
        sb.append(this.a);
        sb.append(", rolls=");
        sb.append(this.b);
        sb.append(", startedAt=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
