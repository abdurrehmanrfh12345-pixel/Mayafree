package defpackage;

/* renamed from: rl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7153rl1 implements InterfaceC7403sl1 {
    public final long a;

    public C7153rl1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7153rl1) && this.a == ((C7153rl1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("WaitingForWifi(haveBytes="));
    }
}
