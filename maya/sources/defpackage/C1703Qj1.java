package defpackage;

/* renamed from: Qj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1703Qj1 implements InterfaceC2015Tj1 {
    public final String a;

    public C1703Qj1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1703Qj1) && TX2.b(this.a, ((C1703Qj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Incomplete(detail="), this.a, ")");
    }
}
