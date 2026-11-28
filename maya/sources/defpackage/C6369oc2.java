package defpackage;

/* renamed from: oc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6369oc2 extends AbstractC1675Qc1 {
    public final EnumC5369kc2 b;

    public C6369oc2(EnumC5369kc2 enumC5369kc2) {
        this.b = enumC5369kc2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6369oc2) && this.b == ((C6369oc2) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Held(why=" + this.b + ")";
    }
}
