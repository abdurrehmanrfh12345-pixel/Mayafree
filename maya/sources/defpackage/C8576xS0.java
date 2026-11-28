package defpackage;

/* renamed from: xS0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8576xS0 {
    public final String a;
    public final C9204zy0 b;

    public C8576xS0(String str, C9204zy0 c9204zy0) {
        this.a = str;
        this.b = c9204zy0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8576xS0)) {
            return false;
        }
        C8576xS0 c8576xS0 = (C8576xS0) obj;
        return TX2.b(this.a, c8576xS0.a) && TX2.b(this.b, c8576xS0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }
}
