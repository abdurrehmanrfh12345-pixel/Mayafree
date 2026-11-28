package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: lJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5540lJ {
    public final Context a;
    public final JK b;

    public C5540lJ(Context context, JK jk) {
        this.a = context;
        this.b = jk;
    }

    public static final C6527pF2 a(C5540lJ c5540lJ, C6527pF2 c6527pF2, String str) {
        Uri uri;
        c5540lJ.getClass();
        C6527pF2 f = c6527pF2.f(str);
        C6527pF2 c6527pF22 = null;
        if (f != null) {
            if (!"vnd.android.document/directory".equals(SJ2.d((Context) f.O, (Uri) f.P, "mime_type"))) {
                f = null;
            }
            if (f != null) {
                return f;
            }
        }
        Uri uri2 = (Uri) c6527pF2.P;
        Context context = (Context) c6527pF2.O;
        try {
            uri = DocumentsContract.createDocument(context.getContentResolver(), uri2, "vnd.android.document/directory", str);
        } catch (Exception unused) {
            uri = null;
        }
        if (uri != null) {
            c6527pF22 = new C6527pF2(context, uri, false, 15);
        }
        return c6527pF22;
    }

    public static final String b(C5540lJ c5540lJ, AbstractC5391ki0 abstractC5391ki0) {
        c5540lJ.getClass();
        if (abstractC5391ki0 instanceof C4890ii0) {
            return "internet nahi mil raha.";
        }
        if (abstractC5391ki0 instanceof C4640hi0) {
            int i = ((C4640hi0) abstractC5391ki0).a;
            return i != 401 ? i != 422 ? i != 403 ? i != 404 ? AbstractC5894mj.i("GitHub error ", i, ".") : "nahi mila — ya to naam galat hai, ya token ke paas is repo ka access nahi hai." : "GitHub ne mana kar diya (rate limit ya permission)." : "GitHub ne data reject kiya (shayad repo ka naam pehle se use me hai)." : "GitHub token invalid ho gaya hai — Connectors me dobara connect karo.";
        }
        if (abstractC5391ki0 instanceof C5140ji0) {
            return "theek hai.";
        }
        throw new RuntimeException();
    }

    public static final boolean c(C5540lJ c5540lJ, String str, String str2, File file) {
        OutputStream openOutputStream;
        ContentResolver contentResolver = c5540lJ.a.getContentResolver();
        String n0 = AbstractC1564Pa2.n0(str2, '/', "");
        String j0 = AbstractC1564Pa2.j0(str2, '/', str2);
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.DIRECTORY_DOCUMENTS);
        sb.append('/');
        sb.append(str);
        if (!AbstractC2396Xa2.p(n0)) {
            sb.append('/');
            sb.append(n0);
        }
        sb.append('/');
        String sb2 = sb.toString();
        contentResolver.delete(MediaStore.Files.getContentUri("external_primary"), "relative_path=? AND _display_name=?", new String[]{sb2, j0});
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", j0);
        contentValues.put("mime_type", e(str2));
        contentValues.put("relative_path", sb2);
        Uri insert = contentResolver.insert(MediaStore.Files.getContentUri("external_primary"), contentValues);
        if (insert == null || (openOutputStream = contentResolver.openOutputStream(insert)) == null) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                TX2.d(fileInputStream, openOutputStream);
                PZ2.s(fileInputStream, null);
                PZ2.s(openOutputStream, null);
                return true;
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(openOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005e A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(String str) {
        String str2;
        String a = BI.a(str);
        switch (a.hashCode()) {
            case 3401:
                return !a.equals("js") ? "text/plain" : "text/javascript";
            case 3479:
                str2 = "md";
                a.equals(str2);
            case 98819:
                if (a.equals("css")) {
                    return "text/css";
                }
                break;
            case 103649:
                if (a.equals("htm")) {
                    return "text/html";
                }
                break;
            case 105441:
                if (a.equals("jpg")) {
                    return "image/jpeg";
                }
                break;
            case 108150:
                if (!a.equals("mjs")) {
                }
                break;
            case 111145:
                if (a.equals("png")) {
                    return "image/png";
                }
                break;
            case 114276:
                if (a.equals("svg")) {
                    return "image/svg+xml";
                }
                break;
            case 115312:
                str2 = "txt";
                a.equals(str2);
            case 3213227:
                if (a.equals("html")) {
                }
                break;
            case 3268712:
                if (!a.equals("jpeg")) {
                }
                break;
            case 3271912:
                if (a.equals("json")) {
                    return "application/json";
                }
                break;
        }
    }

    public final Object d(FI fi, CS cs) {
        Uri c = UZ2.c(this.a);
        return c == null ? KX2.h(AbstractC7349sY.b, new C3035bJ(this, fi, null), cs) : KX2.h(AbstractC7349sY.b, new C3285cJ(this, fi, c, null), cs);
    }

    public final boolean f(File file) {
        Context context = this.a;
        try {
            Intent addFlags = new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.d(context, context.getPackageName() + ".fileprovider", file), "text/html").addFlags(268435457);
            Intent intent = new Intent(addFlags).setPackage("com.android.chrome");
            if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                context.startActivity(intent);
            } else {
                context.startActivity(addFlags);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(FI fi, CS cs) {
        C3786eJ c3786eJ;
        int i;
        C5540lJ c5540lJ;
        File file;
        if (cs instanceof C3786eJ) {
            c3786eJ = (C3786eJ) cs;
            int i2 = c3786eJ.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3786eJ.T = i2 - Integer.MIN_VALUE;
                Object obj = c3786eJ.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3786eJ.T;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C4288gJ c4288gJ = new C4288gJ(this, fi, null);
                    c3786eJ.Q = this;
                    c3786eJ.T = 1;
                    obj = KX2.h(lv, c4288gJ, c3786eJ);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5540lJ = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5540lJ = c3786eJ.Q;
                    LX2.c(obj);
                }
                file = (File) obj;
                if (file != null) {
                    return Boolean.FALSE;
                }
                RV rv = AbstractC7349sY.a;
                C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                C4037fJ c4037fJ = new C4037fJ(c5540lJ, file, null);
                c3786eJ.Q = null;
                c3786eJ.T = 2;
                obj = KX2.h(c2646Zl0, c4037fJ, c3786eJ);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c3786eJ = new C3786eJ(this, cs);
        Object obj2 = c3786eJ.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3786eJ.T;
        if (i != 0) {
        }
        file = (File) obj2;
        if (file != null) {
        }
    }

    public final boolean h(FI fi, File file, String str) {
        Context context = this.a;
        try {
            Intent addFlags = new Intent("android.intent.action.SEND").setType("application/zip").putExtra("android.intent.extra.STREAM", FileProvider.d(context, context.getPackageName() + ".fileprovider", file)).putExtra("android.intent.extra.SUBJECT", fi.b).addFlags(268435457);
            if (str != null) {
                addFlags.setPackage(str);
            }
            if (str == null) {
                addFlags = Intent.createChooser(addFlags, "Project bhejo").addFlags(268435456);
            }
            context.startActivity(addFlags);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void i(String str, String str2) {
        WP k = WP.c.k(this.a);
        k.k("github", "commit_name", AbstractC1564Pa2.s0(str).toString());
        k.k("github", "commit_email", AbstractC1564Pa2.s0(str2).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(FI fi, CS cs) {
        C4790iJ c4790iJ;
        int i;
        C5540lJ c5540lJ;
        FI fi2;
        String str;
        File file;
        if (cs instanceof C4790iJ) {
            c4790iJ = (C4790iJ) cs;
            int i2 = c4790iJ.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4790iJ.V = i2 - Integer.MIN_VALUE;
                Object obj = c4790iJ.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4790iJ.V;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C5290kJ c5290kJ = new C5290kJ(this, fi, null);
                    c4790iJ.Q = this;
                    c4790iJ.R = fi;
                    c4790iJ.S = null;
                    c4790iJ.V = 1;
                    obj = KX2.h(lv, c5290kJ, c4790iJ);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5540lJ = this;
                    fi2 = fi;
                    str = null;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = c4790iJ.S;
                    FI fi3 = c4790iJ.R;
                    C5540lJ c5540lJ2 = c4790iJ.Q;
                    LX2.c(obj);
                    str = str2;
                    fi2 = fi3;
                    c5540lJ = c5540lJ2;
                }
                file = (File) obj;
                if (file != null) {
                    return Boolean.FALSE;
                }
                RV rv = AbstractC7349sY.a;
                C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                C5039jJ c5039jJ = new C5039jJ(c5540lJ, fi2, file, str, null);
                c4790iJ.Q = null;
                c4790iJ.R = null;
                c4790iJ.S = null;
                c4790iJ.V = 2;
                obj = KX2.h(c2646Zl0, c5039jJ, c4790iJ);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4790iJ = new C4790iJ(this, cs);
        Object obj2 = c4790iJ.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4790iJ.V;
        if (i != 0) {
        }
        file = (File) obj2;
        if (file != null) {
        }
    }

    public final File k(FI fi) {
        Object obj;
        String str = fi.a;
        JK jk = this.b;
        List<String> h = JK.h(jk, str);
        if (h.isEmpty()) {
            return null;
        }
        File file = new File(this.a.getCacheDir(), "code");
        file.mkdirs();
        File file2 = new File(file, AbstractC5894mj.j(str, ".zip"));
        if (file2.exists()) {
            file2.delete();
        }
        File d = jk.d(str);
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 8192));
            try {
                for (String str2 : h) {
                    File file3 = new File(d, str2);
                    if (file3.isFile()) {
                        zipOutputStream.putNextEntry(new ZipEntry(str + "/" + str2));
                        FileInputStream fileInputStream = new FileInputStream(file3);
                        try {
                            TX2.d(fileInputStream, zipOutputStream);
                            PZ2.s(fileInputStream, null);
                            zipOutputStream.closeEntry();
                        } finally {
                        }
                    }
                }
                PZ2.s(zipOutputStream, null);
                obj = file2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(zipOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            obj = new RK1(th3);
        }
        return (File) (obj instanceof RK1 ? null : obj);
    }
}
