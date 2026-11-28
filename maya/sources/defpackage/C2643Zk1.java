package defpackage;

/* renamed from: Zk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2643Zk1 implements InterfaceC2898al1 {
    public final long a;

    public C2643Zk1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2643Zk1) && this.a == ((C2643Zk1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Verified(bytes="));
    }
}
