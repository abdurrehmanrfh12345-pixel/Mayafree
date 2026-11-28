package defpackage;

/* renamed from: Xv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2479Xv1 extends AbstractC6829qS2 {
    public final String a;

    public C2479Xv1(String str) {
        this.a = str;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2479Xv1) && TX2.b(this.a, ((C2479Xv1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Rejected(word="), this.a, ")");
    }
}
