package defpackage;

/* loaded from: classes.dex */
public final class UI extends WI {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public UI(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UI)) {
            return false;
        }
        UI ui = (UI) obj;
        return TX2.b(this.a, ui.a) && this.b == ui.b && this.c == ui.c && TX2.b(this.d, ui.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(slug=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", skipped=");
        sb.append(this.c);
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
