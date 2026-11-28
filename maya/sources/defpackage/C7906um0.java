package defpackage;

/* renamed from: um0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7906um0 extends FT2 {
    public final long a;
    public final String b;

    public C7906um0(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7906um0)) {
            return false;
        }
        C7906um0 c7906um0 = (C7906um0) obj;
        return this.a == c7906um0.a && TX2.b(this.b, c7906um0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FallBack(holdMs=");
        sb.append(this.a);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
