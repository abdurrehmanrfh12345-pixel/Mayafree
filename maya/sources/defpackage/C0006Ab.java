package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Ab, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0006Ab {
    public final C0422Eb a;
    public final int b;
    public final long c;
    public final C2124Uk2 d;
    public final CharSequence e;
    public final List f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0224  */
    /* JADX WARN: Type inference failed for: r0v35, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0006Ab(C0422Eb c0422Eb, int i, boolean z, long j) {
        int i2;
        int i3;
        int i4;
        C2124Uk2 a;
        C2124Uk2 c2124Uk2;
        C4350gY1[] c4350gY1Arr;
        CharSequence charSequence;
        List list;
        WF1 wf1;
        float h;
        this.a = c0422Eb;
        this.b = i;
        this.c = j;
        if (JQ.j(j) != 0 || JQ.k(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        if (i < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0".toString());
        }
        C6655pl2 c6655pl2 = c0422Eb.b;
        CharSequence charSequence2 = c0422Eb.h;
        CharSequence charSequence3 = charSequence2;
        if (z) {
            charSequence3 = charSequence2;
            if (!C7404sl2.a(c6655pl2.a.h, UO2.e(0))) {
                charSequence3 = charSequence2;
                if (!C7404sl2.a(c6655pl2.a.h, C7404sl2.c)) {
                    C2351Wp1 c2351Wp1 = c6655pl2.b;
                    charSequence3 = charSequence2;
                    if (!C1496Oj2.b(c2351Wp1.a, Integer.MIN_VALUE)) {
                        int i5 = c2351Wp1.a;
                        charSequence3 = charSequence2;
                        if (!C1496Oj2.b(i5, 5)) {
                            charSequence3 = charSequence2;
                            if (!C1496Oj2.b(i5, 4)) {
                                int length = charSequence2.length();
                                charSequence3 = charSequence2;
                                if (length != 0) {
                                    SpannableString spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : new SpannableString(charSequence2);
                                    spannableString.setSpan(new Object(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence3 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.e = charSequence3;
        int i6 = c6655pl2.b.a;
        int i7 = C1496Oj2.b(i6, 1) ? 3 : C1496Oj2.b(i6, 2) ? 4 : C1496Oj2.b(i6, 3) ? 2 : (!C1496Oj2.b(i6, 5) && C1496Oj2.b(i6, 6)) ? 1 : 0;
        C2351Wp1 c2351Wp12 = c6655pl2.b;
        boolean b = C1496Oj2.b(c2351Wp12.a, 4);
        int i8 = C8180vs0.a(c2351Wp12.h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i9 = c2351Wp12.g;
        int i10 = i9 & 255;
        if (!AbstractC8606xZ2.c(i10, 1)) {
            if (AbstractC8606xZ2.c(i10, 2)) {
                i2 = 1;
            } else if (AbstractC8606xZ2.c(i10, 3)) {
                i2 = 2;
            }
            i3 = (i9 >> 8) & 255;
            if (!AbstractC8856yZ2.b(i3, 1)) {
                if (AbstractC8856yZ2.b(i3, 2)) {
                    i4 = 1;
                } else if (AbstractC8856yZ2.b(i3, 3)) {
                    i4 = 2;
                } else if (AbstractC8856yZ2.b(i3, 4)) {
                    i4 = 3;
                }
                int i11 = (i9 >> 16) & 255;
                int i12 = (i11 != 1 && i11 == 2) ? 1 : 0;
                TextUtils.TruncateAt truncateAt = !z ? TextUtils.TruncateAt.END : null;
                a = a(i7, b ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
                if (z || a.a() <= JQ.h(j) || i <= 1) {
                    this.d = a;
                } else {
                    int h2 = JQ.h(j);
                    int i13 = 0;
                    while (true) {
                        int i14 = a.g;
                        if (i13 >= i14) {
                            i13 = i14;
                            break;
                        } else if (a.e(i13) > h2) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (i13 >= 0 && i13 != this.b) {
                        a = a(i7, b ? 1 : 0, truncateAt, i13 < 1 ? 1 : i13, i8, i2, i4, i12);
                    }
                    this.d = a;
                }
                C6116nc c6116nc = this.a.g;
                C7494t72 c7494t72 = c6655pl2.a;
                c6116nc.c(c7494t72.a.b(), KZ2.a(d(), b()), c7494t72.a.c());
                c2124Uk2 = this.d;
                if (c2124Uk2.f.getText() instanceof Spanned) {
                    Layout layout = c2124Uk2.f;
                    Spanned spanned = (Spanned) layout.getText();
                    if (spanned.nextSpanTransition(-1, spanned.length(), C4350gY1.class) != spanned.length()) {
                        c4350gY1Arr = (C4350gY1[]) ((Spanned) layout.getText()).getSpans(0, layout.getText().length(), C4350gY1.class);
                        if (c4350gY1Arr != null) {
                            int i15 = 0;
                            while (i15 < c4350gY1Arr.length) {
                                int i16 = i15 + 1;
                                try {
                                    c4350gY1Arr[i15].c.setValue(new C5716m02(KZ2.a(d(), b())));
                                    i15 = i16;
                                } catch (ArrayIndexOutOfBoundsException e) {
                                    throw new NoSuchElementException(e.getMessage());
                                }
                            }
                        }
                        charSequence = this.e;
                        if (charSequence instanceof Spanned) {
                            Spanned spanned2 = (Spanned) charSequence;
                            Object[] spans = spanned2.getSpans(0, charSequence.length(), C0088Av1.class);
                            ArrayList arrayList = new ArrayList(spans.length);
                            for (Object obj : spans) {
                                C0088Av1 c0088Av1 = (C0088Av1) obj;
                                int spanStart = spanned2.getSpanStart(c0088Av1);
                                int spanEnd = spanned2.getSpanEnd(c0088Av1);
                                int lineForOffset = this.d.f.getLineForOffset(spanStart);
                                boolean z2 = lineForOffset >= this.b;
                                boolean z3 = this.d.f.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.d.f.getEllipsisStart(lineForOffset);
                                boolean z4 = spanEnd > this.d.f(lineForOffset);
                                if (z3 || z4 || z2) {
                                    wf1 = null;
                                } else {
                                    int ordinal = (this.d.f.isRtlCharAt(spanStart) ? EnumC6546pK1.O : EnumC6546pK1.N).ordinal();
                                    if (ordinal == 0) {
                                        h = this.d.h(spanStart, false);
                                    } else {
                                        if (ordinal != 1) {
                                            throw new RuntimeException();
                                        }
                                        h = this.d.h(spanStart, false) - c0088Av1.b();
                                    }
                                    float d = this.d.d(lineForOffset) - c0088Av1.a();
                                    wf1 = new WF1(h, d, c0088Av1.b() + h, c0088Av1.a() + d);
                                }
                                arrayList.add(wf1);
                            }
                            list = arrayList;
                        } else {
                            list = H30.N;
                        }
                        this.f = list;
                    }
                }
                c4350gY1Arr = null;
                if (c4350gY1Arr != null) {
                }
                charSequence = this.e;
                if (charSequence instanceof Spanned) {
                }
                this.f = list;
            }
            i4 = 0;
            int i112 = (i9 >> 16) & 255;
            if (i112 != 1) {
                if (!z) {
                }
                a = a(i7, b ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
                if (z) {
                }
                this.d = a;
                C6116nc c6116nc2 = this.a.g;
                C7494t72 c7494t722 = c6655pl2.a;
                c6116nc2.c(c7494t722.a.b(), KZ2.a(d(), b()), c7494t722.a.c());
                c2124Uk2 = this.d;
                if (c2124Uk2.f.getText() instanceof Spanned) {
                }
                c4350gY1Arr = null;
                if (c4350gY1Arr != null) {
                }
                charSequence = this.e;
                if (charSequence instanceof Spanned) {
                }
                this.f = list;
            }
            if (!z) {
            }
            a = a(i7, b ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
            if (z) {
            }
            this.d = a;
            C6116nc c6116nc22 = this.a.g;
            C7494t72 c7494t7222 = c6655pl2.a;
            c6116nc22.c(c7494t7222.a.b(), KZ2.a(d(), b()), c7494t7222.a.c());
            c2124Uk2 = this.d;
            if (c2124Uk2.f.getText() instanceof Spanned) {
            }
            c4350gY1Arr = null;
            if (c4350gY1Arr != null) {
            }
            charSequence = this.e;
            if (charSequence instanceof Spanned) {
            }
            this.f = list;
        }
        i2 = 0;
        i3 = (i9 >> 8) & 255;
        if (!AbstractC8856yZ2.b(i3, 1)) {
        }
        i4 = 0;
        int i1122 = (i9 >> 16) & 255;
        if (i1122 != 1) {
        }
        if (!z) {
        }
        a = a(i7, b ? 1 : 0, truncateAt, i, i8, i2, i4, i12);
        if (z) {
        }
        this.d = a;
        C6116nc c6116nc222 = this.a.g;
        C7494t72 c7494t72222 = c6655pl2.a;
        c6116nc222.c(c7494t72222.a.b(), KZ2.a(d(), b()), c7494t72222.a.c());
        c2124Uk2 = this.d;
        if (c2124Uk2.f.getText() instanceof Spanned) {
        }
        c4350gY1Arr = null;
        if (c4350gY1Arr != null) {
        }
        charSequence = this.e;
        if (charSequence instanceof Spanned) {
        }
        this.f = list;
    }

    public final C2124Uk2 a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        C0196Bw1 c0196Bw1;
        float d = d();
        C0422Eb c0422Eb = this.a;
        C6116nc c6116nc = c0422Eb.g;
        C0110Bb c0110Bb = AbstractC0214Cb.a;
        C1235Lw1 c1235Lw1 = c0422Eb.b.c;
        return new C2124Uk2(this.e, d, c6116nc, i, truncateAt, c0422Eb.l, (c1235Lw1 == null || (c0196Bw1 = c1235Lw1.b) == null) ? false : c0196Bw1.a, i3, i5, i6, i7, i4, i2, c0422Eb.i);
    }

    public final float b() {
        return this.d.a();
    }

    public final long c(WF1 wf1, int i, C3229c5 c3229c5) {
        HR1 c0871Ij0;
        int i2;
        char c;
        int[] iArr;
        RectF g = VU2.g(wf1);
        int i3 = (!(i == 0) && i == 1) ? 1 : 0;
        K k = new K(c3229c5, 5);
        int i4 = Build.VERSION.SDK_INT;
        C2124Uk2 c2124Uk2 = this.d;
        if (i4 >= 34) {
            c2124Uk2.getClass();
            iArr = C5612lb.a.a(c2124Uk2, g, i3, k);
            c = 1;
        } else {
            C6484p5 c2 = c2124Uk2.c();
            Layout layout = c2124Uk2.f;
            if (i3 == 1) {
                c0871Ij0 = new C6510pB1(19, layout.getText(), c2124Uk2.j());
            } else {
                CharSequence text = layout.getText();
                c0871Ij0 = i4 >= 29 ? new C0871Ij0(text, c2124Uk2.a) : new C0975Jj0(text);
            }
            HR1 hr1 = c0871Ij0;
            int lineForVertical = layout.getLineForVertical((int) g.top);
            if (g.top <= c2124Uk2.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < c2124Uk2.g) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) g.bottom);
                if (lineForVertical2 != 0 || g.bottom >= c2124Uk2.g(0)) {
                    int c3 = AbstractC9062zO2.c(c2124Uk2, layout, c2, i5, g, hr1, k, true);
                    while (true) {
                        i2 = i5;
                        if (c3 != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        c3 = AbstractC9062zO2.c(c2124Uk2, layout, c2, i5, g, hr1, k, true);
                    }
                    if (c3 != -1) {
                        int i6 = i2;
                        int i7 = c3;
                        int c4 = AbstractC9062zO2.c(c2124Uk2, layout, c2, lineForVertical2, g, hr1, k, false);
                        int i8 = lineForVertical2;
                        while (c4 == -1) {
                            int i9 = i6;
                            if (i9 >= i8) {
                                break;
                            }
                            int i10 = i8 - 1;
                            c4 = AbstractC9062zO2.c(c2124Uk2, layout, c2, i10, g, hr1, k, false);
                            i6 = i9;
                            i8 = i10;
                        }
                        if (c4 == -1) {
                            iArr = null;
                            c = 1;
                        } else {
                            c = 1;
                            iArr = new int[]{hr1.b(i7 + 1), hr1.d(c4 - 1)};
                        }
                    }
                }
            }
            c = 1;
            iArr = null;
        }
        return iArr == null ? C4904il2.b : JO2.a(iArr[0], iArr[c]);
    }

    public final float d() {
        return JQ.i(this.c);
    }

    public final void e(InterfaceC2489Xy interfaceC2489Xy) {
        Canvas canvas = I9.a;
        Canvas canvas2 = ((H9) interfaceC2489Xy).a;
        C2124Uk2 c2124Uk2 = this.d;
        if (c2124Uk2.d) {
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, d(), b());
        }
        if (canvas2.getClipBounds(c2124Uk2.p)) {
            int i = c2124Uk2.h;
            if (i != 0) {
                canvas2.translate(0.0f, i);
            }
            C1704Qj2 c1704Qj2 = AbstractC2644Zk2.a;
            c1704Qj2.a = canvas2;
            c2124Uk2.f.draw(c1704Qj2);
            if (i != 0) {
                canvas2.translate(0.0f, (-1) * i);
            }
        }
        if (c2124Uk2.d) {
            canvas2.restore();
        }
    }

    public final void f(InterfaceC2489Xy interfaceC2489Xy, long j, C4601hY1 c4601hY1, C2224Vj2 c2224Vj2, AbstractC3213c10 abstractC3213c10, int i) {
        C0422Eb c0422Eb = this.a;
        C6116nc c6116nc = c0422Eb.g;
        int i2 = c6116nc.c;
        c6116nc.d(j);
        c6116nc.f(c4601hY1);
        c6116nc.g(c2224Vj2);
        c6116nc.e(abstractC3213c10);
        c6116nc.b(i);
        e(interfaceC2489Xy);
        c0422Eb.g.b(i2);
    }

    public final void g(InterfaceC2489Xy interfaceC2489Xy, AbstractC1321Ms abstractC1321Ms, float f, C4601hY1 c4601hY1, C2224Vj2 c2224Vj2, AbstractC3213c10 abstractC3213c10, int i) {
        C0422Eb c0422Eb = this.a;
        C6116nc c6116nc = c0422Eb.g;
        int i2 = c6116nc.c;
        c6116nc.c(abstractC1321Ms, KZ2.a(d(), b()), f);
        c6116nc.f(c4601hY1);
        c6116nc.g(c2224Vj2);
        c6116nc.e(abstractC3213c10);
        c6116nc.b(i);
        e(interfaceC2489Xy);
        c0422Eb.g.b(i2);
    }
}
