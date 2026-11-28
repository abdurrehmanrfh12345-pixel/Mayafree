package defpackage;

/* renamed from: Hy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0828Hy1 extends MS2 {
    public final C7196rw0 b;

    public C0828Hy1(C7196rw0 c7196rw0) {
        this.b = c7196rw0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0828Hy1) && TX2.b(this.b, ((C0828Hy1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "InviteIncoming(invite=" + this.b + ")";
    }
}
