package defpackage;

/* renamed from: Qi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1698Qi0 extends DS2 {
    public final C1386Ni0 a;

    public C1698Qi0(C1386Ni0 c1386Ni0) {
        this.a = c1386Ni0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1698Qi0) && TX2.b(this.a, ((C1698Qi0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "HasLocalChanges(changes=" + this.a + ")";
    }
}
