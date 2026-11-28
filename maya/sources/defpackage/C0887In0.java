package defpackage;

/* renamed from: In0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0887In0 implements InterfaceC1199Ln0 {
    public final int a;

    public C0887In0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0887In0) && this.a == ((C0887In0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
