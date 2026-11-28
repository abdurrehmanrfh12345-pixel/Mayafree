package defpackage;

/* renamed from: Ny1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1451Ny1 extends MS2 {
    public final String b;
    public final String c;
    public final boolean d;
    public final long e;

    public C1451Ny1(String str, String str2, boolean z, long j) {
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1451Ny1)) {
            return false;
        }
        C1451Ny1 c1451Ny1 = (C1451Ny1) obj;
        return TX2.b(this.b, c1451Ny1.b) && TX2.b(this.c, c1451Ny1.c) && this.d == c1451Ny1.d && this.e == c1451Ny1.e;
    }

    public final int hashCode() {
        String str = this.b;
        return Long.hashCode(this.e) + AbstractC2628Zg2.h(AbstractC2628Zg2.i((str == null ? 0 : str.hashCode()) * 31, this.c, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomAway(room=");
        sb.append(this.b);
        sb.append(", seat=");
        sb.append(this.c);
        sb.append(", away=");
        sb.append(this.d);
        sb.append(", claimableAtMs=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
