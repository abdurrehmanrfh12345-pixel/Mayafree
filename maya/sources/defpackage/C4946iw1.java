package defpackage;

/* renamed from: iw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4946iw1 {
    public final String a;
    public final long b;

    public C4946iw1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean a(long j) {
        return this.a.length() > 0 && j < this.b - 60000;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4946iw1)) {
            return false;
        }
        C4946iw1 c4946iw1 = (C4946iw1) obj;
        return TX2.b(this.a, c4946iw1.a) && this.b == c4946iw1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanToken(value=");
        sb.append(this.a);
        sb.append(", expiresAtMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
