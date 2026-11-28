package defpackage;

/* renamed from: jj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5145jj1 extends MO2 {
    public final String h;

    public C5145jj1(String str) {
        this.h = str;
    }

    @Override // defpackage.MO2
    public final String b() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5145jj1) && TX2.b(this.h, ((C5145jj1) obj).h);
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Rewritten(text="), this.h, ")");
    }
}
