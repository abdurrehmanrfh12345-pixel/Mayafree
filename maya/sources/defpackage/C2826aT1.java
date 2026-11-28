package defpackage;

/* renamed from: aT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2826aT1 implements InterfaceC3828eT1 {
    public final EnumC4330gT1 a;
    public final C4079fT1 b;

    public C2826aT1(EnumC4330gT1 enumC4330gT1, C4079fT1 c4079fT1) {
        this.a = enumC4330gT1;
        this.b = c4079fT1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2826aT1)) {
            return false;
        }
        C2826aT1 c2826aT1 = (C2826aT1) obj;
        return this.a == c2826aT1.a && TX2.b(this.b, c2826aT1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C4079fT1 c4079fT1 = this.b;
        return hashCode + (c4079fT1 == null ? 0 : c4079fT1.hashCode());
    }

    public final String toString() {
        return "Hint(problem=" + this.a + ", face=" + this.b + ")";
    }
}
