package defpackage;

/* renamed from: Fe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0538Fe {
    public final C0018Ae a;
    public final long b;
    public final Long c;
    public final boolean d;

    public C0538Fe(C0018Ae c0018Ae, long j, Long l, boolean z) {
        this.a = c0018Ae;
        this.b = j;
        this.c = l;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0538Fe)) {
            return false;
        }
        C0538Fe c0538Fe = (C0538Fe) obj;
        return TX2.b(this.a, c0538Fe.a) && this.b == c0538Fe.b && TX2.b(this.c, c0538Fe.c) && this.d == c0538Fe.d;
    }

    public final int hashCode() {
        int b = YK1.b(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        return Boolean.hashCode(this.d) + ((b + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "Opened(archive=" + this.a + ", openedAtMs=" + this.b + ", backAtMs=" + this.c + ", notified=" + this.d + ")";
    }

    public /* synthetic */ C0538Fe(C0018Ae c0018Ae, long j, boolean z, int i) {
        this(c0018Ae, j, (Long) null, (i & 8) != 0 ? false : z);
    }
}
