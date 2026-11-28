package defpackage;

/* renamed from: Rj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1808Rj2 {
    public final C9119zd a;
    public C9119zd b;
    public boolean c = false;
    public C2299Wc1 d = null;

    public C1808Rj2(C9119zd c9119zd, C9119zd c9119zd2) {
        this.a = c9119zd;
        this.b = c9119zd2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1808Rj2)) {
            return false;
        }
        C1808Rj2 c1808Rj2 = (C1808Rj2) obj;
        return TX2.b(this.a, c1808Rj2.a) && TX2.b(this.b, c1808Rj2.b) && this.c == c1808Rj2.c && TX2.b(this.d, c1808Rj2.d);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        C2299Wc1 c2299Wc1 = this.d;
        return h + (c2299Wc1 == null ? 0 : c2299Wc1.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
    }
}
