package defpackage;

/* renamed from: wQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8317wQ {
    public final C7817uQ a;
    public final boolean b;
    public final long c;

    public C8317wQ(C7817uQ c7817uQ, boolean z, long j) {
        this.a = c7817uQ;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8317wQ)) {
            return false;
        }
        C8317wQ c8317wQ = (C8317wQ) obj;
        return TX2.b(this.a, c8317wQ.a) && this.b == c8317wQ.b && this.c == c8317wQ.c;
    }

    public final int hashCode() {
        C7817uQ c7817uQ = this.a;
        return Long.hashCode(this.c) + AbstractC2628Zg2.h((c7817uQ == null ? 0 : c7817uQ.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentState(optIn=");
        sb.append(this.a);
        sb.append(", held=");
        sb.append(this.b);
        sb.append(", heldSince=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
