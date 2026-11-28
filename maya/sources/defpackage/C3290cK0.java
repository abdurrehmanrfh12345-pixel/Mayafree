package defpackage;

import java.util.Map;

/* renamed from: cK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3290cK0 {
    public final int a;
    public final int b;
    public final long c;
    public final YJ0 d;
    public final YJ0 e;
    public final Map f;

    public C3290cK0(int i, int i2, long j, YJ0 yj0, YJ0 yj02, Map map) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = yj0;
        this.e = yj02;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3290cK0)) {
            return false;
        }
        C3290cK0 c3290cK0 = (C3290cK0) obj;
        return this.a == c3290cK0.a && this.b == c3290cK0.b && this.c == c3290cK0.c && this.d == c3290cK0.d && this.e == c3290cK0.e && TX2.b(this.f, c3290cK0.f);
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + YK1.b(this.c, IB0.d(this.b, AbstractC8195vw.C(this.a) * 31, 31), 31)) * 31;
        YJ0 yj0 = this.e;
        return this.f.hashCode() + ((hashCode + (yj0 == null ? 0 : yj0.hashCode())) * 31);
    }

    public final String toString() {
        return "Config(fallback=" + IB0.s(this.a) + ", after=" + this.b + ", holdMs=" + this.c + ", backup=" + this.d + ", primary=" + this.e + ", models=" + this.f + ")";
    }
}
