package defpackage;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/* renamed from: Eb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0422Eb implements InterfaceC2143Up1 {
    public final String a;
    public final C6655pl2 b;
    public final List c;
    public final List d;
    public final InterfaceC0119Bd0 e;
    public final PW f;
    public final C6116nc g;
    public final CharSequence h;
    public final KD0 i;
    public C0556Fi1 j;
    public final boolean k;
    public final int l;

    /* JADX WARN: Code restructure failed: missing block: B:425:0x00b8, code lost:
    
        if (r11 == 1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0150 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0289 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c6  */
    /* JADX WARN: Type inference failed for: r3v1, types: [AL0] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v89, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [nc, android.text.TextPaint, android.graphics.Paint] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0422Eb(String str, C6655pl2 c6655pl2, List list, List list2, InterfaceC0119Bd0 interfaceC0119Bd0, PW pw) {
        boolean booleanValue;
        Locale locale;
        int i;
        C0318Db c0318Db;
        int i2;
        boolean a;
        C3370ce0 c3370ce0;
        C2510Yd0 c2510Yd0;
        AbstractC0223Cd0 abstractC0223Cd0;
        C8298wL0 c8298wL0;
        String str2;
        C1085Kk2 c1085Kk2;
        long j;
        C0318Db c0318Db2;
        C7494t72 c7494t72;
        ?? r4;
        String str3;
        float textSize;
        C6655pl2 c6655pl22;
        List list3;
        PW pw2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        C2351Wp1 c2351Wp1;
        float d;
        int i3;
        C1189Lk2 c1189Lk2;
        ArrayList arrayList;
        int size;
        int i4;
        C7494t72 c7494t722;
        ArrayList arrayList2;
        Integer[] numArr;
        int i5;
        int i6;
        int size2;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        SpannableString spannableString;
        PW pw3;
        int i11;
        int i12;
        int i13;
        C0196Bw1 c0196Bw1;
        C0196Bw1 c0196Bw12;
        int i14;
        C8869yd c8869yd;
        Typeface typeface;
        C0422Eb c0422Eb = this;
        int i15 = 0;
        c0422Eb.a = str;
        c0422Eb.b = c6655pl2;
        c0422Eb.c = list;
        c0422Eb.d = list2;
        c0422Eb.e = interfaceC0119Bd0;
        c0422Eb.f = pw;
        float a2 = pw.a();
        ?? textPaint = new TextPaint(1);
        ((TextPaint) textPaint).density = a2;
        textPaint.b = C2224Vj2.b;
        textPaint.c = 3;
        textPaint.d = C4601hY1.d;
        c0422Eb.g = textPaint;
        if (RS2.e(c6655pl2)) {
            CP cp = C5727m30.a;
            CP cp2 = C5727m30.a;
            J92 j92 = (J92) cp2.O;
            if (j92 == null) {
                if (C4976j30.c()) {
                    j92 = cp2.t();
                    cp2.O = j92;
                } else {
                    j92 = AbstractC7542tJ2.a;
                }
            }
            booleanValue = ((Boolean) j92.getValue()).booleanValue();
        } else {
            booleanValue = false;
        }
        c0422Eb.k = booleanValue;
        C2351Wp1 c2351Wp12 = c6655pl2.b;
        int i16 = c2351Wp12.b;
        C7494t72 c7494t723 = c6655pl2.a;
        C8298wL0 c8298wL02 = c7494t723.k;
        if (!C2536Yj2.a(i16, 4)) {
            if (!C2536Yj2.a(i16, 5)) {
                if (C2536Yj2.a(i16, 1)) {
                    i = 0;
                } else if (C2536Yj2.a(i16, 2)) {
                    i = 1;
                } else {
                    if (!(C2536Yj2.a(i16, 3) ? true : C2536Yj2.a(i16, Integer.MIN_VALUE))) {
                        throw new IllegalStateException("Invalid TextDirection.".toString());
                    }
                    int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((c8298wL02 == null || (locale = ((C8048vL0) c8298wL02.N.get(0)).a) == null) ? Locale.getDefault() : locale);
                    if (layoutDirectionFromLocale != 0) {
                    }
                }
                c0422Eb.l = i;
                c0318Db = new C0318Db(c0422Eb, i15);
                C3901el2 c3901el2 = c2351Wp12.i;
                c3901el2 = c3901el2 == null ? C3901el2.c : c3901el2;
                textPaint.setFlags(c3901el2.b ? textPaint.getFlags() | 128 : textPaint.getFlags() & (-129));
                i2 = c3901el2.a;
                if (i2 == 1) {
                    textPaint.setFlags(textPaint.getFlags() | 64);
                    textPaint.setHinting(0);
                } else if (i2 == 2) {
                    textPaint.getFlags();
                    textPaint.setHinting(1);
                } else if (i2 == 3) {
                    textPaint.getFlags();
                    textPaint.setHinting(0);
                } else {
                    textPaint.getFlags();
                }
                boolean z4 = !list.isEmpty();
                long b = C7404sl2.b(c7494t723.b);
                a = C7654tl2.a(b, 4294967296L);
                long j2 = c7494t723.b;
                if (a) {
                    textPaint.setTextSize(pw.k0(j2));
                } else if (C7654tl2.a(b, 8589934592L)) {
                    textPaint.setTextSize(C7404sl2.c(j2) * textPaint.getTextSize());
                }
                c3370ce0 = c7494t723.c;
                c2510Yd0 = c7494t723.d;
                abstractC0223Cd0 = c7494t723.f;
                if ((abstractC0223Cd0 != null && c2510Yd0 == null && c3370ce0 == null) ? false : true) {
                    c3370ce0 = c3370ce0 == null ? C3370ce0.R : c3370ce0;
                    int i17 = c2510Yd0 != null ? c2510Yd0.a : 0;
                    C2614Zd0 c2614Zd0 = c7494t723.e;
                    int i18 = c2614Zd0 != null ? c2614Zd0.a : 1;
                    C0422Eb c0422Eb2 = (C0422Eb) c0318Db.P;
                    InterfaceC2919aq2 b2 = ((C0327Dd0) c0422Eb2.e).b(abstractC0223Cd0, c3370ce0, i17, i18);
                    if (b2 instanceof C2664Zp2) {
                        typeface = (Typeface) ((C2664Zp2) b2).N;
                    } else {
                        C0556Fi1 c0556Fi1 = new C0556Fi1(b2, c0422Eb2.j);
                        c0422Eb2.j = c0556Fi1;
                        typeface = (Typeface) c0556Fi1.Q;
                    }
                    textPaint.setTypeface(typeface);
                }
                ?? r3 = AL0.a;
                c8298wL0 = c7494t723.k;
                if (c8298wL0 != null) {
                    C8298wL0 c8298wL03 = C8298wL0.P;
                    if (!c8298wL0.equals(AbstractC7947uw1.a.u())) {
                        r3.b(textPaint, c8298wL0);
                    }
                }
                str2 = c7494t723.g;
                if (str2 != null && !str2.equals("")) {
                    textPaint.setFontFeatureSettings(str2);
                }
                c1085Kk2 = c7494t723.j;
                if (c1085Kk2 != null && !c1085Kk2.equals(C1085Kk2.c)) {
                    textPaint.setTextScaleX(textPaint.getTextScaleX() * c1085Kk2.a);
                    textPaint.setTextSkewX(textPaint.getTextSkewX() + c1085Kk2.b);
                }
                InterfaceC0981Jk2 interfaceC0981Jk2 = c7494t723.a;
                textPaint.d(interfaceC0981Jk2.a());
                textPaint.c(interfaceC0981Jk2.b(), 9205357640488583168L, interfaceC0981Jk2.c());
                textPaint.f(c7494t723.n);
                textPaint.g(c7494t723.m);
                textPaint.e(c7494t723.p);
                j = c7494t723.h;
                if (C7654tl2.a(C7404sl2.b(j), 4294967296L) || C7404sl2.c(j) == 0.0f) {
                    c0318Db2 = c0318Db;
                    if (C7654tl2.a(C7404sl2.b(j), 8589934592L)) {
                        textPaint.setLetterSpacing(C7404sl2.c(j));
                    }
                } else {
                    float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
                    float k0 = pw.k0(j);
                    if (textScaleX != 0.0f) {
                        textPaint.setLetterSpacing(k0 / textScaleX);
                    }
                    c0318Db2 = c0318Db;
                }
                boolean z5 = (z4 || !C7654tl2.a(C7404sl2.b(j), 4294967296L) || C7404sl2.c(j) == 0.0f) ? false : true;
                long j3 = ZK.h;
                long j4 = c7494t723.l;
                boolean z6 = ZK.c(j4, j3) && !ZK.c(j4, ZK.g);
                C8663xo c8663xo = c7494t723.i;
                boolean z7 = c8663xo == null && Float.compare(c8663xo.a, 0.0f) != 0;
                c7494t72 = (!z5 || z6 || z7) ? new C7494t72(0L, 0L, null, null, null, null, null, z5 ? j : C7404sl2.c, z7 ? c8663xo : null, null, null, z6 ? j4 : j3, null, null, 63103) : null;
                if (c7494t72 != null) {
                    int size3 = list.size() + 1;
                    r4 = new ArrayList(size3);
                    int i19 = 0;
                    while (i19 < size3) {
                        if (i19 == 0) {
                            c8869yd = new C8869yd(c7494t72, 0, c0422Eb.a.length());
                            i14 = 1;
                        } else {
                            i14 = 1;
                            c8869yd = (C8869yd) c0422Eb.c.get(i19 - 1);
                        }
                        r4.add(c8869yd);
                        i19 += i14;
                    }
                } else {
                    r4 = list;
                }
                str3 = c0422Eb.a;
                textSize = c0422Eb.g.getTextSize();
                c6655pl22 = c0422Eb.b;
                list3 = c0422Eb.d;
                pw2 = c0422Eb.f;
                z = c0422Eb.k;
                C0110Bb c0110Bb = AbstractC0214Cb.a;
                if (z || !C4976j30.c()) {
                    charSequence = str3;
                } else {
                    C1235Lw1 c1235Lw1 = c6655pl22.c;
                    C7976v30 c7976v30 = (c1235Lw1 == null || (c0196Bw12 = c1235Lw1.b) == null) ? null : new C7976v30(c0196Bw12.b);
                    charSequence = C4976j30.a().g(0, str3.length(), (c7976v30 != null && c7976v30.a == 2) ? 1 : 0, str3);
                }
                if (r4.isEmpty() || !list3.isEmpty() || !TX2.b(c6655pl22.b.d, C1189Lk2.c) || !UO2.f(c6655pl22.b.c)) {
                    SpannableString spannableString2 = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                    if (TX2.b(c6655pl22.a.m, C2224Vj2.c)) {
                        spannableString2.setSpan(AbstractC0214Cb.a, 0, str3.length(), 33);
                    }
                    C1235Lw1 c1235Lw12 = c6655pl22.c;
                    z2 = (c1235Lw12 != null || (c0196Bw1 = c1235Lw12.b) == null) ? false : c0196Bw1.a;
                    c2351Wp1 = c6655pl22.b;
                    if (z2 || c2351Wp1.f != null) {
                        LI0 li0 = c2351Wp1.f;
                        li0 = li0 == null ? LI0.c : li0;
                        d = AbstractC8466x03.d(c2351Wp1.c, textSize, pw2);
                        if (!Float.isNaN(d)) {
                            int length = (spannableString2.length() == 0 || AbstractC1564Pa2.N(spannableString2) == '\n') ? spannableString2.length() + 1 : spannableString2.length();
                            int i20 = li0.b;
                            i3 = 0;
                            spannableString2.setSpan(new MI0(d, length, (i20 & 1) > 0, (i20 & 16) > 0, li0.a), 0, spannableString2.length(), 33);
                            c1189Lk2 = c2351Wp1.d;
                            if (c1189Lk2 != null) {
                                long e = UO2.e(i3);
                                long j5 = c1189Lk2.a;
                                boolean a3 = C7404sl2.a(j5, e);
                                long j6 = c1189Lk2.b;
                                if ((!a3 || !C7404sl2.a(j6, UO2.e(i3))) && !UO2.f(j5) && !UO2.f(j6)) {
                                    long b3 = C7404sl2.b(j5);
                                    float k02 = C7654tl2.a(b3, 4294967296L) ? pw2.k0(j5) : C7654tl2.a(b3, 8589934592L) ? C7404sl2.c(j5) * textSize : 0.0f;
                                    long b4 = C7404sl2.b(j6);
                                    spannableString2.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(k02), (int) Math.ceil(C7654tl2.a(b4, 4294967296L) ? pw2.k0(j6) : C7654tl2.a(b4, 8589934592L) ? C7404sl2.c(j6) * textSize : 0.0f)), 0, spannableString2.length(), 33);
                                }
                            }
                            arrayList = new ArrayList(r4.size());
                            size = r4.size();
                            for (i4 = 0; i4 < size; i4++) {
                                Object obj = r4.get(i4);
                                Object obj2 = ((C8869yd) obj).a;
                                C7494t72 c7494t724 = (C7494t72) obj2;
                                if (((c7494t724.f == null && c7494t724.d == null && c7494t724.c == null) ? false : true) || ((C7494t72) obj2).e != null) {
                                    arrayList.add(obj);
                                }
                            }
                            C7494t72 c7494t725 = c6655pl22.a;
                            AbstractC0223Cd0 abstractC0223Cd02 = c7494t725.f;
                            C7494t72 c7494t726 = ((abstractC0223Cd02 == null || c7494t725.d != null || c7494t725.c != null) && c7494t725.e == null) ? null : new C7494t72(0L, 0L, c7494t725.c, c7494t725.d, c7494t725.e, abstractC0223Cd02, null, 0L, null, null, null, 0L, null, null, 65475);
                            C3726e4 c3726e4 = new C3726e4(26, spannableString2, c0318Db2);
                            if (arrayList.size() <= 1) {
                                int size4 = arrayList.size();
                                int i21 = size4 * 2;
                                Integer[] numArr2 = new Integer[i21];
                                for (int i22 = 0; i22 < i21; i22++) {
                                    numArr2[i22] = 0;
                                }
                                int size5 = arrayList.size();
                                for (int i23 = 0; i23 < size5; i23++) {
                                    C8869yd c8869yd2 = (C8869yd) arrayList.get(i23);
                                    numArr2[i23] = Integer.valueOf(c8869yd2.b);
                                    numArr2[i23 + size4] = Integer.valueOf(c8869yd2.c);
                                }
                                Integer[] numArr3 = numArr2;
                                if (numArr3.length > 1) {
                                    Arrays.sort(numArr3);
                                }
                                if (i21 == 0) {
                                    throw new NoSuchElementException("Array is empty.");
                                }
                                int intValue = numArr2[0].intValue();
                                int i24 = 0;
                                while (i24 < i21) {
                                    Integer num = numArr2[i24];
                                    int intValue2 = num.intValue();
                                    if (intValue2 == intValue) {
                                        arrayList2 = arrayList;
                                        c7494t722 = c7494t726;
                                        numArr = numArr2;
                                        i5 = i21;
                                        i6 = 1;
                                    } else {
                                        int size6 = arrayList.size();
                                        c7494t722 = c7494t726;
                                        int i25 = 0;
                                        while (i25 < size6) {
                                            ArrayList arrayList3 = arrayList;
                                            C8869yd c8869yd3 = (C8869yd) arrayList.get(i25);
                                            Integer[] numArr4 = numArr2;
                                            int i26 = c8869yd3.b;
                                            int i27 = i21;
                                            int i28 = c8869yd3.c;
                                            if (i26 != i28 && AbstractC0014Ad.c(intValue, intValue2, i26, i28)) {
                                                C7494t72 c7494t727 = (C7494t72) c8869yd3.a;
                                                c7494t726 = c7494t726 != null ? c7494t726.c(c7494t727) : c7494t727;
                                            }
                                            i25++;
                                            arrayList = arrayList3;
                                            numArr2 = numArr4;
                                            i21 = i27;
                                        }
                                        arrayList2 = arrayList;
                                        numArr = numArr2;
                                        i5 = i21;
                                        i6 = 1;
                                        if (c7494t726 != null) {
                                            c3726e4.i(c7494t726, Integer.valueOf(intValue), num);
                                        }
                                        intValue = intValue2;
                                    }
                                    i24 += i6;
                                    c7494t726 = c7494t722;
                                    arrayList = arrayList2;
                                    numArr2 = numArr;
                                    i21 = i5;
                                }
                            } else if (!arrayList.isEmpty()) {
                                C7494t72 c7494t728 = (C7494t72) ((C8869yd) arrayList.get(0)).a;
                                c3726e4.i(c7494t726 != null ? c7494t726.c(c7494t728) : c7494t728, Integer.valueOf(((C8869yd) arrayList.get(0)).b), Integer.valueOf(((C8869yd) arrayList.get(0)).c));
                            }
                            size2 = r4.size();
                            i7 = 0;
                            z3 = false;
                            while (i7 < size2) {
                                C8869yd c8869yd4 = (C8869yd) r4.get(i7);
                                int i29 = c8869yd4.b;
                                if (i29 < 0 || i29 >= spannableString2.length() || (i11 = c8869yd4.c) <= i29 || i11 > spannableString2.length()) {
                                    i10 = size2;
                                    spannableString = spannableString2;
                                    pw3 = pw2;
                                } else {
                                    C7494t72 c7494t729 = (C7494t72) c8869yd4.a;
                                    C8663xo c8663xo2 = c7494t729.i;
                                    int i30 = c8869yd4.b;
                                    int i31 = c8869yd4.c;
                                    if (c8663xo2 != null) {
                                        spannableString2.setSpan(new C8913yo(c8663xo2.a, 0), i30, i31, 33);
                                    }
                                    InterfaceC0981Jk2 interfaceC0981Jk22 = c7494t729.a;
                                    AbstractC8466x03.e(spannableString2, interfaceC0981Jk22.a(), i30, i31);
                                    AbstractC1321Ms b5 = interfaceC0981Jk22.b();
                                    float c = interfaceC0981Jk22.c();
                                    if (b5 != null) {
                                        if (b5 instanceof L62) {
                                            AbstractC8466x03.e(spannableString2, ((L62) b5).a, i30, i31);
                                        } else {
                                            spannableString2.setSpan(new C4350gY1((AbstractC4099fY1) b5, c), i30, i31, 33);
                                        }
                                    }
                                    C2224Vj2 c2224Vj2 = c7494t729.m;
                                    if (c2224Vj2 != null) {
                                        int i32 = c2224Vj2.a;
                                        spannableString2.setSpan(new C2328Wj2((i32 | 1) == i32, (i32 | 2) == i32), i30, i31, 33);
                                    }
                                    spannableString = spannableString2;
                                    i10 = size2;
                                    pw3 = pw2;
                                    AbstractC8466x03.f(spannableString2, c7494t729.b, pw2, i30, i31);
                                    String str4 = c7494t729.g;
                                    if (str4 != null) {
                                        C0535Fd0 c0535Fd0 = new C0535Fd0(str4, 0);
                                        i12 = 33;
                                        spannableString.setSpan(c0535Fd0, i30, i31, 33);
                                    } else {
                                        i12 = 33;
                                    }
                                    C1085Kk2 c1085Kk22 = c7494t729.j;
                                    if (c1085Kk22 != null) {
                                        spannableString.setSpan(new ScaleXSpan(c1085Kk22.a), i30, i31, i12);
                                        spannableString.setSpan(new C8913yo(c1085Kk22.b, 1), i30, i31, i12);
                                    }
                                    C8298wL0 c8298wL04 = c7494t729.k;
                                    if (c8298wL04 != null) {
                                        spannableString.setSpan(r3.a(c8298wL04), i30, i31, i12);
                                    }
                                    long j7 = c7494t729.l;
                                    if (j7 != 16) {
                                        spannableString.setSpan(new BackgroundColorSpan(AbstractC5216k03.j(j7)), i30, i31, 33);
                                    }
                                    C4601hY1 c4601hY1 = c7494t729.n;
                                    if (c4601hY1 != null) {
                                        int j8 = AbstractC5216k03.j(c4601hY1.a);
                                        long j9 = c4601hY1.b;
                                        float e2 = C7891ui1.e(j9);
                                        float f = C7891ui1.f(j9);
                                        float f2 = c4601hY1.c;
                                        C5101jY1 c5101jY1 = new C5101jY1(j8, e2, f, f2 == 0.0f ? Float.MIN_VALUE : f2);
                                        i13 = 33;
                                        spannableString.setSpan(c5101jY1, i30, i31, 33);
                                    } else {
                                        i13 = 33;
                                    }
                                    AbstractC3213c10 abstractC3213c10 = c7494t729.p;
                                    if (abstractC3213c10 != null) {
                                        spannableString.setSpan(new C3464d10(abstractC3213c10), i30, i31, i13);
                                    }
                                    long j10 = c7494t729.h;
                                    if (C7654tl2.a(C7404sl2.b(j10), 4294967296L) || C7654tl2.a(C7404sl2.b(j10), 8589934592L)) {
                                        z3 = true;
                                    }
                                }
                                i7++;
                                pw2 = pw3;
                                spannableString2 = spannableString;
                                size2 = i10;
                            }
                            SpannableString spannableString3 = spannableString2;
                            PW pw4 = pw2;
                            if (z3) {
                                int size7 = r4.size();
                                int i33 = 0;
                                while (i33 < size7) {
                                    C8869yd c8869yd5 = (C8869yd) r4.get(i33);
                                    int i34 = c8869yd5.b;
                                    C7494t72 c7494t7210 = (C7494t72) c8869yd5.a;
                                    if (i34 >= 0 && i34 < spannableString3.length() && (i9 = c8869yd5.c) > i34) {
                                        if (i9 > spannableString3.length()) {
                                            i8 = 1;
                                            i33 += i8;
                                        } else {
                                            long j11 = c7494t7210.h;
                                            long b6 = C7404sl2.b(j11);
                                            Object c8532xH0 = C7654tl2.a(b6, 4294967296L) ? new C8532xH0(pw4.k0(j11)) : C7654tl2.a(b6, 8589934592L) ? new C8282wH0(C7404sl2.c(j11)) : null;
                                            if (c8532xH0 != null) {
                                                spannableString3.setSpan(c8532xH0, i34, i9, 33);
                                            }
                                        }
                                    }
                                    i8 = 1;
                                    i33 += i8;
                                }
                            }
                            if (list3.size() <= 0) {
                                C8869yd c8869yd6 = (C8869yd) list3.get(0);
                                AbstractC8232w42.l(c8869yd6.a);
                                for (Object obj3 : spannableString3.getSpans(c8869yd6.b, c8869yd6.c, C2248Vp2.class)) {
                                    spannableString3.removeSpan((C2248Vp2) obj3);
                                }
                                throw null;
                            }
                            c0422Eb = this;
                            charSequence = spannableString3;
                        }
                    } else {
                        float d2 = AbstractC8466x03.d(c2351Wp1.c, textSize, pw2);
                        if (!Float.isNaN(d2)) {
                            spannableString2.setSpan(new JI0(d2), 0, spannableString2.length(), 33);
                        }
                    }
                    i3 = 0;
                    c1189Lk2 = c2351Wp1.d;
                    if (c1189Lk2 != null) {
                    }
                    arrayList = new ArrayList(r4.size());
                    size = r4.size();
                    while (i4 < size) {
                    }
                    C7494t72 c7494t7252 = c6655pl22.a;
                    AbstractC0223Cd0 abstractC0223Cd022 = c7494t7252.f;
                    if (abstractC0223Cd022 == null || c7494t7252.d != null || c7494t7252.c != null) {
                    }
                    C3726e4 c3726e42 = new C3726e4(26, spannableString2, c0318Db2);
                    if (arrayList.size() <= 1) {
                    }
                    size2 = r4.size();
                    i7 = 0;
                    z3 = false;
                    while (i7 < size2) {
                    }
                    SpannableString spannableString32 = spannableString2;
                    PW pw42 = pw2;
                    if (z3) {
                    }
                    if (list3.size() <= 0) {
                    }
                }
                c0422Eb.h = charSequence;
                c0422Eb.i = new KD0(charSequence, c0422Eb.g, c0422Eb.l);
                return;
            }
            i = 3;
            c0422Eb.l = i;
            c0318Db = new C0318Db(c0422Eb, i15);
            C3901el2 c3901el22 = c2351Wp12.i;
            if (c3901el22 == null) {
            }
            textPaint.setFlags(c3901el22.b ? textPaint.getFlags() | 128 : textPaint.getFlags() & (-129));
            i2 = c3901el22.a;
            if (i2 == 1) {
            }
            boolean z42 = !list.isEmpty();
            long b7 = C7404sl2.b(c7494t723.b);
            a = C7654tl2.a(b7, 4294967296L);
            long j22 = c7494t723.b;
            if (a) {
            }
            c3370ce0 = c7494t723.c;
            c2510Yd0 = c7494t723.d;
            abstractC0223Cd0 = c7494t723.f;
            if ((abstractC0223Cd0 != null && c2510Yd0 == null && c3370ce0 == null) ? false : true) {
            }
            ?? r32 = AL0.a;
            c8298wL0 = c7494t723.k;
            if (c8298wL0 != null) {
            }
            str2 = c7494t723.g;
            if (str2 != null) {
                textPaint.setFontFeatureSettings(str2);
            }
            c1085Kk2 = c7494t723.j;
            if (c1085Kk2 != null) {
                textPaint.setTextScaleX(textPaint.getTextScaleX() * c1085Kk2.a);
                textPaint.setTextSkewX(textPaint.getTextSkewX() + c1085Kk2.b);
            }
            InterfaceC0981Jk2 interfaceC0981Jk23 = c7494t723.a;
            textPaint.d(interfaceC0981Jk23.a());
            textPaint.c(interfaceC0981Jk23.b(), 9205357640488583168L, interfaceC0981Jk23.c());
            textPaint.f(c7494t723.n);
            textPaint.g(c7494t723.m);
            textPaint.e(c7494t723.p);
            j = c7494t723.h;
            if (C7654tl2.a(C7404sl2.b(j), 4294967296L)) {
            }
            c0318Db2 = c0318Db;
            if (C7654tl2.a(C7404sl2.b(j), 8589934592L)) {
            }
            if (z42) {
            }
            long j32 = ZK.h;
            long j42 = c7494t723.l;
            if (ZK.c(j42, j32)) {
            }
            C8663xo c8663xo3 = c7494t723.i;
            if (c8663xo3 == null) {
            }
            if (z5) {
            }
            if (c7494t72 != null) {
            }
            str3 = c0422Eb.a;
            textSize = c0422Eb.g.getTextSize();
            c6655pl22 = c0422Eb.b;
            list3 = c0422Eb.d;
            pw2 = c0422Eb.f;
            z = c0422Eb.k;
            C0110Bb c0110Bb2 = AbstractC0214Cb.a;
            if (z) {
            }
            charSequence = str3;
            if (r4.isEmpty()) {
            }
            if (charSequence instanceof Spannable) {
            }
            if (TX2.b(c6655pl22.a.m, C2224Vj2.c)) {
            }
            C1235Lw1 c1235Lw122 = c6655pl22.c;
            if (c1235Lw122 != null) {
            }
            c2351Wp1 = c6655pl22.b;
            if (z2) {
            }
            LI0 li02 = c2351Wp1.f;
            if (li02 == null) {
            }
            d = AbstractC8466x03.d(c2351Wp1.c, textSize, pw2);
            if (!Float.isNaN(d)) {
            }
            i3 = 0;
            c1189Lk2 = c2351Wp1.d;
            if (c1189Lk2 != null) {
            }
            arrayList = new ArrayList(r4.size());
            size = r4.size();
            while (i4 < size) {
            }
            C7494t72 c7494t72522 = c6655pl22.a;
            AbstractC0223Cd0 abstractC0223Cd0222 = c7494t72522.f;
            if (abstractC0223Cd0222 == null || c7494t72522.d != null || c7494t72522.c != null) {
            }
            C3726e4 c3726e422 = new C3726e4(26, spannableString2, c0318Db2);
            if (arrayList.size() <= 1) {
            }
            size2 = r4.size();
            i7 = 0;
            z3 = false;
            while (i7 < size2) {
            }
            SpannableString spannableString322 = spannableString2;
            PW pw422 = pw2;
            if (z3) {
            }
            if (list3.size() <= 0) {
            }
        }
        i = 2;
        c0422Eb.l = i;
        c0318Db = new C0318Db(c0422Eb, i15);
        C3901el2 c3901el222 = c2351Wp12.i;
        if (c3901el222 == null) {
        }
        textPaint.setFlags(c3901el222.b ? textPaint.getFlags() | 128 : textPaint.getFlags() & (-129));
        i2 = c3901el222.a;
        if (i2 == 1) {
        }
        boolean z422 = !list.isEmpty();
        long b72 = C7404sl2.b(c7494t723.b);
        a = C7654tl2.a(b72, 4294967296L);
        long j222 = c7494t723.b;
        if (a) {
        }
        c3370ce0 = c7494t723.c;
        c2510Yd0 = c7494t723.d;
        abstractC0223Cd0 = c7494t723.f;
        if ((abstractC0223Cd0 != null && c2510Yd0 == null && c3370ce0 == null) ? false : true) {
        }
        ?? r322 = AL0.a;
        c8298wL0 = c7494t723.k;
        if (c8298wL0 != null) {
        }
        str2 = c7494t723.g;
        if (str2 != null) {
        }
        c1085Kk2 = c7494t723.j;
        if (c1085Kk2 != null) {
        }
        InterfaceC0981Jk2 interfaceC0981Jk232 = c7494t723.a;
        textPaint.d(interfaceC0981Jk232.a());
        textPaint.c(interfaceC0981Jk232.b(), 9205357640488583168L, interfaceC0981Jk232.c());
        textPaint.f(c7494t723.n);
        textPaint.g(c7494t723.m);
        textPaint.e(c7494t723.p);
        j = c7494t723.h;
        if (C7654tl2.a(C7404sl2.b(j), 4294967296L)) {
        }
        c0318Db2 = c0318Db;
        if (C7654tl2.a(C7404sl2.b(j), 8589934592L)) {
        }
        if (z422) {
        }
        long j322 = ZK.h;
        long j422 = c7494t723.l;
        if (ZK.c(j422, j322)) {
        }
        C8663xo c8663xo32 = c7494t723.i;
        if (c8663xo32 == null) {
        }
        if (z5) {
        }
        if (c7494t72 != null) {
        }
        str3 = c0422Eb.a;
        textSize = c0422Eb.g.getTextSize();
        c6655pl22 = c0422Eb.b;
        list3 = c0422Eb.d;
        pw2 = c0422Eb.f;
        z = c0422Eb.k;
        C0110Bb c0110Bb22 = AbstractC0214Cb.a;
        if (z) {
        }
        charSequence = str3;
        if (r4.isEmpty()) {
        }
        if (charSequence instanceof Spannable) {
        }
        if (TX2.b(c6655pl22.a.m, C2224Vj2.c)) {
        }
        C1235Lw1 c1235Lw1222 = c6655pl22.c;
        if (c1235Lw1222 != null) {
        }
        c2351Wp1 = c6655pl22.b;
        if (z2) {
        }
        LI0 li022 = c2351Wp1.f;
        if (li022 == null) {
        }
        d = AbstractC8466x03.d(c2351Wp1.c, textSize, pw2);
        if (!Float.isNaN(d)) {
        }
        i3 = 0;
        c1189Lk2 = c2351Wp1.d;
        if (c1189Lk2 != null) {
        }
        arrayList = new ArrayList(r4.size());
        size = r4.size();
        while (i4 < size) {
        }
        C7494t72 c7494t725222 = c6655pl22.a;
        AbstractC0223Cd0 abstractC0223Cd02222 = c7494t725222.f;
        if (abstractC0223Cd02222 == null || c7494t725222.d != null || c7494t725222.c != null) {
        }
        C3726e4 c3726e4222 = new C3726e4(26, spannableString2, c0318Db2);
        if (arrayList.size() <= 1) {
        }
        size2 = r4.size();
        i7 = 0;
        z3 = false;
        while (i7 < size2) {
        }
        SpannableString spannableString3222 = spannableString2;
        PW pw4222 = pw2;
        if (z3) {
        }
        if (list3.size() <= 0) {
        }
    }

    @Override // defpackage.InterfaceC2143Up1
    public final float a() {
        KD0 kd0 = this.i;
        if (!Float.isNaN(kd0.e)) {
            return kd0.e;
        }
        TextPaint textPaint = kd0.b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = kd0.a;
        lineInstance.setText(new FC(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, new C4356ga(3));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new C1727Qp1(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                C1727Qp1 c1727Qp1 = (C1727Qp1) priorityQueue.peek();
                if (c1727Qp1 != null && ((Number) c1727Qp1.O).intValue() - ((Number) c1727Qp1.N).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new C1727Qp1(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        Iterator it = priorityQueue.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            C1727Qp1 c1727Qp12 = (C1727Qp1) it.next();
            f = Math.max(f, Layout.getDesiredWidth(charSequence, ((Number) c1727Qp12.N).intValue(), ((Number) c1727Qp12.O).intValue(), textPaint));
        }
        kd0.e = f;
        return f;
    }

    @Override // defpackage.InterfaceC2143Up1
    public final boolean b() {
        C0556Fi1 c0556Fi1 = this.j;
        if (!(c0556Fi1 != null ? c0556Fi1.q() : false)) {
            if (this.k || !RS2.e(this.b)) {
                return false;
            }
            CP cp = C5727m30.a;
            CP cp2 = C5727m30.a;
            J92 j92 = (J92) cp2.O;
            if (j92 == null) {
                if (C4976j30.c()) {
                    j92 = cp2.t();
                    cp2.O = j92;
                } else {
                    j92 = AbstractC7542tJ2.a;
                }
            }
            if (!((Boolean) j92.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC2143Up1
    public final float c() {
        return this.i.b();
    }
}
