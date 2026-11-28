package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

/* renamed from: cJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3285cJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5540lJ S;
    public final /* synthetic */ FI T;
    public final /* synthetic */ Uri U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3285cJ(C5540lJ c5540lJ, FI fi, Uri uri, CS cs) {
        super(2, cs);
        this.S = c5540lJ;
        this.T = fi;
        this.U = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3285cJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3285cJ c3285cJ = new C3285cJ(this.S, this.T, this.U, cs);
        c3285cJ.R = obj;
        return c3285cJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b A[SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        boolean z;
        Object obj2;
        C6527pF2 c6527pF2;
        Uri uri;
        C6527pF2 c6527pF22;
        OutputStream openOutputStream;
        boolean z2;
        int i = 15;
        int i2 = 1;
        boolean z3 = false;
        LX2.c(obj);
        C5540lJ c5540lJ = this.S;
        JK jk = c5540lJ.b;
        FI fi = this.T;
        List<String> h = JK.h(jk, fi.a);
        if (h.isEmpty()) {
            return new OI("", 0, false);
        }
        Uri uri2 = this.U;
        Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri2, DocumentsContract.getTreeDocumentId(uri2));
        Context context = c5540lJ.a;
        C6527pF2 c6527pF23 = new C6527pF2(context, buildDocumentUriUsingTree, z3, i);
        String str = fi.a;
        C6527pF2 a = C5540lJ.a(c5540lJ, c6527pF23, str);
        if (a == null) {
            return new OI("", 0, false);
        }
        int i3 = 0;
        for (String str2 : h) {
            File file = new File(c5540lJ.b.d(str), str2);
            if (file.isFile()) {
                try {
                    String n0 = AbstractC1564Pa2.n0(str2, '/', "");
                    if (((AbstractC2396Xa2.p(n0) ? 1 : 0) ^ i2) != 0) {
                        char[] cArr = new char[i2];
                        cArr[0] = '/';
                        Iterator it = AbstractC1564Pa2.d0(n0, cArr, 0, 6).iterator();
                        c6527pF2 = a;
                        while (it.hasNext()) {
                            c6527pF2 = C5540lJ.a(c5540lJ, c6527pF2, (String) it.next());
                            if (c6527pF2 == null) {
                                break;
                            }
                        }
                    } else {
                        c6527pF2 = a;
                    }
                    String j0 = AbstractC1564Pa2.j0(str2, '/', str2);
                    C6527pF2 f = c6527pF2.f(j0);
                    if (f != null) {
                        try {
                            DocumentsContract.deleteDocument(((Context) f.O).getContentResolver(), (Uri) f.P);
                        } catch (Exception unused) {
                        }
                    }
                    String e = C5540lJ.e(str2);
                    Uri uri3 = (Uri) c6527pF2.P;
                    Context context2 = (Context) c6527pF2.O;
                    try {
                        uri = DocumentsContract.createDocument(context2.getContentResolver(), uri3, e, j0);
                    } catch (Exception unused2) {
                        uri = null;
                    }
                    c6527pF22 = uri != null ? new C6527pF2(context2, uri, z3, i) : null;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (c6527pF22 != null && (openOutputStream = context.getContentResolver().openOutputStream((Uri) c6527pF22.P)) != null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            TX2.d(fileInputStream, openOutputStream);
                            PZ2.s(fileInputStream, null);
                            PZ2.s(openOutputStream, null);
                            z2 = true;
                            rk1 = Boolean.valueOf(z2);
                            Boolean bool = Boolean.FALSE;
                            z = rk1 instanceof RK1;
                            obj2 = rk1;
                            if (z) {
                                obj2 = bool;
                            }
                            i2 = 1;
                            i2 = 1;
                            if (!((Boolean) obj2).booleanValue()) {
                                i3++;
                            }
                        } finally {
                            try {
                                break;
                            } catch (Throwable th2) {
                            }
                        }
                    } finally {
                        try {
                            break;
                        } catch (Throwable th3) {
                        }
                    }
                }
                z2 = false;
                rk1 = Boolean.valueOf(z2);
                Boolean bool2 = Boolean.FALSE;
                z = rk1 instanceof RK1;
                obj2 = rk1;
                if (z) {
                }
                i2 = 1;
                i2 = 1;
                if (!((Boolean) obj2).booleanValue()) {
                }
            }
        }
        boolean z4 = i2;
        if (i3 <= 0) {
            z4 = 0;
        }
        return new OI(AbstractC3830eU.j(UZ2.b(context), "/", str), i3, z4);
    }
}
