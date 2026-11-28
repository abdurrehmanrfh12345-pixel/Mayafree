package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.getmaya.android.MainActivity;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.UnlockActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: sx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7450sx0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7450sx0(Object obj, int i) {
        super(0);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7, types: [CB0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object[]] */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        r3 = null;
        GD0 gd0 = null;
        int i = 0;
        r4 = false;
        boolean z = false;
        int i2 = 0;
        r4 = false;
        boolean z2 = false;
        switch (this.O) {
            case 0:
                return (InputMethodManager) ((View) ((C7700tx0) this.P).O).getContext().getSystemService("input_method");
            case 1:
                C3016bE0 c3016bE0 = ((UD0) this.P).k0;
                c3016bE0.r.j0 = true;
                ZD0 zd0 = c3016bE0.s;
                if (zd0 != null) {
                    zd0.g0 = true;
                }
                return C0589Fq2.a;
            case 2:
                C2765aE0 c2765aE0 = (C2765aE0) this.P;
                C3016bE0 c3016bE02 = c2765aE0.u0;
                c3016bE02.k = 0;
                C2199Vd1 v = c3016bE02.a.v();
                int i3 = v.P;
                if (i3 > 0) {
                    Object[] objArr = v.N;
                    int i4 = 0;
                    do {
                        C2765aE0 c2765aE02 = ((UD0) objArr[i4]).k0.r;
                        c2765aE02.T = c2765aE02.U;
                        c2765aE02.U = Reader.READ_DONE;
                        c2765aE02.g0 = false;
                        if (c2765aE02.X == 2) {
                            c2765aE02.X = 3;
                        }
                        i4++;
                    } while (i4 < i3);
                }
                C3016bE0 c3016bE03 = c2765aE0.u0;
                C2199Vd1 v2 = c3016bE03.a.v();
                int i5 = v2.P;
                if (i5 > 0) {
                    Object[] objArr2 = v2.N;
                    int i6 = 0;
                    do {
                        ((UD0) objArr2[i6]).k0.r.h0.d = false;
                        i6++;
                    } while (i6 < i5);
                }
                c2765aE0.l().I0().d();
                UD0 ud0 = c3016bE03.a;
                C2199Vd1 v3 = ud0.v();
                int i7 = v3.P;
                if (i7 > 0) {
                    Object[] objArr3 = v3.N;
                    int i8 = 0;
                    do {
                        UD0 ud02 = (UD0) objArr3[i8];
                        if (ud02.k0.r.T != ud02.t()) {
                            ud0.L();
                            ud0.y();
                            if (ud02.t() == Integer.MAX_VALUE) {
                                ud02.k0.r.E0();
                            }
                        }
                        i8++;
                    } while (i8 < i7);
                }
                C2199Vd1 v4 = ud0.v();
                int i9 = v4.P;
                if (i9 > 0) {
                    Object[] objArr4 = v4.N;
                    do {
                        VD0 vd0 = ((UD0) objArr4[i]).k0.r.h0;
                        vd0.e = vd0.d;
                        i++;
                    } while (i < i9);
                }
                return C0589Fq2.a;
            case 3:
                C3016bE0 c3016bE04 = (C3016bE0) this.P;
                c3016bE04.a().b(c3016bE04.t);
                return C0589Fq2.a;
            case 4:
                return new NF0((InterfaceC4055fN1) this.P, I30.N);
            case 5:
                return new BaseInputConnection(((C7282sH0) this.P).a, false);
            case 6:
                C5435kt0 c5435kt0 = UnlockActivity.O;
                EnumC2668Zq2 l = C5435kt0.l(((P42) this.P).b);
                if (l != null && l.a()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 7:
                C1310Mp0 c1310Mp0 = MainActivity.k0;
                MainActivity mainActivity = (MainActivity) this.P;
                mainActivity.getClass();
                EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.G5.N.getValue();
                if (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) {
                    C4536hI0 c4536hI0 = mainActivity.h0;
                    if (c4536hI0 == null) {
                        c4536hI0 = null;
                    }
                    if (c4536hI0.g.getValue() == EnumC4787iI0.P) {
                        mainActivity.n();
                    } else {
                        KX2.d(AbstractC7356sZ2.b(mainActivity), null, 0, new C5064jP0(mainActivity, null), 3);
                    }
                } else {
                    mainActivity.startService(new Intent(mainActivity, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.USER_STOP"));
                }
                return C0589Fq2.a;
            case 8:
                C8246w80 c8246w80 = C8246w80.a;
                String str = ((EnumC7246s80) this.P).N;
                synchronized (c8246w80) {
                    C8246w80.e(Long.MAX_VALUE, str);
                }
                return C0589Fq2.a;
            case 9:
                Activity activity = (Activity) this.P;
                if (activity != null) {
                    activity.moveTaskToBack(true);
                }
                return C0589Fq2.a;
            case 10:
                MayaApplication mayaApplication = (MayaApplication) this.P;
                try {
                    long nanoTime = System.nanoTime();
                    boolean v5 = C4536hI0.w.r(mayaApplication).v();
                    File file = W5.a;
                    W5.c("TOOLS cached ok=" + v5 + " ms=" + ((System.nanoTime() - nanoTime) / 1000000));
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 11:
                return ((M31) this.P).a.getSharedPreferences("maya_overlay", 0);
            case 12:
                Set set = N60.a;
                O7 K = C0767Hj0.K(C0767Hj0.P, (X7) this.P, "deepseek-flash", 3, false, 0, false, 0L, P31.U, 120);
                J7 j = O7.j(K, N60.a(), null, null, 200, false, null, C4718i10.m0, 48);
                AbstractC7552tM0 c = AbstractC7316sP2.c(j);
                K7 b = N60.b(K.b, c);
                Boolean valueOf = c instanceof C6803qM0 ? null : Boolean.valueOf(b.a);
                I7 i72 = j instanceof I7 ? (I7) j : null;
                String str2 = i72 != null ? i72.d : null;
                if (str2 == null) {
                    str2 = "";
                }
                return new M60(valueOf, str2, b.b);
            case TYPE_UINT32_VALUE:
                ((C8731y41) this.P).p();
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                if (!((E61) this.P).y) {
                    ((E61) this.P).y = true;
                    W5.c("WALLPAPER first frame");
                }
                return C0589Fq2.a;
            case 15:
                C0424Eb1 c0424Eb1 = (C0424Eb1) this.P;
                c0424Eb1.f = false;
                HashSet hashSet = new HashSet();
                C2199Vd1 c2199Vd1 = c0424Eb1.d;
                int i10 = c2199Vd1.P;
                C2199Vd1 c2199Vd12 = c0424Eb1.e;
                if (i10 > 0) {
                    Object[] objArr5 = c2199Vd1.N;
                    int i11 = 0;
                    do {
                        UD0 ud03 = (UD0) objArr5[i11];
                        QD1 qd1 = (QD1) c2199Vd12.N[i11];
                        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) ud03.j0.f;
                        if (abstractC0112Bb1.Z) {
                            C0424Eb1.b(abstractC0112Bb1, qd1, hashSet);
                        }
                        i11++;
                    } while (i11 < i10);
                }
                c2199Vd1.h();
                c2199Vd12.h();
                C2199Vd1 c2199Vd13 = c0424Eb1.b;
                int i12 = c2199Vd13.P;
                C2199Vd1 c2199Vd14 = c0424Eb1.c;
                if (i12 > 0) {
                    Object[] objArr6 = c2199Vd13.N;
                    do {
                        C2653Zn c2653Zn = (C2653Zn) objArr6[i2];
                        QD1 qd12 = (QD1) c2199Vd14.N[i2];
                        if (c2653Zn.Z) {
                            C0424Eb1.b(c2653Zn, qd12, hashSet);
                        }
                        i2++;
                    } while (i2 < i12);
                }
                c2199Vd13.h();
                c2199Vd14.h();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((C2653Zn) it.next()).S0();
                }
                return C0589Fq2.a;
            case 16:
                C1995Te1 c1995Te1 = (C1995Te1) this.P;
                Context context = c1995Te1.N;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new C7307sN1(applicationContext instanceof Application ? (Application) applicationContext : null, c1995Te1, c1995Te1.g());
            case TYPE_SINT32_VALUE:
                return ((C1583Pf1) this.P).c;
            case TYPE_SINT64_VALUE:
                return ((C1895Sf1) this.P).Q0();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC8883yg1 abstractC8883yg1 = ((AbstractC8883yg1) this.P).b0;
                if (abstractC8883yg1 != null) {
                    abstractC8883yg1.f1();
                }
                return C0589Fq2.a;
            case 20:
                C5888mh1 c5888mh1 = (C5888mh1) this.P;
                synchronized (c5888mh1.d) {
                    ArrayList arrayList = new ArrayList();
                    c5888mh1.f(arrayList);
                    c5888mh1.e(arrayList);
                }
                return C0589Fq2.a;
            case 21:
                return WP2.a(((C1839Rr1) this.P).a, "GET", "/files/limits", null, null, null, 28);
            case 22:
                return Float.valueOf(((C6432os1) this.P).b() / 100.0f);
            case 23:
                C1323Ms1 c1323Ms1 = (C1323Ms1) this.P;
                C0640Gd1 c0640Gd1 = new C0640Gd1(c1323Ms1.a.size());
                List list = c1323Ms1.a;
                int size = list.size();
                for (int i13 = 0; i13 < size; i13++) {
                    ?? r8 = (CB0) list.get(i13);
                    Object obj = r8.b;
                    int i14 = r8.a;
                    Object c6505pA0 = obj != null ? new C6505pA0(Integer.valueOf(i14), r8.b) : Integer.valueOf(i14);
                    int d = c0640Gd1.d(c6505pA0);
                    ?? r11 = d < 0;
                    Object obj2 = r11 != false ? null : c0640Gd1.c[d];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof PA0) && !(obj2 instanceof RA0))) {
                            r8 = TK.o(obj2, r8);
                        } else {
                            List f = AbstractC1416Np2.f(obj2);
                            f.add(r8);
                            r8 = f;
                        }
                    }
                    if (r11 == true) {
                        int i15 = ~d;
                        c0640Gd1.b[i15] = c6505pA0;
                        c0640Gd1.c[i15] = r8;
                    } else {
                        c0640Gd1.c[d] = r8;
                    }
                }
                return new C0744Hd1(c0640Gd1);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                RG rg = (RG) this.P;
                rg.j = false;
                rg.k = false;
                rg.o = true;
                return C0589Fq2.a;
            case 25:
                String c2 = C8266wD0.c(3, 0L);
                if (c2 == null) {
                    c2 = C8266wD0.e(3, 0L);
                }
                ArrayList b2 = C8266wD0.b(2, 30000L);
                EnumC0710Gv a = CJ2.a(c2);
                EnumC0710Gv enumC0710Gv = EnumC0710Gv.P;
                if (a != enumC0710Gv) {
                    return a;
                }
                boolean isEmpty = b2.isEmpty();
                EnumC0710Gv enumC0710Gv2 = EnumC0710Gv.O;
                if (!isEmpty) {
                    Iterator it2 = b2.iterator();
                    while (it2.hasNext()) {
                        if (CJ2.a((String) it2.next()) == enumC0710Gv2) {
                            return enumC0710Gv2;
                        }
                    }
                }
                if (!TX2.b((Boolean) this.P, Boolean.FALSE)) {
                    return enumC0710Gv;
                }
                return enumC0710Gv2;
            case 26:
                int i16 = ((C8120vd0) ((InterfaceC8370wd0) this.P)).c;
                return Float.valueOf(i16 > 0 ? r0.b / i16 : 0.0f);
            case 27:
                File file2 = new File(((VA1) this.P).b.getCacheDir(), "board_images");
                file2.mkdirs();
                return file2;
            case 28:
                YA1 ya1 = (YA1) this.P;
                GD0 i17 = YA1.i(ya1);
                if (i17 != null && i17.I()) {
                    gd0 = i17;
                }
                if (gd0 != null && ya1.m0x99e2a2d4() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                List a2 = ((WE1) this.P).e.a();
                ArrayList arrayList2 = new ArrayList(UK.t(a2, 10));
                Iterator it3 = a2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add((X509Certificate) ((Certificate) it3.next()));
                }
                return arrayList2;
        }
    }
}
