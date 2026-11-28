package defpackage;

/* renamed from: Rm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1817Rm {
    public final float a;
    public final EnumC1463Ob1 b;
    public final EnumC5732m41 c;

    public C1817Rm(float f, EnumC1463Ob1 enumC1463Ob1, EnumC5732m41 enumC5732m41) {
        this.a = f;
        this.b = enumC1463Ob1;
        this.c = enumC5732m41;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1817Rm)) {
            return false;
        }
        C1817Rm c1817Rm = (C1817Rm) obj;
        return Float.compare(this.a, c1817Rm.a) == 0 && this.b == c1817Rm.b && this.c == c1817Rm.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "AvatarState(audioLevel=" + this.a + ", mood=" + this.b + ", state=" + this.c + ")";
    }
}
