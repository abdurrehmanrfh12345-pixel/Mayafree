package defpackage;

/* renamed from: hZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4603hZ extends AbstractC6104nZ {
    public final String c;
    public final boolean d;

    public C4603hZ(String str, boolean z) {
        super(false, "needs_input");
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        boolean z = this.d;
        String str = this.c;
        return z ? AbstractC1815Rl1.g("'", str, "' ek PDF hai: main uska text padh nahi sakti, isliye usme badlav nahi ho sakta. Kuch nahi badla. Boss se poochho: details bata dein to create_document se naya document bana doon?") : AbstractC1815Rl1.g("'", str, "' aisi file hai jise main badal nahi sakti (sirf Word, Excel, PowerPoint aur text file). Kuch nahi badla. Boss se poochho: details bata dein to create_document se naya bana doon?");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4603hZ)) {
            return false;
        }
        C4603hZ c4603hZ = (C4603hZ) obj;
        return TX2.b(this.c, c4603hZ.c) && this.d == c4603hZ.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotEditable(fileName=");
        sb.append(this.c);
        sb.append(", pdf=");
        return YK1.c(sb, this.d, ")");
    }
}
