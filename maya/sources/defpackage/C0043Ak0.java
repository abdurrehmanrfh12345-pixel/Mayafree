package defpackage;

/* renamed from: Ak0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0043Ak0 extends AbstractC0459Ek0 {
    public final int a;

    public C0043Ak0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0043Ak0) && this.a == ((C0043Ak0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Downloading(pct="), this.a, ")");
    }
}
