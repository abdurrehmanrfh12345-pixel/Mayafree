package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* renamed from: cu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3436cu2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ File U;
    public final /* synthetic */ long V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC0959Jf0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3436cu2(String str, String str2, File file, long j, String str3, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = str2;
        this.U = file;
        this.V = j;
        this.W = str3;
        this.X = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3436cu2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3436cu2 c3436cu2 = new C3436cu2(this.S, this.T, this.U, this.V, this.W, this.X, cs);
        c3436cu2.R = obj;
        return c3436cu2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        InputStream inputStream;
        byte[] bArr;
        long j;
        long j2;
        int i = 0;
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C0021Ae2 c0021Ae2 = AbstractC3686du2.a;
        String str = this.S;
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj2.toLowerCase(locale);
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.X("http://", AbstractC1564Pa2.X("https://", AbstractC1564Pa2.s0(this.T).toString().toLowerCase(locale))), '/');
        if (v0.length() != 0 && AbstractC2396Xa2.u(lowerCase, "https://", false)) {
            String X = AbstractC1564Pa2.X("https://", lowerCase);
            String l0 = AbstractC1564Pa2.l0(X, '/', X);
            z = AbstractC1564Pa2.l0(l0, ':', l0).equals(v0);
        } else {
            z = false;
        }
        if (!z) {
            return new C2680Zt2(5, str);
        }
        File file = this.U;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File parentFile2 = file.getParentFile();
        long usableSpace = parentFile2 != null ? parentFile2.getUsableSpace() : Long.MAX_VALUE;
        long j3 = this.V;
        if (usableSpace < 20971520 + j3) {
            return new C2680Zt2(3, AbstractC1815Rl1.f(j3 / 1000000, "need ", " MB"));
        }
        File file2 = new File(file.getParentFile(), AbstractC5894mj.j(file.getName(), ".part"));
        file2.delete();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            C0868Ii1 c0868Ii1 = (C0868Ii1) AbstractC3686du2.a.getValue();
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            JK1 f = c0868Ii1.b(oj1.a()).f();
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.X;
            try {
                Throwable th = null;
                if (!f.c()) {
                    C2680Zt2 c2680Zt2 = new C2680Zt2(2, "HTTP " + f.Q);
                    PZ2.s(f, null);
                    return c2680Zt2;
                }
                YE1 ye1 = f.T;
                if (ye1 == null) {
                    C2680Zt2 c2680Zt22 = new C2680Zt2(2, "empty body");
                    PZ2.s(f, null);
                    return c2680Zt22;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    InputStream c = ye1.c();
                    try {
                        bArr = new byte[65536];
                        j = j3;
                        j2 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = c;
                    }
                    while (true) {
                        AbstractC3599dY2.d(interfaceC7329sT.i());
                        int read = c.read(bArr);
                        if (read < 0) {
                            long j4 = j;
                            PZ2.s(c, th);
                            fileOutputStream.flush();
                            try {
                                fileOutputStream.getFD().sync();
                            } catch (Throwable unused) {
                            }
                            PZ2.s(fileOutputStream, null);
                            PZ2.s(f, null);
                            String y = AbstractC6140ni.y(messageDigest.digest(), "", null, null, C7686tt2.R, 30);
                            C0021Ae2 c0021Ae22 = AbstractC3686du2.a;
                            int i2 = (j2 == j4 && this.W.equalsIgnoreCase(y)) ? 0 : 4;
                            if (i2 == 0) {
                                file.delete();
                                if (!file2.renameTo(file)) {
                                    try {
                                        AbstractC1250Ma0.e(file2, file, true);
                                    } catch (Throwable unused2) {
                                    }
                                    file2.delete();
                                }
                                return file.length() != j4 ? new C2680Zt2(4, "rename lost bytes") : new C2935au2(file);
                            }
                            file2.delete();
                            return new C2680Zt2(i2, "sha=" + AbstractC1564Pa2.p0(12, y) + " size=" + j2);
                        }
                        fileOutputStream.write(bArr, i, read);
                        messageDigest.update(bArr, i, read);
                        InputStream inputStream2 = c;
                        j2 += read;
                        if (j2 > j) {
                            try {
                                file2.delete();
                                C2680Zt2 c2680Zt23 = new C2680Zt2(4, "larger than pinned");
                                PZ2.s(inputStream2, null);
                                PZ2.s(fileOutputStream, null);
                                PZ2.s(f, null);
                                return c2680Zt23;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = inputStream2;
                            }
                        } else {
                            inputStream = inputStream2;
                            try {
                                long j5 = j;
                                interfaceC0959Jf0.j(new Long(j2), new Long(j5));
                                j = j5;
                                c = inputStream;
                                i = 0;
                                th = null;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        Throwable th5 = th;
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            PZ2.s(inputStream, th5);
                            throw th6;
                        }
                    }
                } finally {
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    PZ2.s(f, th7);
                    throw th8;
                }
            }
        } catch (IOException e) {
            file2.delete();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            String lowerCase2 = message.toLowerCase(Locale.ROOT);
            return (AbstractC1564Pa2.x(lowerCase2, "enospc", false) || AbstractC1564Pa2.x(lowerCase2, "no space", false)) ? new C2680Zt2(3, e.getClass().getSimpleName()) : new C2680Zt2(1, e.getClass().getSimpleName());
        } catch (CancellationException e2) {
            file2.delete();
            throw e2;
        }
    }
}
