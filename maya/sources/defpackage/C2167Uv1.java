package defpackage;

/* renamed from: Uv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2167Uv1 extends AbstractC6829qS2 {
    public final long a;

    public C2167Uv1(long j) {
        this.a = j;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return "budget_daily";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2167Uv1) && this.a == ((C2167Uv1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("LimitDaily(resetsAtMs="));
    }
}
