package defpackage;

/* renamed from: qE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6772qE1 {
    public final long a;
    public final boolean b;

    public C6772qE1(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6772qE1)) {
            return false;
        }
        C6772qE1 c6772qE1 = (C6772qE1) obj;
        return this.a == c6772qE1.a && this.b == c6772qE1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Verdict(cooldownMs=" + this.a + ", daily=" + this.b + ")";
    }
}
