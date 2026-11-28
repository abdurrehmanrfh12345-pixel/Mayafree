package defpackage;

/* renamed from: Ki, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1074Ki {
    public final String a;
    public final int b;

    public C1074Ki(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1074Ki)) {
            return false;
        }
        C1074Ki c1074Ki = (C1074Ki) obj;
        return TX2.b(this.a, c1074Ki.a) && this.b == c1074Ki.b;
    }

    public final int hashCode() {
        String str = this.a;
        return AbstractC8195vw.C(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Read(text=" + this.a + ", source=" + AbstractC4244g8.v(this.b) + ")";
    }
}
