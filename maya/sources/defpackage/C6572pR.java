package defpackage;

/* renamed from: pR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6572pR {
    public final InterfaceC0439Ef0 a;
    public final InterfaceC1761Qy b;

    public C6572pR(HS0 hs0, C1865Ry c1865Ry) {
        this.a = hs0;
        this.b = c1865Ry;
    }

    public final String toString() {
        InterfaceC1761Qy interfaceC1761Qy = this.b;
        AbstractC3637di0.n(interfaceC1761Qy.h().P(AbstractC6580pT.O));
        StringBuilder sb = new StringBuilder("Request@");
        int hashCode = hashCode();
        AbstractC5857mZ2.a(16);
        sb.append(Integer.toString(hashCode, 16));
        sb.append("(currentBounds()=");
        sb.append(this.a.a());
        sb.append(", continuation=");
        sb.append(interfaceC1761Qy);
        sb.append(')');
        return sb.toString();
    }
}
