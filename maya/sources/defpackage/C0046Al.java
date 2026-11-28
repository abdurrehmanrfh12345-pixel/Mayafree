package defpackage;

/* renamed from: Al, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0046Al {
    public final MC1 a;
    public final InterfaceC7188ru0 b;

    public C0046Al(MC1 mc1, InterfaceC7188ru0 interfaceC7188ru0) {
        if (mc1 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.a = mc1;
        if (interfaceC7188ru0 == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.b = interfaceC7188ru0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0046Al)) {
            return false;
        }
        C0046Al c0046Al = (C0046Al) obj;
        return this.a.equals(c0046Al.a) && this.b.equals(c0046Al.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.a + ", imageProxy=" + this.b + "}";
    }
}
