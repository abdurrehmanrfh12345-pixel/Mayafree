package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: jc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5118jc2 {
    public static final C5118jc2 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final XB c = new XB(4);
    public static final HashMap d = new HashMap();

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0068, code lost:
    
        r0 = r0.toByteArray();
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(Context context, String str, String str2, C0556Fi1 c0556Fi1, long j) {
        Object obj;
        boolean z;
        String str3;
        Object c4116fc2;
        byte[] byteArray;
        C6648pk G = C6648pk.b.G(context);
        if (!G.o() || AbstractC3393ck.f(str, str2)) {
            return;
        }
        if (G.a.getBoolean("support_unsaved_only", true) && !AbstractC3393ck.c(str)) {
            return;
        }
        Uri uri = (Uri) c0556Fi1.O;
        Bitmap bitmap = null;
        if (uri != null) {
            try {
                InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                if (openInputStream == null) {
                    obj = new C4116fc2("none");
                } else {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(262144);
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int read = openInputStream.read(bArr);
                            if (read < 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                            if (byteArrayOutputStream.size() > 12582912) {
                                byteArray = null;
                                break;
                            }
                        }
                        PZ2.s(openInputStream, null);
                        if (byteArray == null) {
                            obj = new C4116fc2("too_big");
                        } else {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                                if (options.outWidth > 0 && options.outHeight > 0) {
                                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                                    int i = 1;
                                    while (true) {
                                        int i2 = i * 2;
                                        if (Math.max(options.outWidth, options.outHeight) / i2 < 1280) {
                                            break;
                                        } else {
                                            i = i2;
                                        }
                                    }
                                    options2.inSampleSize = i;
                                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options2);
                                    obj = decodeByteArray == null ? new C4116fc2("decode") : c(decodeByteArray, true);
                                }
                                obj = new C4116fc2("decode");
                            } catch (Throwable unused) {
                                obj = new C4116fc2("decode");
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            PZ2.s(openInputStream, th);
                            throw th2;
                        }
                    }
                }
            } catch (FileNotFoundException unused2) {
                obj = new C4116fc2("none");
            } catch (SecurityException unused3) {
                obj = new C4116fc2("security");
            } catch (Throwable unused4) {
                obj = new C4116fc2("decode");
            }
            str3 = obj instanceof C4116fc2 ? ((C4116fc2) obj).c : "none";
            if (!(obj instanceof C3865ec2)) {
                if (obj instanceof C4116fc2) {
                    File file = W5.a;
                    YK1.d("SUPPORT image unreadable why=", ((C4116fc2) obj).c);
                    return;
                }
                return;
            }
            XB xb = c;
            C3865ec2 c3865ec2 = (C3865ec2) obj;
            byte[] bArr2 = c3865ec2.c;
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (xb) {
                String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
                if (lowerCase.length() != 0 && bArr2.length != 0) {
                    Iterator it = ((LinkedHashMap) xb.c).values().iterator();
                    while (it.hasNext()) {
                        long j2 = ((C3615dc2) it.next()).b;
                        if (currentTimeMillis - j2 <= xb.b && j2 <= currentTimeMillis) {
                            z = false;
                            if (!z) {
                                it.remove();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                    }
                    C3615dc2 c3615dc2 = (C3615dc2) ((LinkedHashMap) xb.c).get(lowerCase);
                    if (c3615dc2 == null || c3615dc2.c <= j) {
                        ((LinkedHashMap) xb.c).remove(lowerCase);
                        ((LinkedHashMap) xb.c).put(lowerCase, new C3615dc2(bArr2, currentTimeMillis, j));
                        while (((LinkedHashMap) xb.c).size() > xb.a) {
                            LinkedHashMap linkedHashMap = (LinkedHashMap) xb.c;
                            linkedHashMap.remove(SK.J(linkedHashMap.keySet()));
                        }
                    }
                }
            }
            File file2 = W5.a;
            W5.c("SUPPORT image kept kb=" + (c3865ec2.c.length / 1024));
            return;
        }
        Bitmap bitmap2 = (Bitmap) c0556Fi1.P;
        if (bitmap2 == null) {
            Icon icon = (Icon) c0556Fi1.Q;
            if (icon != null) {
                try {
                    Drawable loadDrawable = icon.loadDrawable(context);
                    BitmapDrawable bitmapDrawable = loadDrawable instanceof BitmapDrawable ? (BitmapDrawable) loadDrawable : null;
                    if (bitmapDrawable != null) {
                        bitmap = bitmapDrawable.getBitmap();
                    }
                } catch (Throwable unused5) {
                }
            }
        } else {
            bitmap = bitmap2;
        }
        if (bitmap != null) {
            c4116fc2 = c(bitmap, false);
            if (c4116fc2 instanceof C4116fc2) {
                if (TX2.b(str3, "none")) {
                    str3 = ((C4116fc2) c4116fc2).c;
                }
            }
            obj = c4116fc2;
            if (!(obj instanceof C3865ec2)) {
            }
        }
        c4116fc2 = new C4116fc2(str3);
        obj = c4116fc2;
        if (!(obj instanceof C3865ec2)) {
        }
    }

    public static void b(Context context, String str, String str2, C0556Fi1 c0556Fi1) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return;
        }
        F82 d2 = KX2.d(b, null, 2, new C4367gc2(context.getApplicationContext(), str, str2, c0556Fi1, System.currentTimeMillis(), null), 1);
        HashMap hashMap = d;
        synchronized (hashMap) {
            hashMap.put(lowerCase, d2);
        }
        d2.V(new C6916qo1(23, lowerCase, d2));
        d2.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[Catch: all -> 0x0103, TRY_LEAVE, TryCatch #2 {all -> 0x0103, blocks: (B:34:0x00a0, B:36:0x00b2, B:56:0x00cc, B:58:0x00d5, B:78:0x00dd), top: B:33:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc A[Catch: all -> 0x0103, TRY_ENTER, TryCatch #2 {all -> 0x0103, blocks: (B:34:0x00a0, B:36:0x00b2, B:56:0x00cc, B:58:0x00d5, B:78:0x00dd), top: B:33:0x00a0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC5815mP0 c(Bitmap bitmap, boolean z) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        C1727Qp1 c1727Qp1;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                    bitmap4 = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmap4 == null) {
                        C4116fc2 c4116fc2 = new C4116fc2("decode");
                        if (z) {
                            try {
                                bitmap.recycle();
                            } catch (Throwable unused) {
                            }
                        }
                        return c4116fc2;
                    }
                    bitmap2 = bitmap4;
                } else {
                    bitmap4 = bitmap;
                    bitmap2 = null;
                }
                try {
                    int width = bitmap4.getWidth();
                    int height = bitmap4.getHeight();
                    int max = Math.max(width, height);
                    if (max <= 1280) {
                        c1727Qp1 = new C1727Qp1(Integer.valueOf(width), Integer.valueOf(height));
                    } else {
                        long j = 1280;
                        long j2 = max;
                        int i = (int) ((width * j) / j2);
                        if (i < 1) {
                            i = 1;
                        }
                        int i2 = (int) ((height * j) / j2);
                        if (i2 < 1) {
                            i2 = 1;
                        }
                        c1727Qp1 = new C1727Qp1(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    int intValue = ((Number) c1727Qp1.N).intValue();
                    int intValue2 = ((Number) c1727Qp1.O).intValue();
                    try {
                        if (intValue == bitmap4.getWidth() && intValue2 == bitmap4.getHeight()) {
                            bitmap3 = null;
                            byteArrayOutputStream = new ByteArrayOutputStream(98304);
                            if (bitmap4.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)) {
                                C4116fc2 c4116fc22 = new C4116fc2("decode");
                                if (bitmap3 != null) {
                                    r2 = bitmap3 != bitmap ? bitmap3 : null;
                                    if (r2 != null) {
                                        try {
                                            r2.recycle();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                                if (bitmap2 != null) {
                                    try {
                                        bitmap2.recycle();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (z) {
                                    try {
                                        bitmap.recycle();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return c4116fc22;
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            AbstractC5815mP0 c4116fc23 = byteArray.length > 2097152 ? new C4116fc2("too_big") : new C3865ec2(byteArray);
                            if (bitmap3 != null) {
                                r2 = bitmap3 != bitmap ? bitmap3 : null;
                                if (r2 != null) {
                                    try {
                                        r2.recycle();
                                    } catch (Throwable unused5) {
                                    }
                                }
                            }
                            if (bitmap2 != null) {
                                try {
                                    bitmap2.recycle();
                                } catch (Throwable unused6) {
                                }
                            }
                            if (z) {
                                try {
                                    bitmap.recycle();
                                } catch (Throwable unused7) {
                                }
                            }
                            return c4116fc23;
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream(98304);
                        if (bitmap4.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)) {
                        }
                    } catch (Throwable unused8) {
                        try {
                            C4116fc2 c4116fc24 = new C4116fc2("decode");
                            if (bitmap3 != null) {
                                r2 = bitmap3 != bitmap ? bitmap3 : null;
                                if (r2 != null) {
                                    try {
                                        r2.recycle();
                                    } catch (Throwable unused9) {
                                    }
                                }
                            }
                            if (bitmap2 != null) {
                                try {
                                    bitmap2.recycle();
                                } catch (Throwable unused10) {
                                }
                            }
                            if (z) {
                                try {
                                    bitmap.recycle();
                                } catch (Throwable unused11) {
                                }
                            }
                            return c4116fc24;
                        } finally {
                        }
                    }
                    bitmap4 = Bitmap.createScaledBitmap(bitmap4, intValue, intValue2, true);
                    bitmap3 = bitmap4;
                } catch (Throwable unused12) {
                    bitmap3 = null;
                }
            }
            C4116fc2 c4116fc25 = new C4116fc2("decode");
            if (z) {
                try {
                    bitmap.recycle();
                } catch (Throwable unused13) {
                }
            }
            return c4116fc25;
        } catch (Throwable unused14) {
            bitmap2 = null;
            bitmap3 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable d(String str, CS cs) {
        C4618hc2 c4618hc2;
        int i;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        XB xb;
        Serializable serializable;
        boolean z;
        if (cs instanceof C4618hc2) {
            c4618hc2 = (C4618hc2) cs;
            int i2 = c4618hc2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4618hc2.T = i2 - Integer.MIN_VALUE;
                Object obj = c4618hc2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4618hc2.T;
                if (i != 0) {
                    LX2.c(obj);
                    HashMap hashMap = d;
                    synchronized (hashMap) {
                        interfaceC1974Sz0 = (InterfaceC1974Sz0) hashMap.get(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT));
                    }
                    if (interfaceC1974Sz0 != null) {
                        C4869ic2 c4869ic2 = new C4869ic2(interfaceC1974Sz0, null);
                        c4618hc2.Q = str;
                        c4618hc2.T = 1;
                        if (AbstractC6067nP2.e(4000L, c4869ic2, c4618hc2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c4618hc2.Q;
                    LX2.c(obj);
                }
                xb = c;
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (xb) {
                    Iterator it = ((LinkedHashMap) xb.c).values().iterator();
                    while (it.hasNext()) {
                        long j = ((C3615dc2) it.next()).b;
                        if (currentTimeMillis - j <= xb.b && j <= currentTimeMillis) {
                            z = false;
                            if (!z) {
                                it.remove();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                    }
                    C3615dc2 c3615dc2 = (C3615dc2) ((LinkedHashMap) xb.c).remove(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT));
                    serializable = c3615dc2 != null ? c3615dc2.a : null;
                }
                return serializable;
            }
        }
        c4618hc2 = new C4618hc2(this, cs);
        Object obj2 = c4618hc2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4618hc2.T;
        if (i != 0) {
        }
        xb = c;
        long currentTimeMillis2 = System.currentTimeMillis();
        synchronized (xb) {
        }
    }
}
