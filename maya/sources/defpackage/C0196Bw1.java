package defpackage;

/* renamed from: Bw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0196Bw1 {
    public static final C0196Bw1 c = new C0196Bw1(0, false);
    public final boolean a;
    public final int b;

    public C0196Bw1() {
        this.a = false;
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0196Bw1)) {
            return false;
        }
        C0196Bw1 c0196Bw1 = (C0196Bw1) obj;
        return this.a == c0196Bw1.a && this.b == c0196Bw1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.a + ", emojiSupportMatch=" + ((Object) C7976v30.a(this.b)) + ')';
    }

    public C0196Bw1(int i, boolean z) {
        this.a = z;
        this.b = i;
    }
}
