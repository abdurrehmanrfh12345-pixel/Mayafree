package defpackage;

/* renamed from: Wp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2350Wp0 implements InterfaceC3418cq0 {
    public final int a;

    public C2350Wp0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2350Wp0) && this.a == ((C2350Wp0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
