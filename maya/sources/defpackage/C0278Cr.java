package defpackage;

/* renamed from: Cr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0278Cr extends AbstractC0382Dr {
    public final AbstractC3925er2 a;

    public C0278Cr(AbstractC3925er2 abstractC3925er2) {
        this.a = abstractC3925er2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0278Cr) && TX2.b(this.a, ((C0278Cr) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotUnlocked(state=" + this.a + ")";
    }
}
