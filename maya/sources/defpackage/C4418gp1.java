package defpackage;

/* renamed from: gp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4418gp1 implements InterfaceC4669hp1 {
    public final long a;

    public C4418gp1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4418gp1) && this.a == ((C4418gp1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Ok(plainSize="));
    }
}
