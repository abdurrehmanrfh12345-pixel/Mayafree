package defpackage;

/* renamed from: fv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4191fv1 implements InterfaceC5444kv1 {
    public final long a;

    public C4191fv1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4191fv1) && this.a == ((C4191fv1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("LockedOut(remainingMs="));
    }
}
