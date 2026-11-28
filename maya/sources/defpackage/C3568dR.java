package defpackage;

/* renamed from: dR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3568dR extends AbstractC4320gR {
    public final C3067bR a;
    public final float b;

    public C3568dR(C3067bR c3067bR, float f) {
        this.a = c3067bR;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3568dR)) {
            return false;
        }
        C3568dR c3568dR = (C3568dR) obj;
        return TX2.b(this.a, c3568dR.a) && Float.compare(this.b, c3568dR.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Match(contact=" + this.a + ", score=" + this.b + ")";
    }
}
