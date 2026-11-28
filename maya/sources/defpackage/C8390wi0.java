package defpackage;

/* renamed from: wi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8390wi0 {
    public final boolean a;
    public final long b;

    public C8390wi0(long j, boolean z) {
        this.a = z;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8390wi0)) {
            return false;
        }
        C8390wi0 c8390wi0 = (C8390wi0) obj;
        return this.a == c8390wi0.a && this.b == c8390wi0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GiftTurn(task=" + this.a + ", talkMs=" + this.b + ")";
    }
}
