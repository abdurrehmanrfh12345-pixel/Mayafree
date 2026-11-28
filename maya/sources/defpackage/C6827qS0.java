package defpackage;

/* renamed from: qS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6827qS0 extends AbstractC8966z03 {
    public final String b;
    public final AbstractC4100fY2 c;
    public final Integer d;

    public C6827qS0(String str, AbstractC4100fY2 abstractC4100fY2, Integer num) {
        this.b = str;
        this.c = abstractC4100fY2;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6827qS0)) {
            return false;
        }
        C6827qS0 c6827qS0 = (C6827qS0) obj;
        return TX2.b(this.b, c6827qS0.b) && TX2.b(this.c, c6827qS0.c) && TX2.b(this.d, c6827qS0.d);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        Integer num = this.d;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Answer(game=" + this.b + ", reply=" + this.c + ", size=" + this.d + ")";
    }
}
