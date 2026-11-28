package defpackage;

/* renamed from: Ck0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0251Ck0 extends AbstractC0459Ek0 {
    public final long a;
    public final boolean b;

    public C0251Ck0(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0251Ck0)) {
            return false;
        }
        C0251Ck0 c0251Ck0 = (C0251Ck0) obj;
        return this.a == c0251Ck0.a && this.b == c0251Ck0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Installed(bytes=" + this.a + ", bundled=" + this.b + ")";
    }
}
