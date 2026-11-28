package defpackage;

/* renamed from: jO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5061jO1 {
    public final C8811yO1 a;
    public final long b;
    public final Long c;

    public C5061jO1(C8811yO1 c8811yO1, long j, Long l) {
        this.a = c8811yO1;
        this.b = j;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5061jO1)) {
            return false;
        }
        C5061jO1 c5061jO1 = (C5061jO1) obj;
        return TX2.b(this.a, c5061jO1.a) && this.b == c5061jO1.b && TX2.b(this.c, c5061jO1.c);
    }

    public final int hashCode() {
        int b = YK1.b(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        return b + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Fired(task=" + this.a + ", occurrence=" + this.b + ", armNextAt=" + this.c + ")";
    }
}
