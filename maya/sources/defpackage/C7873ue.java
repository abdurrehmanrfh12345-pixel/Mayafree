package defpackage;

/* renamed from: ue, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7873ue implements InterfaceC8873ye {
    public final String a;

    public C7873ue(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7873ue) && TX2.b(this.a, ((C7873ue) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoNetwork(detail="), this.a, ")");
    }
}
