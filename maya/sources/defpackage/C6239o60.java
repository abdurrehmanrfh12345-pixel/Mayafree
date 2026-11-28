package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: o60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6239o60 {
    public static final List a = TK.m("SEGV_", "BUS_", "ILL_", "FPE_", "TRAP_", "SYS_");

    public static String a(byte[] bArr, C5989n60 c5989n60) {
        int i = c5989n60.d;
        StringBuilder sb = new StringBuilder(Math.min(i, 300));
        int i2 = c5989n60.c;
        int i3 = i + i2;
        while (i2 < i3 && sb.length() < 300) {
            int i4 = bArr[i2] & 255;
            if (32 <= i4 && i4 < 127) {
                sb.append((char) i4);
            }
            i2++;
        }
        return AbstractC4244g8.l(sb);
    }

    public static ArrayList b(byte[] bArr) {
        Object obj;
        boolean z;
        int i;
        long j;
        C5989n60 c5989n60;
        Object obj2;
        boolean z2;
        Object obj3;
        Object obj4;
        Object obj5;
        long j2;
        int i2;
        Object obj6;
        Object obj7;
        int i3 = 0;
        ArrayList d = d(bArr, 0, Math.min(bArr.length, 524288));
        String str = null;
        if (d == null) {
            return null;
        }
        Iterator it = d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C5989n60 c5989n602 = (C5989n60) obj;
            if (c5989n602.a == 6 && c5989n602.b == 0) {
                break;
            }
        }
        C5989n60 c5989n603 = (C5989n60) obj;
        if (c5989n603 == null) {
            return null;
        }
        Iterator it2 = d.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            z = true;
            i = 2;
            j = c5989n603.e;
            if (!hasNext) {
                c5989n60 = null;
                break;
            }
            C5989n60 c5989n604 = (C5989n60) it2.next();
            if (c5989n604.a == 16 && c5989n604.b == 2) {
                int i4 = c5989n604.d;
                int i5 = c5989n604.c;
                ArrayList d2 = d(bArr, i5, i4 + i5);
                if (d2 == null) {
                    continue;
                } else {
                    Iterator it3 = d2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj6 = null;
                            break;
                        }
                        obj6 = it3.next();
                        C5989n60 c5989n605 = (C5989n60) obj6;
                        if (c5989n605.a == 1 && c5989n605.b == 0) {
                            break;
                        }
                    }
                    C5989n60 c5989n606 = (C5989n60) obj6;
                    if (c5989n606 != null && c5989n606.e == j) {
                        Iterator it4 = d2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                obj7 = null;
                                break;
                            }
                            obj7 = it4.next();
                            C5989n60 c5989n607 = (C5989n60) obj7;
                            if (c5989n607.a == 2 && c5989n607.b == 2) {
                                break;
                            }
                        }
                        c5989n60 = (C5989n60) obj7;
                    }
                }
            }
        }
        if (c5989n60 == null) {
            return null;
        }
        int i6 = c5989n60.d;
        int i7 = c5989n60.c;
        ArrayList d3 = d(bArr, i7, i6 + i7);
        if (d3 == null) {
            return null;
        }
        Iterator it5 = d3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it5.next();
            C5989n60 c5989n608 = (C5989n60) obj2;
            if (c5989n608.a == 2 && c5989n608.b == 2) {
                break;
            }
        }
        C5989n60 c5989n609 = (C5989n60) obj2;
        String a2 = c5989n609 != null ? a(bArr, c5989n609) : null;
        if (a2 == null) {
            a2 = "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it6 = d3.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            C5989n60 c5989n6010 = (C5989n60) it6.next();
            if (c5989n6010.b == i) {
                int i8 = c5989n6010.a;
                if (i8 == 7) {
                    String a3 = a(bArr, c5989n6010);
                    if (!(!AbstractC2396Xa2.p(a3))) {
                        a3 = str;
                    }
                    if (a3 != null) {
                        arrayList.add("note: ".concat(a3));
                    }
                }
                if (i8 == 4 && i3 < 32) {
                    int i9 = c5989n6010.d;
                    int i10 = c5989n6010.c;
                    ArrayList d4 = d(bArr, i10, i9 + i10);
                    if (d4 != null) {
                        Iterator it7 = d4.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it7.next();
                            C5989n60 c5989n6011 = (C5989n60) obj3;
                            if (c5989n6011.a == 4 && c5989n6011.b == i) {
                                break;
                            }
                        }
                        C5989n60 c5989n6012 = (C5989n60) obj3;
                        String a4 = c5989n6012 != null ? a(bArr, c5989n6012) : null;
                        if (a4 == null) {
                            a4 = "";
                        }
                        Iterator it8 = d4.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                obj4 = null;
                                break;
                            }
                            obj4 = it8.next();
                            C5989n60 c5989n6013 = (C5989n60) obj4;
                            if (c5989n6013.a == 6) {
                                i2 = 2;
                                if (c5989n6013.b == 2) {
                                    break;
                                }
                            } else {
                                i2 = 2;
                            }
                            i = i2;
                        }
                        C5989n60 c5989n6014 = (C5989n60) obj4;
                        String a5 = c5989n6014 != null ? a(bArr, c5989n6014) : null;
                        if (a5 == null) {
                            a5 = "";
                        }
                        if (a4.length() == 0 && a5.length() == 0) {
                            z2 = true;
                        } else {
                            if (a4.length() > 0) {
                                j2 = 0;
                                z2 = true;
                            } else {
                                Iterator it9 = d4.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        z2 = true;
                                        obj5 = null;
                                        break;
                                    }
                                    obj5 = it9.next();
                                    C5989n60 c5989n6015 = (C5989n60) obj5;
                                    z2 = true;
                                    if (c5989n6015.a == 1 && c5989n6015.b == 0) {
                                        break;
                                    }
                                }
                                C5989n60 c5989n6016 = (C5989n60) obj5;
                                j2 = c5989n6016 != null ? c5989n6016.e : 0L;
                            }
                            Integer valueOf = Integer.valueOf(i3);
                            if (a4.length() == 0) {
                                a4 = "?";
                            }
                            String j0 = AbstractC1564Pa2.j0(a5, '/', a5);
                            arrayList.add(String.format("#%02d %s (%s)", Arrays.copyOf(new Object[]{valueOf, a4, j0.length() != 0 ? j0 : "?"}, 3)) + (j2 != 0 ? AbstractC5894mj.s(" +", Long.toHexString(j2)) : ""));
                            i3++;
                        }
                        z = z2;
                        str = null;
                        i = 2;
                    }
                }
            }
            z2 = z;
            z = z2;
            str = null;
            i = 2;
        }
        if (i3 == 0) {
            return null;
        }
        if (a2.length() == 0) {
            a2 = "?";
        }
        return SK.d0(Collections.singletonList("== the other threads =="), SK.d0(arrayList, Collections.singletonList("== crashed thread: " + ((Object) a2) + " (tid " + j + ") ==")));
    }

    public static String c(byte[] bArr) {
        try {
            if (bArr.length == 0) {
                return "";
            }
            int min = Math.min(bArr.length, 512);
            int i = 0;
            while (true) {
                if (i < min) {
                    int i2 = bArr[i] & 255;
                    if (i2 != 9 && i2 != 10 && i2 != 13 && (i2 < 32 || i2 == 127)) {
                        break;
                    }
                    i++;
                } else if (min > 0) {
                    String str = new String(bArr, 0, Math.min(bArr.length, 524288), GC.c);
                    return (str.length() <= 6000 ? AbstractC1564Pa2.s0(str) : AbstractC1564Pa2.s0(str.substring(0, 6000))).toString();
                }
            }
            return e(6000, bArr);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static ArrayList d(byte[] bArr, int i, int i2) {
        Long f;
        if (i < 0 || i2 > bArr.length || i > i2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int[] iArr = {i};
        while (iArr[0] < i2 && arrayList.size() < 20000 && (f = f(bArr, iArr, i2)) != null) {
            long longValue = f.longValue();
            int i3 = (int) (longValue >>> 3);
            int i4 = (int) (longValue & 7);
            if (i3 > 0) {
                if (i4 == 0) {
                    Long f2 = f(bArr, iArr, i2);
                    if (f2 == null) {
                        break;
                    }
                    arrayList.add(new C5989n60(i3, i4, 0, 0, f2.longValue()));
                } else if (i4 == 1) {
                    int i5 = iArr[0] + 8;
                    if (i5 > i2) {
                        break;
                    }
                    iArr[0] = i5;
                } else if (i4 == 2) {
                    Long f3 = f(bArr, iArr, i2);
                    if (f3 == null) {
                        break;
                    }
                    long longValue2 = f3.longValue();
                    if (longValue2 < 0) {
                        break;
                    }
                    int i6 = iArr[0];
                    if (longValue2 > i2 - i6) {
                        break;
                    }
                    int i7 = (int) longValue2;
                    arrayList.add(new C5989n60(i3, i4, i6, i7, 0L));
                    iArr[0] = iArr[0] + i7;
                } else if (i4 == 5) {
                    int i8 = iArr[0] + 4;
                    if (i8 > i2) {
                        break;
                    }
                    iArr[0] = i8;
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(int i, byte[] bArr) {
        ArrayList<String> arrayList;
        int length;
        int i2;
        ArrayList arrayList2 = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        StringBuilder sb = new StringBuilder(300);
        int min = Math.min(bArr.length, 524288);
        for (int i3 = 0; i3 < min; i3++) {
            int i4 = bArr[i3] & 255;
            if (32 > i4 || i4 >= 127) {
                if (sb.length() >= 4) {
                    arrayList2.add(sb.toString());
                }
                sb.setLength(0);
            } else {
                sb.append((char) i4);
                if (sb.length() >= 300) {
                    arrayList2.add(sb.toString());
                    sb.setLength(0);
                }
            }
        }
        if (sb.length() >= 4) {
            arrayList2.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(Math.min(i, 1024));
        HashSet hashSet = new HashSet();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (AbstractC2396Xa2.u(str, "SIG", false) && 6 <= (length = str.length()) && length < 11) {
                for (0; i2 < str.length(); i2 + 1) {
                    char charAt = str.charAt(i2);
                    i2 = ('A' <= charAt && charAt < '[') ? i2 + 1 : 0;
                }
                if (hashSet.add(str)) {
                    continue;
                } else if (str.length() + sb2.length() + 1 <= i) {
                    sb2.append(str);
                    sb2.append('\n');
                }
            }
            Iterator it2 = a.iterator();
            while (it2.hasNext()) {
                if (AbstractC2396Xa2.u(str, (String) it2.next(), false)) {
                    for (int i5 = 0; i5 < str.length(); i5++) {
                        char charAt2 = str.charAt(i5);
                        if (('A' > charAt2 || charAt2 >= '[') && charAt2 != '_') {
                            break;
                        }
                    }
                    if (hashSet.add(str)) {
                    }
                }
            }
        }
        try {
            arrayList = b(bArr);
        } catch (Throwable unused) {
            arrayList = null;
        }
        if (arrayList != null) {
            for (String str2 : arrayList) {
                if (str2.length() + sb2.length() + 1 > i) {
                    break;
                }
                sb2.append(str2);
                sb2.append('\n');
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String str3 = (String) it3.next();
            if (hashSet.add(str3)) {
                if (str3.length() + sb2.length() + 1 > i) {
                    break;
                }
                sb2.append(str3);
                sb2.append('\n');
            }
        }
        return AbstractC4244g8.l(sb2);
    }

    public static Long f(byte[] bArr, int[] iArr, int i) {
        long j = 0;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i3 >= i || i2 > 63) {
                return null;
            }
            iArr[0] = i3 + 1;
            j |= (r4 & Byte.MAX_VALUE) << i2;
            if ((bArr[i3] & 128) == 0) {
                return Long.valueOf(j);
            }
            i2 += 7;
        }
    }
}
