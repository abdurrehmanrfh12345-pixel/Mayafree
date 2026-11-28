package defpackage;

import org.json.JSONObject;

/* renamed from: tv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7693tv1 {
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public /* synthetic */ C7693tv1() {
        this(0, 0L, 0L, 0L, 0L);
    }

    public final String a() {
        return new JSONObject().put("f", this.a).put("w", this.b).put("sw", this.c).put("se", this.d).put("b", this.e).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7693tv1)) {
            return false;
        }
        C7693tv1 c7693tv1 = (C7693tv1) obj;
        return this.a == c7693tv1.a && this.b == c7693tv1.b && this.c == c7693tv1.c && this.d == c7693tv1.d && this.e == c7693tv1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(failures=");
        sb.append(this.a);
        sb.append(", waitMs=");
        sb.append(this.b);
        sb.append(", startWall=");
        sb.append(this.c);
        sb.append(", startElapsed=");
        sb.append(this.d);
        sb.append(", boot=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }

    public C7693tv1(int i, long j, long j2, long j3, long j4) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
    }
}
