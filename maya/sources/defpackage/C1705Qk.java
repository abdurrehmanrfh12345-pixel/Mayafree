package defpackage;

/* renamed from: Qk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1705Qk {
    public final int a;
    public final long b;

    public C1705Qk(int i, long j) {
        if (i == 0) {
            throw new NullPointerException("Null status");
        }
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1705Qk)) {
            return false;
        }
        C1705Qk c1705Qk = (C1705Qk) obj;
        return AbstractC8195vw.a(this.a, c1705Qk.a) && this.b == c1705Qk.b;
    }

    public final int hashCode() {
        int C = (AbstractC8195vw.C(this.a) ^ 1000003) * 1000003;
        long j = this.b;
        return C ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return AbstractC5894mj.h(this.b, "}", sb);
    }
}
