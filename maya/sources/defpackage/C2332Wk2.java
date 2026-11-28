package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;

/* renamed from: Wk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2332Wk2 {
    public final C2228Vk2 a;
    public final C2091Uc1 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public C2332Wk2(C2228Vk2 c2228Vk2, C2091Uc1 c2091Uc1, long j) {
        this.a = c2228Vk2;
        this.b = c2091Uc1;
        this.c = j;
        ArrayList arrayList = c2091Uc1.h;
        float f = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((C1935Sp1) arrayList.get(0)).a.d.d(0);
        ArrayList arrayList2 = c2091Uc1.h;
        if (!arrayList2.isEmpty()) {
            C1935Sp1 c1935Sp1 = (C1935Sp1) SK.S(arrayList2);
            f = c1935Sp1.a.d.d(r3.g - 1) + c1935Sp1.f;
        }
        this.e = f;
        this.f = c2091Uc1.g;
    }

    public final EnumC6546pK1 a(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.k(i);
        int length = ((C9119zd) c2091Uc1.a.b).N.length();
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i == length ? TK.l(arrayList) : GJ2.d(arrayList, i));
        return c1935Sp1.a.d.f.isRtlCharAt(c1935Sp1.b(i)) ? EnumC6546pK1.O : EnumC6546pK1.N;
    }

    public final WF1 b(int i) {
        float i2;
        float i3;
        float h;
        float h2;
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.j(i);
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.d(arrayList, i));
        C0006Ab c0006Ab = c1935Sp1.a;
        int b = c1935Sp1.b(i);
        CharSequence charSequence = c0006Ab.e;
        if (b < 0 || b >= charSequence.length()) {
            StringBuilder h3 = AbstractC1815Rl1.h("offset(", b, ") is out of bounds [0,");
            h3.append(charSequence.length());
            h3.append(')');
            throw new IllegalArgumentException(h3.toString().toString());
        }
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        Layout layout = c2124Uk2.f;
        int lineForOffset = layout.getLineForOffset(b);
        float g = c2124Uk2.g(lineForOffset);
        float e = c2124Uk2.e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(b);
        if (!z || isRtlCharAt) {
            if (z && isRtlCharAt) {
                h = c2124Uk2.i(b, false);
                h2 = c2124Uk2.i(b + 1, true);
            } else if (isRtlCharAt) {
                h = c2124Uk2.h(b, false);
                h2 = c2124Uk2.h(b + 1, true);
            } else {
                i2 = c2124Uk2.i(b, false);
                i3 = c2124Uk2.i(b + 1, true);
            }
            float f = h;
            i2 = h2;
            i3 = f;
        } else {
            i2 = c2124Uk2.h(b, false);
            i3 = c2124Uk2.h(b + 1, true);
        }
        RectF rectF = new RectF(i2, g, i3, e);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        long a = HO2.a(0.0f, c1935Sp1.f);
        return new WF1(C7891ui1.e(a) + f2, C7891ui1.f(a) + f3, C7891ui1.e(a) + f4, C7891ui1.f(a) + f5);
    }

    public final WF1 c(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.k(i);
        int length = ((C9119zd) c2091Uc1.a.b).N.length();
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i == length ? TK.l(arrayList) : GJ2.d(arrayList, i));
        C0006Ab c0006Ab = c1935Sp1.a;
        int b = c1935Sp1.b(i);
        CharSequence charSequence = c0006Ab.e;
        if (b < 0 || b > charSequence.length()) {
            StringBuilder h = AbstractC1815Rl1.h("offset(", b, ") is out of bounds [0,");
            h.append(charSequence.length());
            h.append(']');
            throw new IllegalArgumentException(h.toString().toString());
        }
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        float h2 = c2124Uk2.h(b, false);
        int lineForOffset = c2124Uk2.f.getLineForOffset(b);
        float g = c2124Uk2.g(lineForOffset);
        float e = c2124Uk2.e(lineForOffset);
        long a = HO2.a(0.0f, c1935Sp1.f);
        return new WF1(C7891ui1.e(a) + h2, C7891ui1.f(a) + g, C7891ui1.e(a) + h2, C7891ui1.f(a) + e);
    }

    public final boolean d() {
        long j = this.c;
        float f = (int) (j >> 32);
        C2091Uc1 c2091Uc1 = this.b;
        return f < c2091Uc1.d || c2091Uc1.c || ((float) ((int) (j & 4294967295L))) < c2091Uc1.e;
    }

    public final int e(int i, boolean z) {
        int f;
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.l(i);
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.e(i, arrayList));
        C0006Ab c0006Ab = c1935Sp1.a;
        int i2 = i - c1935Sp1.d;
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        if (z) {
            Layout layout = c2124Uk2.f;
            if (layout.getEllipsisStart(i2) == 0) {
                C6484p5 c = c2124Uk2.c();
                Layout layout2 = (Layout) c.b;
                f = c.t(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                f = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            f = c2124Uk2.f(i2);
        }
        return f + c1935Sp1.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2332Wk2)) {
            return false;
        }
        C2332Wk2 c2332Wk2 = (C2332Wk2) obj;
        return TX2.b(this.a, c2332Wk2.a) && TX2.b(this.b, c2332Wk2.b) && C0411Dy0.a(this.c, c2332Wk2.c) && this.d == c2332Wk2.d && this.e == c2332Wk2.e && TX2.b(this.f, c2332Wk2.f);
    }

    public final int f(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        int length = ((C9119zd) c2091Uc1.a.b).N.length();
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i >= length ? TK.l(arrayList) : i < 0 ? 0 : GJ2.d(arrayList, i));
        return c1935Sp1.a.d.f.getLineForOffset(c1935Sp1.b(i)) + c1935Sp1.d;
    }

    public final float g(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.l(i);
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.e(i, arrayList));
        C0006Ab c0006Ab = c1935Sp1.a;
        int i2 = i - c1935Sp1.d;
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        return c2124Uk2.f.getLineLeft(i2) + (i2 == c2124Uk2.g + (-1) ? c2124Uk2.j : 0.0f);
    }

    public final float h(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.l(i);
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.e(i, arrayList));
        C0006Ab c0006Ab = c1935Sp1.a;
        int i2 = i - c1935Sp1.d;
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        return c2124Uk2.f.getLineRight(i2) + (i2 == c2124Uk2.g + (-1) ? c2124Uk2.k : 0.0f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, YK1.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final int i(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.l(i);
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.e(i, arrayList));
        C0006Ab c0006Ab = c1935Sp1.a;
        return c0006Ab.d.f.getLineStart(i - c1935Sp1.d) + c1935Sp1.b;
    }

    public final EnumC6546pK1 j(int i) {
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.k(i);
        int length = ((C9119zd) c2091Uc1.a.b).N.length();
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i == length ? TK.l(arrayList) : GJ2.d(arrayList, i));
        C0006Ab c0006Ab = c1935Sp1.a;
        int b = c1935Sp1.b(i);
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        return c2124Uk2.f.getParagraphDirection(c2124Uk2.f.getLineForOffset(b)) == 1 ? EnumC6546pK1.N : EnumC6546pK1.O;
    }

    public final C0526Fb k(int i, int i2) {
        C2091Uc1 c2091Uc1 = this.b;
        C6484p5 c6484p5 = c2091Uc1.a;
        if (i < 0 || i > i2 || i2 > ((C9119zd) c6484p5.b).N.length()) {
            StringBuilder p = AbstractC5894mj.p(i, i2, "Start(", ") or End(", ") is out of range [0..");
            p.append(((C9119zd) c6484p5.b).N.length());
            p.append("), or start > end!");
            throw new IllegalArgumentException(p.toString().toString());
        }
        if (i == i2) {
            return TS2.a();
        }
        C0526Fb a = TS2.a();
        GJ2.g(c2091Uc1.h, JO2.a(i, i2), new Z61(a, i, i2, 1));
        return a;
    }

    public final long l(int i) {
        int preceding;
        int i2;
        int following;
        C2091Uc1 c2091Uc1 = this.b;
        c2091Uc1.k(i);
        int length = ((C9119zd) c2091Uc1.a.b).N.length();
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i == length ? TK.l(arrayList) : GJ2.d(arrayList, i));
        C0006Ab c0006Ab = c1935Sp1.a;
        int b = c1935Sp1.b(i);
        C7866uc0 j = c0006Ab.d.j();
        j.b(b);
        BreakIterator breakIterator = (BreakIterator) j.e;
        if (j.j(breakIterator.preceding(b))) {
            j.b(b);
            preceding = b;
            while (preceding != -1 && (!j.j(preceding) || j.g(preceding))) {
                j.b(preceding);
                preceding = breakIterator.preceding(preceding);
            }
        } else {
            j.b(b);
            preceding = j.i(b) ? (!breakIterator.isBoundary(b) || j.f(b)) ? breakIterator.preceding(b) : b : j.f(b) ? breakIterator.preceding(b) : -1;
        }
        if (preceding == -1) {
            preceding = b;
        }
        j.b(b);
        if (j.g(breakIterator.following(b))) {
            j.b(b);
            i2 = b;
            while (i2 != -1 && (j.j(i2) || !j.g(i2))) {
                j.b(i2);
                i2 = breakIterator.following(i2);
            }
        } else {
            j.b(b);
            if (j.f(b)) {
                following = (!breakIterator.isBoundary(b) || j.i(b)) ? breakIterator.following(b) : b;
            } else if (j.i(b)) {
                following = breakIterator.following(b);
            } else {
                i2 = -1;
            }
            i2 = following;
        }
        if (i2 != -1) {
            b = i2;
        }
        return c1935Sp1.a(JO2.a(preceding, b), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) C0411Dy0.d(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
