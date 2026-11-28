package defpackage;

/* renamed from: q42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6733q42 extends AbstractC2961b03 {
    public final int a;

    public C6733q42(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6733q42) && this.a == ((C6733q42) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + YK1.k(this.a) + ")";
    }
}
