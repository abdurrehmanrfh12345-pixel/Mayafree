package defpackage;

/* renamed from: tO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7560tO0 extends AbstractC6217o03 {
    public final int a;

    public C7560tO0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7560tO0) && this.a == ((C7560tO0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Token(token="), this.a, ")");
    }
}
