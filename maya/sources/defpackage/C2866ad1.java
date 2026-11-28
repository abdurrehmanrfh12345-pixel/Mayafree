package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* renamed from: ad1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2866ad1 extends SO2 {
    public static final C5744m71 f;
    public static final C5744m71 g;
    public static final byte[] h;
    public static final byte[] i;
    public static final byte[] j;
    public final C2677Zt b;
    public final List c;
    public final C5744m71 d;
    public long e;

    static {
        Pattern pattern = C5744m71.d;
        f = AbstractC7583tU.c("multipart/mixed");
        AbstractC7583tU.c("multipart/alternative");
        AbstractC7583tU.c("multipart/digest");
        AbstractC7583tU.c("multipart/parallel");
        g = AbstractC7583tU.c("multipart/form-data");
        h = new byte[]{58, 32};
        i = new byte[]{13, 10};
        j = new byte[]{45, 45};
    }

    public C2866ad1(C2677Zt c2677Zt, C5744m71 c5744m71, List list) {
        this.b = c2677Zt;
        this.c = list;
        Pattern pattern = C5744m71.d;
        this.d = AbstractC7583tU.c(c5744m71 + "; boundary=" + c2677Zt.p());
        this.e = -1L;
    }

    @Override // defpackage.SO2
    public final long c() {
        long j2 = this.e;
        if (j2 != -1) {
            return j2;
        }
        long k = k(null, true);
        this.e = k;
        return k;
    }

    @Override // defpackage.SO2
    public final C5744m71 d() {
        return this.d;
    }

    @Override // defpackage.SO2
    public final void j(InterfaceC5183jt interfaceC5183jt) {
        k(interfaceC5183jt, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long k(InterfaceC5183jt interfaceC5183jt, boolean z) {
        C1945Ss c1945Ss;
        InterfaceC5183jt interfaceC5183jt2;
        if (z) {
            Object obj = new Object();
            c1945Ss = obj;
            interfaceC5183jt2 = obj;
        } else {
            c1945Ss = null;
            interfaceC5183jt2 = interfaceC5183jt;
        }
        List list = this.c;
        int size = list.size();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            C2677Zt c2677Zt = this.b;
            byte[] bArr = j;
            byte[] bArr2 = i;
            if (i2 >= size) {
                interfaceC5183jt2.O(bArr);
                interfaceC5183jt2.l(c2677Zt);
                interfaceC5183jt2.O(bArr);
                interfaceC5183jt2.O(bArr2);
                if (!z) {
                    return j2;
                }
                long j3 = j2 + c1945Ss.O;
                c1945Ss.c();
                return j3;
            }
            C2611Zc1 c2611Zc1 = (C2611Zc1) list.get(i2);
            C0675Gm0 c0675Gm0 = c2611Zc1.a;
            interfaceC5183jt2.O(bArr);
            interfaceC5183jt2.l(c2677Zt);
            interfaceC5183jt2.O(bArr2);
            if (c0675Gm0 != null) {
                int size2 = c0675Gm0.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    interfaceC5183jt2.j0(c0675Gm0.e(i3)).O(h).j0(c0675Gm0.h(i3)).O(bArr2);
                }
            }
            SO2 so2 = c2611Zc1.b;
            C5744m71 d = so2.d();
            if (d != null) {
                interfaceC5183jt2.j0("Content-Type: ").j0(d.a).O(bArr2);
            }
            long c = so2.c();
            if (c != -1) {
                interfaceC5183jt2.j0("Content-Length: ").k0(c).O(bArr2);
            } else if (z) {
                c1945Ss.c();
                return -1L;
            }
            interfaceC5183jt2.O(bArr2);
            if (z) {
                j2 += c;
            } else {
                so2.j(interfaceC5183jt2);
            }
            interfaceC5183jt2.O(bArr2);
            i2++;
        }
    }
}
