package defpackage;

/* renamed from: cx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3447cx1 {
    public final AbstractC4701hx1 a;
    public final String b;

    public C3447cx1(AbstractC4701hx1 abstractC4701hx1, String str) {
        this.a = abstractC4701hx1;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3447cx1)) {
            return false;
        }
        C3447cx1 c3447cx1 = (C3447cx1) obj;
        return TX2.b(this.a, c3447cx1.a) && TX2.b(this.b, c3447cx1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Opened(reply=" + this.a + ", room=" + this.b + ")";
    }
}
