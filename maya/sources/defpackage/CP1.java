package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class CP1 {
    public static final CP1 a = new Object();
    public static volatile Uri b;
    public static volatile long c;

    public static Uri b() {
        Uri uri = b;
        if (uri == null || System.currentTimeMillis() - c >= 60000) {
            return null;
        }
        return uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, CS cs) {
        BP1 bp1;
        int i;
        Context context2;
        Object a2;
        CP1 cp1;
        MayaAccessibilityService mayaAccessibilityService;
        long currentTimeMillis;
        C4493h71 c4493h71;
        long j;
        CP1 cp12;
        C4493h71 c4493h712;
        byte[] bArr;
        int i2;
        C0589Fq2 c0589Fq2;
        Context context3;
        OutputStream openOutputStream;
        if (cs instanceof BP1) {
            bp1 = (BP1) cs;
            int i3 = bp1.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bp1.W = i3 - Integer.MIN_VALUE;
                Object obj = bp1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = bp1.W;
                Uri uri = null;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    bp1.Q = this;
                    context2 = context;
                    bp1.R = context2;
                    bp1.W = 1;
                    a2 = C3707e.a.a(2500L, bp1);
                    if (a2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    cp1 = this;
                } else if (i == 1) {
                    Context context4 = (Context) bp1.R;
                    cp1 = (CP1) bp1.Q;
                    LX2.c(obj);
                    a2 = obj;
                    context2 = context4;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long j2 = bp1.T;
                        j = bp1.S;
                        c4493h71 = (C4493h71) bp1.Q;
                        LX2.c(obj);
                        currentTimeMillis = j2;
                        while (System.currentTimeMillis() < currentTimeMillis) {
                            C4242g71 h = c4493h71.h(j);
                            if (h != null) {
                                Uri uri2 = h.b;
                                b = uri2;
                                c = System.currentTimeMillis();
                                return new C9065zP1(uri2);
                            }
                            bp1.Q = c4493h71;
                            bp1.R = null;
                            bp1.S = j;
                            bp1.T = currentTimeMillis;
                            bp1.W = 3;
                            if (AbstractC4040fJ2.d(150L, bp1) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        return new C8815yP1(5);
                    }
                    c4493h712 = (C4493h71) bp1.R;
                    cp12 = (CP1) bp1.Q;
                    LX2.c(obj);
                    bArr = (byte[]) obj;
                    if (bArr != null) {
                        W5.c("SCREENSHOT takeScreenshot API returned null");
                        return new C8815yP1(5);
                    }
                    c4493h712.getClass();
                    String f = AbstractC1815Rl1.f(System.currentTimeMillis(), "Maya_", ".png");
                    try {
                        i2 = Build.VERSION.SDK_INT;
                        c0589Fq2 = C0589Fq2.a;
                        context3 = c4493h712.a;
                    } catch (Exception unused) {
                    }
                    if (i2 >= 29) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("_display_name", f);
                        contentValues.put("mime_type", "image/png");
                        contentValues.put("relative_path", "Pictures/Screenshots");
                        contentValues.put("is_pending", (Integer) 1);
                        Uri insert = context3.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                        if (insert != null) {
                            openOutputStream = context3.getContentResolver().openOutputStream(insert);
                            if (openOutputStream != null) {
                                try {
                                    openOutputStream.write(bArr);
                                    PZ2.s(openOutputStream, null);
                                } finally {
                                }
                            } else {
                                c0589Fq2 = null;
                            }
                            if (c0589Fq2 != null) {
                                ContentResolver contentResolver = context3.getContentResolver();
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", (Integer) 0);
                                contentResolver.update(insert, contentValues2, null, null);
                                uri = insert;
                            }
                        }
                        if (uri != null) {
                            W5.c("SCREENSHOT captured but gallery save failed");
                            return new C8815yP1(4);
                        }
                        cp12.getClass();
                        b = uri;
                        c = System.currentTimeMillis();
                        return new C9065zP1(uri);
                    }
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("_display_name", f);
                    contentValues3.put("mime_type", "image/png");
                    Uri insert2 = context3.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues3);
                    if (insert2 != null) {
                        openOutputStream = context3.getContentResolver().openOutputStream(insert2);
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.write(bArr);
                                PZ2.s(openOutputStream, null);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } else {
                            c0589Fq2 = null;
                        }
                        if (c0589Fq2 != null) {
                            uri = insert2;
                        }
                    }
                    if (uri != null) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a2;
                if (mayaAccessibilityService != null) {
                    return new C8815yP1(1);
                }
                C4493h71 c4493h713 = new C4493h71(context2);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 30) {
                    if (i4 < 28) {
                        return new C8815yP1(2);
                    }
                    if (!c4493h713.d()) {
                        return new C8815yP1(4);
                    }
                    long currentTimeMillis2 = (System.currentTimeMillis() / 1000) - 2;
                    if (!mayaAccessibilityService.performGlobalAction(9)) {
                        return new C8815yP1(3);
                    }
                    currentTimeMillis = System.currentTimeMillis() + 2500;
                    c4493h71 = c4493h713;
                    j = currentTimeMillis2;
                    while (System.currentTimeMillis() < currentTimeMillis) {
                    }
                    return new C8815yP1(5);
                }
                bp1.Q = cp1;
                bp1.R = c4493h713;
                bp1.W = 2;
                if (i4 < 30) {
                    obj = null;
                } else {
                    C1865Ry c1865Ry = new C1865Ry(1, UX2.b(bp1));
                    c1865Ry.w();
                    try {
                        mayaAccessibilityService.takeScreenshot(0, (ExecutorService) mayaAccessibilityService.N.getValue(), new C7080rT0(c1865Ry));
                    } catch (Exception unused2) {
                        if (c1865Ry.c()) {
                            c1865Ry.k(null);
                        }
                    }
                    obj = c1865Ry.u();
                }
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                cp12 = cp1;
                c4493h712 = c4493h713;
                bArr = (byte[]) obj;
                if (bArr != null) {
                }
            }
        }
        bp1 = new BP1(this, cs);
        Object obj2 = bp1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = bp1.W;
        Uri uri3 = null;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a2;
        if (mayaAccessibilityService != null) {
        }
    }
}
