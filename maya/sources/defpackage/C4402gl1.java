package defpackage;

/* renamed from: gl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4402gl1 implements InterfaceC4653hl1 {
    public final C0920Iv1 a;

    public C4402gl1(C0920Iv1 c0920Iv1) {
        this.a = c0920Iv1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4402gl1) && TX2.b(this.a, ((C4402gl1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Whole(bundle=" + this.a + ")";
    }
}
