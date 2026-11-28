package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: Ks1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1116Ks1 {
    public final int a;
    public int b;
    public boolean c;
    public final Object d;
    public Serializable e;

    public C1116Ks1() {
        this.a = 700;
        this.b = 12;
        this.d = new StringBuilder();
        this.c = true;
    }

    public int a(boolean z) {
        StringBuilder sb = (StringBuilder) this.d;
        for (int min = Math.min(sb.length(), this.a) - 1; min >= 0; min--) {
            char charAt = sb.charAt(min);
            if (charAt == '\n' || AbstractC1564Pa2.y(".?!।", charAt)) {
                int i = min + 1;
                boolean z2 = false;
                if (i < sb.length() ? AbstractC5857mZ2.c(sb.charAt(i)) : !z) {
                    if (charAt == '.') {
                        int i2 = min - 1;
                        int i3 = 0;
                        while (i2 >= 0 && Character.isDigit(sb.charAt(i2))) {
                            i3++;
                            i2--;
                        }
                        if (i3 != 0 && i3 <= 2) {
                            if (i2 >= 0 && sb.charAt(i2) == '(') {
                                i2--;
                            }
                            if (i2 < 0 || AbstractC5857mZ2.c(sb.charAt(i2))) {
                                z2 = true;
                            }
                        }
                        if (!z2) {
                        }
                    }
                    return i;
                }
                continue;
            }
        }
        return -1;
    }

    public ArrayList b() {
        StringBuilder sb;
        Z72 z72;
        int min;
        ArrayList arrayList = new ArrayList();
        while (true) {
            sb = (StringBuilder) this.d;
            boolean z = !AbstractC2396Xa2.p(sb);
            z72 = Z72.DRAIN;
            if (!z) {
                break;
            }
            int length = sb.length();
            int i = this.a;
            if (length <= i) {
                arrayList.add(AbstractC1564Pa2.s0(sb.toString()).toString());
                sb.setLength(0);
                break;
            }
            int a = a(false);
            Integer valueOf = Integer.valueOf(a);
            String str = null;
            if (a <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                min = valueOf.intValue();
            } else {
                min = Math.min(sb.length(), i);
                int lastIndexOf = sb.lastIndexOf(" ", min - 1);
                if (lastIndexOf > min / 2) {
                    min = lastIndexOf;
                }
            }
            String obj = AbstractC1564Pa2.s0(sb.substring(0, min)).toString();
            sb.delete(0, min);
            if (obj.length() != 0) {
                this.c = false;
                this.e = z72;
                str = obj;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        sb.setLength(0);
        if (!arrayList.isEmpty()) {
            this.c = false;
            this.e = z72;
        }
        return arrayList;
    }

    public void c(int i) {
        ((InterfaceC0543Ff0) this.d).l(AbstractC6140ni.m((byte[]) this.e, 0, i));
        byte[] bArr = (byte[]) this.e;
        System.arraycopy(bArr, i, bArr, 0, this.b - i);
        this.b -= i;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [byte[], java.io.Serializable] */
    public void d(int i, byte[] bArr) {
        if (i <= 0) {
            return;
        }
        int i2 = this.b + i;
        byte[] bArr2 = (byte[]) this.e;
        if (i2 > bArr2.length) {
            this.e = Arrays.copyOf(bArr2, Math.max(bArr2.length * 2, i2));
        }
        System.arraycopy(bArr, 0, (byte[]) this.e, this.b, i);
        int i3 = this.b + i;
        this.b = i3;
        if (this.c) {
            int i4 = i3 & (-2);
            if (i4 >= 480) {
                this.c = false;
                c(i4);
                return;
            }
            return;
        }
        while (true) {
            int i5 = this.b;
            int i6 = this.a;
            if (i5 < i6) {
                return;
            } else {
                c(i6);
            }
        }
    }

    public void e() {
        int i = this.b & (-2);
        if (i > 0) {
            c(i);
        }
        this.b = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1727Qp1 f() {
        int i;
        char c;
        char charAt;
        char charAt2;
        int i2 = -1;
        int a = a(true);
        int i3 = 0;
        StringBuilder sb = (StringBuilder) this.d;
        if (a > 0) {
            String obj = AbstractC1564Pa2.s0(sb.substring(0, a)).toString();
            if (obj.length() >= this.b && AbstractC1564Pa2.y(obj, ' ')) {
                return new C1727Qp1(Integer.valueOf(a), Z72.SENTENCE);
            }
        }
        boolean z = this.c;
        int i4 = this.a;
        if (z) {
            int min = Math.min(sb.length(), i4) - 1;
            while (min >= 0) {
                char charAt3 = sb.charAt(min);
                if (AbstractC1564Pa2.y(",;:—…", charAt3) && (i = min + 1) < sb.length()) {
                    int i5 = min - 1;
                    int max = Math.max(i3, min - 48);
                    while (true) {
                        c = ']';
                        if (i5 < max || (charAt2 = sb.charAt(i5)) == ']' || charAt2 == '\n') {
                            break;
                        }
                        if (charAt2 == '[') {
                            break;
                        }
                        i5--;
                    }
                    if (AbstractC5857mZ2.c(sb.charAt(i)) || charAt3 == 8212 || charAt3 == 8230) {
                        int i6 = i3;
                        int i7 = i6;
                        for (String str : AbstractC1564Pa2.d0(sb.substring(i3, i), new char[]{' ', '\t', '\n', '\r'}, i3, 6)) {
                            if (str.length() != 0) {
                                if (str.length() >= 3 && str.charAt(i3) == '[' && str.charAt(str.length() - 1) == c) {
                                    Iterable v = BU2.v(1, str.length() - 1);
                                    if (!(v instanceof Collection) || !((Collection) v).isEmpty()) {
                                        C8954yy0 it = v.iterator();
                                        while (it.P) {
                                            int a2 = it.a();
                                            char charAt4 = str.charAt(a2);
                                            if (('a' > charAt4 || charAt4 >= '{') && (('A' > (charAt = str.charAt(a2)) || charAt >= '[') && str.charAt(a2) != '_')) {
                                            }
                                        }
                                    }
                                }
                                if (i6 > 0) {
                                    i7++;
                                }
                                i6++;
                                i7 += str.length();
                            }
                            i3 = 0;
                            c = ']';
                        }
                        if (i6 >= 4 && i7 >= 25) {
                            i2 = i;
                        }
                        if (i2 > 0) {
                            return new C1727Qp1(Integer.valueOf(i2), Z72.CLAUSE);
                        }
                    }
                }
                min--;
                i3 = 0;
            }
            if (i2 > 0) {
            }
        }
        if (a > 0 || sb.length() <= i4) {
            return null;
        }
        int min2 = Math.min(sb.length(), i4);
        int lastIndexOf = sb.lastIndexOf(" ", min2 - 1);
        if (lastIndexOf > min2 / 2) {
            min2 = lastIndexOf;
        }
        return new C1727Qp1(Integer.valueOf(min2), Z72.LENGTH);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.io.Serializable] */
    public C1116Ks1(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = 4800;
        this.d = interfaceC0543Ff0;
        this.e = new byte[9600];
        this.c = true;
    }
}
