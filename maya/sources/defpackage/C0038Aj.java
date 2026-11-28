package defpackage;

/* renamed from: Aj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038Aj {
    public final String a;
    public final boolean b;

    public C0038Aj(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0038Aj)) {
            return false;
        }
        C0038Aj c0038Aj = (C0038Aj) obj;
        return TX2.b(this.a, c0038Aj.a) && this.b == c0038Aj.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slot(id=" + this.a + ", vision=" + this.b + ")";
    }
}
