package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class NJ2 {
    public static final C4356ga a = new C4356ga(2);

    /* JADX WARN: Code restructure failed: missing block: B:58:0x017b, code lost:
    
        if (defpackage.TX2.b(r62.Q(), java.lang.Integer.valueOf(r10)) == false) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(long j, int i, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean z;
        ?? r13;
        Object obj;
        to.d0(-377623068);
        if ((i2 & 14) == 0) {
            i3 = (to.f(j) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-2095330744);
            Object Q = to.Q();
            Object obj2 = OO.a;
            if (Q == obj2) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-2095329145, to, false);
            if (k == obj2) {
                k = AbstractC5717m03.i(0);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            to.r(false);
            Integer valueOf = Integer.valueOf(c2663Zp1.h());
            to.b0(-2095327198);
            Object Q2 = to.Q();
            if (Q2 == obj2) {
                Q2 = new C6639ph2(null, interfaceC1367Nd12, c2663Zp1);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, valueOf);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C2212Vg2.d, to);
            AbstractC6793qJ2.e(to, new C6889qh2(context, null), C0589Fq2.a);
            to.b0(-2095317985);
            Object Q3 = to.Q();
            if (Q3 == obj2) {
                Q3 = AbstractC5717m03.i(BU2.l(i, 1, 4));
                to.l0(Q3);
            }
            C2663Zp1 c2663Zp12 = (C2663Zp1) Q3;
            to.r(false);
            C1727Qp1 q = AbstractC1073Kh2.q(to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            InterfaceC0216Cb1 b = a.b(fillElement, AbstractC1280Mh2.a, PO2.a);
            to.b0(-2095310483);
            Object Q4 = to.Q();
            if (Q4 == obj2) {
                Q4 = AbstractC6454oy.b(to);
            }
            C7121rd1 c7121rd1 = (C7121rd1) Q4;
            Object k2 = AbstractC2628Zg2.k(-2095308593, to, false);
            if (k2 == obj2) {
                k2 = new C3962f02(4, c2663Zp1);
                to.l0(k2);
            }
            to.r(false);
            InterfaceC0216Cb1 d2 = a.d(b, c7121rd1, null, false, null, null, (InterfaceC0439Ef0) k2, 28);
            C2657Zo c2657Zo = C7363sb1.O;
            I61 e = AbstractC5426kr.e(c2657Zo, false);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d2);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            AbstractC4244g8.n(i5, to, i5, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            b bVar = b.a;
            float f = 18;
            InterfaceC0216Cb1 q2 = androidx.compose.foundation.layout.a.q(fillElement, 0.0f, f, 0.0f, 0.0f, 13);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, q2);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            InterfaceC0216Cb1 n3 = androidx.compose.foundation.layout.a.n(d.d(c9113zb1, 1.0f), 16, 8);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i7 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, n3);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            C6655pl2 a3 = C6655pl2.a(AbstractC1280Mh2.A, AbstractC1280Mh2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b("maya@termux", new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a3, to, 6, 0, 65532);
            to.b0(653866720);
            if (j == 0) {
                Iterable iterable = (Iterable) q.N;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        z = true;
                        if (((C3134bh2) it.next()).d == 1) {
                            r13 = 0;
                            AbstractC1073Kh2.e(AbstractC1280Mh2.A, to, 0, 0);
                            break;
                        }
                    }
                }
            }
            z = true;
            r13 = 0;
            to.r(r13);
            to.r(z);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), z);
            I61 e2 = AbstractC5426kr.e(c2657Zo, r13);
            int i8 = to.P;
            InterfaceC3431ct1 n5 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, layoutWeightElement);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e2);
            YQ2.c(to, JO.e, n5);
            C6060nO c6060nO5 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO5);
            }
            YQ2.c(to, JO.d, h4);
            Iterator it2 = ((List) d.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it2.next();
                    if (((UJ0) obj).a == j) {
                        break;
                    }
                }
            }
            UJ0 uj0 = (UJ0) obj;
            if (j == 0 || uj0 == null) {
                to.b0(-1204511931);
                AbstractC1073Kh2.m((List) q.N, (List) q.O, true, null, to, 456);
                to.r(r13);
            } else {
                to.b0(-1204635993);
                int h5 = c2663Zp12.h();
                to.b0(653879601);
                Object Q5 = to.Q();
                if (Q5 == obj2) {
                    Q5 = new C6136nh(9, c2663Zp12);
                    to.l0(Q5);
                }
                to.r(r13);
                HJ2.d(uj0, h5, true, (InterfaceC0543Ff0) Q5, null, to, 28040);
                to.r(r13);
            }
            to.r(z);
            to.r(z);
            to.b0(435651064);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                InterfaceC0216Cb1 q3 = androidx.compose.foundation.layout.a.q(bVar.b(c9113zb1, C7363sb1.Q), 0.0f, f, 12, 0.0f, 9);
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, r13);
                int i9 = to.P;
                InterfaceC3431ct1 n6 = to.n();
                InterfaceC0216Cb1 h6 = CP0.h(to, q3);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo03);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, b3);
                YQ2.c(to, JO.e, n6);
                C6060nO c6060nO6 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    AbstractC4244g8.n(i9, to, i9, c6060nO6);
                }
                YQ2.c(to, JO.d, h6);
                AbstractC1073Kh2.j(p13.g(R.string.toolsui_term_reel_exit, to), AbstractC1280Mh2.d, interfaceC0439Ef0, to, i4 & 896);
                AbstractC8216w03.a(to, d.p(c9113zb1, 4));
                to.r(z);
            }
            to.r(r13);
            to.r(z);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7123re(i, i2, j, interfaceC0439Ef0);
        }
    }

    public static final void b(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(AbstractC6454oy.e(i, size, "Index ", " is out of bounds. The list has ", " elements."));
        }
    }

    public static final void c(List list, int i, int i2) {
        int size = list.size();
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC6454oy.e(i, i2, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC5894mj.i("fromIndex (", i, ") is less than 0."));
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }

    public static C8155vm d(Context context, C6484p5 c6484p5) {
        Cursor cursor;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) c6484p5.b;
        int i = 0;
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(AbstractC5894mj.s("No package found for authority: ", str));
        }
        String str2 = resolveContentProvider.packageName;
        String str3 = (String) c6484p5.c;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException(AbstractC3830eU.k("Found content provider ", str, ", but package was not ", str3));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        C4356ga c4356ga = a;
        Collections.sort(arrayList, c4356ga);
        List list = (List) c6484p5.e;
        if (list == null) {
            list = AbstractC3571dR2.e(resources, 0);
        }
        int i2 = 0;
        loop1: while (true) {
            cursor = null;
            if (i2 >= list.size()) {
                resolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) list.get(i2));
            Collections.sort(arrayList2, c4356ga);
            if (arrayList.size() == arrayList2.size()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!Arrays.equals((byte[]) arrayList.get(i3), (byte[]) arrayList2.get(i3))) {
                        break;
                    }
                }
                break loop1;
            }
            i2++;
        }
        int i4 = 1;
        if (resolveContentProvider == null) {
            return new C8155vm(i4, cursor);
        }
        String str4 = resolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str4).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
        ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) c6484p5.d};
            if (acquireUnstableContentProviderClient != null) {
                try {
                    cursor = acquireUnstableContentProviderClient.query(build, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException unused) {
                }
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    arrayList3.add(new C3871ee0(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, columnIndex != -1 ? cursor.getInt(columnIndex) : 0));
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            }
            return new C8155vm(i, (C3871ee0[]) arrayList3.toArray(new C3871ee0[0]));
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static String e(String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        String x0 = AbstractC1564Pa2.x0(str2, '.');
        String j = AbstractC3830eU.j(str, ".", x0);
        if (!((Boolean) interfaceC0543Ff0.l(j)).booleanValue()) {
            return j;
        }
        int i = 2;
        while (i < 1000) {
            String l = AbstractC3637di0.l(str, i, "-", ".", x0);
            if (!((Boolean) interfaceC0543Ff0.l(l)).booleanValue()) {
                return l;
            }
            i++;
        }
        return AbstractC3637di0.l(str, i, "-", ".", x0);
    }
}
