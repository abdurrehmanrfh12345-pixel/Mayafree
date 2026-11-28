package defpackage;

/* renamed from: ml2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5905ml2 {
    public final String a;
    public String b;
    public boolean c = false;
    public C2247Vp1 d = null;

    public C5905ml2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5905ml2)) {
            return false;
        }
        C5905ml2 c5905ml2 = (C5905ml2) obj;
        return TX2.b(this.a, c5905ml2.a) && TX2.b(this.b, c5905ml2.b) && this.c == c5905ml2.c && TX2.b(this.d, c5905ml2.d);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31, this.c);
        C2247Vp1 c2247Vp1 = this.d;
        return h + (c2247Vp1 == null ? 0 : c2247Vp1.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ')';
    }
}
