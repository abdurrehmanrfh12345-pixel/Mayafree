package defpackage;

/* renamed from: Uy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2179Uy1 extends MS2 {
    public final C3299cM1 b;

    public C2179Uy1(C3299cM1 c3299cM1) {
        this.b = c3299cM1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2179Uy1) && TX2.b(this.b, ((C2179Uy1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "RoomState(room=" + this.b + ")";
    }
}
