package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* renamed from: xl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8653xl1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ File T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8653xl1(Context context, File file, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = file;
        this.U = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8653xl1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8653xl1(this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x02ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC5404kl1 c5153jl1;
        String str;
        InterfaceC5404kl1 interfaceC5404kl1;
        Object rk1;
        C8653xl1 c8653xl1 = this;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = c8653xl1.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return obj;
        }
        LX2.c(obj);
        C0048Al1 c0048Al1 = C0048Al1.a;
        File m = C0048Al1.m(c8653xl1.S);
        InterfaceC0959Jf0 interfaceC0959Jf0 = c8653xl1.U;
        c8653xl1.R = 1;
        String str2 = "";
        File file = c8653xl1.T;
        InterfaceC4653hl1 n = C0048Al1.n(file);
        if (n instanceof C4402gl1) {
            C4402gl1 c4402gl1 = (C4402gl1) n;
            if (m.isDirectory() || m.mkdirs()) {
                long usableSpace = m.getUsableSpace();
                C0920Iv1 c0920Iv1 = c4402gl1.a;
                long j = c0920Iv1.g;
                if (usableSpace < j + 20971520) {
                    c5153jl1 = new C5153jl1(2, AbstractC1815Rl1.f(AbstractC3953ey2.a(j), "need ", " MB"));
                } else {
                    StringBuilder sb = new StringBuilder();
                    String str3 = c0920Iv1.a;
                    File file2 = new File(m, AbstractC6454oy.g(sb, str3, ".importing"));
                    File file3 = new File(m, str3);
                    AbstractC1250Ma0.f(file2);
                    try {
                        try {
                            byte[] bArr = new byte[65536];
                            Iterator it = SK.e0(new C0816Hv1("", "bundle.json", new File(file, "bundle.json").length()), c0920Iv1.c).iterator();
                            long j2 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    C0816Hv1 c0816Hv1 = (C0816Hv1) it.next();
                                    String str4 = c0816Hv1.b;
                                    File file4 = new File(file, str4);
                                    File file5 = new File(file2, str4);
                                    Iterator it2 = it;
                                    str = str2;
                                    try {
                                        if (!AbstractC2396Xa2.u(file5.getCanonicalPath(), file2.getCanonicalPath() + File.separator, false)) {
                                            AbstractC1250Ma0.f(file2);
                                            c5153jl1 = new C5153jl1(1, "a path leaves the pack");
                                            break;
                                        }
                                        File parentFile = file5.getParentFile();
                                        if (parentFile != null) {
                                            parentFile.mkdirs();
                                        }
                                        try {
                                            FileInputStream fileInputStream = new FileInputStream(file4);
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream(file5);
                                                long j3 = 0;
                                                while (true) {
                                                    try {
                                                        AbstractC3599dY2.d(c8653xl1.O);
                                                        int read = fileInputStream.read(bArr);
                                                        if (read < 0) {
                                                            break;
                                                        }
                                                        fileOutputStream.write(bArr, 0, read);
                                                        byte[] bArr2 = bArr;
                                                        long j4 = read;
                                                        j3 += j4;
                                                        long j5 = j2 + j4;
                                                        j2 = j5;
                                                        interfaceC0959Jf0.j(new Long(j5), new Long(c0920Iv1.g));
                                                        c8653xl1 = this;
                                                        bArr = bArr2;
                                                        c0920Iv1 = c0920Iv1;
                                                    } finally {
                                                    }
                                                }
                                                byte[] bArr3 = bArr;
                                                C0920Iv1 c0920Iv12 = c0920Iv1;
                                                fileOutputStream.flush();
                                                try {
                                                    fileOutputStream.getFD().sync();
                                                } catch (Throwable unused) {
                                                }
                                                PZ2.s(fileOutputStream, null);
                                                PZ2.s(fileInputStream, null);
                                                if (c0816Hv1.a.length() > 0) {
                                                    long j6 = c0816Hv1.c;
                                                    if (j3 != j6) {
                                                        AbstractC1250Ma0.f(file2);
                                                        c5153jl1 = new C5153jl1(4, str4 + " is " + j3 + " bytes, the bundle says " + j6);
                                                        break;
                                                    }
                                                }
                                                c8653xl1 = this;
                                                bArr = bArr3;
                                                it = it2;
                                                str2 = str;
                                                c0920Iv1 = c0920Iv12;
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    PZ2.s(fileInputStream, th);
                                                    throw th2;
                                                }
                                            }
                                        } catch (SecurityException unused2) {
                                            AbstractC1250Ma0.f(file2);
                                            c5153jl1 = new C5153jl1(3, str4);
                                        }
                                    } catch (IOException e) {
                                        e = e;
                                        AbstractC1250Ma0.f(file2);
                                        String message = e.getMessage();
                                        String lowerCase = (message == null ? str : message).toLowerCase(Locale.ROOT);
                                        interfaceC5404kl1 = (AbstractC1564Pa2.x(lowerCase, "enospc", false) || AbstractC1564Pa2.x(lowerCase, "no space", false)) ? new C5153jl1(2, e.getClass().getSimpleName()) : (AbstractC1564Pa2.x(lowerCase, "eacces", false) || AbstractC1564Pa2.x(lowerCase, "permission", false)) ? new C5153jl1(3, e.getClass().getSimpleName()) : new C5153jl1(5, e.getClass().getSimpleName());
                                        c5153jl1 = interfaceC5404kl1;
                                        if (c5153jl1 != enumC7579tT) {
                                        }
                                    }
                                } else {
                                    AbstractC1250Ma0.f(file3);
                                    if (file2.renameTo(file3)) {
                                        InterfaceC4653hl1 n2 = C0048Al1.n(file3);
                                        C4402gl1 c4402gl12 = n2 instanceof C4402gl1 ? (C4402gl1) n2 : null;
                                        if (c4402gl12 == null) {
                                            c5153jl1 = new C5153jl1(5, "the copy is not whole");
                                        } else {
                                            try {
                                                rk1 = Boolean.valueOf(AbstractC1250Ma0.f(file));
                                            } catch (Throwable th3) {
                                                rk1 = new RK1(th3);
                                            }
                                            Object obj2 = Boolean.FALSE;
                                            if (rk1 instanceof RK1) {
                                                rk1 = obj2;
                                            }
                                            boolean z = ((Boolean) rk1).booleanValue() && !file.exists();
                                            C0920Iv1 c0920Iv13 = c4402gl12.a;
                                            String str5 = c0920Iv13.a;
                                            HQ1 hq1 = AbstractC3953ey2.a;
                                            StringBuilder n3 = AbstractC8195vw.n("TTS-LOCAL plain pack ", str5, " imported mb=", AbstractC3953ey2.a(c0920Iv13.g));
                                            n3.append(" source_removed=");
                                            n3.append(z);
                                            C0048Al1.s(n3.toString());
                                            interfaceC5404kl1 = new C4903il1(new C5654ll1(c0920Iv13, file3), z);
                                        }
                                    } else {
                                        AbstractC1250Ma0.f(file2);
                                        c5153jl1 = new C5153jl1(5, "could not move the pack into place");
                                    }
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            str = str2;
                        }
                        c5153jl1 = interfaceC5404kl1;
                    } catch (CancellationException e3) {
                        AbstractC1250Ma0.f(file2);
                        throw e3;
                    }
                }
            } else {
                c5153jl1 = new C5153jl1(5, "cannot create the folder");
            }
        } else if (n instanceof C4151fl1) {
            c5153jl1 = new C5153jl1(3, ((C4151fl1) n).a);
        } else if (n instanceof C3399cl1) {
            c5153jl1 = new C5153jl1(1, AbstractC8195vw.f(((C3399cl1) n).b.size(), " files missing"));
        } else {
            if (!(n.equals(C3650dl1.a) ? true : n.equals(C3900el1.a))) {
                throw new RuntimeException();
            }
            c5153jl1 = new C5153jl1(1, "no usable bundle.json");
        }
        return c5153jl1 != enumC7579tT ? enumC7579tT : c5153jl1;
    }
}
