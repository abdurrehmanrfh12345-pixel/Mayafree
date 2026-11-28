package defpackage;

/* renamed from: bz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3203bz0 extends QX2 {
    public final EnumC3704dz0 a;

    public C3203bz0(EnumC3704dz0 enumC3704dz0) {
        this.a = enumC3704dz0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3203bz0) && this.a == ((C3203bz0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Blocked(reason=" + this.a + ")";
    }
}
