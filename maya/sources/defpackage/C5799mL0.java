package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;

/* renamed from: mL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5799mL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5799mL0(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5799mL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5799mL0(cs, this.R, this.S);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c6  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        InputStream openInputStream;
        Object obj2;
        InputStream inputStream;
        String str;
        Throwable th;
        Object obj3;
        String message;
        Throwable th2;
        byte[] bArr;
        long j;
        Object rk12;
        File file;
        LX2.c(obj);
        Context context = this.R;
        File file2 = new File(context.getCacheDir(), "apk");
        file2.mkdirs();
        String str2 = this.S;
        File file3 = new File(file2, AbstractC1564Pa2.j0(str2, '/', str2));
        File file4 = new File(file2, AbstractC5894mj.j(file3.getName(), ".part"));
        File[] listFiles = file2.listFiles();
        if (listFiles != null) {
            int length = listFiles.length;
            for (int i = 0; i < length; i++) {
                file = listFiles[i];
                if (!TX2.b(file.getName(), file3.getName())) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        File file5 = new File(str2);
        boolean isFile = file5.isFile();
        Object obj4 = RK0.a;
        String str3 = "";
        try {
            try {
                try {
                    try {
                        if (!isFile || !file5.canRead()) {
                            try {
                                context.getPackageManager().getPackageInfo("com.termux", 0);
                                rk1 = Boolean.TRUE;
                            } catch (Throwable th3) {
                                rk1 = new RK1(th3);
                            }
                            Object obj5 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj5;
                            }
                            if (((Boolean) rk1).booleanValue()) {
                                try {
                                    openInputStream = context.getContentResolver().openInputStream(Uri.parse("content://com.termux.files" + str2));
                                    obj2 = obj5;
                                    if (openInputStream == null) {
                                        return new TK0(2);
                                    }
                                } catch (FileNotFoundException e) {
                                    String message2 = e.getMessage();
                                    String str4 = message2 == null ? "" : message2;
                                    File file6 = W5.a;
                                    W5.c("APK install: termux provider ".concat(AbstractC1564Pa2.p0(120, str4)));
                                    if (!AbstractC1564Pa2.x(str4, "ENOENT", false) && !AbstractC1564Pa2.x(str4, "No such file", true)) {
                                        obj4 = new TK0(2);
                                    }
                                } catch (Exception e2) {
                                    File file7 = W5.a;
                                    String simpleName = e2.getClass().getSimpleName();
                                    String message3 = e2.getMessage();
                                    W5.c("APK install: termux provider refused (" + simpleName + ": " + (message3 != null ? AbstractC1564Pa2.p0(120, message3) : null) + ")");
                                    return new TK0(2);
                                }
                            } else if (file5.exists()) {
                                obj4 = new TK0(1);
                            }
                            return obj4;
                        }
                        if (file5.length() > 314572800) {
                            return new TK0(3);
                        }
                        try {
                            rk12 = new FileInputStream(file5);
                        } catch (Throwable th4) {
                            rk12 = new RK1(th4);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        openInputStream = (FileInputStream) rk12;
                        obj2 = file;
                        if (openInputStream == null) {
                            return new TK0(2);
                        }
                        bArr = new byte[65536];
                        j = 0;
                    } catch (Throwable th5) {
                        th = th5;
                        th = th;
                        obj2 = obj2;
                        try {
                            throw th;
                        } catch (Throwable th6) {
                            PZ2.s(inputStream, th);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    str = str3;
                    obj2 = null;
                    th2 = th7;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read >= 0) {
                        str = str3;
                        j += read;
                        if (j > 314572800) {
                            fileOutputStream.close();
                            file4.delete();
                            TK0 tk0 = new TK0(3);
                            try {
                                PZ2.s(fileOutputStream, null);
                                try {
                                    PZ2.s(inputStream, null);
                                    return tk0;
                                } catch (Exception e3) {
                                    e = e3;
                                    obj3 = null;
                                    try {
                                        file4.delete();
                                    } catch (Throwable unused2) {
                                    }
                                    File file8 = W5.a;
                                    String simpleName2 = e.getClass().getSimpleName();
                                    message = e.getMessage();
                                    String str5 = obj3;
                                    if (message != null) {
                                        str5 = AbstractC1564Pa2.p0(120, message);
                                    }
                                    W5.c("APK install: copy failed (" + simpleName2 + ": " + str5 + ")");
                                    String message4 = e.getMessage();
                                    return new TK0(!AbstractC1564Pa2.x(message4 != null ? str : message4, "ENOSPC", false) ? 4 : 2);
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                obj2 = null;
                                throw th;
                            }
                        }
                        try {
                            fileOutputStream.write(bArr, 0, read);
                            str3 = str;
                        } catch (Throwable th9) {
                            th2 = th9;
                            obj2 = null;
                        }
                        th2 = th9;
                        obj2 = null;
                        try {
                            throw th2;
                        } catch (Throwable th10) {
                            PZ2.s(fileOutputStream, th2);
                            throw th10;
                        }
                    }
                    PZ2.s(fileOutputStream, null);
                    PZ2.s(inputStream, null);
                    if (j == 0) {
                        file4.delete();
                    } else if (file4.renameTo(file3)) {
                        obj4 = new SK0(file3);
                    } else {
                        file4.delete();
                        obj4 = new TK0(4);
                    }
                }
            } catch (Exception e4) {
                e = e4;
                obj3 = obj2;
                file4.delete();
                File file82 = W5.a;
                String simpleName22 = e.getClass().getSimpleName();
                message = e.getMessage();
                String str52 = obj3;
                if (message != null) {
                }
                W5.c("APK install: copy failed (" + simpleName22 + ": " + str52 + ")");
                String message42 = e.getMessage();
                return new TK0(!AbstractC1564Pa2.x(message42 != null ? str : message42, "ENOSPC", false) ? 4 : 2);
            }
        } catch (Throwable th11) {
            th = th11;
            str = "";
            obj2 = null;
        }
        inputStream = openInputStream;
    }
}
