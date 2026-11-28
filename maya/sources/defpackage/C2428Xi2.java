package defpackage;

/* renamed from: Xi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2428Xi2 extends WJ2 {
    public final AbstractC2220Vi2 h;

    public C2428Xi2(AbstractC2220Vi2 abstractC2220Vi2) {
        this.h = abstractC2220Vi2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2428Xi2) && TX2.b(this.h, ((C2428Xi2) obj).h);
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return "Gate(outcome=" + this.h + ")";
    }
}
