package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: wp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8420wp2 {
    public static final Set a;
    public static final Set b;

    static {
        Collection collection;
        int length = ".,!?;:\"'()[]{}-".length();
        if (length == 0) {
            collection = H30.N;
        } else if (length != 1) {
            collection = new ArrayList(".,!?;:\"'()[]{}-".length());
            for (int i = 0; i < ".,!?;:\"'()[]{}-".length(); i++) {
                collection.add(Character.valueOf(".,!?;:\"'()[]{}-".charAt(i)));
            }
        } else {
            collection = Collections.singletonList(Character.valueOf(".,!?;:\"'()[]{}-".charAt(0)));
        }
        a = SK.t0(SK.d0(TK.m(8230, 2404), collection));
        b = AbstractC7835uU1.h("aur", "ki", "ke", "ka", "ko", "se", "to", "toh", "lekin", "magar", "par", "matlab", "ya", "jo", "jab", "kyunki", "kyuki", "agar", "phir", "fir", "ek", "wo", "woh", "main", "mein", "me", "yaani", "yani", "and", "but", "or", "so", "because", "the", "a", "of", "with", "that", "if", "when", "then", "actually", "basically", "um", "umm", "uh", "uhh", "hmm", "err", "like", new String(new int[]{2350, 2340, 2354, 2348}, 0, 4), new String(new int[]{2351, 2366, 2344, 2368}, 0, 4), new String(new int[]{2324, 2352}, 0, 2), new String(new int[]{2351, 2366}, 0, 2), new String(new int[]{2354, 2375, 2325, 2367, 2344}, 0, 5), new String(new int[]{2325, 2381, 2351, 2379, 2306, 2325, 2367}, 0, 7), new String(new int[]{2309, 2327, 2352}, 0, 3), new String(new int[]{2332, 2348}, 0, 2), new String(new int[]{2340, 2379}, 0, 2), new String(new int[]{2325, 2367}, 0, 2), new String(new int[]{2325, 2368}, 0, 2), new String(new int[]{2325, 2375}, 0, 2), new String(new int[]{2325, 2366}, 0, 2), new String(new int[]{2325, 2379}, 0, 2), new String(new int[]{2360, 2375}, 0, 2), new String(new int[]{2346, 2352}, 0, 2), new String(new int[]{2350, 2327, 2352}, 0, 3), new String(new int[]{2347, 2367, 2352}, 0, 3), new String(new int[]{2332, 2379}, 0, 2), new String(new int[]{2319, 2325}, 0, 2), new String(new int[]{2357, 2379}, 0, 2), new String(new int[]{2357, 2361}, 0, 2), new String(new int[]{2350, 2376, 2306}, 0, 3), new String(new int[]{2350, 2375, 2306}, 0, 3));
    }

    public static String a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean contains = a.contains(Character.valueOf(lowerCase.charAt(!z ? i : length)));
            if (z) {
                if (!contains) {
                    break;
                }
                length--;
            } else if (contains) {
                i++;
            } else {
                z = true;
            }
        }
        return lowerCase.subSequence(i, length + 1).toString();
    }

    public static boolean b(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return false;
        }
        if (AbstractC2396Xa2.m(lowerCase, ",", false) || AbstractC2396Xa2.m(lowerCase, "...", false) || AbstractC2396Xa2.m(lowerCase, "…", false) || AbstractC2396Xa2.m(lowerCase, "-", false)) {
            return true;
        }
        String str2 = (String) SK.T(d(lowerCase));
        if (str2 == null) {
            return false;
        }
        return b.contains(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ed, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r13, r0, false) != false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104 A[LOOP:3: B:31:0x0099->B:41:0x0104, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112 A[EDGE_INSN: B:42:0x0112->B:43:0x0112 BREAK  A[LOOP:3: B:31:0x0099->B:41:0x0104], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(String str, String str2) {
        int[] iArr;
        int i;
        char c;
        boolean z;
        int max;
        int i2 = 1;
        String obj = AbstractC1564Pa2.s0(str2).toString();
        ArrayList d = d(str);
        char c2 = 3;
        boolean z2 = false;
        List d0 = AbstractC1564Pa2.d0(obj, new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d0) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        if (d.isEmpty() || arrayList.isEmpty()) {
            return obj;
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a((String) it.next()));
        }
        if (d.size() * arrayList2.size() > 40000) {
            return obj;
        }
        int[] iArr2 = new int[arrayList2.size() + 1];
        int size = d.size();
        if (1 <= size) {
            int i3 = 1;
            while (true) {
                iArr = new int[arrayList2.size() + i2];
                int size2 = arrayList2.size();
                if (i2 <= size2) {
                    int i4 = i2;
                    while (true) {
                        String str3 = (String) d.get(i3 - 1);
                        int i5 = i4 - 1;
                        String str4 = (String) arrayList2.get(i5);
                        if (str3.length() == 0 || str4.length() == 0) {
                            i = i2;
                            boolean z3 = z2;
                            c = c2;
                            z = z3;
                        } else {
                            if (str3.equals(str4)) {
                                boolean z4 = z2;
                                c = c2;
                                z = z4;
                            } else {
                                String str5 = str3.length() <= str4.length() ? str3 : str4;
                                if (str3.length() <= str4.length()) {
                                    str3 = str4;
                                }
                                c = 3;
                                if (str5.length() >= 3) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                i = 1;
                            }
                            i = 1;
                            max = iArr2[i5] + 1;
                            iArr[i4] = max;
                            if (i4 != size2) {
                                break;
                            }
                            i4 += i;
                            i2 = i;
                            char c3 = c;
                            z2 = z;
                            c2 = c3;
                        }
                        max = Math.max(iArr2[i4], iArr[i5]);
                        iArr[i4] = max;
                        if (i4 != size2) {
                        }
                    }
                } else {
                    i = i2;
                    boolean z5 = z2;
                    c = c2;
                    z = z5;
                }
                if (i3 == size) {
                    break;
                }
                i3 += i;
                iArr2 = iArr;
                i2 = i;
                char c4 = c;
                z2 = z;
                c2 = c4;
            }
            iArr2 = iArr;
        }
        int i6 = iArr2[arrayList2.size()];
        if (i6 * 100 < d.size() * 60) {
            return obj;
        }
        int size3 = arrayList2.size();
        while (size3 > 0 && iArr2[size3 - 1] == i6) {
            size3--;
        }
        return SK.R(SK.F(arrayList, size3), " ", null, null, null, 62);
    }

    public static ArrayList d(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(a((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
