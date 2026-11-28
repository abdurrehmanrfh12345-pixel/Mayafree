package defpackage;

/* renamed from: lC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5513lC0 {
    public static final C5513lC0 g = new C5513lC0(null, null, null, null, 63);
    public final InterfaceC0543Ff0 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0543Ff0 d;
    public final InterfaceC0543Ff0 e;
    public final InterfaceC0543Ff0 f;

    public C5513lC0(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, P2 p2, InterfaceC0543Ff0 interfaceC0543Ff03, int i) {
        interfaceC0543Ff0 = (i & 1) != 0 ? null : interfaceC0543Ff0;
        interfaceC0543Ff02 = (i & 2) != 0 ? null : interfaceC0543Ff02;
        p2 = (i & 16) != 0 ? null : p2;
        interfaceC0543Ff03 = (i & 32) != 0 ? null : interfaceC0543Ff03;
        this.a = interfaceC0543Ff0;
        this.b = interfaceC0543Ff02;
        this.c = null;
        this.d = null;
        this.e = p2;
        this.f = interfaceC0543Ff03;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5513lC0)) {
            return false;
        }
        C5513lC0 c5513lC0 = (C5513lC0) obj;
        return this.a == c5513lC0.a && this.b == c5513lC0.b && this.c == c5513lC0.c && this.d == c5513lC0.d && this.e == c5513lC0.e && this.f == c5513lC0.f;
    }

    public final int hashCode() {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.a;
        int hashCode = (interfaceC0543Ff0 != null ? interfaceC0543Ff0.hashCode() : 0) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.b;
        int hashCode2 = (hashCode + (interfaceC0543Ff02 != null ? interfaceC0543Ff02.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff03 = this.c;
        int hashCode3 = (hashCode2 + (interfaceC0543Ff03 != null ? interfaceC0543Ff03.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff04 = this.d;
        int hashCode4 = (hashCode3 + (interfaceC0543Ff04 != null ? interfaceC0543Ff04.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff05 = this.e;
        int hashCode5 = (hashCode4 + (interfaceC0543Ff05 != null ? interfaceC0543Ff05.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff06 = this.f;
        return hashCode5 + (interfaceC0543Ff06 != null ? interfaceC0543Ff06.hashCode() : 0);
    }
}
