package defpackage;

/* renamed from: va2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8110va2 implements InterfaceC8360wa2 {
    public final long a;

    public C8110va2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8110va2) && this.a == ((C8110va2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Unreadable(atMs="));
    }
}
