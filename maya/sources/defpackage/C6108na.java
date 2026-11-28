package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* renamed from: na, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6108na implements Comparator {
    public static final C6108na b = new C6108na(0);
    public static final C6108na c = new C6108na(1);
    public static final C6108na d = new C6108na(2);
    public static final C6108na e = new C6108na(3);
    public static final C6108na f = new C6108na(4);
    public static final /* synthetic */ C6108na g = new C6108na(5);
    public final /* synthetic */ int a;

    public /* synthetic */ C6108na(int i) {
        this.a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c5, code lost:
    
        if (defpackage.TX2.c(r5, r6) < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00da, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d7, code lost:
    
        if (r8 < r9) goto L28;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i = -1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                WF1 f2 = ((C7581tT1) obj).f();
                WF1 f3 = ((C7581tT1) obj2).f();
                int compare = Float.compare(f2.a, f3.a);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(f2.b, f3.b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(f2.d, f3.d);
                return compare3 != 0 ? compare3 : Float.compare(f2.c, f3.c);
            case 1:
                WF1 f4 = ((C7581tT1) obj).f();
                WF1 f5 = ((C7581tT1) obj2).f();
                int compare4 = Float.compare(f5.c, f4.c);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(f4.b, f5.b);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(f4.d, f5.d);
                return compare6 != 0 ? compare6 : Float.compare(f5.a, f4.a);
            case 2:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj2;
                int compare7 = Float.compare(((WF1) c1727Qp1.N).b, ((WF1) c1727Qp12.N).b);
                return compare7 != 0 ? compare7 : Float.compare(((WF1) c1727Qp1.N).d, ((WF1) c1727Qp12.N).d);
            case 3:
                C1882Sc0 c1882Sc0 = (C1882Sc0) obj;
                C1882Sc0 c1882Sc02 = (C1882Sc0) obj2;
                if (PQ2.d(c1882Sc0) && PQ2.d(c1882Sc02)) {
                    UD0 g2 = AbstractC4793iJ2.g(c1882Sc0);
                    UD0 g3 = AbstractC4793iJ2.g(c1882Sc02);
                    if (!TX2.b(g2, g3)) {
                        Object[] objArr = new UD0[16];
                        int i3 = 0;
                        while (g2 != null) {
                            int i4 = i3 + 1;
                            if (objArr.length < i4) {
                                objArr = Arrays.copyOf(objArr, Math.max(i4, objArr.length * 2));
                            }
                            if (i3 != 0) {
                                AbstractC6140ni.i(objArr, objArr, 0 + 1, 0, i3);
                            }
                            objArr[0] = g2;
                            i3++;
                            g2 = g2.s();
                        }
                        Object[] objArr2 = new UD0[16];
                        int i5 = 0;
                        while (g3 != null) {
                            int i6 = i5 + 1;
                            if (objArr2.length < i6) {
                                objArr2 = Arrays.copyOf(objArr2, Math.max(i6, objArr2.length * 2));
                            }
                            if (i5 != 0) {
                                AbstractC6140ni.i(objArr2, objArr2, 0 + 1, 0, i5);
                            }
                            objArr2[0] = g3;
                            i5++;
                            g3 = g3.s();
                        }
                        int min = Math.min(i3 - 1, i5 - 1);
                        if (min >= 0) {
                            while (TX2.b(objArr[i2], objArr2[i2])) {
                                if (i2 != min) {
                                    i2++;
                                }
                            }
                            return TX2.c(((UD0) objArr[i2]).t(), ((UD0) objArr2[i2]).t());
                        }
                        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
                    }
                } else {
                    if (PQ2.d(c1882Sc0)) {
                        return -1;
                    }
                    if (PQ2.d(c1882Sc02)) {
                        return 1;
                    }
                }
                return 0;
            case 4:
                UD0 ud0 = (UD0) obj;
                UD0 ud02 = (UD0) obj2;
                int c2 = TX2.c(ud02.X, ud0.X);
                return c2 != 0 ? c2 : TX2.c(ud0.hashCode(), ud02.hashCode());
            case 5:
                C3605da0 c3605da0 = (C3605da0) obj;
                C3605da0 c3605da02 = (C3605da0) obj2;
                return !c3605da0.N.equals(c3605da02.N) ? c3605da0.N.compareTo(c3605da02.N) : (c3605da0.a() > c3605da02.a() ? 1 : (c3605da0.a() == c3605da02.a() ? 0 : -1));
            case 6:
                return AbstractC6467p03.b(Integer.valueOf(((C4369gd0) obj2).d), Integer.valueOf(((C4369gd0) obj).d));
            case 7:
                return AbstractC6467p03.b(Integer.valueOf(((C8869yd) obj).b), Integer.valueOf(((C8869yd) obj2).b));
            case 8:
                String str = ((C9127zf) obj).b;
                Locale locale = Locale.ROOT;
                return AbstractC6467p03.b(str.toLowerCase(locale), ((C9127zf) obj2).b.toLowerCase(locale));
            case 9:
                return AbstractC6467p03.b(Long.valueOf(((C1685Qf) obj2).d), Long.valueOf(((C1685Qf) obj).d));
            case 10:
                Map map = AbstractC0862Ih.a;
                return AbstractC6467p03.b(Integer.valueOf(AbstractC0862Ih.a(((C9127zf) obj).b).length()), Integer.valueOf(AbstractC0862Ih.a(((C9127zf) obj2).b).length()));
            case 11:
                return AbstractC6467p03.b(Long.valueOf(((C5898mk) obj2).a), Long.valueOf(((C5898mk) obj).a));
            case 12:
                return AbstractC6467p03.b(Integer.valueOf(((O71) obj2).g), Integer.valueOf(((O71) obj).g));
            case TYPE_UINT32_VALUE:
                return AbstractC6467p03.b(Integer.valueOf(((C6668pp) obj2).c), Integer.valueOf(((C6668pp) obj).c));
            case TYPE_ENUM_VALUE:
                return AbstractC6467p03.b(Double.valueOf(((C0206Bz) obj2).b), Double.valueOf(((C0206Bz) obj).b));
            case 15:
                return AbstractC6467p03.b(Integer.valueOf(((OL1) obj).a), Integer.valueOf(((OL1) obj2).a));
            case 16:
                return AbstractC6467p03.b(((Number) obj).intValue() == 18 ? 0 : r0, ((Number) obj2).intValue() == 18 ? 0 : 1);
            case TYPE_SINT32_VALUE:
                C1727Qp1 c1727Qp13 = (C1727Qp1) obj;
                long longValue = ((Number) c1727Qp13.N).longValue() * ((Number) c1727Qp13.N).longValue();
                Object obj3 = c1727Qp13.O;
                Long valueOf = Long.valueOf((((Number) obj3).longValue() * ((Number) obj3).longValue()) + longValue);
                C1727Qp1 c1727Qp14 = (C1727Qp1) obj2;
                long longValue2 = ((Number) c1727Qp14.N).longValue() * ((Number) c1727Qp14.N).longValue();
                Object obj4 = c1727Qp14.O;
                return AbstractC6467p03.b(valueOf, Long.valueOf((((Number) obj4).longValue() * ((Number) obj4).longValue()) + longValue2));
            case TYPE_SINT64_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((FS) obj2).a), Long.valueOf(((FS) obj).a));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC6467p03.b(Integer.valueOf(((OL1) obj).a), Integer.valueOf(((OL1) obj2).a));
            case 20:
                int intValue = ((Number) obj2).intValue();
                int[] iArr = AbstractC9062zO2.a;
                return AbstractC6467p03.b(Integer.valueOf(iArr[intValue & 7]), Integer.valueOf(iArr[((Number) obj).intValue() & 7]));
            case 21:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                int min2 = Math.min(str2.length(), str3.length());
                for (int i7 = 4; i7 < min2; i7++) {
                    char charAt = str2.charAt(i7);
                    char charAt2 = str3.charAt(i7);
                    if (charAt != charAt2) {
                        break;
                    }
                }
                int length = str2.length();
                int length2 = str3.length();
                if (length == length2) {
                    return 0;
                }
                break;
            case 22:
                return AbstractC6467p03.b((Integer) ((C1727Qp1) obj2).O, (Integer) ((C1727Qp1) obj).O);
            case 23:
                return AbstractC6467p03.b(Long.valueOf(((FI) obj2).g), Long.valueOf(((FI) obj).g));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC6467p03.b((Float) ((C1727Qp1) obj2).O, (Float) ((C1727Qp1) obj).O);
            case 25:
                return AbstractC6467p03.b(Long.valueOf(((C7571tR) obj).o), Long.valueOf(((C7571tR) obj2).o));
            case 26:
                return AbstractC6467p03.b(Long.valueOf(((C7571tR) obj).o), Long.valueOf(((C7571tR) obj2).o));
            case 27:
                return AbstractC6467p03.b(Long.valueOf(((C7571tR) obj2).a), Long.valueOf(((C7571tR) obj).a));
            case 28:
                return AbstractC6467p03.b(Long.valueOf(((C7571tR) obj).a), Long.valueOf(((C7571tR) obj2).a));
            default:
                return AbstractC6467p03.b(((File) obj).getName(), ((File) obj2).getName());
        }
    }
}
