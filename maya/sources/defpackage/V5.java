package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class V5 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        V5 v5 = (V5) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        v5.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x0004, B:7:0x000e, B:9:0x0019, B:13:0x002c, B:16:0x0037, B:25:0x0042, B:28:0x0051, B:31:0x005d, B:32:0x005b, B:21:0x006a), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e A[EDGE_INSN: B:38:0x006e->B:39:0x006e BREAK  A[LOOP:0: B:2:0x0003->B:23:0x0003], SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        LX2.c(obj);
        while (true) {
            try {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                while (i < 256 && (str = (String) W5.b.poll()) != null) {
                    W5.c.decrementAndGet();
                    sb.append(AbstractC2757aC0.a(str));
                    i++;
                }
                if (i == 0) {
                    File file = W5.a;
                    String sb2 = sb.toString();
                    File file2 = W5.a;
                    if (file2 != null) {
                        try {
                            if (file2.length() > 200000) {
                                try {
                                    try {
                                        String k = AbstractC1250Ma0.k(file2);
                                        int length = k.length() - 100000;
                                        if (length < 0) {
                                            length = 0;
                                        }
                                        int K = AbstractC1564Pa2.K(k, '\n', length, false, 4);
                                        if (K >= 0) {
                                            length = K + 1;
                                        }
                                        AbstractC1250Ma0.o(file2, k.substring(length));
                                    } catch (Throwable unused) {
                                    }
                                } catch (Exception unused2) {
                                    AbstractC1250Ma0.o(file2, "");
                                }
                            }
                            AbstractC1250Ma0.d(file2, sb2);
                        } catch (Exception unused3) {
                        }
                    }
                    StringBuilder sb3 = new StringBuilder();
                    int i2 = 0;
                    while (i2 < 256) {
                        W5.c.decrementAndGet();
                        sb3.append(AbstractC2757aC0.a(str));
                        i2++;
                    }
                    if (i2 == 0) {
                        break;
                    }
                }
            } catch (Throwable th) {
                W5.d.set(false);
                if (!W5.b.isEmpty()) {
                    W5.a();
                }
                throw th;
            }
        }
        W5.d.set(false);
        if (!W5.b.isEmpty()) {
            W5.a();
        }
        return C0589Fq2.a;
    }
}
