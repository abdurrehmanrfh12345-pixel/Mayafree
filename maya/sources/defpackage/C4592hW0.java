package defpackage;

/* renamed from: hW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4592hW0 {
    public final int a;
    public final Integer b;

    public C4592hW0(int i, Integer num) {
        this.a = i;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4592hW0)) {
            return false;
        }
        C4592hW0 c4592hW0 = (C4592hW0) obj;
        return this.a == c4592hW0.a && TX2.b(this.b, c4592hW0.b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Recordings(total=" + this.a + ", unsilenced=" + this.b + ")";
    }
}
