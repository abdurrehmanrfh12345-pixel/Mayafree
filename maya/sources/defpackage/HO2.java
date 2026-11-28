package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.InputFilter;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class HO2 {
    public static final C2366Wt0 a = new C2366Wt0(9);

    public static final long a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void b(CP cp, C2332Wk2 c2332Wk2) {
        if (!c2332Wk2.d() || EO2.a(c2332Wk2.a.f, 3)) {
            return;
        }
        long j = c2332Wk2.c;
        cp.p(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
    }

    public static void c(InterfaceC2712a10 interfaceC2712a10, C3651dl2 c3651dl2, String str, long j, C6655pl2 c6655pl2) {
        C2332Wk2 a2 = C3651dl2.a(c3651dl2, new C9119zd(6, str, null), c6655pl2, 1, true, Reader.READ_DONE, I03.a(0, Math.round((float) Math.ceil(C5716m02.d(interfaceC2712a10.d()) - C7891ui1.e(j))), 0, Math.round((float) Math.ceil(C5716m02.b(interfaceC2712a10.d()) - C7891ui1.f(j)))), interfaceC2712a10.getLayoutDirection(), interfaceC2712a10, null, false, 1568);
        C4526hF2 F = interfaceC2712a10.F();
        long C = F.C();
        F.t().o();
        try {
            CP cp = (CP) F.O;
            cp.F(C7891ui1.e(j), C7891ui1.f(j));
            b(cp, a2);
            C2091Uc1.h(a2.b, interfaceC2712a10.F().t(), 0L, null, null, null, 3, 30);
        } finally {
            AbstractC5894mj.r(F, C);
        }
    }

    public static final boolean e(long j) {
        long j2 = (j & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j2) & (j2 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public static final boolean f(long j) {
        return (j & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final boolean g(long j) {
        return (j & 9223372034707292159L) == 9205357640488583168L;
    }

    public static final long h(float f, long j, long j2) {
        float k = G03.k(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float k2 = G03.k(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (Float.floatToRawIntBits(k) << 32) | (Float.floatToRawIntBits(k2) & 4294967295L);
    }

    public static void i(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:63:0x0143. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019d A[FALL_THROUGH, PHI: r11
      0x019d: PHI (r11v2 IX) = (r11v1 IX), (r11v1 IX), (r11v1 IX), (r11v1 IX), (r11v3 IX) binds: [B:60:0x013a, B:62:0x0140, B:63:0x0143, B:70:0x019a, B:71:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a5  */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l(Context context, Executor executor, InterfaceC3764eD1 interfaceC3764eD1, boolean z) {
        boolean z2;
        FileInputStream fileInputStream;
        IOException iOException;
        int i;
        OX[] oxArr;
        OX[] oxArr2;
        OX[] oxArr3;
        byte[] bArr;
        boolean z3;
        boolean z4;
        ?? r4;
        ByteArrayOutputStream byteArrayOutputStream;
        int i2;
        IX ix;
        FileInputStream a2;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = readLong == packageInfo.lastUpdateTime;
                            if (z5) {
                                interfaceC3764eD1.b(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    context.getPackageName();
                    AbstractC5518lD1.c(context, false);
                    return;
                }
            }
            context.getPackageName();
            int i3 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            IX ix2 = new IX(assets, executor, interfaceC3764eD1, name, file2);
            byte[] bArr2 = ix2.c;
            if (bArr2 == null) {
                ix2.b(3, Integer.valueOf(i3));
            } else {
                if (!file2.exists()) {
                    try {
                        file2.createNewFile();
                    } catch (IOException unused2) {
                        z2 = true;
                        ix2.b(4, null);
                    }
                } else if (!file2.canWrite()) {
                    ix2.b(4, null);
                }
                ix2.f = true;
                byte[] bArr3 = JO2.a;
                try {
                    try {
                        fileInputStream = ix2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        interfaceC3764eD1.b(6, e);
                        fileInputStream = null;
                        if (fileInputStream != null) {
                        }
                        oxArr2 = ix2.g;
                        if (oxArr2 != null) {
                        }
                        InterfaceC3764eD1 interfaceC3764eD12 = ix2.b;
                        oxArr3 = ix2.g;
                        ?? r42 = bArr3;
                        if (oxArr3 != null) {
                        }
                        bArr = ix2.h;
                        if (bArr != null) {
                        }
                        if (z4) {
                        }
                        AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                    } catch (IOException e2) {
                        interfaceC3764eD1.b(7, e2);
                        fileInputStream = null;
                        if (fileInputStream != null) {
                        }
                        oxArr2 = ix2.g;
                        if (oxArr2 != null) {
                        }
                        InterfaceC3764eD1 interfaceC3764eD122 = ix2.b;
                        oxArr3 = ix2.g;
                        ?? r422 = bArr3;
                        if (oxArr3 != null) {
                        }
                        bArr = ix2.h;
                        if (bArr != null) {
                        }
                        if (z4) {
                        }
                        AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                    }
                    if (fileInputStream != null) {
                        try {
                        } catch (IOException e3) {
                            i = 7;
                            interfaceC3764eD1.b(7, e3);
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                iOException = e4;
                                interfaceC3764eD1.b(i, iOException);
                                oxArr = null;
                                ix2.g = oxArr;
                                oxArr2 = ix2.g;
                                if (oxArr2 != null) {
                                }
                                InterfaceC3764eD1 interfaceC3764eD1222 = ix2.b;
                                oxArr3 = ix2.g;
                                ?? r4222 = bArr3;
                                if (oxArr3 != null) {
                                }
                                bArr = ix2.h;
                                if (bArr != null) {
                                }
                                if (z4) {
                                }
                                AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                            }
                            oxArr = null;
                            ix2.g = oxArr;
                            oxArr2 = ix2.g;
                            if (oxArr2 != null) {
                            }
                            InterfaceC3764eD1 interfaceC3764eD12222 = ix2.b;
                            oxArr3 = ix2.g;
                            ?? r42222 = bArr3;
                            if (oxArr3 != null) {
                            }
                            bArr = ix2.h;
                            if (bArr != null) {
                            }
                            if (z4) {
                            }
                            AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                        } catch (IllegalStateException e5) {
                            try {
                                interfaceC3764eD1.b(8, e5);
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    iOException = e6;
                                    i = 7;
                                    interfaceC3764eD1.b(i, iOException);
                                    oxArr = null;
                                    ix2.g = oxArr;
                                    oxArr2 = ix2.g;
                                    if (oxArr2 != null) {
                                        switch (i2) {
                                        }
                                    }
                                    InterfaceC3764eD1 interfaceC3764eD122222 = ix2.b;
                                    oxArr3 = ix2.g;
                                    ?? r422222 = bArr3;
                                    if (oxArr3 != null) {
                                    }
                                    bArr = ix2.h;
                                    if (bArr != null) {
                                    }
                                    if (z4) {
                                    }
                                    AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                                }
                                oxArr = null;
                                ix2.g = oxArr;
                                oxArr2 = ix2.g;
                                if (oxArr2 != null) {
                                }
                                InterfaceC3764eD1 interfaceC3764eD1222222 = ix2.b;
                                oxArr3 = ix2.g;
                                ?? r4222222 = bArr3;
                                if (oxArr3 != null) {
                                }
                                bArr = ix2.h;
                                if (bArr != null) {
                                }
                                if (z4) {
                                }
                                AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    fileInputStream.close();
                                    throw th2;
                                } catch (IOException e7) {
                                    interfaceC3764eD1.b(7, e7);
                                    throw th2;
                                }
                            }
                        }
                        if (!Arrays.equals(bArr3, JO2.g(fileInputStream, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        oxArr = JO2.m(fileInputStream, JO2.g(fileInputStream, 4), ix2.e);
                        try {
                            fileInputStream.close();
                        } catch (IOException e8) {
                            interfaceC3764eD1.b(7, e8);
                        }
                        ix2.g = oxArr;
                    }
                    oxArr2 = ix2.g;
                    if (oxArr2 != null && (i2 = Build.VERSION.SDK_INT) <= 34) {
                        switch (i2) {
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                                try {
                                    a2 = ix2.a(assets, "dexopt/baseline.profm");
                                } catch (FileNotFoundException e9) {
                                    interfaceC3764eD1.b(9, e9);
                                } catch (IOException e10) {
                                    interfaceC3764eD1.b(7, e10);
                                } catch (IllegalStateException e11) {
                                    ix2.g = null;
                                    interfaceC3764eD1.b(8, e11);
                                }
                                if (a2 != null) {
                                    try {
                                        if (!Arrays.equals(JO2.b, JO2.g(a2, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        ix2.g = JO2.j(a2, JO2.g(a2, 4), bArr2, oxArr2);
                                        a2.close();
                                        ix = ix2;
                                        if (ix != null) {
                                            ix2 = ix;
                                        }
                                    } finally {
                                    }
                                } else {
                                    if (a2 != null) {
                                        a2.close();
                                    }
                                    ix = null;
                                    if (ix != null) {
                                    }
                                }
                            default:
                                InterfaceC3764eD1 interfaceC3764eD12222222 = ix2.b;
                                oxArr3 = ix2.g;
                                ?? r42222222 = bArr3;
                                if (oxArr3 != null) {
                                    byte[] bArr4 = ix2.c;
                                    r42222222 = bArr3;
                                    if (bArr4 != null) {
                                        if (!ix2.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byteArrayOutputStream.write(bArr3);
                                                byteArrayOutputStream.write(bArr4);
                                            } finally {
                                            }
                                        } catch (IOException e12) {
                                            r4 = 7;
                                            interfaceC3764eD12222222.b(7, e12);
                                        } catch (IllegalStateException e13) {
                                            interfaceC3764eD12222222.b(8, e13);
                                            r4 = bArr3;
                                        }
                                        if (JO2.p(byteArrayOutputStream, bArr4, oxArr3)) {
                                            ix2.h = byteArrayOutputStream.toByteArray();
                                            byteArrayOutputStream.close();
                                            r4 = bArr3;
                                            ix2.g = null;
                                            r42222222 = r4;
                                        } else {
                                            interfaceC3764eD12222222.b(5, null);
                                            ix2.g = null;
                                            byteArrayOutputStream.close();
                                            r42222222 = bArr3;
                                        }
                                    }
                                }
                                bArr = ix2.h;
                                if (bArr != null) {
                                    z4 = false;
                                    z2 = true;
                                } else {
                                    try {
                                        if (!ix2.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            try {
                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(ix2.d);
                                                    try {
                                                        try {
                                                            byte[] bArr5 = new byte[512];
                                                            while (true) {
                                                                int read = byteArrayInputStream.read(bArr5);
                                                                if (read > 0) {
                                                                    fileOutputStream.write(bArr5, 0, read);
                                                                } else {
                                                                    z2 = true;
                                                                    try {
                                                                        ix2.b(1, null);
                                                                        fileOutputStream.close();
                                                                        byteArrayInputStream.close();
                                                                        ix2.h = null;
                                                                        ix2.g = null;
                                                                        z4 = true;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        Throwable th4 = th;
                                                                        try {
                                                                            fileOutputStream.close();
                                                                            throw th4;
                                                                        } catch (Throwable th5) {
                                                                            th4.addSuppressed(th5);
                                                                            throw th4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            Throwable th7 = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th7;
                                                            } catch (Throwable th8) {
                                                                th7.addSuppressed(th8);
                                                                throw th7;
                                                            }
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                }
                                            } catch (FileNotFoundException e14) {
                                                e = e14;
                                                r42222222 = 1;
                                                ix2.b(6, e);
                                                z3 = r42222222;
                                                z4 = false;
                                                z2 = z3;
                                                if (z4) {
                                                }
                                                AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                                            } catch (IOException e15) {
                                                e = e15;
                                                r42222222 = 1;
                                                ix2.b(7, e);
                                                z3 = r42222222;
                                                z4 = false;
                                                z2 = z3;
                                                if (z4) {
                                                }
                                                AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                                            }
                                        } catch (FileNotFoundException e16) {
                                            e = e16;
                                            ix2.b(6, e);
                                            z3 = r42222222;
                                            z4 = false;
                                            z2 = z3;
                                            if (z4) {
                                            }
                                            AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                                        } catch (IOException e17) {
                                            e = e17;
                                            ix2.b(7, e);
                                            z3 = r42222222;
                                            z4 = false;
                                            z2 = z3;
                                            if (z4) {
                                            }
                                            AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                                        }
                                    } finally {
                                        ix2.h = null;
                                        ix2.g = null;
                                    }
                                }
                                if (z4) {
                                    i(packageInfo, filesDir);
                                }
                                AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                        }
                    }
                    InterfaceC3764eD1 interfaceC3764eD122222222 = ix2.b;
                    oxArr3 = ix2.g;
                    ?? r422222222 = bArr3;
                    if (oxArr3 != null) {
                    }
                    bArr = ix2.h;
                    if (bArr != null) {
                    }
                    if (z4) {
                    }
                    AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
                } catch (Throwable th11) {
                    th = th11;
                }
            }
            z2 = true;
            z4 = false;
            AbstractC5518lD1.c(context, (z4 || !z) ? false : z2);
        } catch (PackageManager.NameNotFoundException e18) {
            interfaceC3764eD1.b(7, e18);
            AbstractC5518lD1.c(context, false);
        }
    }

    public abstract InputFilter[] d(InputFilter[] inputFilterArr);

    public abstract void j(boolean z);

    public abstract void k(boolean z);
}
