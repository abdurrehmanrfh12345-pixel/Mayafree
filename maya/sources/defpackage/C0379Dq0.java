package defpackage;

/* renamed from: Dq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0379Dq0 {
    public final String a;
    public final boolean b;
    public final int c;

    public C0379Dq0(String str, int i, boolean z) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0379Dq0)) {
            return false;
        }
        C0379Dq0 c0379Dq0 = (C0379Dq0) obj;
        return TX2.b(this.a, c0379Dq0.a) && this.b == c0379Dq0.b && this.c == c0379Dq0.c;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
        int i = this.c;
        return h + (i == 0 ? 0 : AbstractC8195vw.C(i));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sub(id=");
        sb.append(this.a);
        sb.append(", online=");
        sb.append(this.b);
        sb.append(", refused=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? "null" : "UNKNOWN" : "KEY");
        sb.append(")");
        return sb.toString();
    }
}
