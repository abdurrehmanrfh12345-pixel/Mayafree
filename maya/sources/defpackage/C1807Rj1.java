package defpackage;

/* renamed from: Rj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1807Rj1 implements InterfaceC2015Tj1 {
    public final C1391Nj1 a;

    public C1807Rj1(C1391Nj1 c1391Nj1) {
        this.a = c1391Nj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1807Rj1) && TX2.b(this.a, ((C1807Rj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(audio=" + this.a + ")";
    }
}
