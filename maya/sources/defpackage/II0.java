package defpackage;

/* loaded from: classes.dex */
public final class II0 {
    public static final int b = 66305;
    public final int a;

    public static String a(int i) {
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i2 = i & 255;
        String str = "Invalid";
        sb.append((Object) (AbstractC8606xZ2.c(i2, 1) ? "Strategy.Simple" : AbstractC8606xZ2.c(i2, 2) ? "Strategy.HighQuality" : AbstractC8606xZ2.c(i2, 3) ? "Strategy.Balanced" : AbstractC8606xZ2.c(i2, 0) ? "Strategy.Unspecified" : "Invalid"));
        sb.append(", strictness=");
        int i3 = (i >> 8) & 255;
        sb.append((Object) (AbstractC8856yZ2.b(i3, 1) ? "Strictness.None" : AbstractC8856yZ2.b(i3, 2) ? "Strictness.Loose" : AbstractC8856yZ2.b(i3, 3) ? "Strictness.Normal" : AbstractC8856yZ2.b(i3, 4) ? "Strictness.Strict" : AbstractC8856yZ2.b(i3, 0) ? "Strictness.Unspecified" : "Invalid"));
        sb.append(", wordBreak=");
        int i4 = (i >> 16) & 255;
        if (i4 == 1) {
            str = "WordBreak.None";
        } else if (i4 == 2) {
            str = "WordBreak.Phrase";
        } else if (i4 == 0) {
            str = "WordBreak.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof II0) {
            return this.a == ((II0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
