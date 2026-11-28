package defpackage;

/* loaded from: classes.dex */
public final class D12 implements O12 {
    public final EnumC6418op a;

    public D12(EnumC6418op enumC6418op) {
        this.a = enumC6418op;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D12) && this.a == ((D12) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Bluetooth(why=" + this.a + ")";
    }
}
