package defpackage;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Cz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0311Cz0 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;

    public C0311Cz0(int i, boolean z) {
        switch (i) {
            case 3:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new Object();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.a = true;
                return;
        }
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(AbstractC7889ui.a);
        arrayList2.add(AbstractC7889ui.c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                    if (AbstractC7889ui.a(size, (Rational) it2.next(), AbstractC6716q02.c)) {
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static HashMap f(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = d(arrayList).iterator();
        while (it.hasNext()) {
            hashMap.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : hashMap.keySet()) {
                if (AbstractC7889ui.a(size, rational, AbstractC6716q02.c)) {
                    ((List) hashMap.get(rational)).add(size);
                }
            }
        }
        return hashMap;
    }

    public static void h(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void i(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public String a() {
        StringBuilder sb;
        C0781Hm2 c0781Hm2;
        int Q;
        String substring;
        boolean z = true;
        StringBuilder sb2 = new StringBuilder();
        loop0: while (true) {
            int i = 0;
            do {
                Set set = C0885Im2.a;
                while (true) {
                    sb = (StringBuilder) this.d;
                    c0781Hm2 = null;
                    if (i >= sb.length()) {
                        break;
                    }
                    char charAt = sb.charAt(i);
                    if (charAt == '\n') {
                        c0781Hm2 = new C0781Hm2(C0885Im2.c(i + 1, sb), true);
                        break;
                    }
                    if (AbstractC1564Pa2.y(".!?।…", charAt)) {
                        while (true) {
                            i++;
                            if (i >= sb.length() || (!AbstractC1564Pa2.y(".!?।…", sb.charAt(i)) && !AbstractC1564Pa2.y("\"')]*”’", sb.charAt(i)))) {
                                break;
                            }
                        }
                        if (i >= sb.length()) {
                            break;
                        }
                        if (AbstractC5857mZ2.c(sb.charAt(i))) {
                            c0781Hm2 = new C0781Hm2(C0885Im2.c(i, sb), true);
                            break;
                        }
                    } else {
                        if (AbstractC1564Pa2.y(",;:—–", charAt)) {
                            if (charAt != 8212 && charAt != 8211) {
                                int i2 = i + 1;
                                if (i2 >= sb.length()) {
                                    break;
                                }
                                if (AbstractC5857mZ2.c(sb.charAt(i2))) {
                                    c0781Hm2 = new C0781Hm2(C0885Im2.c(i2, sb), false);
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                }
                c0781Hm2 = new C0781Hm2(C0885Im2.c(i + 1, sb), false);
                if (c0781Hm2 != null) {
                    i = c0781Hm2.a;
                    substring = sb.substring(0, i);
                    if (!c0781Hm2.b) {
                        if (this.a) {
                            break;
                        }
                    } else {
                        sb2.append(g(substring, this.a));
                        this.a = false;
                        break;
                    }
                } else {
                    break loop0;
                }
            } while (!C0885Im2.a(substring));
            sb2.append(g(substring, true));
            this.a = true;
            sb.delete(0, i);
        }
        if (sb.length() > 320 && (Q = AbstractC1564Pa2.Q(sb, new char[]{' ', '\t'}, AbstractC1564Pa2.G(sb), false)) > 0) {
            int i3 = Q + 1;
            String substring2 = sb.substring(0, i3);
            sb2.append(g(substring2, this.a));
            if (!this.a && !C0885Im2.a(substring2)) {
                z = false;
            }
            this.a = z;
            sb.delete(0, i3);
        }
        return sb2.toString();
    }

    public String b() {
        StringBuilder sb = (StringBuilder) this.d;
        try {
            String sb2 = sb.toString();
            sb.setLength(0);
            boolean z = this.a;
            this.a = false;
            return AbstractC2396Xa2.p(sb2) ? sb2 : g(sb2, z);
        } catch (Exception e) {
            Set set = C1404Nm2.a;
            C1404Nm2.f(e);
            String sb3 = sb.toString();
            sb.setLength(0);
            this.a = false;
            return sb3;
        }
    }

    public ArrayList c(InterfaceC6683ps2 interfaceC6683ps2) {
        Size[] sizeArr;
        int n = interfaceC6683ps2.n();
        List<Pair> list = (List) ((InterfaceC4186fu0) interfaceC6683ps2).d(InterfaceC4186fu0.s, null);
        if (list != null) {
            for (Pair pair : list) {
                if (((Integer) pair.first).intValue() == n) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
        }
        sizeArr = null;
        List asList = sizeArr != null ? Arrays.asList(sizeArr) : null;
        if (asList == null) {
            asList = ((InterfaceC0822Hx) this.b).m(n);
        }
        ArrayList arrayList = new ArrayList(asList);
        Collections.sort(arrayList, new JL(true));
        arrayList.isEmpty();
        return arrayList;
    }

    public int[] e() {
        synchronized (this) {
            try {
                if (!this.a) {
                    return null;
                }
                long[] jArr = (long[]) this.b;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    int i4 = 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.c;
                    if (z != zArr[i2]) {
                        int[] iArr = (int[]) this.d;
                        if (!z) {
                            i4 = 2;
                        }
                        iArr[i2] = i4;
                    } else {
                        ((int[]) this.d)[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.a = false;
                return (int[]) ((int[]) this.d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        r2 = "tool";
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:68:0x0104. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0218 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String g(String str, boolean z) {
        int i;
        Set set = C0885Im2.a;
        ArrayList d = C0885Im2.d(str);
        String str2 = null;
        if (!d.isEmpty()) {
            Iterator it = d.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                C6738q6 c6738q6 = (C6738q6) this.b;
                if (hasNext) {
                    String str3 = (String) it.next();
                    if (!AbstractC1564Pa2.y(str3, '_') || (!C0885Im2.a.contains(str3) && !((HashSet) ((C3874ef) c6738q6.b).P).contains(str3))) {
                    }
                } else {
                    int size = d.size() - 1;
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            int i3 = i2 + 1;
                            if (TX2.b(d.get(i3), "brief") && (TX2.b(d.get(i2), "goodbye") || TX2.b(d.get(i2), "bye"))) {
                                break;
                            }
                            i2 = i3;
                        } else if (c6738q6.a) {
                            int size2 = d.size() - 1;
                            for (int i4 = 0; i4 < size2; i4++) {
                                if (TX2.b(d.get(i4), "tool") || TX2.b(d.get(i4), "function")) {
                                    if (C0885Im2.b.contains(d.get(i4 + 1))) {
                                    }
                                }
                            }
                            if (!z && C0885Im2.b(str, d)) {
                                if (!d.isEmpty()) {
                                    Iterator it2 = d.iterator();
                                    while (it2.hasNext()) {
                                        if (C0885Im2.c.contains((String) it2.next())) {
                                            str2 = "work";
                                            break;
                                        }
                                    }
                                }
                                int size3 = d.size();
                                int i5 = 0;
                                while (i5 < size3) {
                                    String str4 = (String) d.get(i5);
                                    int i6 = i5 + 1;
                                    String str5 = (String) SK.N(i6, d);
                                    String str6 = (String) SK.N(i5 + 2, d);
                                    int hashCode = str4.hashCode();
                                    Set set2 = C0885Im2.e;
                                    Set set3 = C0885Im2.d;
                                    switch (hashCode) {
                                        case -1383261863:
                                            if (str4.equals("boss's")) {
                                                str2 = "third";
                                                break;
                                            } else {
                                                i5 = i6;
                                            }
                                        case -836031945:
                                            if (str4.equals("user's")) {
                                                str2 = "third";
                                                break;
                                            } else {
                                                i5 = i6;
                                            }
                                        case 3325:
                                            if (str4.equals("he")) {
                                                if (SK.D(set3, str5)) {
                                                    if (!TX2.b(str5, "is")) {
                                                        str2 = "third";
                                                        break;
                                                    }
                                                }
                                                if (TX2.b(str5, "is") && SK.D(set2, str6)) {
                                                    str2 = "third";
                                                }
                                            } else {
                                                continue;
                                            }
                                            i5 = i6;
                                            break;
                                        case 3029869:
                                            if (str4.equals("boss") && SK.D(set3, str5)) {
                                                str2 = "third";
                                                break;
                                            }
                                            i5 = i6;
                                            break;
                                        case 3196649:
                                            if (str4.equals("he's") && SK.D(set2, str5)) {
                                                str2 = "third";
                                                break;
                                            }
                                            i5 = i6;
                                            break;
                                        case 3599307:
                                            if (str4.equals("user")) {
                                                if (!TX2.b(SK.N(i5 - 1, d), "the") && !SK.D(set3, str5)) {
                                                }
                                                str2 = "third";
                                                break;
                                            } else {
                                                continue;
                                            }
                                            i5 = i6;
                                            break;
                                        default:
                                            i5 = i6;
                                    }
                                }
                                int i7 = 0;
                                while (true) {
                                    if (i7 < d.size()) {
                                        for (List list : C0885Im2.f) {
                                            if (list.size() + i7 <= d.size()) {
                                                Iterable k = TK.k(list);
                                                if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
                                                    C8954yy0 it3 = k.iterator();
                                                    while (it3.P) {
                                                        int a = it3.a();
                                                        if (!TX2.b(d.get(i7 + a), list.get(a))) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                i = list.size();
                                                if (i <= 0) {
                                                    int i8 = i + i7;
                                                    int min = Math.min(d.size(), i8 + 3);
                                                    while (i8 < min) {
                                                        if (!C0885Im2.g.contains(d.get(i8)) || SK.D(C0885Im2.h, SK.N(i8 + 1, d))) {
                                                            i8++;
                                                        } else {
                                                            str2 = "plan";
                                                        }
                                                    }
                                                }
                                                i7++;
                                            }
                                        }
                                        i = 0;
                                        if (i <= 0) {
                                        }
                                        i7++;
                                    }
                                }
                            }
                        }
                    }
                    str2 = "brief";
                }
            }
        }
        if (str2 == null) {
            return str;
        }
        try {
            ((InterfaceC0543Ff0) this.c).l(str2);
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public void j(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            try {
                if (this.a) {
                    ((ArrayDeque) this.c).add(new C03(runnable, executor));
                } else {
                    this.a = true;
                    l(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k() {
        synchronized (this.b) {
            try {
                if (((ArrayDeque) this.c).isEmpty()) {
                    this.a = false;
                    return;
                }
                C03 c03 = (C03) ((ArrayDeque) this.c).remove();
                l(c03.b, c03.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(Runnable runnable, Executor executor) {
        try {
            executor.execute(new RunnableC2622Zf0(27, this, runnable));
        } catch (RejectedExecutionException unused) {
            k();
        }
    }

    public C0311Cz0(InterfaceC0822Hx interfaceC0822Hx, Size size) {
        Rational rational;
        this.b = interfaceC0822Hx;
        interfaceC0822Hx.b();
        interfaceC0822Hx.c();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List m = interfaceC0822Hx.m(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
            if (m.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(m, new JL(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.c = rational;
        this.a = rational == null || rational.getNumerator() >= rational.getDenominator();
        this.d = new MV(interfaceC0822Hx, rational);
    }

    public C0311Cz0(int i) {
        this.b = new long[i];
        this.c = new boolean[i];
        this.d = new int[i];
    }

    public C0311Cz0(C6738q6 c6738q6, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.b = c6738q6;
        this.c = interfaceC0543Ff0;
        this.d = new StringBuilder();
    }
}
