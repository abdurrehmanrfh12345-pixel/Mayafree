package defpackage;

/* renamed from: Dz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0414Dz {
    public final EnumC2999bA a;
    public final int b;
    public final C6758qB c;
    public final int d;
    public final int e;
    public final long f;

    public C0414Dz(EnumC2999bA enumC2999bA, int i, C6758qB c6758qB, int i2, int i3, long j) {
        this.a = enumC2999bA;
        this.b = i;
        this.c = c6758qB;
        this.d = i2;
        this.e = i3;
        this.f = j;
    }

    public static C0414Dz a(C0414Dz c0414Dz, EnumC2999bA enumC2999bA, int i, C6758qB c6758qB, int i2, int i3, long j, int i4) {
        EnumC2999bA enumC2999bA2 = (i4 & 1) != 0 ? c0414Dz.a : enumC2999bA;
        int i5 = (i4 & 2) != 0 ? c0414Dz.b : i;
        C6758qB c6758qB2 = (i4 & 4) != 0 ? c0414Dz.c : c6758qB;
        int i6 = (i4 & 8) != 0 ? c0414Dz.d : i2;
        int i7 = (i4 & 16) != 0 ? c0414Dz.e : i3;
        long j2 = (i4 & 32) != 0 ? c0414Dz.f : j;
        c0414Dz.getClass();
        return new C0414Dz(enumC2999bA2, i5, c6758qB2, i6, i7, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0414Dz)) {
            return false;
        }
        C0414Dz c0414Dz = (C0414Dz) obj;
        return this.a == c0414Dz.a && this.b == c0414Dz.b && TX2.b(this.c, c0414Dz.c) && this.d == c0414Dz.d && this.e == c0414Dz.e && this.f == c0414Dz.f;
    }

    public final int hashCode() {
        int d = IB0.d(this.b, this.a.hashCode() * 31, 31);
        C6758qB c6758qB = this.c;
        return Long.hashCode(this.f) + IB0.d(this.e, IB0.d(this.d, (d + (c6758qB == null ? 0 : c6758qB.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CarromData(level=");
        sb.append(this.a);
        sb.append(", mySeat=");
        sb.append(this.b);
        sb.append(", game=");
        sb.append(this.c);
        sb.append(", wins=");
        sb.append(this.d);
        sb.append(", losses=");
        sb.append(this.e);
        sb.append(", startedAt=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }

    public /* synthetic */ C0414Dz() {
        this(EnumC2999bA.U, 0, null, 0, 0, 0L);
    }
}
