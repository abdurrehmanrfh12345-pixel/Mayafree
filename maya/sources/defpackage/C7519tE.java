package defpackage;

/* renamed from: tE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7519tE extends AbstractC7769uE {
    public final int a;

    public C7519tE(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7519tE) && this.a == ((C7519tE) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC6454oy.q(this.a) + ")";
    }
}
