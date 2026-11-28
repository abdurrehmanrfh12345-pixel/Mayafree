package defpackage;

/* renamed from: Ke, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1058Ke {
    public final long a;
    public final long b;

    public C1058Ke(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1058Ke)) {
            return false;
        }
        C1058Ke c1058Ke = (C1058Ke) obj;
        return this.a == c1058Ke.a && this.b == c1058Ke.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Present(versionCode=");
        sb.append(this.a);
        sb.append(", lastUpdateMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
