package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: uc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7866uc0 {
    public static final C7866uc0 f = new C7866uc0(0);
    public static volatile boolean g;
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public C7866uc0(CharSequence charSequence, int i, Locale locale) {
        this.a = 5;
        this.d = charSequence;
        if (charSequence.length() >= 0) {
            if (i >= 0 && i <= charSequence.length()) {
                BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
                this.e = wordInstance;
                this.b = Math.max(0, -50);
                this.c = Math.min(charSequence.length(), i + 50);
                wordInstance.setText(new FC(i, charSequence));
                return;
            }
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
    }

    public static byte[] n(int i) {
        int i2 = i * 2;
        ByteBuffer order = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = GC.a;
        order.put("RIFF".getBytes(charset));
        order.putInt(i2 + 36);
        order.put("WAVE".getBytes(charset));
        order.put("fmt ".getBytes(charset));
        order.putInt(16);
        order.putShort((short) 1);
        order.putShort((short) 1);
        order.putInt(16000);
        order.putInt(32000);
        order.putShort((short) 2);
        order.putShort((short) 16);
        order.put("data".getBytes(charset));
        order.putInt(i2);
        return order.array();
    }

    public synchronized void a(C3857ea2 c3857ea2, A42 a42, List list, boolean z) {
        try {
            this.e = list;
            ((C3886ei) this.d).h(new D42(S42.d(c3857ea2, a42, list, z), S42.k(c3857ea2, list, z), c3857ea2));
            while (true) {
                C3886ei c3886ei = (C3886ei) this.d;
                if (c3886ei.P > this.b) {
                    c3886ei.o();
                } else {
                    this.c++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(int i) {
        int i2 = this.b;
        int i3 = this.c;
        if (i > i3 || i2 > i) {
            throw new IllegalArgumentException(AbstractC5894mj.l(AbstractC5894mj.p(i, i2, "Invalid offset: ", ". Valid range is [", " , "), i3, ']').toString());
        }
    }

    public synchronized void c() {
        ((C3886ei) this.d).clear();
        this.c = 0;
    }

    public void d(String str, String str2, float f2) {
        File file;
        if (!g || (file = (File) this.d) == null) {
            return;
        }
        try {
            if (this.c < 16000) {
                return;
            }
            if (!file.exists() && !file.mkdirs()) {
                return;
            }
            File[] listFiles = file.listFiles(new C8293wK(4));
            if (listFiles != null && listFiles.length >= 200) {
                if (listFiles.length > 1) {
                    Z52 z52 = new Z52(17);
                    if (listFiles.length > 1) {
                        Arrays.sort(listFiles, z52);
                    }
                }
                int length = listFiles.length - 200;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        try {
                            listFiles[i].delete();
                        } catch (Throwable unused) {
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            String format = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
            File file2 = new File(file, str + "_" + System.currentTimeMillis() + "_" + str2 + "_" + format + ".wav");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(n(this.c));
                int i2 = this.c;
                byte[] bArr = new byte[i2 * 2];
                int i3 = this.b - i2;
                if (i3 < 0) {
                    i3 += 64000;
                }
                for (int i4 = 0; i4 < i2; i4++) {
                    short s = ((short[]) this.e)[(i3 + i4) % 64000];
                    int i5 = i4 * 2;
                    bArr[i5] = (byte) (s & 255);
                    bArr[i5 + 1] = (byte) ((s >> 8) & 255);
                }
                fileOutputStream.write(bArr);
                PZ2.s(fileOutputStream, null);
                file2.getName();
            } finally {
            }
        } catch (Throwable unused2) {
        }
    }

    public int e() {
        NK nk = (NK) this.e;
        if (nk == null) {
            return ((String) this.d).length();
        }
        return (nk.b - nk.a()) + (((String) this.d).length() - (this.c - this.b));
    }

    public boolean f(int i) {
        return i <= this.c && this.b + 1 <= i && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean g(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return AbstractC3583dU2.c(Character.codePointBefore((CharSequence) this.d, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        if (r2.c > 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean h() {
        boolean z;
        C3857ea2 c3857ea2;
        D42 d42 = (D42) ((C3886ei) this.d).m();
        if (d42 != null && (c3857ea2 = d42.c) != null) {
            z = true;
            if (c3857ea2.i) {
            }
        }
        z = false;
        return z;
    }

    public boolean i(int i) {
        return i < this.c && this.b <= i && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.d, i));
    }

    public boolean j(int i) {
        if (i >= this.c || this.b > i) {
            return false;
        }
        return AbstractC3583dU2.c(Character.codePointAt((CharSequence) this.d, i));
    }

    public synchronized C1727Qp1 k() {
        if (this.c != 0 && !((C3886ei) this.d).isEmpty()) {
            if (this.c == 1) {
                return new C1727Qp1(((D42) ((C3886ei) this.d).last()).a, 1);
            }
            List m0 = SK.m0(Math.min(this.c, ((C3886ei) this.d).P), SK.q0((C3886ei) this.d));
            List list = S42.a;
            ArrayList arrayList = new ArrayList(UK.t(m0, 10));
            Iterator it = m0.iterator();
            while (it.hasNext()) {
                arrayList.add(((D42) it.next()).b);
            }
            return new C1727Qp1(S42.b(arrayList, ((D42) SK.S(m0)).c, (List) this.e), Integer.valueOf(this.c));
        }
        return null;
    }

    public void l(int i, String str, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("start must be non-negative, but was ", i).toString());
        }
        NK nk = (NK) this.e;
        if (nk == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i, 64);
            int min2 = Math.min(((String) this.d).length() - i2, 64);
            int i3 = i - min;
            ((String) this.d).getChars(i3, i, cArr, 0);
            int i4 = max - min2;
            int i5 = min2 + i2;
            ((String) this.d).getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            NK nk2 = new NK();
            nk2.b = max;
            nk2.e = cArr;
            nk2.c = length;
            nk2.d = i4;
            this.e = nk2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > nk.b - nk.a()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            l(i, str, i2);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > nk.a()) {
            int a = length2 - nk.a();
            int i9 = nk.b;
            do {
                i9 *= 2;
            } while (i9 - nk.b < a);
            char[] cArr2 = new char[i9];
            AbstractC6140ni.h((char[]) nk.e, cArr2, 0, 0, nk.c);
            int i10 = nk.b;
            int i11 = nk.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            AbstractC6140ni.h((char[]) nk.e, cArr2, i13, i11, i12 + i11);
            nk.e = cArr2;
            nk.b = i9;
            nk.d = i13;
        }
        int i14 = nk.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) nk.e;
            AbstractC6140ni.h(cArr3, cArr3, nk.d - i15, i8, i14);
            nk.c = i7;
            nk.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int a2 = nk.a() + i7;
            int a3 = nk.a() + i8;
            int i16 = nk.d;
            char[] cArr4 = (char[]) nk.e;
            AbstractC6140ni.h(cArr4, cArr4, nk.c, i16, a2);
            nk.c += a2 - i16;
            nk.d = a3;
        } else {
            nk.d = nk.a() + i8;
            nk.c = i7;
        }
        str.getChars(0, str.length(), (char[]) nk.e, nk.c);
        nk.c = str.length() + nk.c;
    }

    public synchronized void m(int i) {
        int i2 = this.c - i;
        if (i2 < 0) {
            i2 = 0;
        }
        this.c = i2;
        while (true) {
            C3886ei c3886ei = (C3886ei) this.d;
            if (c3886ei.P > this.c) {
                c3886ei.o();
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                NK nk = (NK) this.e;
                if (nk == null) {
                    return (String) this.d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.d, 0, this.b);
                sb.append((char[]) nk.e, 0, nk.c);
                char[] cArr = (char[]) nk.e;
                int i = nk.d;
                sb.append(cArr, i, nk.b - i);
                String str = (String) this.d;
                sb.append((CharSequence) str, this.c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C7866uc0(File file) {
        this.a = 4;
        this.d = file;
        this.e = new short[64000];
    }

    public C7866uc0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                return;
            case 2:
            default:
                this.a = 0;
                this.b = 0;
                this.c = 0;
                this.d = null;
                this.e = null;
                return;
            case 3:
                this.b = 6;
                this.d = new C3886ei();
                this.e = H30.N;
                return;
        }
    }

    public C7866uc0(int i, int i2, InterfaceC5580lT interfaceC5580lT, InterfaceC1047Kb0 interfaceC1047Kb0) {
        this.a = 2;
        this.d = interfaceC1047Kb0;
        this.b = i;
        this.c = i2;
        this.e = interfaceC5580lT;
    }
}
