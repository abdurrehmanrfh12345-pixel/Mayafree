package defpackage;

/* renamed from: oB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6260oB1 {
    public final String a;
    public final Long b;

    public C6260oB1(String str, Long l) {
        this.a = str;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6260oB1)) {
            return false;
        }
        C6260oB1 c6260oB1 = (C6260oB1) obj;
        return TX2.b(this.a, c6260oB1.a) && TX2.b(this.b, c6260oB1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.a + ", value=" + this.b + ')';
    }
}
