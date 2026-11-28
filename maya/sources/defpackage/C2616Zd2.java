package defpackage;

/* renamed from: Zd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2616Zd2 extends AbstractC2871ae2 {
    public final EnumC3372ce2 a;

    public C2616Zd2(EnumC3372ce2 enumC3372ce2) {
        this.a = enumC3372ce2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2616Zd2) && this.a == ((C2616Zd2) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PressedNotConfirmed(screen=" + this.a + ")";
    }
}
