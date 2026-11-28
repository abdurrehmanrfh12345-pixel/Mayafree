package defpackage;

/* renamed from: Vv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2271Vv1 extends AbstractC6829qS2 {
    public final long a;

    public C2271Vv1(long j) {
        this.a = j;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return "budget_weekly";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2271Vv1) && this.a == ((C2271Vv1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("LimitWeekly(resetsAtMs="));
    }
}
