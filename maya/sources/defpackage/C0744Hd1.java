package defpackage;

/* renamed from: Hd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0744Hd1 {
    public final C0640Gd1 a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0744Hd1) {
            return TX2.b(this.a, ((C0744Hd1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.a + ')';
    }
}
