package defpackage;

/* renamed from: wS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8326wS0 extends AbstractC8966z03 {
    public final String b;
    public final Integer c;

    public C8326wS0(String str, Integer num) {
        this.b = str;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8326wS0)) {
            return false;
        }
        C8326wS0 c8326wS0 = (C8326wS0) obj;
        return TX2.b(this.b, c8326wS0.b) && TX2.b(this.c, c8326wS0.c);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        Integer num = this.c;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Timeout(game=" + this.b + ", size=" + this.c + ")";
    }
}
