package defpackage;

/* renamed from: hj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4645hj1 extends MO2 {
    public final String h;

    public C4645hj1(String str) {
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
        return (obj instanceof C4645hj1) && TX2.b(this.h, ((C4645hj1) obj).h);
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Kept(text="), this.h, ")");
    }
}
