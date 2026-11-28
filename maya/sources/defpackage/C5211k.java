package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;

/* renamed from: k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5211k extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Serializable R;
    public String S;
    public ContentResolver T;
    public String U;
    public int V;
    public int W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5211k(CS cs, Context context, String str) {
        super(2, cs);
        this.X = context;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5211k) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5211k(cs, this.X, this.Y);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(1:(8:4|(1:(1:(1:(8:9|10|(5:12|13|(1:15)|16|17)|19|13|(0)|16|17)(2:20|21))(2:22|23))(1:24))(1:29)|(4:26|(1:28)|10|(0))|19|13|(0)|16|17)(4:30|31|32|33))(2:66|(2:68|(2:70|71)(2:72|(2:74|75)(6:76|77|78|80|81|(1:83)(1:84))))(2:93|94))|34|35|36|(0)|19|13|(0)|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ec, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0102, code lost:
    
        r6 = defpackage.W5.a;
        defpackage.W5.c("A11Y restart write failed: ".concat(r0.getClass().getSimpleName()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0113, code lost:
    
        if (r5 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0115, code lost:
    
        r0 = defpackage.C0652Gg1.O;
        r2 = new defpackage.C4960j(r17, r18, r19, r20, null);
        r22.R = null;
        r22.S = null;
        r22.T = null;
        r22.U = null;
        r22.V = 0;
        r22.W = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0130, code lost:
    
        if (defpackage.KX2.h(r0, r2, r22) == r3) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0132, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0133, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0187, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e9, code lost:
    
        r4 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102 A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #0 {all -> 0x0184, blocks: (B:41:0x00fe, B:43:0x0102, B:49:0x0187), top: B:40:0x00fe }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0187 A[Catch: all -> 0x0184, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0184, blocks: (B:41:0x00fe, B:43:0x0102, B:49:0x0187), top: B:40:0x00fe }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        String str2;
        ContentResolver contentResolver;
        String str3;
        boolean z;
        String str4;
        ContentResolver contentResolver2;
        String str5;
        String str6;
        int i;
        Object m;
        boolean z2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.W;
        if (i2 == 0) {
            LX2.c(obj);
            if (this.X.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
                return Boolean.FALSE;
            }
            C3707e c3707e = C3707e.a;
            if (C3707e.l(this.X) != EnumC6462p.P) {
                return Boolean.FALSE;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - UG.Q < 30000) {
                return Boolean.FALSE;
            }
            UG.Q = currentTimeMillis;
            C1727Qp1 k = UG.k(this.X);
            str = (String) k.N;
            str2 = (String) k.O;
            contentResolver = this.X.getContentResolver();
            str3 = "enabled_accessibility_services";
            try {
                Settings.Secure.putString(contentResolver, "enabled_accessibility_services", AbstractC6571pQ2.l(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str, str2));
            } catch (Exception e) {
                e = e;
                z = false;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.R = str;
                this.S = str2;
                this.T = contentResolver;
                this.U = "enabled_accessibility_services";
                this.V = 1;
                this.W = 1;
                if (AbstractC4040fJ2.d(700L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                z = true;
            } catch (Exception e2) {
                e = e2;
                z = true;
                str4 = str3;
                contentResolver2 = contentResolver;
                str5 = str2;
                str6 = str;
                if (!(e instanceof CancellationException)) {
                }
            } catch (Throwable th2) {
                th = th2;
                r4 = true;
                str4 = str3;
                contentResolver2 = contentResolver;
                str5 = str2;
                str6 = str;
                if (r4) {
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    i = this.V;
                    LX2.c(obj);
                } else {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            Throwable th3 = (Throwable) this.R;
                            LX2.c(obj);
                            throw th3;
                        }
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = this.V;
                        LX2.c(obj);
                        m = obj;
                        if (((Boolean) m).booleanValue()) {
                            z2 = true;
                            File file = W5.a;
                            W5.c("A11Y restart why=" + this.Y + " wrote=" + (i != 0) + " back=" + z2);
                            return Boolean.valueOf(z2);
                        }
                        z2 = false;
                        File file2 = W5.a;
                        if (i != 0) {
                        }
                        W5.c("A11Y restart why=" + this.Y + " wrote=" + (i != 0) + " back=" + z2);
                        return Boolean.valueOf(z2);
                    }
                    i = this.V;
                    LX2.c(obj);
                }
                if (i != 0) {
                    this.R = null;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.V = i;
                    this.W = 5;
                    m = UG.m(4000L, this);
                    if (m == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (((Boolean) m).booleanValue()) {
                    }
                }
                z2 = false;
                File file22 = W5.a;
                if (i != 0) {
                }
                W5.c("A11Y restart why=" + this.Y + " wrote=" + (i != 0) + " back=" + z2);
                return Boolean.valueOf(z2);
            }
            ?? r10 = this.V;
            str3 = this.U;
            contentResolver = this.T;
            str2 = this.S;
            str = (String) this.R;
            try {
                LX2.c(obj);
                z = r10;
            } catch (Exception e3) {
                e = e3;
                z = r10;
                str4 = str3;
                contentResolver2 = contentResolver;
                str5 = str2;
                str6 = str;
                try {
                    if (!(e instanceof CancellationException)) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r4 = z;
                    if (r4) {
                        throw th;
                    }
                    C0652Gg1 c0652Gg1 = C0652Gg1.O;
                    C4960j c4960j = new C4960j(contentResolver2, str4, str6, str5, null);
                    this.R = th;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.W = 4;
                    if (KX2.h(c0652Gg1, c4960j, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                r4 = r10;
                str4 = str3;
                contentResolver2 = contentResolver;
                str5 = str2;
                str6 = str;
                if (r4) {
                }
            }
        }
        Settings.Secure.putString(contentResolver, str3, AbstractC6571pQ2.k(Settings.Secure.getString(contentResolver, str3), str, str2));
        Settings.Secure.putInt(contentResolver, "accessibility_enabled", 1);
        i = 1;
        if (i != 0) {
        }
        z2 = false;
        File file222 = W5.a;
        if (i != 0) {
        }
        W5.c("A11Y restart why=" + this.Y + " wrote=" + (i != 0) + " back=" + z2);
        return Boolean.valueOf(z2);
    }
}
