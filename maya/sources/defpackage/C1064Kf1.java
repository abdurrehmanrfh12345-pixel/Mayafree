package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: Kf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1064Kf1 extends C1263Md1 {
    public final C1263Md1 o;
    public boolean p;

    public C1064Kf1(int i, Z42 z42, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, C1263Md1 c1263Md1) {
        super(i, z42, interfaceC0543Ff0, interfaceC0543Ff02);
        this.o = c1263Md1;
        c1263Md1.k();
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x009d, B:31:0x00a4, B:34:0x00ad, B:35:0x00ae, B:44:0x00b9, B:47:0x00cc, B:48:0x00bf, B:51:0x00e1, B:52:0x00e2, B:53:0x009a, B:54:0x0050, B:55:0x005b, B:33:0x00a5), top: B:10:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x009d, B:31:0x00a4, B:34:0x00ad, B:35:0x00ae, B:44:0x00b9, B:47:0x00cc, B:48:0x00bf, B:51:0x00e1, B:52:0x00e2, B:53:0x009a, B:54:0x0050, B:55:0x005b, B:33:0x00a5), top: B:10:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x009d, B:31:0x00a4, B:34:0x00ad, B:35:0x00ae, B:44:0x00b9, B:47:0x00cc, B:48:0x00bf, B:51:0x00e1, B:52:0x00e2, B:53:0x009a, B:54:0x0050, B:55:0x005b, B:33:0x00a5), top: B:10:0x0020, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, k03] */
    @Override // defpackage.C1263Md1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC5216k03 v() {
        int i;
        C1263Md1 c1263Md1 = this.o;
        if (c1263Md1.m || c1263Md1.c) {
            return new Object();
        }
        C1056Kd1 c1056Kd1 = this.h;
        int i2 = this.b;
        HashMap c = c1056Kd1 != null ? AbstractC2731a52.c(c1263Md1, this, c1263Md1.e()) : null;
        Object obj = AbstractC2731a52.b;
        synchronized (obj) {
            try {
                AbstractC2731a52.d(this);
                if (c1056Kd1 != null && c1056Kd1.d != 0) {
                    AbstractC5216k03 y = y(this.o.d(), c, this.o.e());
                    if (!y.equals(X42.a)) {
                        return y;
                    }
                    C1056Kd1 w = this.o.w();
                    if (w != null) {
                        w.i(c1056Kd1);
                    } else {
                        this.o.A(c1056Kd1);
                        this.h = null;
                    }
                    if (this.o.d() < i2) {
                        this.o.u();
                    }
                    C1263Md1 c1263Md12 = this.o;
                    c1263Md12.r(c1263Md12.e().e(i2).d(this.j));
                    this.o.z(i2);
                    C1263Md1 c1263Md13 = this.o;
                    i = this.d;
                    this.d = -1;
                    if (i < 0) {
                        int[] iArr = c1263Md13.k;
                        int length = iArr.length;
                        int[] copyOf = Arrays.copyOf(iArr, length + 1);
                        copyOf[length] = i;
                        c1263Md13.k = copyOf;
                    } else {
                        c1263Md13.getClass();
                    }
                    C1263Md1 c1263Md14 = this.o;
                    Z42 z42 = this.j;
                    c1263Md14.getClass();
                    synchronized (obj) {
                        c1263Md14.j = c1263Md14.j.h(z42);
                        C1263Md1 c1263Md15 = this.o;
                        int[] iArr2 = this.k;
                        c1263Md15.getClass();
                        if (iArr2.length != 0) {
                            int[] iArr3 = c1263Md15.k;
                            if (iArr3.length != 0) {
                                int length2 = iArr3.length;
                                int length3 = iArr2.length;
                                int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                                System.arraycopy(iArr2, 0, copyOf2, length2, length3);
                                iArr2 = copyOf2;
                            }
                            c1263Md15.k = iArr2;
                        }
                    }
                    this.m = true;
                    if (!this.p) {
                        this.p = true;
                        this.o.l();
                    }
                    return X42.a;
                }
                a();
                if (this.o.d() < i2) {
                }
                C1263Md1 c1263Md122 = this.o;
                c1263Md122.r(c1263Md122.e().e(i2).d(this.j));
                this.o.z(i2);
                C1263Md1 c1263Md132 = this.o;
                i = this.d;
                this.d = -1;
                if (i < 0) {
                }
                C1263Md1 c1263Md142 = this.o;
                Z42 z422 = this.j;
                c1263Md142.getClass();
                synchronized (obj) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
