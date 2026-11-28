package defpackage;

/* renamed from: jg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5131jg extends AbstractC5632lg {
    public final EnumC0366Dn a;

    public C5131jg(EnumC0366Dn enumC0366Dn) {
        this.a = enumC0366Dn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5131jg) && this.a == ((C5131jg) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotArrived(background=" + this.a + ")";
    }
}
