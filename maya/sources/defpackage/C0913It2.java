package defpackage;

/* renamed from: It2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0913It2 {
    public final AbstractC7869ud a;
    public final InterfaceC5223k20 b;
    public final int c;

    public C0913It2(AbstractC7869ud abstractC7869ud, InterfaceC5223k20 interfaceC5223k20, int i) {
        this.a = abstractC7869ud;
        this.b = interfaceC5223k20;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0913It2)) {
            return false;
        }
        C0913It2 c0913It2 = (C0913It2) obj;
        return TX2.b(this.a, c0913It2.a) && TX2.b(this.b, c0913It2.b) && this.c == c0913It2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.a + ", easing=" + this.b + ", arcMode=" + ((Object) ("ArcMode(value=" + this.c + ')')) + ')';
    }
}
