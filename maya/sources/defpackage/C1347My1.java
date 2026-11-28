package defpackage;

/* renamed from: My1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1347My1 extends MS2 {
    public final String b;
    public final Integer c;

    public C1347My1(String str, Integer num) {
        this.b = str;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1347My1)) {
            return false;
        }
        C1347My1 c1347My1 = (C1347My1) obj;
        return TX2.b(this.b, c1347My1.b) && TX2.b(this.c, c1347My1.c);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        Integer num = this.c;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "QueueTimeout(game=" + this.b + ", size=" + this.c + ")";
    }
}
