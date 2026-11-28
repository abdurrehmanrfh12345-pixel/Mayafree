package defpackage;

/* renamed from: st, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7433st extends OX2 {
    public final EnumC6934qt a;

    public C7433st(EnumC6934qt enumC6934qt) {
        this.a = enumC6934qt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7433st) && this.a == ((C7433st) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "EmptyValue(field=" + this.a + ")";
    }
}
