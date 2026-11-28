package okhttp3.internal.publicsuffix;

import defpackage.AbstractC1564Pa2;
import defpackage.AbstractC1907Si1;
import defpackage.AbstractC5894mj;
import defpackage.B10;
import defpackage.C0450Ei;
import defpackage.C10;
import defpackage.C1310Mp0;
import defpackage.C2126Ul0;
import defpackage.C6390oi;
import defpackage.C6948qw1;
import defpackage.H30;
import defpackage.PE1;
import defpackage.PZ2;
import defpackage.SK;
import defpackage.TX2;
import defpackage.VT1;
import defpackage.XT1;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "Mp0", "okhttp"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = Collections.singletonList("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{'.'}, 0, 6);
        return TX2.b(SK.S(d0), "") ? SK.G(d0) : d0;
    }

    public final String a(String str) {
        String str2;
        String str3;
        String str4;
        List list;
        int size;
        int size2;
        List c = c(IDN.toUnicode(str));
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        C6948qw1 c6948qw1 = C6948qw1.a;
                        C6948qw1.a.getClass();
                        C6948qw1.i(5, "Failed to read public suffix list", e2);
                        if (z) {
                        }
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size3 = c.size();
        byte[][] bArr = new byte[size3];
        for (int i = 0; i < size3; i++) {
            bArr[i] = ((String) c.get(i)).getBytes(StandardCharsets.UTF_8);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                str2 = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                bArr2 = null;
            }
            str2 = C1310Mp0.c(bArr2, bArr, i2);
            if (str2 != null) {
                break;
            }
            i2++;
        }
        if (size3 > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i3 = 0; i3 < length; i3++) {
                bArr3[i3] = e;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    bArr4 = null;
                }
                str3 = C1310Mp0.c(bArr4, bArr3, i3);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            int i4 = size3 - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    bArr5 = null;
                }
                str4 = C1310Mp0.c(bArr5, bArr, i5);
                if (str4 != null) {
                    break;
                }
            }
        }
        str4 = null;
        if (str4 != null) {
            list = AbstractC1564Pa2.d0("!".concat(str4), new char[]{'.'}, 0, 6);
        } else if (str2 == null && str3 == null) {
            list = f;
        } else {
            List list2 = H30.N;
            List d0 = str2 != null ? AbstractC1564Pa2.d0(str2, new char[]{'.'}, 0, 6) : list2;
            if (str3 != null) {
                list2 = AbstractC1564Pa2.d0(str3, new char[]{'.'}, 0, 6);
            }
            list = d0.size() > list2.size() ? d0 : list2;
        }
        if (c.size() == list.size() && ((String) list.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) list.get(0)).charAt(0) == '!') {
            size = c.size();
            size2 = list.size();
        } else {
            size = c.size();
            size2 = list.size() + 1;
        }
        int i6 = size - size2;
        VT1 c6390oi = new C6390oi(c(str), 1);
        if (i6 < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested element count ", i6, " is less than zero.").toString());
        }
        if (i6 != 0) {
            c6390oi = c6390oi instanceof C10 ? ((C10) c6390oi).b(i6) : new B10(c6390oi, i6, 0);
        }
        return XT1.i(c6390oi, ".", null, 62);
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                return;
            }
            Logger logger = AbstractC1907Si1.a;
            PE1 pe1 = new PE1(new C2126Ul0(new C0450Ei(1, resourceAsStream, new Object())));
            try {
                long readInt = pe1.readInt();
                pe1.i0(readInt);
                byte[] G = pe1.O.G(readInt);
                long readInt2 = pe1.readInt();
                pe1.i0(readInt2);
                byte[] G2 = pe1.O.G(readInt2);
                PZ2.s(pe1, null);
                synchronized (this) {
                    this.c = G;
                    this.d = G2;
                }
            } finally {
            }
        } finally {
            this.b.countDown();
        }
    }
}
