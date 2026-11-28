package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class YO1 implements InterfaceC3061bP1 {
    public final AccessibilityNodeInfo a;
    public final String b;
    public final C1937Sq c;

    public YO1(AccessibilityNodeInfo accessibilityNodeInfo, String str, C1937Sq c1937Sq) {
        this.a = accessibilityNodeInfo;
        this.b = str;
        this.c = c1937Sq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YO1)) {
            return false;
        }
        YO1 yo1 = (YO1) obj;
        return TX2.b(this.a, yo1.a) && TX2.b(this.b, yo1.b) && TX2.b(this.c, yo1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Hit(node=" + this.a + ", label=" + this.b + ", box=" + this.c + ")";
    }
}
