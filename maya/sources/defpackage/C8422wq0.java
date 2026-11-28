package defpackage;

/* renamed from: wq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8422wq0 implements InterfaceC8922yq0 {
    public final int a;

    public C8422wq0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8422wq0) && this.a == ((C8422wq0) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "DENIED" : "REFUSED" : "NO_REPLY" : "DEVICE_OFFLINE" : "PHONE_OFFLINE");
        sb.append(")");
        return sb.toString();
    }
}
