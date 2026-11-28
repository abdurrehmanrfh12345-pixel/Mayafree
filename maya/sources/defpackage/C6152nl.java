package defpackage;

/* renamed from: nl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6152nl {
    public final InterfaceC9036zI0 a;
    public final C0098Ay b;

    public C6152nl(InterfaceC9036zI0 interfaceC9036zI0, C0098Ay c0098Ay) {
        if (interfaceC9036zI0 == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.a = interfaceC9036zI0;
        if (c0098Ay == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.b = c0098Ay;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6152nl)) {
            return false;
        }
        C6152nl c6152nl = (C6152nl) obj;
        return this.a.equals(c6152nl.a) && this.b.equals(c6152nl.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Key{lifecycleOwner=" + this.a + ", cameraId=" + this.b + "}";
    }
}
