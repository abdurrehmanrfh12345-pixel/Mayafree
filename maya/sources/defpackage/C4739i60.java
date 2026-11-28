package defpackage;

/* renamed from: i60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4739i60 {
    public final long a;
    public final long b;

    public C4739i60(long j, long j2) {
        if (j2 == 0) {
            this.a = 0L;
            this.b = 1L;
        } else {
            this.a = j;
            this.b = j2;
        }
    }

    public final String toString() {
        return this.a + "/" + this.b;
    }
}
