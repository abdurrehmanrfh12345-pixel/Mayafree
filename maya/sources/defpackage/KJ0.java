package defpackage;

/* loaded from: classes.dex */
public final class KJ0 {
    public final String a;
    public final Integer b;
    public final Long c;

    public KJ0(String str, Integer num, Long l) {
        this.a = str;
        this.b = num;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KJ0)) {
            return false;
        }
        KJ0 kj0 = (KJ0) obj;
        return TX2.b(this.a, kj0.a) && TX2.b(this.b, kj0.b) && TX2.b(this.c, kj0.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.c;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "End(token=" + this.a + ", rc=" + this.b + ", micros=" + this.c + ")";
    }
}
