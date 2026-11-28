package defpackage;

/* renamed from: ql1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6904ql1 implements InterfaceC7403sl1 {
    public final long a;

    public C6904ql1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6904ql1) && this.a == ((C6904ql1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Ready(bytes="));
    }
}
