package defpackage;

/* renamed from: Tv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2063Tv1 extends AbstractC6829qS2 {
    public final long a;

    public C2063Tv1(long j) {
        this.a = j;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return "plan_expired";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2063Tv1) && this.a == ((C2063Tv1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Expired(untilMs="));
    }
}
