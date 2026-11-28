package defpackage;

/* renamed from: Sv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1959Sv1 extends AbstractC6829qS2 {
    public final int a;

    public C1959Sv1(int i) {
        this.a = i;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return "plan_busy";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1959Sv1) && this.a == ((C1959Sv1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Busy(retryAfterS="), this.a, ")");
    }
}
