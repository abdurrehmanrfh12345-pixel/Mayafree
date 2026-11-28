package defpackage;

/* renamed from: Up, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2141Up implements InterfaceC2245Vp {
    public final EnumC6875qe0 N;

    public C2141Up(EnumC6875qe0 enumC6875qe0) {
        this.N = enumC6875qe0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2141Up) && this.N == ((C2141Up) obj).N;
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    public final String toString() {
        return "Secret(kind=" + this.N + ")";
    }
}
