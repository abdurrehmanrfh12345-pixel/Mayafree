package defpackage;

/* renamed from: ix1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4950ix1 {
    public final PX2 a;
    public final C3299cM1 b;

    public C4950ix1(C3299cM1 c3299cM1, PX2 px2) {
        this.a = px2;
        this.b = c3299cM1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4950ix1)) {
            return false;
        }
        C4950ix1 c4950ix1 = (C4950ix1) obj;
        return TX2.b(this.a, c4950ix1.a) && TX2.b(this.b, c4950ix1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C3299cM1 c3299cM1 = this.b;
        return hashCode + (c3299cM1 == null ? 0 : c3299cM1.hashCode());
    }

    public final String toString() {
        return "RoomEvent(outcome=" + this.a + ", room=" + this.b + ")";
    }
}
