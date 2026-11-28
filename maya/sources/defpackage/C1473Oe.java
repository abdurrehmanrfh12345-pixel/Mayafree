package defpackage;

/* renamed from: Oe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1473Oe extends AbstractC8582xT2 {
    public final boolean a;

    public C1473Oe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1473Oe) && this.a == ((C1473Oe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Announce(withheld=" + this.a + ")";
    }
}
