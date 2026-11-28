package defpackage;

/* renamed from: Ot1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1535Ot1 extends AbstractC1847Rt1 {
    public final int a;

    public C1535Ot1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1535Ot1) && this.a == ((C1535Ot1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Failed(code="), this.a, ")");
    }
}
